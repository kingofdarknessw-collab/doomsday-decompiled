import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

final class ji
implements ActionListener {
    private final /* synthetic */ JDialog a;

    ji(JDialog jDialog) {
        this.a = jDialog;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.dispose();
    }
}
