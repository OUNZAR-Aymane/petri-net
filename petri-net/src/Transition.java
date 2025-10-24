import java.util.ArrayList;

public class Transition {
    private PetriNet net;
    private ArrayList<Arc> arcs;

    public void setNet(PetriNet net){
        this.net = net;
    }
    public PetriNet getNet(){
        return this.net;
    }
    public void addArc(Arc arc){
        this.arcs.add(arc);
    }
    public ArrayList<Arc> getArcs(){
        return this.arcs;
    }
}
