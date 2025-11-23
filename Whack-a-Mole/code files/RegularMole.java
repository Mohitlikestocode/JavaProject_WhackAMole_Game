import javax.swing.ImageIcon;

public class RegularMole extends GridOccupant {
    private final ImageIcon sprite;

    public RegularMole() {
        super(3);
        sprite = SpriteAssets.getMole();
    }

    @Override
    public int whack() {
        hide();
        return 100;
    }

    @Override
    public ImageIcon getIcon() {
        return sprite;
    }
}
