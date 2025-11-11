package main.java;

import java.util.ArrayList;

/**
 * A transition coordinates token movement between connected places via arcs.
 * <p>
 * Enabling condition: all connected {@link OutArc} (pre-condition arcs) must allow firing
 * as per their semantics (see {@link OutArc#allowsFiring()}). Note that specialized
 * subclasses like {@link InhibitorArc} and {@link ResetArc} override this logic:
 * - Inhibitor allows firing only when the source place is empty (no consumption).
 * - Reset allows firing when non-empty and will clear the source place on activation.
 * </p>
 * <p>
 * Firing order: first consume/activate along all {@link OutArc} in iteration order, then
 * produce along all {@link InArc}. This ordering prevents production from affecting
 * the enabling check or allowing re-entrancy within a single firing.
 * </p>
 *
 * Concurrency: this implementation assumes single-threaded use and does not
 * synchronize access to places/arcs.
 */
public class Transition {
    private PetriNet net;
    private ArrayList<InArc> inArcs;
    private ArrayList<OutArc> outArcs;

    /**
     * Creates a transition owned by the given net.
     *
     * @param net owning Petri net (must be non-null)
     */
    public Transition(PetriNet net){
        this.net = net;
        this.inArcs = new ArrayList<InArc>();
        this.outArcs = new ArrayList<OutArc>();
    }

    /**
     * Returns the post-condition arcs (to places that will receive tokens on fire).
     */
    public ArrayList<InArc> getInArcs(){
        return this.inArcs;
    }

    /**
     * Registers a post-condition arc.
     */
    public void addInArc(InArc arc){
        this.inArcs.add(arc);
    }

    /**
     * Returns the pre-condition arcs (from places that must have tokens to enable firing).
     */
    public ArrayList<OutArc> getOutArcs(){
        return this.outArcs;
    }

    /**
     * Registers a pre-condition arc.
     */
    public void addOutArc(OutArc arc){
        this.outArcs.add(arc);
    }

    /**
     * Checks whether all pre-condition arcs can be satisfied by their source places.
     */
    public boolean isEnabled() {
        for (OutArc oa : this.outArcs) {
            if (!oa.allowsFiring()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Fires this transition: consumes along pre-condition arcs, then produces along post-condition arcs.
     *
     * @throws IllegalStateException if the transition is not enabled
     */
    public void fire() {
        if (!isEnabled()) {
            throw new IllegalStateException("main.java.Transition is not enabled");
        }
        for (OutArc oa : this.outArcs) {
            oa.activate();
        }
        for (InArc ia : this.inArcs) {
            ia.activate();
        }
    }
}
