package main;

import java.util.ArrayList;

public class Place {
    private PetriNet net;
    private ArrayList<InArc> inArcs;
    private ArrayList<OutArc> outArcs;
    private int numberOfTokens;


    public Place(int numberOfTokens, PetriNet net) {
        this.net = net;
        this.inArcs = new ArrayList<InArc>();
        this.outArcs = new ArrayList<OutArc>();
        this.numberOfTokens = numberOfTokens;
    }

    public void setNet(PetriNet net){
        this.net = net;
    }

    public int getNumberOfTokens(){
        return this.numberOfTokens;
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
