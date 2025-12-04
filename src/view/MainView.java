package view;

import model.GameEventNotify;
import model.GameState;
import model.PacmanGame;

import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {
    public MainView(String mapPath){
        GameEventNotify gameEventNotify = new GameEventNotify();
        PacmanGame pacmanGame = new PacmanGame(mapPath, gameEventNotify);
        GameState gameState = new GameState(gameEventNotify);
        GamePanelView gamePanelView = new GamePanelView(pacmanGame);
        GameStateView gameStateView = new GameStateView(gameState, gameEventNotify);
        this.setLayout(new BorderLayout());
        this.add(gameStateView, BorderLayout.NORTH);
        this.add(gamePanelView, BorderLayout.CENTER);
//        this.setLocation();
        this.pack();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
}
