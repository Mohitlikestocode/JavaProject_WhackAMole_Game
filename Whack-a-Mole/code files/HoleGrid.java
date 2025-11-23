import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.FontMetrics;
import java.awt.RenderingHints;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;
import java.util.function.IntConsumer;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;

public class HoleGrid extends JFrame {
    private HoleButton[] slotButtons;
    private JLabel scoreLabel, highScoreLabel, timeLabel;
    private JButton startButton, exitButton;
    private IntConsumer onHoleClick;

    public HoleGrid(int rows, int cols, IntConsumer onHoleClick) {
        this.onHoleClick = onHoleClick;
        setTitle("🎯 Whack-A-Mole");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 80, 15)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                ImageIcon woodBg = SpriteAssets.getWoodBg();
                if (woodBg != null) {
                    Image img = woodBg.getImage();
                    double scale = 1.10;
                    int sw = (int) (getWidth() * scale);
                    int sh = (int) (getHeight() * scale);
                    int sx = (getWidth() - sw) / 2;
                    int sy = (getHeight() - sh) / 2;
                    g2d.drawImage(img, sx, sy, sw, sh, this);
                } else {
                    GradientPaint gp = new GradientPaint(0, 0, new Color(139, 90, 43), 0, getHeight(), new Color(101, 67, 33));
                    g2d.setPaint(gp);
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
        topPanel.setPreferredSize(new Dimension(800, 100));

        JPanel scorePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        scorePanel.setOpaque(false);
        JLabel coinIcon = new JLabel(SpriteAssets.getCoin());
        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24));
        scorePanel.add(coinIcon);
        scorePanel.add(scoreLabel);

        JPanel highScorePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        highScorePanel.setOpaque(false);
        JLabel hsIcon = new JLabel(SpriteAssets.getHs());
        highScoreLabel = new JLabel("High Score: 0");
        highScoreLabel.setForeground(Color.WHITE);
        highScoreLabel.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24));
        highScorePanel.add(hsIcon);
        highScorePanel.add(highScoreLabel);

        JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        timePanel.setOpaque(false);
        JLabel timeIcon = new JLabel(SpriteAssets.getTime());
        timeLabel = new JLabel("Time: 0s");
        timeLabel.setForeground(Color.WHITE);
        timeLabel.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24));
        timePanel.add(timeIcon);
        timePanel.add(timeLabel);

        topPanel.add(scorePanel);
        topPanel.add(highScorePanel);
        topPanel.add(timePanel);

        JPanel gridPanel = new JPanel(new GridLayout(rows, cols, 20, 20)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                ImageIcon grassBg = SpriteAssets.getGrassBg();
                if (grassBg != null) {
                    Image img = grassBg.getImage();
                    double scale = 1.10;
                    int sw = (int) (getWidth() * scale);
                    int sh = (int) (getHeight() * scale);
                    int sx = (getWidth() - sw) / 2;
                    int sy = (getHeight() - sh) / 2;
                    g2d.drawImage(img, sx, sy, sw, sh, this);
                } else {
                    GradientPaint gp = new GradientPaint(0, 0, new Color(144, 238, 144), 0, getHeight(), new Color(34, 139, 34));
                    g2d.setPaint(gp);
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
        gridPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        gridPanel.setOpaque(false);

        slotButtons = new HoleButton[rows * cols];
        for (int i = 0; i < slotButtons.length; i++) {
            final int idx = i;
            slotButtons[i] = new HoleButton();
            slotButtons[i].addActionListener(e -> onHoleClick.accept(idx));
            gridPanel.add(slotButtons[i]);
        }

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                ImageIcon woodBg = SpriteAssets.getWoodBg();
                if (woodBg != null) {
                    Image img = woodBg.getImage();
                    double scale = 1.10;
                    int sw = (int) (getWidth() * scale);
                    int sh = (int) (getHeight() * scale);
                    int sx = (getWidth() - sw) / 2;
                    int sy = (getHeight() - sh) / 2;
                    g2d.drawImage(img, sx, sy, sw, sh, this);
                } else {
                    GradientPaint gp = new GradientPaint(0, 0, new Color(52, 73, 94), 0, getHeight(), new Color(44, 62, 80));
                    g2d.setPaint(gp);
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
        bottomPanel.setPreferredSize(new Dimension(800, 100));

        startButton = createStyledButton("🎮 Start Game", new Color(46, 204, 113), new Color(39, 174, 96));
        exitButton = createStyledButton("🚪 Exit", new Color(231, 76, 60), new Color(192, 57, 43));
        exitButton.addActionListener(e -> System.exit(0));
        bottomPanel.add(startButton);
        bottomPanel.add(exitButton);

        add(topPanel, BorderLayout.NORTH);
        add(gridPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JButton createStyledButton(String text, Color color1, Color color2) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                if (getModel().isPressed()) {
                    g2d.setColor(color2);
                } else if (getModel().isRollover()) {
                    GradientPaint gp = new GradientPaint(0, 0, color1.brighter(), 0, getHeight(), color2.brighter());
                    g2d.setPaint(gp);
                } else {
                    GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                    g2d.setPaint(gp);
                }
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2d.setColor(Color.WHITE);
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2d.drawString(getText(), x, y);
            }
        };
        button.setPreferredSize(new Dimension(180, 50));
        button.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 18));
        button.setForeground(Color.WHITE);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    public JFrame getFrame() {
        return this;
    }

    public void updateScore(int score) {
        SwingUtilities.invokeLater(() -> scoreLabel.setText("Score: " + score));
    }

    public void updateTime(int time) {
        SwingUtilities.invokeLater(() -> timeLabel.setText("Time: " + time + "s"));
    }

    public void updateHighScore(int highScore) {
        SwingUtilities.invokeLater(() -> highScoreLabel.setText("High Score: " + highScore));
    }

    public void setHoleIcon(int index, ImageIcon icon) {
        SwingUtilities.invokeLater(() -> {
            slotButtons[index].setIcon(icon);
            slotButtons[index].setOccupied(true);
        });
    }

    public void clearHole(int index) {
        SwingUtilities.invokeLater(() -> {
            slotButtons[index].setIcon(null);
            slotButtons[index].setOccupied(false);
        });
    }

    public void showGameOver(String message, List<ScoreRecord> scores) {
        SwingUtilities.invokeLater(() -> {
            StringBuilder sb = new StringBuilder();
            sb.append("<html><body style='width: 300px; text-align: center;'>");
            sb.append("<h2 style='color: #e74c3c;'>🎮 Game Over!</h2>");
            sb.append("<p style='font-size: 16px;'><b>").append(message).append("</b></p>");
            sb.append("<hr><h3 style='color: #3498db;'>🏆 Top Scores</h3>");
            int limit = Math.min(5, scores.size());
            sb.append("<table style='width: 100%; margin: 10px;'>");
            for (int i = 0; i < limit; i++) {
                ScoreRecord ps = scores.get(i);
                String medal = i == 0 ? "🥇" : i == 1 ? "🥈" : i == 2 ? "🥉" : "🏅";
                sb.append("<tr><td>").append(medal).append(" ")
                  .append(ps.getName()).append("</td><td><b>")
                  .append(ps.getScore()).append("</b></td></tr>");
            }
            sb.append("</table></body></html>");
            JOptionPane.showMessageDialog(this, sb.toString(), "Game Over", JOptionPane.INFORMATION_MESSAGE);
        });
    }

    public JButton getStartButton() {
        return startButton;
    }

    private class HoleButton extends JButton {
        private boolean occupied = false;

        public HoleButton() {
            setPreferredSize(new Dimension(120, 120));
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        public void setOccupied(boolean occupied) {
            this.occupied = occupied;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int diameter = Math.min(getWidth(), getHeight()) - 10;
            int x = (getWidth() - diameter) / 2;
            int y = (getHeight() - diameter) / 2;
            g2d.setColor(new Color(0, 0, 0, 50));
            g2d.fillOval(x + 5, y + 5, diameter, diameter);
            if (!occupied) {
                ImageIcon holeIcon = SpriteAssets.getHole();
                if (holeIcon != null) {
                    g2d.drawImage(holeIcon.getImage(), x, y, diameter, diameter, this);
                } else {
                    GradientPaint gp = new GradientPaint(x, y, new Color(60, 40, 20), x + diameter, y + diameter, new Color(40, 26, 13));
                    g2d.setPaint(gp);
                    g2d.fillOval(x, y, diameter, diameter);
                }
                g2d.setColor(new Color(101, 67, 33));
                g2d.setStroke(new BasicStroke(3));
                g2d.drawOval(x, y, diameter, diameter);
            }
            if (getIcon() != null) {
                int iconX = (getWidth() - getIcon().getIconWidth()) / 2;
                int iconY = (getHeight() - getIcon().getIconHeight()) / 2;
                getIcon().paintIcon(this, g2d, iconX, iconY);
            }
        }
    }
}
