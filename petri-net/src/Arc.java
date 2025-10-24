import java.util.ArrayList;

public class Arc {
    private PetriNet net;
    private Place place;
    private Transition transition;
    private int weight;

    public Arc(Place place, Transition transition){
        this.place = place;
        this.transition = transition;
    }
    public void setNet(PetriNet net){
        this.net = net;
    }
    public PetriNet getNet(){
        return this.net;
    }

}
