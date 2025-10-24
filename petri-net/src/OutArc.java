public class OutArc extends Arc{

    public OutArc(PetriNet net, Place place, Transition transition){
        super(net, place, transition);
    }

    public OutArc(PetriNet net, Place place, Transition transition, int weight){
        super(net, place, transition, weight);
    }

    @Override
    public void activate() {
        this.place.removeTokens(this.weight);
    }

    public boolean inputHasEnoughTokens() {
        return this.weight <= this.place.getNumberOfTokens();
    }
}
