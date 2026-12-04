import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JButton;

final class dh
implements MouseListener {
    private final /* synthetic */ JButton a;

    dh(JButton jButton) {
        this.a = jButton;
    }

    public final void mouseReleased(MouseEvent mouseEvent) {
    }

    public final void mousePressed(MouseEvent mouseEvent) {
    }

    public final void mouseExited(MouseEvent mouseEvent) {
        this.a.setIcon(bo.l());
    }

    public final void mouseEntered(MouseEvent mouseEvent) {
        this.a.setIcon(bo.m());
    }

    public final void mouseClicked(MouseEvent mouseEvent) {
    }
}
