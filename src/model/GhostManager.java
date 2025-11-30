package model;

import model.path.Node;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GhostManager {
    List<Ghost>  ghosts;
    PacmanGame pacmanGame;

    public GhostManager(PacmanGame pacmanGame) {
        this.pacmanGame = pacmanGame;
        ghosts = new ArrayList<Ghost>();
        pacmanGame.getNodeManager().getNodeLocations();
        File ghostImageFolder = new File("src/image/ghosts");
        if(ghostImageFolder.exists()){
            List<Node> nodes = pacmanGame.getNodeManager().getNodes();
            Collections.sort(nodes, (o1, o2) -> -o1.getId()-o2.getId());
            for(File file : ghostImageFolder.listFiles()){
                String ghostImage = file.getAbsolutePath();
                for(Node node : nodes){
                    if(node.isAvailable()){
                        System.out.println("Create ghost at "+node);
                        node.setAvailable(false);
                        Point p = new Point(node.getRow(), node.getCol());
                        Ghost g = new Ghost(pacmanGame, ghostImage, p);
                        ghosts.add(g);
                        break;
                    }
                }
            }
        }
    }
    public void move(){
        for(Ghost ghost : ghosts){
            ghost.move();
        }
    }

    public List<Ghost> getGhosts() {
        return ghosts;
    }
}
