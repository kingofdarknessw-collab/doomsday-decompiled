import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class ep
implements ActionListener {
    private /* synthetic */ eg a;

    ep(eg eg2) {
        this.a = eg2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.a.setEnabled(false);
        new eq(this).start();
        new es(this).start();
    }

    static /* synthetic */ eg a(ep ep2) {
        return ep2.a;
    }
}
