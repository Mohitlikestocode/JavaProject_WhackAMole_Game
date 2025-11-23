import javax.swing.ImageIcon;

public abstract class GridOccupant {
    protected boolean shown = false;
    protected int ticksLeft;

    public GridOccupant(int lifespanTicks) {
        this.ticksLeft = lifespanTicks;
    }

    public abstract int whack();

    public abstract ImageIcon getIcon();

    public void tick() {
        if (!shown) return;
        ticksLeft = Math.max(0, ticksLeft - 1);
        if (ticksLeft == 0) hide();
    }

    public void show() {
        shown = true;
    }

    public void hide() {
        shown = false;
    }

    public boolean isVisible() {
        return shown;
    }
}
