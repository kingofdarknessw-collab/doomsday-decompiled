import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class cg
implements ActionListener {
    private /* synthetic */ cd a;

    cg(cd cd2) {
        this.a = cd2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        if (this.a.c.getSelectedIndex() == 0) {
            this.a.a("--clickguikey=", "");
            return;
        }
        this.a.a("--clickguikey=", this.a.c.getSelectedItem().toString());
    }
}
