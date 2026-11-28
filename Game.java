import javax.swing.JFrame;
import javax.swing.Timer;
import java.util.ArrayList;
import java.util.List;

/*
 * Game.java
 *
 * Manages main game logic
 *
 * @author Troy Cole
 * @version 11/28/2026
 */

public class Game {
    private final JFrame window;
    private final Display panel;
    private final Chart chart;
    private final long startTime;

    public static final long TRAVEL_TIME = 2000;
    public static final long HIT_WINDOW = 150;

    public Game() {
// Falling Note Test
        List<Note> notes = new ArrayList<>();
// Note Config
        notes.add(new Note(0, 3000));
        notes.add(new Note(1, 3500));
        notes.add(new Note(2, 4000));
        notes.add(new Note(3, 4500));
        notes.add(new Note(0, 5000));
        notes.add(new Note(2, 5500));
        notes.add(new Note(1, 6000));
        notes.add(new Note(3, 6500));

        chart = new Chart(notes);
        startTime = System.currentTimeMillis();
// End Test
        window = new JFrame("Rainbeat");
        panel = new Display(this);

        panel.addKeyListener(new Inputs(this));
        panel.setFocusable(true);

        window.add(panel);
        window.setSize(800, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setVisible(true);
        panel.requestFocusInWindow();

        Timer timer = new Timer(16, e -> update());
        timer.start();
    }

    private void update() {
        long elapsed = System.currentTimeMillis() - startTime;
        chart.spawnNotes(elapsed, TRAVEL_TIME);
        chart.checkMisses(elapsed, HIT_WINDOW);
        panel.repaint();
    }

    public boolean pressLane(int lane) {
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
}
