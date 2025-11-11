package main.java;

/**
 * Post-condition arc from a {@link Transition} to a {@link Place}.
 * When activated, it adds {@code weight} tokens to the target place.
 */
public class InArc extends Arc{

    /**
     * Creates a post-condition arc.
     *
     * @param net        owning Petri net (must be non-null)
     * @param place      target place to receive tokens (must be non-null)
     * @param transition source transition (must be non-null)
     * @param weight     tokens to add on activation (>= 1)
     * @throws IllegalArgumentException if {@code weight < 1}
     */
    public InArc(PetriNet net, Place place, Transition transition, int weight){
        super(net, place, transition, weight);
    }

    /**
     * Adds {@code weight} tokens to the connected place.
     */
    @Override
    public void activate() {
        this.place.addTokens(this.weight);
    }
}
