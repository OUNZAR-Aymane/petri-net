import java.util.ArrayList;

public class PetriNet {
    private ArrayList<Place> places;
    private ArrayList<Transition> transitions;
    private ArrayList<Arc> arcs;

    public PetriNet(){
        this.places = new ArrayList<Place>();
        this.transitions = new ArrayList<Transition>();
        this.arcs = new ArrayList<Arc>();
    }

    public Place addPlace(int numberOfTokens){
        Place place =  new Place(numberOfTokens);
        place.setNet(this);
        this.places.add(place);
        return place;
    }

    public void removePlace(Place place){
        this.places.remove(place);
        this.arcs.removeAll(place.getArcs());
    }

    public Transition addTransition(){
        Transition transition =  new Transition();
        transition.setNet(this);
        this.transitions.add(transition);
        return transition;
    }

    public InArc addInArc(Place place, Transition transition){
        InArc arc = new InArc(place, transition);
        arc.setNet(this);
        this.arcs.add(arc);
        return arc;
    }

    public OutArc addOutArc(Place place, Transition transition){
        OutArc arc = new OutArc(place, transition);
        arc.setNet(this);
        this.arcs.add(arc);
        return arc;
    }





}
