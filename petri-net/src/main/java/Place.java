package main.java;

import java.util.ArrayList;

/**
 * A place holds a non-negative number of tokens and connects to transitions via arcs.
 *
 * Invariants:
 * - {@code numberOfTokens >= 0}
 */
public class Place {
    private PetriNet net;
    private ArrayList<InArc> inArcs;
    private ArrayList<OutArc> outArcs;
    private int numberOfTokens;

    /**
     * Creates a place with an initial token count.
     *
     * @param numberOfTokens initial tokens (must be {@code >= 0}); validated by {@link PetriNet#addPlace(int)}
     * @param net owning net
     */
    public Place(int numberOfTokens, PetriNet net) {
        this.net = net;
        this.inArcs = new ArrayList<InArc>();
        this.outArcs = new ArrayList<OutArc>();
        this.numberOfTokens = numberOfTokens;
    }

    /**
     * Returns the current token count.
     */
    public int getNumberOfTokens(){
        return this.numberOfTokens;
    }

    /**
     * Incoming (post-condition) arcs.
     */
    public ArrayList<InArc> getInArcs(){
        return this.inArcs;
    }

    /**
     * Registers an incoming arc.
     */
    public void addInArc(InArc arc){
        this.inArcs.add(arc);
    }

    /**
     * Outgoing (pre-condition) arcs.
     */
    public ArrayList<OutArc> getOutArcs(){
        return this.outArcs;
    }

    /**
     * Registers an outgoing arc.
     */
    public void addOutArc(OutArc arc){
        this.outArcs.add(arc);
    }

    /**
     * Adds tokens to this place.
     *
     * @param tokensToAdd number of tokens to add (must be {@code >= 0})
     * @throws IllegalArgumentException if {@code tokensToAdd < 0}
     */
    public void addTokens(int tokensToAdd){
        if (tokensToAdd < 0) {
            throw new IllegalArgumentException("Cannot add negative tokens");
        }
        this.numberOfTokens = this.numberOfTokens + tokensToAdd;
    }

    /**
     * Removes tokens from this place.
     *
     * @param tokensToRemove number of tokens to remove (must be {@code >= 0} and available)
     * @throws IllegalArgumentException if {@code tokensToRemove < 0} or exceeds current tokens
     */
    public void removeTokens(int tokensToRemove){
        if (tokensToRemove < 0) {
            throw new IllegalArgumentException("Cannot remove negative tokens");
        }
        if (this.numberOfTokens < tokensToRemove) {
            throw new IllegalArgumentException("Not enough tokens to remove");
        }
        this.numberOfTokens = this.numberOfTokens - tokensToRemove;
    }
}
