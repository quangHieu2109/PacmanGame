package model.path;

import model.PacmanGame;
import model.Point;

import java.util.*;

public class NodeManager {
    private int[][] map;
    private Map<Point, Node> nodeLocations;
    private PacmanGame pacmanGame;

    public NodeManager(PacmanGame pacmanGame) {
        this.pacmanGame = pacmanGame;
        this.map = this.pacmanGame.getMap();
        this.nodeLocations = new HashMap<>();
        this.createNodeFromMap();
        this.updateNodeNeighbors();
        Node node0 = nodeLocations.get(new Point(1, 1));
        Node node16 = nodeLocations.get(new Point(10, 11));
        System.out.println(shortestPath(node0, node16));
    }
    public Node getNodeByLocation(Point point){
        return this.nodeLocations.get(point);
    }
    public void createNodeFromMap() {
        if (this.map == null) return;
        for (int row = 0; row < this.map.length; row++) {
            for (int col = 0; col < this.map[row].length; col++) {
                if (this.map[row][col] >= 0) {
                    Point point = new Point(row, col);
                    Node node = new Node(this.map[row][col], row, col);
                    this.nodeLocations.put(point, node);
                }
            }
        }
    }

    public void updateNodeNeighbors() {
        if (this.nodeLocations.isEmpty() || this.map == null) return;
        for (Point point : this.nodeLocations.keySet()) {
            Node node = this.nodeLocations.get(point);
            for (int row = node.getRow() - 1; row >= 0; row--) {
                if (this.map[row][node.getCol()] == this.pacmanGame.WALL) break;
                if (this.map[row][node.getCol()] >= 0) {
                    Node neighbor = this.nodeLocations.get(new Point(row, node.getCol()));
                    if (neighbor != null) {
                        node.getNeighbors().add(neighbor);
                    }
                    break;
                }
            }
            for (int row = node.getRow() + 1; row < this.map.length; row++) {
                if (this.map[row][node.getCol()] >= 0) {
                    Node neighbor = this.nodeLocations.get(new Point(row, node.getCol()));
                    if (neighbor != null) {
                        node.getNeighbors().add(neighbor);
                    }
                    break;
                }
            }
            for (int col = node.getCol() - 1; col >= 0; col--) {
                if (this.map[node.getRow()][col] >= 0) {
                    Node neighbor = this.nodeLocations.get(new Point(node.getRow(), col));
                    if (neighbor != null) {
                        node.getNeighbors().add(neighbor);
                    }
                    break;
                }
            }
            for (int col = node.getCol() + 1; col < this.map.length; col++) {
                if (this.map[node.getRow()][col] >= 0) {
                    Node neighbor = this.nodeLocations.get(new Point(node.getRow(), col));
                    if (neighbor != null) {
                        node.getNeighbors().add(neighbor);
                    }
                    break;
                }
            }

        }
    }

    public void setMap(int[][] map) {
        this.map = map;
    }

    public List<Node> shortestPath(Node from, Node to) {
        // Bảng khoảng cách riêng cho lần chạy này
        Map<Node, Integer> dist = new HashMap<>();
        Map<Node, Node> parent = new HashMap<>();

        for (Node n : nodeLocations.values()) {
            dist.put(n, Integer.MAX_VALUE);
            parent.put(n, null);
        }

        dist.put(from, 0);

        PriorityQueue<Node> queue = new PriorityQueue<>(
                Comparator.comparingInt(dist::get)
        );
        queue.add(from);

        while (!queue.isEmpty()) {
            Node curNode = queue.poll();

            if (curNode.equals(to)) {
                // dựng lại đường đi
                return buildPath(parent, to);
            }
            List<Node> children = curNode.getChildren();
            Collections.shuffle(children);
            for (Node neighbor : children) {
                int newDist = dist.get(curNode) + curNode.weightToNeighbor(neighbor);
                if (newDist < dist.get(neighbor)) {
                    dist.put(neighbor, newDist);
                    parent.put(neighbor, curNode);
                    queue.add(neighbor);
                }
            }
        }
        return Collections.emptyList(); // không tìm thấy đường
    }

    private List<Node> buildPath(Map<Node, Node> parent, Node target) {
        List<Node> path = new ArrayList<>();
        Node cur = target;
        while (cur != null) {
            path.add(cur);
            cur = parent.get(cur);
        }
        Collections.reverse(path);
        return path;
    }
    public List<Node> getNodes(){
        return new ArrayList<>(nodeLocations.values());
    }
    public Map<Point, Node> getNodeLocations() {
        return nodeLocations;
    }
}
