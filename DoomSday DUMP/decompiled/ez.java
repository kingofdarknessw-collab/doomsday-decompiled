import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/*
 * Duplicate member names detected
 */
final class ez
implements MouseListener {
    private boolean a;
    private boolean b;
    private /* synthetic */ ex a;

    ez(ex ex2) {
        this.a = ex2;
    }

    private void a() {
        if (this.a) {
            this.a.a.setIcon(bo.c);
            return;
        }
        if (this.b) {
            this.a.a.setIcon(bo.b);
            return;
        }
        this.a.a.setIcon(bo.a);
    }

    public final void mouseReleased(MouseEvent mouseEvent) {
        this.a = false;
        this.b = false;
        this.a();
    }

    public final void mousePressed(MouseEvent mouseEvent) {
        this.a = true;
        this.a();
    }

    public final void mouseExited(MouseEvent mouseEvent) {
        this.b = false;
        this.a();
    }

    public final void mouseEntered(MouseEvent mouseEvent) {
        this.b = true;
        this.a();
    }

    public final void mouseClicked(MouseEvent mouseEvent) {
    }
}
