package main;

import java.util.ArrayList;

public class Transition {
    private PetriNet net;
    private ArrayList<InArc> inArcs;
    private ArrayList<OutArc> outArcs;

    public Transition(PetriNet net){
        this.net = net;
        this.inArcs = new ArrayList<InArc>();
        this.outArcs = new ArrayList<OutArc>();
    }

    public void setNet(PetriNet net){
        this.net = net;
    }

    public ArrayList<InArc> getInArcs(){
        return this.inArcs;
    }

    public void addInArc(InArc arc){
        this.inArcs.add(arc);
    }

    public ArrayList<OutArc> getOutArcs(){
        return this.outArcs;
    }

    public void addOutArc(OutArc arc){
        this.outArcs.add(arc);
    }

    public boolean isEnabled() {
        for (OutArc oa : this.outArcs) {
            if (!oa.inputHasEnoughTokens()) {
                return false;
            }
        }
        return true;
    }

    public void fire() {
        if (!isEnabled()) {
            throw new IllegalStateException("main.Transition is not enabled");
        }
        for (OutArc oa : this.outArcs) {
            oa.activate();
        }
        for (InArc ia : this.inArcs) {
            ia.activate();
        }
    }
}
