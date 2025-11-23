import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntConsumer;

public class WhackAMoleMain {
    public static void main(String[] args) {

        // load saved leaderboard
        final LeaderboardManager leaderboard = new LeaderboardManager("leaderboard.dat");
        List<ScoreRecord> loadedRecords = null;

        try {
            loadedRecords = leaderboard.loadScores();      // attempt to load saved data
        } catch (LeaderboardException e) {
            JOptionPane.showMessageDialog(null, "could not load scores");
        }

        // ensure we have a usable records list
        final List<ScoreRecord> records = (loadedRecords != null) ? loadedRecords : new ArrayList<>();

        // run gui on swing thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {

                // holders used because lambdas need effectively-final vars
                final GameController[] controllerHolder = new GameController[1];
                final Thread[] threadHolder = new Thread[1];

                int rows = 3, cols = 4;

                // construct UI and supply click handler
                HoleGrid ui = new HoleGrid(rows, cols, new IntConsumer() {
                    @Override
                    public void accept(int idx) {
                        if (controllerHolder[0] != null) {
                            controllerHolder[0].handleClick(idx); // forward click to controller
                        }
                    }
                });

                // Add action listener to start button
                ui.getStartButton().addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // Stop previous game if running
                        if (threadHolder[0] != null && threadHolder[0].isAlive()) {
                            threadHolder[0].interrupt();
                            try {
                                threadHolder[0].join(500); // wait for thread to finish
                            } catch (InterruptedException ex) {
                                // ignore
                            }
                        }

                        // create new game controller
                        controllerHolder[0] = new GameController(ui, rows, cols, 60, leaderboard, records);

                        // start controller thread
                        threadHolder[0] = new Thread(controllerHolder[0]);
                        threadHolder[0].start();

                        // Disable start button while a game is running
                        ui.getStartButton().setEnabled(false);
                    }
                });

                // stop controller when closing
                ui.getFrame().addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosing(WindowEvent e) {
                        if (threadHolder[0] != null) threadHolder[0].interrupt();
                        ui.getFrame().setVisible(false);
                    }
                });
            }
        });
    }
}
