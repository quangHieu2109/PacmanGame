package model.food;

import model.GameEventNotify;
import model.Pacman;
import model.PacmanGame;
import model.Point;
import model.gameEvent.PacmanEatFood;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class FoodManager {
    GameEventNotify gameEventNotify;
    int foodSize;
    Map<model.Point, Food> foodElements = new HashMap<>();
    PacmanGame pacmanGame;
    public FoodManager(PacmanGame pacmanGame) {
        this.pacmanGame = pacmanGame;
        this.foodSize = pacmanGame.TILE_SIZE/2;
        this.gameEventNotify = pacmanGame.getGameEventNotify();

    }
    public void createFoods(){
        if(pacmanGame == null || pacmanGame.getMap() == null) return;
        for(int row =0; row < pacmanGame.getMap().length; row++){
            for(int col =0; col < pacmanGame.getMap()[row].length; col++){
//                System.out.println("pacmanGame.getMap()[row][col] "+pacmanGame.getMap()[row][col]);
                if(pacmanGame.getMap()[row][col] != pacmanGame.WALL){
                    Food food = new Food(col*pacmanGame.TILE_SIZE, row*pacmanGame.TILE_SIZE, 2, foodSize);
//                    System.out.println("Row: "+row+", Col: "+col);
//                    System.out.println("FoodX: "+food.getFoodX()+", FoodY: "+food.getFoodY());
                    model.Point point = new model.Point(row, col);
                    foodElements.put(point, food);
                }
            }
        }
    }

    public void eatedFood(Pacman pacman){
        if(pacman.getDx() !=0){
            for(int i = pacman.getCol(); i <= pacman.getCol()+1; i++){
                model.Point p = new model.Point(pacman.getRow(), i);
                Food food = foodElements.get(p);
                if(food == null) continue;
//                if (food != null && checkCollision(pacman, food)) {
//                    foodElements.remove(p);
//                    System.out.println("Food at "+p.row +","+p.col +" eated");
//                }

                if(pacman.getDx() < 0){
                    if(pacman.getX() <= (food.getFoodX() + food.getSize()/2)){
                        foodElements.remove(p);
                        gameEventNotify.notifyObservers(new PacmanEatFood(food));
                        continue;
                    }
                }else{
                    if(pacman.getX() + pacman.getPacmanSize() >= (food.getFoodX() + food.getSize()/2)){
                        foodElements.remove(p);
                        gameEventNotify.notifyObservers(new PacmanEatFood(food));
                        continue;
                    }
                }
            }
        }else{
            for(int i = pacman.getRow(); i <= pacman.getRow()+1; i++){
                model.Point p = new model.Point(i, pacman.getCol());
                Food food = foodElements.get(p);
//                if (food != null && checkCollision(pacman, food)) {
//                    foodElements.remove(p);
//                    System.out.println("Food at "+p.row +","+p.col +" eated");
//
//                }
                if(food == null) continue;
                if(pacman.getDy() < 0){
                    if(pacman.getY() <= (food.getFoodY() + food.getSize()/2)){
                        gameEventNotify.notifyObservers(new PacmanEatFood(food));
                        foodElements.remove(p);
                        continue;
                    }
                }else{
                    if(pacman.getY() + pacman.getPacmanSize() >= (food.getFoodY() + food.getSize()/2)){
                        gameEventNotify.notifyObservers(new PacmanEatFood(food));
                        foodElements.remove(p);
                        continue;
                    }
                }
            }
        }
    }
    private boolean checkCollision(Pacman pacman, Food food) {
        Rectangle pacmanRect = new Rectangle(pacman.getX(), pacman.getY(),
                pacman.getPacmanSize(), pacman.getPacmanSize());
        Rectangle foodRect = new Rectangle(food.getFoodX(), food.getFoodY(),
                food.getSize(), food.getSize());
        return pacmanRect.intersects(foodRect);
    }

    public int getFoodSize() {
        return foodSize;
    }

    public Map<Point, Food> getFoodElements() {
        return foodElements;
    }
}
