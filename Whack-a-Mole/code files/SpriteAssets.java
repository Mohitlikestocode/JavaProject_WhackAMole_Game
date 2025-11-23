import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.io.File;
import javax.swing.ImageIcon;

public class SpriteAssets {
    private static ImageIcon mole, bonus, bomb, hole, woodBg, grassBg, hs, coin, time;
    private static final int ICON_SIZE = 80;
    private static final int CHARACTER_SIZE = 100;
    private static final String ASSET_PATH = "../img/";

    public static void loadAll() {
        if (mole != null) return;
        mole = load(ASSET_PATH + "mole.png", CHARACTER_SIZE);
        bonus = load(ASSET_PATH + "bonus.png", CHARACTER_SIZE);
        bomb = load(ASSET_PATH + "bomb.png", CHARACTER_SIZE);
        hole = load(ASSET_PATH + "hole.png", ICON_SIZE);
        woodBg = load(ASSET_PATH + "wood-bg.png", -1);
        grassBg = load(ASSET_PATH + "grass-bg.png", -1);
        coin = load(ASSET_PATH + "coin.png", 32);
        hs = load(ASSET_PATH + "hs.png", 32);
        time = load(ASSET_PATH + "time.png", 32);
    }

    private static ImageIcon load(String fileName, int size) {
        String[] possiblePaths = {
            fileName,
            "img/" + fileName,
            "src/img/" + fileName,
            System.getProperty("user.dir") + "/" + fileName,
            System.getProperty("user.dir") + "/img/" + fileName
        };
        ImageIcon icon = null;
        for (String path : possiblePaths) {
            File f = new File(path);
            if (f.exists()) {
                icon = new ImageIcon(path);
                System.out.println("✓ Loaded: " + path);
                break;
            }
        }
        if (icon == null) {
            try {
                java.net.URL imgURL = SpriteAssets.class.getResource("/" + fileName);
                if (imgURL == null) imgURL = SpriteAssets.class.getResource("/img/" + fileName);
                if (imgURL != null) {
                    icon = new ImageIcon(imgURL);
                    System.out.println("✓ Loaded from classpath: " + fileName);
                }
            } catch (Exception e) {
            }
        }
        if (icon == null) {
            System.err.println("✗ ERROR: Could not find image: " + fileName);
            System.err.println("  Searched in: current directory, img/, src/img/");
            System.err.println("  Current working directory: " + System.getProperty("user.dir"));
            return createFallbackIcon(size > 0 ? size : 64, fileName);
        }
        if (size > 0) {
            Image img = icon.getImage();
            Image scaled = img.getScaledInstance(size, size, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        }
        return icon;
    }

    private static ImageIcon createFallbackIcon(int size, String name) {
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(size, size, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
        if (name.contains("mole")) {
            g.setColor(new java.awt.Color(139, 90, 43));
        } else if (name.contains("bomb")) {
            g.setColor(new java.awt.Color(50, 50, 50));
        } else if (name.contains("bonus")) {
            g.setColor(new java.awt.Color(255, 215, 0));
        } else {
            g.setColor(java.awt.Color.MAGENTA);
        }
        g.fillOval(0, 0, size, size);
        g.setColor(java.awt.Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, size / 4));
        String letter = name.length() > 0 ? name.substring(0, 1).toUpperCase() : "?";
        FontMetrics fm = g.getFontMetrics();
        int x = (size - fm.stringWidth(letter)) / 2;
        int y = (size + fm.getAscent() - fm.getDescent()) / 2;
        g.drawString(letter, x, y);
        g.dispose();
        return new ImageIcon(img);
    }

    public static ImageIcon getMole() { loadAll(); return mole; }
    public static ImageIcon getBonus() { loadAll(); return bonus; }
    public static ImageIcon getBomb() { loadAll(); return bomb; }
    public static ImageIcon getHole() { loadAll(); return hole; }
    public static ImageIcon getGrassBg() { loadAll(); return grassBg; }
    public static ImageIcon getWoodBg() { loadAll(); return woodBg; }
    public static ImageIcon getCoin() { loadAll(); return coin; }
    public static ImageIcon getHs() { loadAll(); return hs; }
    public static ImageIcon getTime() { loadAll(); return time; }
}
