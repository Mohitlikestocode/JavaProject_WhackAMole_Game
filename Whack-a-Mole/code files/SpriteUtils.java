import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;

public class SpriteUtils {
    public static ImageIcon makeIcon(Color background, String text) {
        int width = 64;
        int height = 64;
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setColor(background);
        g.fillRect(0, 0, width, height);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 32));
        int tx = (width - g.getFontMetrics().stringWidth(text)) / 2;
        int ty = (height + 20) / 2;
        g.drawString(text, tx, ty);
        g.dispose();
        return new ImageIcon(img);
    }
}
