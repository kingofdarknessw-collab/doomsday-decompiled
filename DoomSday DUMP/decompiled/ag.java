import javax.swing.JLabel;
import javax.swing.table.DefaultTableModel;

final class ag
extends DefaultTableModel {
    ag(Object[] objectArray) {
        super(objectArray, 0);
    }

    public final Class getColumnClass(int n) {
        if (n == 1) {
            return JLabel.class;
        }
        if (n == 2) {
            return Integer.class;
        }
        if (n == 3) {
            return String.class;
        }
        if (n == 4) {
            return String.class;
        }
        if (n == 5) {
            return String.class;
        }
        if (n == 6) {
            return Long.class;
        }
        return Object.class;
    }
}
