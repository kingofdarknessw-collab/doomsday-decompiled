import java.awt.Color;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.border.EmptyBorder;

/*
 * Duplicate member names detected
 */
final class jb
extends DefaultListCellRenderer {
    private final /* synthetic */ ea a;
    private final /* synthetic */ JComboBox a;

    jb(ea ea2, JComboBox jComboBox) {
        this.a = ea2;
        this.a = jComboBox;
    }

    public final Component getListCellRendererComponent(JList object, Object object2, int n, boolean bl, boolean bl2) {
        super.getListCellRendererComponent((JList<?>)object, object2, n, bl, bl2);
        this.setBorder(new EmptyBorder(0, 5, 0, 5));
        if (n == this.a.a) {
            this.setBackground(new Color(110, 110, 111));
            this.setForeground(Color.white);
        } else {
            jb jb2 = this;
            jb2.setBackground(jb2.a.getBackground());
            this.setForeground(Color.white);
        }
        if (object2 instanceof at) {
            object = (at)object2;
            this.setIcon(object.a());
        }
        return this;
    }
}
