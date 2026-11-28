import javax.swing.JFrame;

/*
 * Game.java
 *
 * Manages main game logic
 *
 * @author Troy Cole
 * @version 11/27/2026
 */

public class Game {
    private final JFrame window;
    private final Display panel;

    public Game() {
        window = new JFrame("Rainbeat");
        panel = new Display();

        panel.addKeyListener(new Inputs());

        window.add(panel);
        window.setSize(800, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setVisible(true);
    }
}
