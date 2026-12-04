import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class dl
implements ActionListener {
    private /* synthetic */ cw a;

    dl(cw cw2) {
        this.a = cw2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        if (this.a.b.getSelectedIndex() == 0) {
            this.a.b.a(ba.d());
            this.a.b.setEnabled(false);
            return;
        }
        this.a.b.setEnabled(true);
    }
}
