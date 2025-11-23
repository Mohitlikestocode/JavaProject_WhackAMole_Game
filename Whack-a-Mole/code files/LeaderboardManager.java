import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class LeaderboardManager {
    private final File storageFile;

    public LeaderboardManager(String filename) {
        this.storageFile = new File(filename);
    }

    public void saveScores(List<ScoreRecord> list) throws LeaderboardException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(storageFile))) {
            out.writeObject(list);
        } catch (IOException e) {
            throw new LeaderboardException("save error", e);
        }
    }

    @SuppressWarnings("unchecked")
    public List<ScoreRecord> loadScores() throws LeaderboardException {
        if (!storageFile.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(storageFile))) {
            return (List<ScoreRecord>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new LeaderboardException("load error", e);
        }
    }
}
