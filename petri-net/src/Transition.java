import java.util.ArrayList;

public class Transition {
    private PetriNet net;
    private ArrayList<InArc> InArcs;
    private ArrayList<OutArc> OutArcs;

    public Transition(PetriNet net){
        this.net = net;
        this.InArcs = new ArrayList<InArc>();
        this.OutArcs = new ArrayList<OutArc>();
    }

    public void setNet(PetriNet net){
        this.net = net;
    }

    public ArrayList<InArc> getInArcs(){
        return this.InArcs;
    }

    public void addInArc(InArc arc){
        this.InArcs.add(arc);
    }

    public ArrayList<OutArc> getOutArcs(){
        return this.OutArcs;
    }

    public void addOutArc(OutArc arc){
        this.OutArcs.add(arc);
    }

    public boolean isEnabled() {
        for (OutArc oa : this.OutArcs) {
            if (!oa.inputHasEnoughTokens()) {
                return false;
            }
        }
        return true;
    }

    public void fire() {
        if (!isEnabled()) {
            throw new IllegalStateException("Transition is not enabled");
        }
        for (OutArc oa : this.OutArcs) {
            oa.activate();
        }
        for (InArc ia : this.InArcs) {
            ia.activate();
        }
    }
}
