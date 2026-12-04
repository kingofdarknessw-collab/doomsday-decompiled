import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class cl
implements ActionListener {
    private /* synthetic */ cd a;

    cl(cd cd2) {
        this.a = cd2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.a("--jvmtigetmethod=", this.a.a.isSelected() ? "true" : "");
    }
}
