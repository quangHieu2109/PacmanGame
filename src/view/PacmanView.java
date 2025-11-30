package view;

import model.Pacman;

import javax.swing.*;
import java.awt.*;

public class PacmanView extends JLabel {
    private Pacman pacman;
    float alpha = 1.0f;
    boolean decreasing = true;
    public PacmanView(Pacman pacman) {
        this.pacman = pacman;
        this.setBounds(pacman.getX(), pacman.getY(), pacman.getTileSize(), pacman.getTileSize());
        this.setIcon(pacman.getImageIcon());
        this.setHorizontalAlignment(SwingConstants.CENTER);
        this.setVerticalAlignment(SwingConstants.CENTER);
    }
    @Override
    protected void paintComponent(Graphics g) {
        immortalEffect();
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setComposite(AlphaComposite.getInstance(
                AlphaComposite.SRC_OVER, alpha));
        super.paintComponent(g2);
        g2.dispose();
    }
    public void update(){
        repaint();
        this.setLocation(pacman.getX(), pacman.getY());
        this.setIcon(pacman.getImageIcon());
    }
    public void immortalEffect(){
        if(pacman.getStatus()>0){
            if (alpha <= 0.3f) {
                decreasing = false;
            } else if (alpha >= 1.0f) {
                decreasing = true;
            }

            alpha += decreasing ? -0.1f : 0.1f;
        }else{
            alpha = 1.0f;
        }
    }
}
