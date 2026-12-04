import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

/*
 * Duplicate member names detected
 */
final class je
implements ActionListener {
    private final /* synthetic */ JDialog a;
    private final /* synthetic */ ActionListener a;

    je(JDialog jDialog, ActionListener actionListener) {
        this.a = jDialog;
        this.a = actionListener;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.dispose();
        if (this.a != null) {
            this.a.actionPerformed(actionEvent);
        }
    }
}
