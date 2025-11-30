package model;

import model.gameEvent.GhostCatchPacman;
import model.path.Node;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Ghost extends Entity{
    List<Node> path ;
    Pacman  pacman;
    ImageIcon imageIcon;
    GameEventNotify gameEventNotify;
    Node pacmanPreNode;
    public Ghost(PacmanGame pacmanGame, String imagePath, Point point) {
        super(pacmanGame);
        this.gameEventNotify = pacmanGame.getGameEventNotify();
//        this.dx = -speed;
        this.row = point.getRow();
        this.col = point.getCol();
        this.x = this.col * tileSize;
        this.y = this.row *  tileSize;
        this.node = nodeManager.getNodeByLocation(point);
        this.pacman =  pacmanGame.getPacman();
        pacmanPreNode = pacman.getNode();
        imageIcon = loadScaledImage(imagePath);
        this.path = nodeManager.shortestPath(this.node, pacman.getNode());
    }
    @Override
    public void move(){
        if(pacman.getStatus() > 0){
            moveDefault();
        }else if(pacman.getStatus() ==0 ){
            moveByShortestPath();
        }else{
            runAway();
        }
        //THông báo khi bắt được pacman
        if(checkCollision(pacman, this) && pacman.getStatus() == 0){
            gameEventNotify.notifyObservers(new GhostCatchPacman());
        }
        //Cập nhật lại node đang đứng
        updateNodePosition();
        //
        update();
    }
    public void runAway(){

    }
    public void moveByShortestPath(){
        if (path == null || path.isEmpty()) {
            moveDirectlyTowardPacman();
            return;
        }
        if(node.equals(path.get(0))) {
            path.remove(0);
            if(path.isEmpty()){return;}
        }
        Node nextNode = path.get(0);
        if(row == nextNode.getRow() ||  col == nextNode.getCol()){
            if(node.getRow() == nextNode.getRow()){
                dy = 0;
                this.dx = x > nextNode.getCol()*tileSize ? -speed : speed;
            }else{
                dx = 0;
                dy = y > nextNode.getRow()*tileSize ? -speed : speed;
            }
        }
        moveStep();
    }
    private void moveDirectlyTowardPacman() {
        if (x != pacman.getX() && y == pacman.getY()) {
            dx = (x > pacman.getX() ? -speed : speed);
            dy = 0;
        } else if (x == pacman.getX() && y != pacman.getY()) {
            dy = (y > pacman.getY() ? -speed : speed);
            dx = 0;
        } else {
            moveDefault();
            return;
        }
        super.move();
    }
    private void moveStep() {
        x += dx;
        y += dy;
    }
    public void moveDefault(){

        changeDirect:
        if(pacmanGame.isWallCollision(x+dx, y+dy)){
            chooseDirection();
        }
        moveStep();
    }
    private void chooseDirection() {
        if (dx != 0) {
            dx = 0;
            if (up()) dy = -speed;
            else if (down()) dy = speed;
            else if (turnLeft()) dx = -speed;
            else if (turnRight()) dx = speed;
        } else {
            dy = 0;
            if (turnLeft()) dx = -speed;
            else if (turnRight()) dx = speed;
            else if (up()) dy = -speed;
            else if (down()) dy = speed;
        }
    }
    public boolean turnLeft(){
        return !pacmanGame.isWallCollision(this.x - speed,this.y);
    }
    public boolean turnRight(){
        return !pacmanGame.isWallCollision(this.x + speed,this.y);
    }
    public boolean up(){
        return !pacmanGame.isWallCollision(this.x,this.y-speed);
    }
    public boolean down(){
        return !pacmanGame.isWallCollision(this.x,this.y+speed);
    }
    public void update(){
        if(x % tileSize == 0 && y %tileSize == 0){
            row =y / tileSize;
            col = x / tileSize;
            if(nodeManager.getNodeByLocation(new Point(row, col)) != null){
                this.node = nodeManager.getNodeByLocation(new Point(row, col));
               if(!pacmanPreNode.equals(pacman.getNode())){
                   this.pacmanPreNode = pacman.getNode();
                   this.path = nodeManager.shortestPath(this.node, this.pacman.getNode());
               }
            }
        }

    }
    private boolean checkCollision(Pacman pacman, Ghost ghost) {
        Rectangle pacmanRect = new Rectangle(pacman.getX(), pacman.getY(),
                pacman.getPacmanSize(), pacman.getPacmanSize());
        Rectangle foodRect = new Rectangle(ghost.getX(), ghost.getY(),
                ghost.getTileSize(), ghost.getTileSize());
        return pacmanRect.intersects(foodRect);
    }
    public List<Node> getPath() {
        return path;
    }

    public void setPath(List<Node> path) {
        this.path = path;
    }

    public Pacman getPacman() {
        return pacman;
    }

    public void setPacman(Pacman pacman) {
        this.pacman = pacman;
    }

    public ImageIcon getImageIcon() {
        return imageIcon;
    }

    public void setImageIcon(ImageIcon imageIcon) {
        this.imageIcon = imageIcon;
    }

    @Override
    public String toString() {
        return "Ghost{" +
                "row=" + row +
                ", col=" + col +
                ", imageIcon=" + imageIcon.getImage().toString() +
                '}';
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Blink Icon Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(300, 300);

            // Custom JLabel có thêm biến alpha
            class AlphaLabel extends JLabel {
                float alpha = 1.0f;
                boolean decreasing = true;

                public AlphaLabel(Icon icon) {
                    super(icon);
                }

                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setComposite(AlphaComposite.getInstance(
                            AlphaComposite.SRC_OVER, alpha));
                    super.paintComponent(g2);
                    g2.dispose();
                }
            }

            AlphaLabel label = new AlphaLabel(new ImageIcon("src/image/pacman_left.gif"));
            frame.add(label, BorderLayout.CENTER);

            // Timer để thay đổi alpha liên tục
            Timer timer = new Timer(100, e -> {
                if (label.alpha <= 0.3f) {
                    label.decreasing = false;
                } else if (label.alpha >= 1.0f) {
                    label.decreasing = true;
                }

                label.alpha += label.decreasing ? -0.1f : 0.1f;
                label.repaint();
            });
            timer.start();

            frame.setVisible(true);
        });
    }
}
