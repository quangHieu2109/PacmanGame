package model.path;

import java.util.*;

public class Node implements Cloneable{
    private int id;
    private int row, col;
    private Node parent;
    private Set<Node> neighbors;
    private int weight = 999;
    private boolean available;

    public Node(int id, int row, int col) {
        this.id = id;
        this.row = row;
        this.col = col;
        this.neighbors = new HashSet<>();
        this.available = true;
    }

    public List<Node> getChildren() {
        List<Node> children = new  ArrayList<>();
        if(this.parent != null) return new ArrayList<>(neighbors);
        for(Node node: neighbors){
            if(!node.equals(parent) ){
                children.add(node);
            }
        }
        return children;
    }

    public void setParent(Node parent) {
        this.parent = parent;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public Node getParent() {
        return parent;
    }

    public Set<Node> getNeighbors() {
        return neighbors;
    }

    public void setNeighbors(Set<Node> neighbors) {
        this.neighbors = neighbors;
    }
    public int weightToNeighbor(Node to){
        if(to == null) return -1;
        int result = (this.getCol() - to.getCol()) + (this.getRow() - to.getRow());
        return (result>=0)?result:-result;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Node node = (Node) o;
        return id == node.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {


        return String.valueOf(id);
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }
    @Override
    public Node clone() {
        try {
            return (Node) super.clone(); // copy nông
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
