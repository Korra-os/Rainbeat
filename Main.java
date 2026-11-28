import javax.swing.SwingUtilities;

/*
 * Main.java
 *
 * Starts the game
 *
 * @author Troy Cole
 * @version 11/27/2026
 */

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Game());
    }
}
