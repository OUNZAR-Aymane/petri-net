import java.util.ArrayList;

public abstract class Arc {
    protected PetriNet net;
    protected Place place;
    protected Transition transition;
    protected int weight = 1;

    public Arc(PetriNet net, Place place, Transition transition){
        this.net = net;
        this.place = place;
        this.transition = transition;
    }

    public Arc(PetriNet net, Place place, Transition transition, int weight){
        this.net = net;
        this.place = place;
        this.transition = transition;
        setWeight(weight);
    }

    public void setNet(PetriNet net){
        this.net = net;
    }

    public void setWeight(int weight){
        if (weight <1) {
            throw new IllegalArgumentException("Weight must be at least 1");
        }
        this.weight = weight;
    }
    public int getWeight(){
        return this.weight;
    }

    public abstract void activate();
}
