import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

/*
 * Chart.java
 *
 * Manages notes during a song
 *
 * @author Troy Cole
 * @version 11/28/2026
 */

public class Chart {
    private final List<Note> upcomingNotes;
    private final List<Note> activeNotes;

    public Chart(List<Note> notes) {
        upcomingNotes = new ArrayList<>(notes);
        activeNotes = new ArrayList<>();

        upcomingNotes.sort(Comparator.comparingLong(Note::getHitTime));
    }

    public void spawnNotes(long currentTime, long travelTime) {
        while (!upcomingNotes.isEmpty()) {
            Note note = upcomingNotes.get(0);
            if (currentTime >= note.getHitTime() - travelTime) {
                activeNotes.add(upcomingNotes.remove(0));
            } else {
                break;
            }
        }
    }
    public List<Note> getActiveNotes() {
        return activeNotes;
    }
}
