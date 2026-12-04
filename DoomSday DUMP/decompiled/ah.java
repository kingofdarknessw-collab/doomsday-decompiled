import java.awt.Point;
import java.awt.event.MouseEvent;
import javax.swing.JTable;
import javax.swing.ToolTipManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableModel;

/*
 * Duplicate member names detected
 */
final class ah
extends JTable {
    private DefaultTableCellRenderer a;
    private /* synthetic */ u a;

    ah(u u2, TableModel tableModel, a a2) {
        this.a = u2;
        super(tableModel);
        this.a = new ai(this, a2);
    }

    public final String getToolTipText(MouseEvent serializable) {
        String string = null;
        serializable = serializable.getPoint();
        int n = this.rowAtPoint((Point)serializable);
        ToolTipManager.sharedInstance().setInitialDelay(0);
        try {
            this.getValueAt(n, 0);
        }
        catch (RuntimeException runtimeException) {}
        return string;
    }

    public final boolean isCellEditable(int n, int n2) {
        return false;
    }

    public final TableCellRenderer getCellRenderer(int n, int n2) {
        return this.a;
    }

    static /* synthetic */ u a(ah ah2) {
        return ah2.a;
    }
}
