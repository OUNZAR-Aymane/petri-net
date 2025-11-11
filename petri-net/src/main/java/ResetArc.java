package main.java;

/**
 * Reset arc from a {@link Place} to a {@link Transition}.
 * <p>
 * Semantics:
 * - Enables the transition if the source place has at least 1 token.
 * - On activation, removes all tokens from the source place (resets it to zero).
 * </p>
 *
 * Note: Extends {@link OutArc} to participate in pre-condition checks, but
 * overrides behavior:
 * - {@link #allowsFiring()} is true when the place is non-empty.
 * - {@link #activate()} clears the place instead of removing a fixed weight.
 */
public class ResetArc extends OutArc{
    /**
     * Creates a reset arc. Weight is fixed to 1 and unused for consumption.
     *
     * @param net        owning Petri net
     * @param place      source place (must be non-null)
     * @param transition target transition (must be non-null)
     */
    public ResetArc(PetriNet net, Place place, Transition transition){
        super(net, place, transition, DEFAULT_WEIGHT);
    }

    /**
     * Removes all tokens from the connected place.
     */
    @Override
    public void activate() {
        this.place.removeTokens(this.place.getNumberOfTokens());
    }

    /**
     * Allows firing when the source place has at least one token.
     */
    @Override
    public boolean allowsFiring() {
        return this.place.getNumberOfTokens()>=1;
    }
}
