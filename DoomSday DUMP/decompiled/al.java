import java.awt.Color;
import javax.swing.event.AncestorEvent;
import javax.swing.event.AncestorListener;

final class al
implements AncestorListener {
    private /* synthetic */ u a;

    al(u u2) {
        this.a = u2;
    }

    public final void ancestorRemoved(AncestorEvent ancestorEvent) {
    }

    public final void ancestorMoved(AncestorEvent ancestorEvent) {
    }

    public final void ancestorAdded(AncestorEvent ancestorEvent) {
        if (this.a.a.getTableHeader().getParent() != null) {
            this.a.a.getTableHeader().getParent().setBackground(new Color(45, 45, 46));
        }
    }
}
