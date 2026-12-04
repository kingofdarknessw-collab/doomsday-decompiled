import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Duplicate member names detected
 */
final class dc
implements ActionListener {
    private /* synthetic */ cw a;
    private final /* synthetic */ a a;

    dc(cw cw2, a a2) {
        this.a = cw2;
        this.a = a2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        if (this.a.d.getItemCount() > 0) {
            if (this.a.d.getSelectedIndex() != 0 && this.a.d.getSelectedItem() != null) {
                this.a.a.h(this.a.d.getSelectedItem().toString());
                return;
            }
            this.a.a.h("$latest$");
            return;
        }
        this.a.a.h("$latest$");
    }
}
