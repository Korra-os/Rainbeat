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
    private static final int HIT_LINE_Y = 480;
    private static final int NOTE_SIZE = 50;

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

        g.setColor(Color.WHITE);
        g.drawString("RAINBEAT", 350, 100);

        g.drawString("Hits: " + game.getChart().getHits(), 10, 30);
        g.drawString("Misses: " + game.getChart().getMisses(), 10, 40); 

        for (int i = 0; i < 4; i++) {
            int x = START_X + i * LANE_WIDTH;

            g.setColor(laneColors[i]);
            g.drawRect(x, 80, LANE_WIDTH, 400);
        }
// Hit Line
        g.setColor(Color.WHITE);
        g.drawLine(START_X, HIT_LINE_Y, START_X + 4 * LANE_WIDTH, HIT_LINE_Y);
// Falling Notes
        for (Note note : game.getChart().getActiveNotes()) {
            int x = START_X + note.getLane() * LANE_WIDTH + 25;
            int y = note.getY(game.getElapsedTime(), Game.TRAVEL_TIME, HIT_LINE_Y);
            g.setColor(laneColors[note.getLane()]);
            g.fillRect(x, y, NOTE_SIZE, NOTE_SIZE);
        }
    }
}
