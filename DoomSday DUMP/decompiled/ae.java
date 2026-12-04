import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Duplicate member names detected
 */
final class ae
implements ActionListener {
    private /* synthetic */ u a;
    private final /* synthetic */ a a;

    ae(u u2, a a2) {
        this.a = u2;
        this.a = a2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        if (this.a.c.getItemCount() > 0) {
            if (this.a.c.getSelectedIndex() != 0 && this.a.c.getSelectedItem() != null) {
                this.a.a.g(this.a.c.getSelectedItem().toString());
                return;
            }
            this.a.a.g("$latest$");
            return;
        }
        this.a.a.g("$latest$");
    }
}
