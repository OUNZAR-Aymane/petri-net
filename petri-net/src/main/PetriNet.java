package main;

import java.util.ArrayList;

public class PetriNet {
    private ArrayList<Place> places;
    private ArrayList<Transition> transitions;
    private ArrayList<InArc> inArcs;
    private ArrayList<OutArc> outArcs;

    public PetriNet(){
        this.places = new ArrayList<Place>();
        this.transitions = new ArrayList<Transition>();
        this.inArcs = new ArrayList<InArc>();
        this.outArcs = new ArrayList<OutArc>();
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

    public Transition addTransition(){
        Transition transition =  new Transition(this);
        this.transitions.add(transition);
        return transition;
    }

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

    public InArc addInArc(Place place, Transition transition){
        return addInArc(place, transition, 1); // Weight default value is 1 when not specified
    }

    public InArc addInArc(Place place, Transition transition, int weight){
        for (InArc ia : place.getInArcs()) {
            if (ia.transition == transition) {
                throw new IllegalArgumentException("main.InArc between this main.Place and main.Transition already exists");
            }
        }
        InArc ia = new InArc(this, place, transition, weight);
        this.inArcs.add(ia);
        place.addInArc(ia);
        transition.addInArc(ia);
        return ia;
    }

    public OutArc addOutArc(Place place, Transition transition){
        return addOutArc(place, transition, 1); // Weight default value is 1 when not specified
    }

    public OutArc addOutArc(Place place, Transition transition, int weight){
        for (OutArc oa : place.getOutArcs()) {
            if (oa.transition == transition) {
                throw new IllegalArgumentException("main.OutArc between this main.Place and main.Transition already exists");
            }
        }
        OutArc oa = new OutArc(this, place, transition, weight);
        this.outArcs.add(oa);
        place.addOutArc(oa);
        transition.addOutArc(oa);
        return oa;
    }

    public void removeInArc(InArc arc){
        this.inArcs.remove(arc);
        arc.place.getInArcs().remove(arc);
        arc.transition.getInArcs().remove(arc);
    }

    public void removeOutArc(OutArc arc){
        this.outArcs.remove(arc);
        arc.place.getOutArcs().remove(arc);
        arc.transition.getOutArcs().remove(arc);
    }
/*
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for (int i=0; i < this.transitions.size(); i++){
            main.Transition t = transitions.get(i);
            for (int j=0; j < t.getOutArcs().size(); j++){
                main.OutArc oa = t.getOutArcs().get(j);
                sb.append(oa.place.toString());
            }
        }
    }*/
}
