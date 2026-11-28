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
    private final long hitTime;

    public Note (int lane, long hitTime) {
        this.lane = lane;
        this.hitTime = hitTime;
    }

    public int getLane() {
        return lane;
    }
    public long getHitTime() {
        return hitTime;
    }

    public int getY(long currentTime, long travelTime, int hitLineY) {
        double progress = (double) (currentTime - (hitTime - travelTime)) / travelTime;
        return (int) (progress * hitLineY);
    }
}
