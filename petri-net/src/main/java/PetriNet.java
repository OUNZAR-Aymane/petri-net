package main.java;

import java.util.ArrayList;

/**
 * Central graph container for places, transitions, and arcs.
 * <p>
 * Responsibilities:
 * - Lifecycle: create/remove {@link Place}, {@link Transition}, and arcs.
 * - Validation: reject negative initial tokens, duplicate arcs, and invalid weights (delegated).
 * - Convenience: default arc weight of 1 overloads.
 * </p>
 *
 * Threading: single-threaded usage is assumed; no synchronization is performed.
 */
public class PetriNet implements PetriNetInterface{
    private ArrayList<Place> places;
    private ArrayList<Transition> transitions;
    private ArrayList<InArc> inArcs;
    private ArrayList<OutArc> outArcs;

    /**
     * Constructs an empty net.
     */
    public PetriNet(){
        this.places = new ArrayList<Place>();
        this.transitions = new ArrayList<Transition>();
        this.inArcs = new ArrayList<InArc>();
        this.outArcs = new ArrayList<OutArc>();
    }

    /**
     * Adds a new place with the given initial token count.
     *
     * @param numberOfTokens initial tokens, must be {@code >= 0}
     * @return created place
     * @throws IllegalArgumentException if {@code numberOfTokens < 0}
     */
    public Place addPlace(int numberOfTokens){
        if (numberOfTokens < 0) {
            throw new IllegalArgumentException("Number of tokens cannot be negative");
        }
        Place place =  new Place(numberOfTokens, this);
        this.places.add(place);
        return place;
    }

    /**
     * Removes a place and all incident arcs.
     * Maintainer note: copy arc lists before iteration to avoid concurrent modification while removing.
     */
    public void removePlace(Place place){
        ArrayList<InArc> inArcsCopy = new ArrayList<InArc>(place.getInArcs());
        for (InArc ia : inArcsCopy){
            removeInArc(ia);
        }
        ArrayList<OutArc> outArcsCopy = new ArrayList<OutArc>(place.getOutArcs());
        for (OutArc oa : outArcsCopy){
            removeOutArc(oa);
        }
        this.places.remove(place);
    }

    /**
     * Adds a new transition to the net.
     */
    public Transition addTransition(){
        Transition transition =  new Transition(this);
        this.transitions.add(transition);
        return transition;
    }

    /**
     * Removes a transition and all incident arcs.
     * Maintainer note: copy arc lists before iteration to avoid concurrent modification while removing.
     */
    public void removeTransition(Transition transition){
        ArrayList<InArc> inArcsCopy = new ArrayList<InArc>(transition.getInArcs());
        for (InArc ia : inArcsCopy ){
            removeInArc(ia);
        }
        ArrayList<OutArc> outArcsCopy = new ArrayList<OutArc>(transition.getOutArcs());
        for (OutArc oa : outArcsCopy){
            removeOutArc(oa);
        }
        this.transitions.remove(transition);
    }

    /**
     * Adds a post-condition arc with default weight 1.
     */
    public InArc addInArc(Place place, Transition transition){
        return addInArc(place, transition, Arc.DEFAULT_WEIGHT); // Weight default value is 1 when not specified
    }

    /**
     * Adds a post-condition arc from transition to place with the given weight.
     * Rejects duplicates between the same endpoints.
     *
     * @throws IllegalArgumentException if a duplicate exists or weight < 1
     */
    public InArc addInArc(Place place, Transition transition, int weight){
        for (InArc ia : place.getInArcs()) {
            if (ia.transition == transition) {
                // Maintainer: keep this O(d) check; graph sizes are small. If scaling up, use a map/set.
                throw new IllegalArgumentException("main.java.InArc between this main.java.Place and main.java.Transition already exists");
            }
        }
        InArc ia = new InArc(this, place, transition, weight);
        this.inArcs.add(ia);
        place.addInArc(ia);
        transition.addInArc(ia);
        return ia;
    }

    /**
     * Adds a pre-condition arc with default weight 1.
     */
    public OutArc addOutArc(Place place, Transition transition){
        return addOutArc(place, transition, Arc.DEFAULT_WEIGHT); // Weight default value is 1 when not specified
    }

    /**
     * Adds a pre-condition arc from place to transition with the given weight.
     * Rejects duplicates between the same endpoints.
     *
     * @throws IllegalArgumentException if a duplicate exists or weight < 1
     */
    public OutArc addOutArc(Place place, Transition transition, int weight){
        for (OutArc oa : place.getOutArcs()) {
            if (oa.transition == transition) {
                // Maintainer: keep this O(d) check; graph sizes are small. If scaling up, use a map/set.
                throw new IllegalArgumentException("main.java.OutArc between this main.java.Place and main.java.Transition already exists");
            }
        }
        OutArc oa = new OutArc(this, place, transition, weight);
        this.outArcs.add(oa);
        place.addOutArc(oa);
        transition.addOutArc(oa);
        return oa;
    }
/**
     * Adds an inhibitor pre-condition arc from place to transition.
     * <p>
     * The created arc participates in enablement but does not consume tokens when firing:
     * it enables the transition only if the source place has 0 tokens.
     * </p>
     *
     * @throws IllegalArgumentException if a pre-condition arc already exists between the same endpoints
     */
    public InhibitorArc addInhibitorArc(Place place, Transition transition){
        for (OutArc oa : place.getOutArcs()) {
            if (oa.transition == transition) {
                // Maintainer: keep this O(d) check; graph sizes are small. If scaling up, use a map/set.
                throw new IllegalArgumentException("main.java.OutArc between this main.java.Place and main.java.Transition already exists");
            }
        }
        InhibitorArc iha = new InhibitorArc(this, place, transition);
        this.outArcs.add(iha);
        place.addOutArc(iha);
        transition.addOutArc(iha);
        return iha;
    }
    /**
     * Adds a reset pre-condition arc from place to transition.
     * <p>
     * The created arc enables the transition when the source place is non-empty and,
     * upon firing, removes all tokens from that place (resets it to 0).
     * </p>
     *
     * @throws IllegalArgumentException if a pre-condition arc already exists between the same endpoints
     */
    public ResetArc addResetArc(Place place, Transition transition){
        for (OutArc oa : place.getOutArcs()) {
            if (oa.transition == transition) {
                // Maintainer: keep this O(d) check; graph sizes are small. If scaling up, use a map/set.
                throw new IllegalArgumentException("main.java.OutArc between this main.java.Place and main.java.Transition already exists");
            }
        }
        ResetArc ra = new ResetArc(this, place, transition);
        this.outArcs.add(ra);
        place.addOutArc(ra);
        transition.addOutArc(ra);
        return ra;
    }

    /**
     * Removes a specific post-condition arc from the net and disconnects it from endpoints.
     */
    public void removeInArc(InArc arc){
        this.inArcs.remove(arc);
        arc.place.getInArcs().remove(arc);
        arc.transition.getInArcs().remove(arc);
    }

    /**
     * Removes a specific pre-condition arc from the net and disconnects it from endpoints.
     */
    public void removeOutArc(OutArc arc){
        this.outArcs.remove(arc);
        arc.place.getOutArcs().remove(arc);
        arc.transition.getOutArcs().remove(arc);
    }
}
