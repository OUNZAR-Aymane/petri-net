package main.java;

/**
 * Inhibitor arc from a {@link Place} to a {@link Transition}.
 * <p>
 * Semantics:
 * - Does not consume any tokens on activation.
 * - Enables the transition only if the source place has exactly 0 tokens.
 * </p>
 *
 * Note: This class extends {@link OutArc} to participate in the pre-condition
 * checks of {@link Transition#isEnabled()}, but overrides the behavior:
 * - {@link #activate()} is a no-op (no consumption).
 * - {@link #allowsFiring()} returns true only when the place is empty.
 */
public class InhibitorArc extends OutArc{

    /**
     * Creates an inhibitor arc. Weight is fixed to 1 and unused for consumption.
     *
     * @param net        owning Petri net
     * @param place      source place (must be non-null)
     * @param transition target transition (must be non-null)
     */
    public InhibitorArc(PetriNet net, Place place, Transition transition){
        super(net, place, transition, DEFAULT_WEIGHT);
    }

    /**
     * No consumption occurs for inhibitor arcs.
     */
    @Override
    public void activate() {}

    /**
     * Allows firing only when the source place has 0 tokens.
     */
    @Override
    public boolean allowsFiring() {
        return this.place.getNumberOfTokens()==0;
    }
}
