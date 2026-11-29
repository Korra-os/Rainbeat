import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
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
    private static final int HIT_LINE_Y = 480;
    private static final int NOTE_SIZE = 50;
    private static final int TOP = 80;
    private static final int BOTTOM = 480;

    private final Game game;

    private final Color[] laneColors = {
        new Color(255, 0, 0), new Color(0, 255, 0), new Color(0, 0, 255), new Color(255, 255, 0)
    };

    public Display(Game game) {
        this.game = game;
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

// Game Title

        String title = "RAINBEAT";
        int centerX = START_X + (4 * LANE_WIDTH) / 2;

        g.setColor(Color.WHITE);
        g.drawString(title, centerX - g.getFontMetrics().stringWidth(title) / 2, 65);

// Hit + Miss Counter

        String hits = "Hits: " + game.getChart().getHits();
        String misses = "Misses: " + game.getChart().getMisses();

        int laneCenterY = (TOP + BOTTOM) / 2;
        g.drawString(hits, 10, laneCenterY - 5);
        g.drawString(misses, 10, laneCenterY + 10); 

// Lane Borders

        g.setColor(Color.WHITE);
        g.drawRect(START_X, TOP, 4 * LANE_WIDTH, BOTTOM - TOP);

// Lane Dividers

        for (int i = 1; i < 4; i++) {
            int x = START_X + i * LANE_WIDTH;

            g.setColor(laneColors[i]);
            g.drawLine(x, TOP, x, BOTTOM);
        }

// Visual Hitbox

        for (int i = 0; i < 4; i++) {
            int x = START_X + i * LANE_WIDTH + 25;
            int y = HIT_LINE_Y - NOTE_SIZE / 2;

            g.setColor(laneColors[i]);
            g.drawRect(x, y, NOTE_SIZE, NOTE_SIZE);
        }
// Hit Line

        g.setColor(Color.WHITE);
        g.drawLine(START_X, HIT_LINE_Y, START_X + 4 * LANE_WIDTH, HIT_LINE_Y);

// Keybinds

        String[] keys = {"D", "F", "J", "K"};

        for (int i = 0; i < 4; i++) {
            int x = START_X + i * LANE_WIDTH + LANE_WIDTH / 2;
            x -= g.getFontMetrics().stringWidth(keys[i]) / 2;

            g.setColor(Color.WHITE);
            g.drawString(keys[i], x, BOTTOM + 40);
        }

// Falling Notes

        for (Note note : game.getChart().getActiveNotes()) {
            int x = START_X + note.getLane() * LANE_WIDTH + 25;
            int y = note.getY(game.getElapsedTime(), Game.TRAVEL_TIME, HIT_LINE_Y);
            g.setColor(laneColors[note.getLane()]);
            g.fillRect(x, y, NOTE_SIZE, NOTE_SIZE);
        }
    }
}
