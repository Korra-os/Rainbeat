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
   
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

// Default Keybinds DFJK

        if (key == KeyEvent.VK_D) {
            System.out.println("Lane 1");
        }
        if (key == KeyEvent.VK_F) {
            System.out.println("Lane 2");
        }
        if (key == KeyEvent.VK_J) {
            System.out.println("Lane 3");
        }
        if (key == KeyEvent.VK_K) {
            System.out.println("Lane 4");
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
