import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;

final class jp
implements ActionListener {
    private final /* synthetic */ JComboBox a;

    jp(JComboBox jComboBox) {
        this.a = jComboBox;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.setBackground(new Color(60, 60, 61));
    }
}
