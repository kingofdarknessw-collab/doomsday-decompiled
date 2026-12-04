import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

final class dz
extends MouseAdapter {
    private /* synthetic */ dy a;

    dz(dy dy2) {
        this.a = dy2;
    }

    public final void mouseEntered(MouseEvent mouseEvent) {
        if (this.a.contains(mouseEvent.getX(), mouseEvent.getY())) {
            dy.a(this.a, true);
            this.a.repaint();
        }
    }

    public final void mouseExited(MouseEvent mouseEvent) {
        dy.a(this.a);
        dy.a(this.a, false);
        this.a.repaint();
    }

    public final void mouseReleased(MouseEvent mouseEvent) {
        dy.b(this.a, false);
    }

    public final void mousePressed(MouseEvent mouseEvent) {
        dy.b(this.a, true);
    }
}
