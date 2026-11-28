/*
 * Note.java
 *
 * Holds note information including its timing and lane
 *
 * @author Troy Cole
 * @version 11/28/2026
 */

public class Note {
    private final int lane;

    public Note (int lane) {
        this.lane = lane;
    }

    public int getLane() {
        return lane;
    }
}
