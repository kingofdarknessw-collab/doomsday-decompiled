import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;

/*
 * Duplicate member names detected
 */
final class ce
implements ActionListener {
    private final /* synthetic */ JComboBox a;
    private final /* synthetic */ a a;

    ce(JComboBox jComboBox, a a2) {
        this.a = jComboBox;
        this.a = a2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        int n = this.a.getSelectedIndex();
        if (n < 0) {
            n = 0;
        }
        this.a.a.e(au.a(n));
    }
}
