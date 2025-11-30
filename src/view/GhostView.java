package view;

import model.Ghost;

import javax.swing.*;

public class GhostView extends JLabel {
    private Ghost ghost;
    public GhostView(Ghost ghost) {
        this.ghost = ghost;
        this.setBounds(ghost.getX(), ghost.getY(), ghost.getTileSize(), ghost.getTileSize());
        this.setIcon(ghost.getImageIcon());
        this.setHorizontalAlignment(SwingConstants.CENTER);
        this.setVerticalAlignment(SwingConstants.CENTER);
    }
    public void update(){
        this.setLocation(ghost.getX(), ghost.getY());
        this.setIcon(ghost.getImageIcon());
    }
}
