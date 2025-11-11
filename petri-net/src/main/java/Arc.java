package main.java;

/**
 * Base class for all arcs connecting a {@link Place} and a {@link Transition} in a Petri net.
 * <p>
 * An arc has a strictly positive integer {@code weight} that represents the number of tokens
 * consumed from or produced into the connected {@link Place} when the owning {@link Transition}
 * fires. Concrete subclasses define the direction and actual behavior in {@link #activate()}.
 * Special pre-condition arcs such as {@link InhibitorArc} and {@link ResetArc} customize the
 * enabling and activation semantics while still fitting into the same pre-/post-condition model.
 * </p>
 *
 * Invariants:
 * - {@code weight >= 1}
 * - {@code place}, {@code transition}, and {@code net} are non-null after construction
 */
public abstract class Arc {
    /** Owning net for bookkeeping; not used for traversal. */
    protected PetriNet net;
    /** The place at the arc end-point. Direction is defined by the subclass. */
    protected Place place;
    /** The transition at the arc end-point. */
    protected Transition transition;
    /** Strictly positive multiplicity of token movement. */
    protected int weight;
    protected static int DEFAULT_WEIGHT = 1;

    /**
     * Creates an arc instance.
     *
     * @param net        owning Petri net (for lifecycle management)
     * @param place      endpoint place (non-null)
     * @param transition endpoint transition (non-null)
     * @param weight     strictly positive weight ({@code >= 1})
     * @throws IllegalArgumentException if {@code weight < 1}
     */
    public Arc(PetriNet net, Place place, Transition transition, int weight){
        this.net = net;
        this.place = place;
        this.transition = transition;
        setWeight(weight);
    }

    /**
     * Updates the arc weight.
     *
     * @param weight new weight, must be {@code >= 1}
     * @throws IllegalArgumentException if {@code weight < 1}
     */
    public void setWeight(int weight){
        if (weight < 1) {
            throw new IllegalArgumentException("Weight must be at least 1");
        }
        this.weight = weight;
    }

    /**
     * Returns the current arc weight.
     */
    public int getWeight(){
        return this.weight;
    }

    /**
     * Applies the arc effect when the owning transition fires.
     *
     * For an {@link OutArc}, tokens are removed from the place (pre-condition side).
     * For an {@link InArc}, tokens are added to the place (post-condition side).
     */
    public abstract void activate();
}
