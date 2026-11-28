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
    private static final int LANE_WIDTH = 100;
    private static final int START_X = 150;

    public Display() {
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.WHITE);
        g.drawString("RAINBEAT", 350, 100);

        Color[] laneColors = {
            new Color(255, 0, 0), new Color(0, 255, 0), new Color (0, 0, 255), new Color (255, 255, 0)
        };

        for (int i = 0; i < 4; i++) {
            int x = START_X + i * LANE_WIDTH;

            g.setColor(laneColors[i]);
            g.drawRect(x, 80, LANE_WIDTH, 400);
        }
    }
}
