import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/*
 * Duplicate member names detected
 */
final class w
implements MouseListener {
    private /* synthetic */ u a;
    private final /* synthetic */ i a;

    w(u u2, i i2) {
        this.a = u2;
        this.a = i2;
    }

    public final void mouseReleased(MouseEvent mouseEvent) {
        if (this.a.a.isEnabled()) {
            this.a.actionPerformed(null);
        }
    }

    public final void mousePressed(MouseEvent mouseEvent) {
    }

    public final void mouseExited(MouseEvent mouseEvent) {
    }

    public final void mouseEntered(MouseEvent mouseEvent) {
    }

    public final void mouseClicked(MouseEvent mouseEvent) {
    }
}
