import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class cp
implements ActionListener {
    private /* synthetic */ cd a;

    cp(cd cd2) {
        this.a = cd2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        if (this.a.b.getSelectedIndex() == 0) {
            this.a.a("--defineclassfunction=", "");
            return;
        }
        this.a.a("--defineclassfunction=", this.a.b.getSelectedItem().toString());
    }
}
