import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class co
implements ActionListener {
    private /* synthetic */ cd a;

    co(cd cd2) {
        this.a = cd2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.a("--silentnatives=", this.a.d.isSelected() ? "true" : "");
    }
}
