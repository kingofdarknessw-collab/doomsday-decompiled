import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class cm
implements ActionListener {
    private /* synthetic */ cd a;

    cm(cd cd2) {
        this.a = cd2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.a("--jvmtigetfield=", this.a.b.isSelected() ? "true" : "");
    }
}
