package main.java;

/**
 * Pre-condition arc from a {@link Place} to a {@link Transition}.
 * When activated, it removes {@code weight} tokens from the source place.
 */
public class OutArc extends Arc{

    /**
     * Creates a pre-condition arc.
     *
     * @param net        owning Petri net (must be non-null)
     * @param place      source place to consume tokens from (must be non-null)
     * @param transition target transition (must be non-null)
     * @param weight     tokens to remove on activation (>= 1)
     * @throws IllegalArgumentException if {@code weight < 1}
     */
    public OutArc(PetriNet net, Place place, Transition transition, int weight){
        super(net, place, transition, weight);
    }

    /**
     * Removes {@code weight} tokens from the connected place.
     */
    @Override
    public void activate() {
        this.place.removeTokens(this.weight);
    }

    /**
     * Checks if the connected place currently holds enough tokens for this arc's weight.
     */
    public boolean allowsFiring() {
        return this.weight <= this.place.getNumberOfTokens();
    }
}
