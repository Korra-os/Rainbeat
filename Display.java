import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import javax.swing.JButton;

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

// Buttons

    private final JButton startButton;
    private final JButton exitButton;
    private final JButton menuButton;

// Lane Colors

    private final Color[] laneColors = {
        new Color(255, 0, 0), new Color(0, 255, 0), new Color(0, 0, 255), new Color(255, 255, 0)
    };

    public Display(Game game) {
        this.game = game;
        setBackground(Color.BLACK);
        setLayout(null);

        startButton = new JButton("Start Song");
        exitButton = new JButton("Exit");
        menuButton = new JButton ("Back to Menu");

        startButton.setBounds(325, 280, 150, 40);
        exitButton.setBounds(325, 340, 150, 40);
        menuButton.setBounds(325, 340, 150, 40);

        startButton.addActionListener(e -> game.startSong());
        exitButton.addActionListener(e -> game.exitGame());
        menuButton.addActionListener(e -> game.showMenu());
        add(startButton);
        add(exitButton);
        add(menuButton);

        updateScreen();
    }

    public void updateScreen() {
        boolean menu = game.getScreen() == 0;
        boolean complete = game.getScreen() == 2;

        startButton.setVisible(menu);
        exitButton.setVisible(menu);
        menuButton.setVisible(complete);

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

// Screens

        if (game.getScreen() == 0) {
            String title = "RAINBEAT";
            g.setColor(Color.WHITE);
            g.drawString(title, 400 - g.getFontMetrics().stringWidth(title) / 2, 200);
        } else if (game.getScreen() == 1) {
            drawGameplay(g);
        } else if (game.getScreen() == 2) {
            String title = "Song Complete";
            g.setColor(Color.WHITE);
            g.drawString(title, 400 - g.getFontMetrics().stringWidth(title) / 2, 200);
            g.drawString("Hits: " + game.getChart().getHits(), 350, 250);
            g.drawString("Misses: " + game.getChart().getMisses(), 350, 275);
        }
    }
    private void drawGameplay(Graphics g) {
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
