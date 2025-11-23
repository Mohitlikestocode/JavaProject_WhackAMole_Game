import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class GameController implements Runnable {
    private final HoleGrid ui;
    private final GridOccupant[] slots;
    private final AtomicBoolean active = new AtomicBoolean(true);
    private final Random randomGen = new Random();
    private int totalScore = 0;
    private int remainingTime;
    private final LeaderboardManager storage;
    private final List<ScoreRecord> records;

    public GameController(HoleGrid ui, int rows, int cols, int startTime, LeaderboardManager storage, List<ScoreRecord> records) {
        this.ui = ui;
        this.remainingTime = startTime;
        this.storage = storage;
        this.records = records;
        slots = new GridOccupant[rows * cols];
        for (int i = 0; i < slots.length; i++) {
            slots[i] = new HoleSlot();
            ui.clearHole(i);
        }
        ui.updateScore(0);
        ui.updateTime(startTime);
    }

    @Override
    public void run() {
        try {
            while (active.get() && remainingTime > 0) {
                tick();
                ui.updateTime(remainingTime);
                ui.updateScore(totalScore);
                Thread.sleep(1000);
            }
        } catch (InterruptedException ex) {
            active.set(false);
        } finally {
            ui.updateScore(totalScore);
            String player = JOptionPane.showInputDialog(ui.getFrame(), "enter name:", "game over", JOptionPane.PLAIN_MESSAGE);
            if (player == null || player.isBlank()) player = "player";
            ScoreRecord rec = new ScoreRecord(player, totalScore);
            records.add(rec);
            Collections.sort(records);
            try {
                storage.saveScores(records);
            } catch (LeaderboardException e) {
                SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(ui.getFrame(), "could not save scores"));
            }
            ui.showGameOver("your score: " + totalScore, records);
            SwingUtilities.invokeLater(() -> ui.getStartButton().setEnabled(true));
        }
    }

    private void tick() {
        remainingTime = Math.max(0, remainingTime - 1);
        for (int i = 0; i < slots.length; i++) {
            GridOccupant occ = slots[i];
            if (occ.isVisible()) {
                occ.tick();
                if (!occ.isVisible()) {
                    slots[i] = new HoleSlot();
                    ui.clearHole(i);
                }
            }
        }
        if (randomGen.nextDouble() < 0.6) {
            int idx = randomGen.nextInt(slots.length);
            if (!slots[idx].isVisible()) {
                GridOccupant occ = randomOcc();
                slots[idx] = occ;
                occ.show();
                ui.setHoleIcon(idx, occ.getIcon());
            }
        }
    }

    private GridOccupant randomOcc() {
        double p = randomGen.nextDouble();
        if (p < 0.7) return new RegularMole();
        if (p < 0.85) return new TrapBomb();
        return new GoldenMole();
    }

    public synchronized void handleClick(int idx) {
        if (!active.get()) return;
        GridOccupant occ = slots[idx];
        if (occ.isVisible()) {
            int delta = occ.whack();
            totalScore += delta;
            if (occ instanceof GoldenMole) remainingTime += 5;
            slots[idx] = new HoleSlot();
            ui.clearHole(idx);
            ui.updateScore(totalScore);
        }
    }

    public void stop() {
        active.set(false);
    }
}
