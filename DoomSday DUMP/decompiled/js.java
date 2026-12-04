import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

final class js
implements ListSelectionListener {
    private final /* synthetic */ ea a;

    js(ea ea2) {
        this.a = ea2;
    }

    public final void valueChanged(ListSelectionEvent listSelectionEvent) {
        this.a.a().a().repaint();
    }
}
