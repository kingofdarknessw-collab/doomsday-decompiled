import java.awt.Component;
import javax.swing.JList;
import javax.swing.plaf.basic.BasicComboBoxRenderer;

final class jq
extends BasicComboBoxRenderer {
    jq() {
    }

    public final Component getListCellRendererComponent(JList object, Object object2, int n, boolean bl, boolean bl2) {
        super.getListCellRendererComponent((JList<?>)object, object2, n, bl, bl2);
        if (object2 instanceof at) {
            object = (at)object2;
            this.setIcon(object.a());
        } else {
            this.setIcon(null);
        }
        return this;
    }
}
