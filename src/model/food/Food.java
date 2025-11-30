package model.food;

public class Food {
    int foodX,  foodY;
    int score;
    int size;

    public Food(int foodX, int foodY, int score, int size) {
        this.foodX = foodX;
        this.foodY = foodY;
        this.score = score;
        this.size = size;
    }

    public int getFoodX() {
        return foodX;
    }

    public int getFoodY() {
        return foodY;
    }

    public int getScore() {
        return score;
    }

    public int getSize() {
        return size;
    }
}
