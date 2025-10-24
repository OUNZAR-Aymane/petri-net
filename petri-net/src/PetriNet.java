import java.util.ArrayList;

public class PetriNet {
    private ArrayList<Place> places;
    private ArrayList<Transition> transitions;
    private ArrayList<InArc> InArcs;
    private ArrayList<OutArc> OutArcs;

    public PetriNet(){
        this.places = new ArrayList<Place>();
        this.transitions = new ArrayList<Transition>();
        this.InArcs = new ArrayList<InArc>();
        this.OutArcs = new ArrayList<OutArc>();
    }

    public Place addPlace(int numberOfTokens){
        if (numberOfTokens < 0) {
            throw new IllegalArgumentException("Number of tokens cannot be negative");
        }
        Place place =  new Place(numberOfTokens, this);
        this.places.add(place);
        return place;
    }

    public void removePlace(Place place){
        this.places.remove(place);
        this.InArcs.removeAll(place.getInArcs());
        this.OutArcs.removeAll(place.getOutArcs()); 
    }

    public Transition addTransition(){
        Transition transition =  new Transition(this);
        this.transitions.add(transition);
        return transition;
    }

    public void removeTransition(Transition transition){
        this.transitions.remove(transition);
        this.InArcs.removeAll(transition.getInArcs());
        this.OutArcs.removeAll(transition.getOutArcs()); 
    }

    public InArc addInArc(Place place, Transition transition){
        for (InArc ia : this.InArcs) {
            if (ia.place == place && ia.transition == transition) {
                throw new IllegalArgumentException("InArc between this Place and Transition already exists");
            }
        }
        InArc ia = new InArc(this, place, transition);
        this.InArcs.add(ia);
        place.addInArc(ia);
        transition.addInArc(ia);
        return ia;
    }

    public OutArc addOutArc(Place place, Transition transition){
        for (OutArc oa : this.OutArcs) {
            if (oa.place == place && oa.transition == transition) {
                throw new IllegalArgumentException("OutArc between this Place and Transition already exists");
            }
        }
        OutArc oa = new OutArc(this, place, transition);
        this.OutArcs.add(oa);
        place.addOutArc(oa);
        transition.addOutArc(oa);
        return oa;
    }

    public void removeInArc(InArc arc){
        this.InArcs.remove(arc);
        arc.place.getInArcs().remove(arc);
        arc.transition.getInArcs().remove(arc);
    }

    public void removeOutArc(OutArc arc){
        this.OutArcs.remove(arc);
        arc.place.getOutArcs().remove(arc);
        arc.transition.getOutArcs().remove(arc);
    }
}
