package controller;

import model.Pacman;
import view.GamePanelView;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MovePacmanController implements KeyListener {
    GamePanelView gamePanelViewl;
    Pacman pacman;

    public MovePacmanController(GamePanelView gamePanelViewl) {
        this.gamePanelViewl = gamePanelViewl;
        this.pacman = gamePanelViewl.getPacman();
    }

    @Override
    public void keyPressed(KeyEvent e) {
//        System.out.println("pacmanX: " + pacman.getX() + " pacmanY: " + pacman.getY());

        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> {
//                if (!gamePanelViewl.isStop() && (pacman.CUR_DIRECTION != Pacman.DIRECTION.UP)) {
//                    if((pacman.CUR_DIRECTION == Pacman.DIRECTION.LEFT ||  pacman.CUR_DIRECTION == Pacman.DIRECTION.RIGHT) && pacman.getX() % pacman.getTileSize() != 0) {
//                        return;
//                    }
//                    pacman.setDx(0);
//                    pacman.setDy(-pacman.getSpeed());
//                    pacman.CUR_DIRECTION = Pacman.DIRECTION.UP;
//                    pacman.getDirectIcon();
//                }
                pacman.NEXT_DIRECTION = Pacman.DIRECTION.UP;
            }
            case KeyEvent.VK_DOWN -> {

//                if (!gamePanelViewl.isStop() && (pacman.CUR_DIRECTION != Pacman.DIRECTION.DOWN)) {
//                    if((pacman.CUR_DIRECTION == Pacman.DIRECTION.LEFT ||  pacman.CUR_DIRECTION == Pacman.DIRECTION.RIGHT) && pacman.getX() % pacman.getTileSize() !=0) {
//                        return;
//                    }
//                    pacman.setDx(0);
//                    pacman.setDy(pacman.getSpeed());
//                    pacman.CUR_DIRECTION = Pacman.DIRECTION.DOWN;
//                    pacman.getDirectIcon();
//                }
                pacman.NEXT_DIRECTION = Pacman.DIRECTION.DOWN;
            }
            case KeyEvent.VK_LEFT -> {
//                if (!gamePanelViewl.isStop() && (pacman.CUR_DIRECTION != Pacman.DIRECTION.LEFT)) {
//                    if ((pacman.CUR_DIRECTION == Pacman.DIRECTION.UP || pacman.CUR_DIRECTION == Pacman.DIRECTION.DOWN) && pacman.getY() % pacman.getTileSize() != 0) {
//                        return;
//                    }
//                    pacman.setDx(-pacman.getSpeed());
//                    pacman.setDy(0);
//                    pacman.CUR_DIRECTION = Pacman.DIRECTION.LEFT;
//                    pacman.getDirectIcon();
//
//                }
                pacman.NEXT_DIRECTION = Pacman.DIRECTION.LEFT;
            }
            case KeyEvent.VK_RIGHT -> {
//                if (!gamePanelViewl.isStop() && (pacman.CUR_DIRECTION != Pacman.DIRECTION.RIGHT)) {
//                    if ((pacman.CUR_DIRECTION == Pacman.DIRECTION.UP || pacman.CUR_DIRECTION == Pacman.DIRECTION.DOWN) && pacman.getY() % pacman.getTileSize() != 0) {
//                        System.out.println("Can;t turn right");
//                        return;
//                    }
//                    pacman.setDx(pacman.getSpeed());
//                    pacman.setDy(0);
//                    pacman.CUR_DIRECTION = Pacman.DIRECTION.RIGHT;
//                    pacman.getDirectIcon();
//                }
                pacman.NEXT_DIRECTION = Pacman.DIRECTION.RIGHT;
            }
            case KeyEvent.VK_SPACE -> gamePanelViewl.pause();
        }
    }


    @Override
    public void keyReleased(KeyEvent e) {

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
}
