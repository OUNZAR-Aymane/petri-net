import java.util.ArrayList;

public class Place {
    private PetriNet net;
    private ArrayList<InArc> InArcs;
    private ArrayList<OutArc> OutArcs;
    private int numberOfTokens;


    public Place(int numberOfTokens, PetriNet net) {
        this.numberOfTokens = numberOfTokens;
        this.net = net;
        this.InArcs = new ArrayList<InArc>();
        this.OutArcs = new ArrayList<OutArc>();
        this.numberOfTokens = numberOfTokens;
    }

    public void setNet(PetriNet net){
        this.net = net;
    }

    public int getNumberOfTokens(){
        return this.numberOfTokens;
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

    public void addTokens(int tokensToAdd){
        if (tokensToAdd < 0) {
            throw new IllegalArgumentException("Cannot add negative tokens");
        }
        this.numberOfTokens = this.numberOfTokens + tokensToAdd;
    }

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
