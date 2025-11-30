package model.gameEvent;

import model.food.Food;

public class PacmanEatFood extends GameEvent{
    Food food;

    public PacmanEatFood(Food food) {
        this.food = food;
    }

    public Food getFood() {
        return food;
    }
}
