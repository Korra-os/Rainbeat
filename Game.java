import javax.swing.JFrame;
import javax.swing.Timer;
import java.util.ArrayList;
import java.io.IOException;

/*
 * Game.java
 *
 * Manages main game logic
 *
 * @author Troy Cole
 * @version 11/28/2026
 */

public class Game {
    private static final int MENU = 0;
    private static final int PLAYING = 1;
    private static final int COMPLETE = 2;

    private final JFrame window;
    private final Display panel;

    private Chart chart;
    private long startTime;
    private int screen = MENU;

    public static final long TRAVEL_TIME = 1500;
    public static final long HIT_WINDOW = 150;

    public Game() {
        window = new JFrame("Rainbeat");
        panel = new Display(this);

        panel.addKeyListener(new Inputs(this));
        panel.setFocusable(true);

        window.add(panel);
        window.setSize(800, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setVisible(true);

        Timer timer = new Timer(16, e -> update());
        timer.start();
    }

    private Chart loadChart() {
        try {
            return new Chart(Chart.loadNotes("sample.txt"));
        } catch (IOException e) {
            System.out.println("Could not load chart: " + e.getMessage());
            return new Chart(new ArrayList<>());
        }
    }

    public void showMenu() {
        screen = MENU;
        panel.updateScreen();
    }

    public void startSong() {
        chart = loadChart();
        startTime = System.currentTimeMillis();
        screen = PLAYING;

        panel.updateScreen();
        panel.requestFocusInWindow();
    }

    public void exitGame() {
        System.exit(0);
    }

    private void update() {
        if (screen != PLAYING) {
            return;
        }

        long elapsed = getElapsedTime();
        chart.spawnNotes(elapsed, TRAVEL_TIME);
        chart.checkMisses(elapsed, HIT_WINDOW);

        if (chart.isFinished()) {
            screen = COMPLETE;
            panel.updateScreen();
        }
        panel.repaint();
    }

    public boolean pressLane(int lane) {
        if (screen != PLAYING) {
            return false;
        }
        boolean hit = chart.hitNote(lane, getElapsedTime(), HIT_WINDOW);
        panel.repaint();
        return hit;
    }

    public Chart getChart() {
        return chart;
    }
    public long getElapsedTime() {
        return System.currentTimeMillis() - startTime;
    }
    public int getScreen() {
        return screen;
    }
}
