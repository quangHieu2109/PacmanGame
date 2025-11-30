package model;

import model.path.Node;
import model.path.NodeManager;

import javax.swing.*;
import java.awt.*;

public abstract class Entity {
    protected int x,y;
    protected int dx,dy;
    protected int row,col;
    protected Node node;
    protected int[][] map;
    protected PacmanGame pacmanGame;
    protected int speed, tileSize;
    protected NodeManager nodeManager;
    protected ImageIcon imageIcon;

    public Entity(PacmanGame pacmanGame) {
        this.pacmanGame = pacmanGame;
        this.nodeManager = pacmanGame.getNodeManager();
        this.speed = pacmanGame.getSpeed();
        this.tileSize = pacmanGame.TILE_SIZE;
        this.map =  pacmanGame.getMap();
        this.dx =0;
        this.dy =0;
    }
    public ImageIcon loadScaledImage(String imagePath) {
        ImageIcon icon = new ImageIcon(imagePath);
        Image scaled = icon.getImage().getScaledInstance(
                (int) (tileSize * 0.8),
                (int) (tileSize * 0.8),
                Image.SCALE_DEFAULT
        );
        return new ImageIcon(scaled);
    }
    public void move() {
        int newX = x + dx;
        int newY = y + dy;
        if (!pacmanGame.isWallCollision(newX, newY)) {
            x = newX;
            y = newY;
        }
        updateNodePosition();

    }
    public void updateNodePosition(){
        if(this.x % tileSize == 0 && this.y %tileSize == 0){
            this.row = this.y / tileSize;
            this.col = this.x / tileSize;
            if(nodeManager.getNodeByLocation(new Point(row, col)) != null){
                this.node = nodeManager.getNodeByLocation(new Point(row, col));
            }
        }
    }
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getDx() {
        return dx;
    }

    public void setDx(int dx) {
        this.dx = dx;
    }

    public int getDy() {
        return dy;
    }

    public void setDy(int dy) {
        this.dy = dy;
    }


    public void setRow(int row) {
        this.row = row;
    }

    public int getRow(){
        return y /tileSize;
    }
    public int getCol(){
        return x /tileSize;
    }
    public void setCol(int col) {
        this.col = col;
    }

    public Node getNode() {
        return node;
    }

    public void setNode(Node node) {
        this.node = node;
    }

    public int[][] getMap() {
        return map;
    }

    public void setMap(int[][] map) {
        this.map = map;
    }

    public int getTileSize() {
        return tileSize;
    }

    public void setTileSize(int tileSize) {
        this.tileSize = tileSize;
    }

    public PacmanGame getPacmanGame() {
        return pacmanGame;
    }

    public void setPacmanGame(PacmanGame pacmanGame) {
        this.pacmanGame = pacmanGame;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public NodeManager getNodeManager() {
        return nodeManager;
    }

    public void setNodeManager(NodeManager nodeManager) {
        this.nodeManager = nodeManager;
    }
}
