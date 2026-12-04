import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JComboBox;

/*
 * Duplicate member names detected
 */
final class jr
implements MouseListener {
    private final /* synthetic */ JComboBox a;
    private final /* synthetic */ ea a;

    jr(JComboBox jComboBox, ea ea2) {
        this.a = jComboBox;
        this.a = ea2;
    }

    public final void mouseReleased(MouseEvent mouseEvent) {
    }

    public final void mousePressed(MouseEvent mouseEvent) {
    }

    public final void mouseExited(MouseEvent mouseEvent) {
        this.a.setBackground(a.e);
        this.a.a().a().repaint();
    }

    public final void mouseEntered(MouseEvent mouseEvent) {
        this.a.setBackground(a.f);
        this.a.a().a().repaint();
    }

    public final void mouseClicked(MouseEvent mouseEvent) {
    }
}
