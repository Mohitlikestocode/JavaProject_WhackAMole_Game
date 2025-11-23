import javax.swing.ImageIcon;

public class GoldenMole extends GridOccupant {
    private final ImageIcon sprite;

    public GoldenMole() {
        super(2);
        sprite = SpriteAssets.getBonus();
    }

    @Override
    public int whack() {
        hide();
        return 1000;
    }

    @Override
    public ImageIcon getIcon() {
        return sprite;
    }
}
