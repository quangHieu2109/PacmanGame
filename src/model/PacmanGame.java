package model;

import controller.MovePacmanController;
import model.food.Food;
import model.food.FoodManager;
import model.path.NodeManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class PacmanGame {
    public static final int WALL = -5
            , PATH = -1;
    //Số lượng pixel của 1 ô
    public static final int TILE_SIZE = 24;
    public int ROWS;
    public int COLS;
    private int[][] map;
    private final int speed = 8;
    private Pacman pacman; // Pacman GIF
    private FoodManager foodManager;
    private GameEventNotify  gameEventNotify;
    private NodeManager nodeManager;
    private GhostManager ghostManager;

    public PacmanGame(String mapPath, GameEventNotify gameEventNotify) {
        this.gameEventNotify = gameEventNotify;
        // Load bản đồ từ file
        LoadMap.loadMap(mapPath);
        map = LoadMap.getMap();
        ROWS = map.length;
        COLS = map[0].length;
        // Trong constructor
        nodeManager = new NodeManager(this);
        pacman = new Pacman(this);
        ghostManager = new GhostManager(this);
        foodManager = new FoodManager(this);
        foodManager.createFoods();
    }

    //Kiểm tra 1 tọa độ có phải là tường hay không
    public boolean isWallCollision(int newX, int newY) {
        int leftCol = newX / TILE_SIZE;
        int rightCol = (newX + TILE_SIZE - 1) / TILE_SIZE;
        int topRow = newY / TILE_SIZE;
        int bottomRow = (newY + TILE_SIZE - 1) / TILE_SIZE;
        return map[topRow][leftCol] == WALL ||
                map[topRow][rightCol] == WALL ||
                map[bottomRow][leftCol] == WALL ||
                map[bottomRow][rightCol] == WALL;
    }

    public void movePacman() {
        this.pacman.move();
    }
    public void pacmanEatFood(){
        this.foodManager.eatedFood(pacman);
    }
    public List<Food> getFoodElements(){
        return foodManager.getFoodElements().values().stream().toList();
    }

    public GhostManager getGhostManager() {
        return ghostManager;
    }

    public int[][] getMap() {
        return map;
    }

    public int getSpeed() {
        return speed;
    }

    public Pacman getPacman() {
        return pacman;
    }

    public FoodManager getFoodManager() {
        return foodManager;
    }

    public GameEventNotify getGameEventNotify() {
        return gameEventNotify;
    }

    public NodeManager getNodeManager() {
        return nodeManager;
    }
}
