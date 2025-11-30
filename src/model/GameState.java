package model;

import model.gameEvent.GameEvent;
import model.gameEvent.GhostCatchPacman;
import model.gameEvent.PacmanEatFood;

public class GameState {
    private int score;
    private int lives;
    public GameState(GameEventNotify gameEventNotify) {
        this.score = 0;
        this.lives = 3;
//        gameEventNotify.registerObserver(this);
    }
    public  int getScore() {
        return score;
    }
    public void setScore(int score) {
        this.score = score;
    }
    public int getLives() {
        return lives;

    }
    public void setLives(int lives) {
        this.lives = lives;
    }
    public void  incrementScore(){
        this.score++;
    }
    public void decrementLives(){
        this.lives--;
    }
    public void incrementScore(int score){
        this.score += score;
    }

//    @Override
//    public void update(GameEvent gameEvent) {
//        if(gameEvent instanceof PacmanEatFood){
//            PacmanEatFood pacmanEatFood = (PacmanEatFood) gameEvent;
//            incrementScore(pacmanEatFood.getFood().getScore());
//        }else if(gameEvent instanceof GhostCatchPacman){
//            GhostCatchPacman ghostCatchPacman = (GhostCatchPacman) gameEvent;
//            decrementLives();
//        }
//    }
}
