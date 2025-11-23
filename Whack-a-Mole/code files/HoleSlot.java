import javax.swing.ImageIcon;

public class HoleSlot extends GridOccupant {
    private final ImageIcon sprite;

    public HoleSlot() {
        super(0);
        sprite = SpriteAssets.getHole();
    }

    @Override
    public int whack() {
        return 0;
    }

    @Override
    public ImageIcon getIcon() {
        return sprite;
    }
}
