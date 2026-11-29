import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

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
// Stats
    private int hits = 0;
    private int misses = 0;

    public Chart(List<Note> notes) {
        upcomingNotes = new ArrayList<>(notes);
        activeNotes = new ArrayList<>();

        upcomingNotes.sort(Comparator.comparingLong(Note::getHitTime));
    }

    public static List<Note> loadNotes(String filename) throws IOException {
        List<Note> notes = new ArrayList<>();
        Scanner scanner = new Scanner(new File(filename));

        while (scanner.hasNextLine()) {
            String[] data = scanner.nextLine().split(",");

            if (data.length == 2) {
                int lane = Integer.parseInt(data[0].trim());
                long hitTime = Long.parseLong(data[1].trim());
                notes.add(new Note(lane, hitTime));
            }
        }
        scanner.close();
        return notes;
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

    public boolean hitNote(int lane, long currentTime, long hitWindow) {
        Note closestNote = null;
        long closestDifference = Long.MAX_VALUE;
        for (Note note : activeNotes) {
            if (note.getLane() != lane) {
                continue;
            }

            long difference = Math.abs(currentTime - note.getHitTime());
            if (difference <= hitWindow && difference < closestDifference) {
                closestNote = note;
                closestDifference = difference;
            }
        }
        if (closestNote != null) {
            activeNotes.remove(closestNote);
            hits++;
            return true;
        }
        return false;
    }

    public void checkMisses(long currentTime, long hitWindow) {
        for (int i = activeNotes.size() - 1; i >= 0; i--) {
            Note note = activeNotes.get(i);
            if (currentTime > note.getHitTime() + hitWindow) {
                activeNotes.remove(i);
                misses++;
            }
        }
    }

    public List<Note> getActiveNotes() {
        return activeNotes;
    }
    public int getHits() {
        return hits;
    }
    public int getMisses() {
        return misses;
    }

    public boolean isFinished() {
        return upcomingNotes.isEmpty() && activeNotes.isEmpty();
    }
}

