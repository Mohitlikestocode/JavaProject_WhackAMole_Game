import java.io.Serializable;
import java.time.LocalDateTime;

public class ScoreRecord implements Serializable, Comparable<ScoreRecord> {
    private final String playerName;
    private final int points;
    private final LocalDateTime timestamp;

    public ScoreRecord(String playerName, int points) {
        this.playerName = playerName;
        this.points = points;
        this.timestamp = LocalDateTime.now();
    }

    public String getName() {
        return playerName;
    }

    public int getScore() {
        return points;
    }

    @Override
    public int compareTo(ScoreRecord o) {
        return Integer.compare(o.points, this.points);
    }

    @Override
    public String toString() {
        return playerName + " - " + points + " (" + timestamp.toLocalDate() + ")";
    }
}
