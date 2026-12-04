import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class ci
implements ActionListener {
    private /* synthetic */ cd a;

    ci(cd cd2) {
        this.a = cd2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        if (this.a.a.getSelectedIndex() == 0) {
            this.a.a("--naming=", "");
            return;
        }
        this.a.a("--naming=", String.valueOf(this.a.a.getSelectedIndex()));
    }
}
