package main.java;

/**
 * API for constructing and mutating a Petri net graph.
 *
 * Contract summary:
 * - Places are created with non-negative tokens; negative values are rejected.
 * - Arc weights must be >= 1; duplicates between the same place and transition are rejected.
 * - Transition firing semantics are defined on {@link Transition}.
 */
public interface PetriNetInterface {
    /**
     * Adds a new place to the net.
     *
     * @param numberOfTokens initial token count (>= 0)
     * @return the created place
     * @throws IllegalArgumentException if {@code numberOfTokens < 0}
     */
    public Place addPlace(int numberOfTokens);

    /**
     * Removes a place and all arcs incident to it.
     *
     * @param place the place to remove
     */
    public void removePlace(Place place);

    /**
     * Adds a new transition to the net.
     *
     * @return the created transition
     */
    public Transition addTransition();

    /**
     * Removes a transition and all arcs incident to it.
     *
     * @param transition the transition to remove
     */
    public void removeTransition(Transition transition);

    /**
     * Adds a post-condition arc with default weight 1.
     *
     * @param place       source place
     * @param transition  target transition
     * @return the created post-condition arc
     * @throws IllegalArgumentException if an arc already exists between the same endpoints
     */
    public InArc addInArc(Place place, Transition transition);

    /**
     * Adds a post-condition arc with given weight.
     *
     * @param place       source place
     * @param transition  target transition
     * @param weight      arc weight (>= 1)
     * @return the created post-condition arc
     * @throws IllegalArgumentException if an arc already exists between the same endpoints or weight < 1
     */
    public InArc addInArc(Place place, Transition transition, int weight);

    /**
     * Adds a pre-condition arc with default weight 1.
     *
     * @param place       source place
     * @param transition  target transition
     * @return the created pre-condition arc
     * @throws IllegalArgumentException if a pre-condition arc already exists between the same endpoints
     */
    public OutArc addOutArc(Place place, Transition transition);

    /**
     * Adds a pre-condition arc with given weight.
     *
     * @param place       source place
     * @param transition  target transition
     * @param weight      arc weight (>= 1)
     * @return the created pre-condition arc
     * @throws IllegalArgumentException if an arc already exists between the same endpoints or weight < 1
     */
    public OutArc addOutArc(Place place, Transition transition, int weight);

    /**
     * Adds a reset pre-condition arc from a place to a transition.
     * Enables the transition when the place is non-empty and clears the place on firing.
     *
     * @param place       source place
     * @param transition  target transition
     * @return the created reset arc
     * @throws IllegalArgumentException if a pre-condition arc already exists between the same endpoints
     */
    public ResetArc addResetArc(Place place, Transition transition);

    /**
     * Adds an inhibitor pre-condition arc from a place to a transition.
     * Enables the transition only when the place has 0 tokens; does not consume tokens on firing.
     *
     * @param place       source place
     * @param transition  target transition
     * @return the created inhibitor arc
     * @throws IllegalArgumentException if a pre-condition arc already exists between the same endpoints
     */
    public InhibitorArc addInhibitorArc(Place place, Transition transition);
    
    /**
     * Removes a specific post-condition arc from the net.
     *
     * @param arc the arc to remove
     */
    public void removeInArc(InArc arc);

    /**
     * Removes a specific pre-condition arc from the net.
     *
     * @param arc the arc to remove
     */
    public void removeOutArc(OutArc arc);
}
