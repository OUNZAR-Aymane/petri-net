public class InArc extends Arc{

    public InArc(PetriNet net, Place place, Transition transition){
        super(net, place, transition);
    }

    public InArc(PetriNet net, Place place, Transition transition, int weight){
        super(net, place, transition, weight);
    }

    @Override
    public void activate() {
        this.place.addTokens(this.weight);
    }
}
