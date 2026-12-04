import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

final class ja
extends MouseAdapter {
    private final /* synthetic */ ea a;

    ja(ea ea2) {
        this.a = ea2;
    }

    public final void mouseMoved(MouseEvent serializable) {
        serializable = new Point(serializable.getX(), serializable.getY());
        int n = this.a.a().locationToIndex((Point)serializable);
        if (n != this.a.a) {
            this.a.a = n;
            this.a.a().repaint();
        }
    }
}
