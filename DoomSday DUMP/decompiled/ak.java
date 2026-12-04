import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

final class ak
implements ListSelectionListener {
    private /* synthetic */ u a;

    ak(u u2) {
        this.a = u2;
    }

    public final void valueChanged(ListSelectionEvent object) {
        this.a.a.setEnabled(this.a.a.getSelectedRow() != -1 && !this.a.a);
        this.a.b.setEnabled(this.a.a.getSelectedRow() != -1 && !this.a.a);
        this.a.a.setText("");
        this.a.a.repaint();
        if (this.a.a.getSelectedRow() >= 0) {
            object = (fo)this.a.a.getValueAt(this.a.a.getSelectedRow(), 0);
            this.a.a.setText(Integer.toString(((fo)object).b));
        }
    }
}
