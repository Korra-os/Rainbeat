import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

/*
 * Display.java
 *
 * Displays the game window
 *
 * @author Troy Cole
 * @version 11/28/2026
 */

public class Display extends JPanel {
    public Display() {
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.drawString("RAINBEAT", 350, 100);
    }
}
