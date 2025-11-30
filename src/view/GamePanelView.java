package view;

import controller.MovePacmanController;
import model.*;
import model.food.Food;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class GamePanelView extends JPanel implements ActionListener {
    public static final int WALL = -5, PATH = -1;
    //Số lượng pixel của 1 ô
    public static final int TILE_SIZE = 24;
    private int ROWS;
    private int COLS;
    private int[][] map;
    private Timer timer;
    private PacmanGame pacmanGame;
    private Pacman pacman;
    private PacmanView pacmanLabel;
    private List<GhostView> ghostViews;
    private GhostManager ghostManager;
    private boolean stop = false;
    public GamePanelView(PacmanGame pacmanGame) {
        this.pacmanGame = pacmanGame;
        this.pacman = pacmanGame.getPacman();
        this.map = pacmanGame.getMap();
        this.ghostManager =  pacmanGame.getGhostManager();
        this.ghostViews = new ArrayList<GhostView>();
//        this.ghost = new Ghost(pacmanGame, 22*pacmanGame.TILE_SIZE, 1*pacmanGame.TILE_SIZE);
        setPreferredSize(new Dimension(pacmanGame.COLS * TILE_SIZE, pacmanGame.ROWS * TILE_SIZE));
        setBackground(Color.BLACK);
        setLayout(null); // absolute layout để đặt JLabel theo pixel
        pacmanLabel = new PacmanView(this.pacman);
//        ghostView = new  GhostView(this.ghost);
        add(pacmanLabel);
        for(Ghost ghost: ghostManager.getGhosts()){
            GhostView ghostView = new GhostView(ghost);
            ghostViews.add(ghostView);
            this.add(ghostView);
        }
//        add(ghostView);
        // Lắng nghe phím
        setFocusable(true);
        addKeyListener(new MovePacmanController(this));

        // Timer update game
        timer = new Timer(100, this); // ~25 FPS
        timer.start();

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        pacmanGame.movePacman();
        pacmanGame.pacmanEatFood();
        pacmanLabel.update();
        ghostManager.move();
        for(GhostView ghostView: ghostViews){
            ghostView.update();
        }
//        ghostView.update();
        repaint();
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Vẽ bản đồ
        for (int r = 0; r < map.length; r++) {
            for (int c = 0; c < map[r].length; c++) {
                if (map[r][c] == WALL) {
                    Image wallImage = new ImageIcon("src/image/wall.jpg").getImage();
                    g.drawImage(wallImage, c * TILE_SIZE, r * TILE_SIZE, TILE_SIZE, TILE_SIZE, this);
                } else {
                    Image pathImage = new ImageIcon("src/image/path.jpg").getImage();
                    g.drawImage(pathImage, c * TILE_SIZE, r * TILE_SIZE, TILE_SIZE, TILE_SIZE, this);
                }
            }
        }
        // Vẽ food
        for (Food food : pacmanGame.getFoodElements()) {
            if (food != null) {
                g.setColor(Color.YELLOW);
                int centerX = food.getFoodX() +TILE_SIZE/2;
                int centerY = food.getFoodY() +TILE_SIZE/2;
                g.fillOval(centerX - food.getSize()/2, centerY - food.getSize()/2,
                        food.getSize()/2, food.getSize()/2);
            }
        }

    }

    public Pacman getPacman() {
        return pacman;
    }
    public void pause(){
        stop = !stop;
        if(stop){
            timer.stop();
        }else{
            timer.start();
        }
    }

    public boolean isStop() {
        return stop;
    }

    public static void main(String[] args) {
        GameEventNotify gameEventNotify = new GameEventNotify();
        PacmanGame pacmanGame = new PacmanGame("src\\map\\map.txt", gameEventNotify);
        GameState gameState = new GameState(gameEventNotify);
        GamePanelView gamePanelView = new GamePanelView(pacmanGame);
        GameStateView gameStateView = new GameStateView(gameState, gameEventNotify);
        JFrame frame = new JFrame();
        frame.setLayout(new BorderLayout());
        frame.add(gameStateView, BorderLayout.NORTH);
        frame.add(gamePanelView, BorderLayout.CENTER);

        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }


}
