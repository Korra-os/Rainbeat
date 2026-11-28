import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/*
 * Inputs.java
 *
 * Manages inputs for Rainbeat (default DFJK)
 *
 * @author Troy Cole
 * @version 11/28/2026
 */

public class Inputs implements KeyListener {

    private final Game game;

    public Inputs(Game game) {
        this.game = game;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        int lane = -1;

// Default Keybinds DFJK

        if (key == KeyEvent.VK_D) {
            lane = 0;
        }
        if (key == KeyEvent.VK_F) {
            lane = 1;
        }
        if (key == KeyEvent.VK_J) {
            lane = 2;
        }
        if (key == KeyEvent.VK_K) {
            lane = 3;
        }

        if (lane != -1) {
            boolean hit = game.pressLane(lane);
            if (hit) {
                System.out.println("Hit");
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
