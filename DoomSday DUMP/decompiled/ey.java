import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class ey
implements ActionListener {
    private final /* synthetic */ a a;

    ey(a a2) {
        this.a = a2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.setContentPane(this.a.a);
        this.a.invalidate();
        this.a.validate();
    }
}
