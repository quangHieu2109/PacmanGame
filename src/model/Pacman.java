package model;

import model.gameEvent.GameEvent;
import model.gameEvent.GhostCatchPacman;

import javax.swing.*;

public class Pacman extends Entity implements Observer {
    private String iconPath;

    @Override
    public void update(GameEvent gameEvent) {
        if (gameEvent instanceof GhostCatchPacman) {
            System.out.println("GhostCatchPacman");
            this.status = 50;
        }
    }

    public enum DIRECTION {UP, DOWN, LEFT, RIGHT, NONE}

    public DIRECTION CUR_DIRECTION = DIRECTION.NONE;
    public DIRECTION NEXT_DIRECTION = DIRECTION.NONE;
    private ImageIcon imageIcon;
    private int status;

    public Pacman(PacmanGame pacmanGame) {
        super(pacmanGame);
        this.getDirectIcon();
        this.status = 0;
        for (int i = 0; i < map.length; i++) {
            x = i * tileSize;
            y = i * tileSize;
            if (!pacmanGame.isWallCollision(x, y)) {
                this.row = i;
                this.col = i;
                break;
            }
        }
        pacmanGame.getGameEventNotify().registerObserver(this);
        this.node = nodeManager.getNodeByLocation(new Point(row, col));
    }

    @Override
    public void move() {
        updateDirection();
        super.move();
        if (status > 0) status--;
        if (status < 0) status++;

    }

    public void moveUp() {
        System.out.println("x % tileSize "+x % tileSize);
        if (CUR_DIRECTION == DIRECTION.LEFT || CUR_DIRECTION == DIRECTION.RIGHT) {
            if (x % tileSize > speed*2) {
                NEXT_DIRECTION = CUR_DIRECTION;
                return;
            }else if(x % tileSize > 0) {
                NEXT_DIRECTION = DIRECTION.UP;
                return;
            }
        }
        CUR_DIRECTION = DIRECTION.UP;
        dx = 0;
        dy = -speed;
        getDirectIcon();

    }

    public void moveDown() {
        System.out.println("x % tileSize "+x % tileSize);
        if (CUR_DIRECTION == DIRECTION.LEFT || CUR_DIRECTION == DIRECTION.RIGHT) {
            if (x % tileSize > speed*2) {
                NEXT_DIRECTION = CUR_DIRECTION;
                return;
            }else if(x % tileSize > 0) {
                return;
            }
        }
        CUR_DIRECTION = DIRECTION.DOWN;
        dx = 0;
        dy = speed;
        getDirectIcon();
    }

    public void moveLeft() {
        System.out.println("y % tileSize "+y % tileSize);
        if (CUR_DIRECTION == DIRECTION.UP || CUR_DIRECTION == DIRECTION.DOWN) {
            if (y % tileSize > speed*2) {
                NEXT_DIRECTION = CUR_DIRECTION;
                return;
            }else if(y % tileSize > 0) {
                return;
            }
        }
        CUR_DIRECTION = DIRECTION.LEFT;
        dx = -speed;
        dy = 0;
        getDirectIcon();
    }

    public void moveRight() {
        System.out.println("y % tileSize "+y % tileSize);
        if (CUR_DIRECTION == DIRECTION.UP || CUR_DIRECTION == DIRECTION.DOWN) {
            if (y % tileSize > speed*2) {
                NEXT_DIRECTION = CUR_DIRECTION;
                return;
            }else if(y % tileSize > 0) {
                return;
            }
        }
        CUR_DIRECTION = DIRECTION.RIGHT;
        dx = speed;
        dy = 0;
        getDirectIcon();
    }

    public void updateDirection() {
        if (CUR_DIRECTION != NEXT_DIRECTION)
            switch (NEXT_DIRECTION) {
            case DIRECTION.UP -> moveUp();
            case DIRECTION.DOWN -> moveDown();
            case DIRECTION.LEFT -> moveLeft();
            case DIRECTION.RIGHT -> moveRight();

            }
    }

    public void getDirectIcon() {
        switch (CUR_DIRECTION) {
            case DIRECTION.UP -> iconPath = "src/image/pacman_up.gif";
            case DIRECTION.DOWN -> iconPath = "src/image/pacman_down.gif";
            case DIRECTION.LEFT -> iconPath = "src/image/pacman_left.gif";
            case DIRECTION.RIGHT -> iconPath = "src/image/pacman_right.gif";
            default -> iconPath = "src/image/pacman_right.gif";
        }
        imageIcon = loadScaledImage(iconPath);
    }

    public int getPacmanSize() {
        return (int) (tileSize * 0.8);
    }


    public int getTileSize() {
        return tileSize;
    }

    public ImageIcon getImageIcon() {
        return imageIcon;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setDy(int dy) {
        this.dy = dy;
    }

    public void setDx(int dx) {
        this.dx = dx;
    }

    public int getStatus() {
        return status;
    }
}
