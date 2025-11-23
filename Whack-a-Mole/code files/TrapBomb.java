import javax.swing.ImageIcon;

public class TrapBomb extends GridOccupant {
    private final ImageIcon sprite;

    public TrapBomb() {
        super(2);
        sprite = SpriteAssets.getBomb();
    }

    @Override
    public int whack() {
        hide();
        return -500;
    }

    @Override
    public ImageIcon getIcon() {
        return sprite;
    }
}
