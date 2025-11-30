package model.path;

public class Edge {
    private Node  from;
    private Node to;
    private int weight;
    public Edge(Node from, Node to){
        this.from = from;
        this.to = to;
    }
    public int  getWeight() {
        if(from == null || to == null) return -1;
        int result = (from.getCol() - to.getCol()) + (from.getRow() - to.getRow());
        return (result>=0)?result:-result;
    }

    public Node getTo() {
        return to;
    }

    public void setTo(Node to) {
        this.to = to;
    }

    public Node getFrom() {
        return from;
    }

    public void setFrom(Node from) {
        this.from = from;
    }
}
