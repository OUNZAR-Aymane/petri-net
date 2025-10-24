import java.util.ArrayList;

public class Place {
    private PetriNet net;
    private ArrayList<Arc> arcs;
    private int numberOfTokens;


    public Place(int numberOfTokens) {
        this.numberOfTokens = numberOfTokens;
    }

    public void addTokens(int tokensToAdd){
        this.numberOfTokens = this.numberOfTokens + tokensToAdd;
    }

    public void removeTokens(int tokensToRemove){
        this.numberOfTokens = this.numberOfTokens - tokensToRemove;
    }

    public int getNumberOfTokens(){
        return this.numberOfTokens;
    }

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
