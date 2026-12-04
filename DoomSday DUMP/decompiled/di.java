import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JLabel;

/*
 * Duplicate member names detected
 */
final class di
implements MouseListener {
    private boolean a;
    private /* synthetic */ cw a;
    private final /* synthetic */ a a;
    private final /* synthetic */ JLabel a;

    di(cw cw2, a a2, JLabel jLabel) {
        this.a = cw2;
        this.a = a2;
        this.a = jLabel;
    }

    public final void mouseReleased(MouseEvent mouseEvent) {
        if (!this.a.a.isVisible()) {
            this.a.a.setVisible(true);
            this.a.a.g(true);
        } else {
            this.a.a.setVisible(false);
            this.a.a.g(false);
        }
        this.a();
    }

    public final void mousePressed(MouseEvent mouseEvent) {
    }

    private void a() {
        if (this.a.a.isVisible()) {
            if (this.a) {
                this.a.a.setIcon(bo.f);
                return;
            }
            this.a.a.setIcon(bo.e);
            return;
        }
        if (this.a) {
            this.a.a.setIcon(bo.g);
            return;
        }
        this.a.a.setIcon(bo.d);
    }

    public final void mouseExited(MouseEvent mouseEvent) {
        this.a = false;
        this.a();
        this.a.setForeground(this.a.g);
    }

    public final void mouseEntered(MouseEvent mouseEvent) {
        this.a = true;
        this.a();
        this.a.setForeground(this.a.h);
    }

    public final void mouseClicked(MouseEvent mouseEvent) {
    }
}
