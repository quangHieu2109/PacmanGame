package view;

import model.GameEventNotify;
import model.GameState;
import model.Observer;
import model.gameEvent.GameEvent;
import model.gameEvent.GhostCatchPacman;
import model.gameEvent.PacmanEatFood;

import javax.swing.*;
import java.awt.*;

public class GameStateView extends JPanel implements Observer {
    private GameState gameState;
    private JLabel scoreLabel;
    private JLabel livesLabel;
    public GameStateView(GameState gameState, GameEventNotify gameEventNotify) {
        gameEventNotify.registerObserver(this);
        Font font = new Font("Arial", Font.BOLD, 25);
//        this.setFont(font);
        this.setPreferredSize(new Dimension(200, 50));
        this.gameState = gameState;
        this.setLayout(new GridLayout(1,4));
        this.scoreLabel = new JLabel(String.valueOf(gameState.getScore()), SwingConstants.LEFT);
        this.livesLabel = new JLabel(String.valueOf(gameState.getLives()), SwingConstants.LEFT);
        this.add(new JLabel("Lives: ", SwingConstants.RIGHT));
        this.add(livesLabel);
        this.add(new JLabel("Score: ", SwingConstants.RIGHT));
        this.add(scoreLabel);

        for (Component comp : this.getComponents()) {
            comp.setFont(font);
        }


    }

    public static void main(String[] args) {
//        JFrame frame = new JFrame("Pacman MVC");
//        frame.setLayout(new BorderLayout());
//        frame.add(new GameStateView(new GameState()), BorderLayout.CENTER);
//        frame.pack();
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setVisible(true);
    }

    @Override
    public void update(GameEvent gameEvent) {
        if(gameEvent instanceof PacmanEatFood){
            PacmanEatFood pacmanEatFood = (PacmanEatFood) gameEvent;
            gameState.incrementScore(pacmanEatFood.getFood().getScore());
            this.scoreLabel.setText(String.valueOf(gameState.getScore()));
        }else if(gameEvent instanceof GhostCatchPacman){
            GhostCatchPacman ghostCatchPacman = (GhostCatchPacman) gameEvent;
            gameState.decrementLives();
            this.livesLabel.setText(String.valueOf(gameState.getLives()));
        }
    }
}
