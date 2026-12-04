import java.awt.Color;
import java.awt.Component;
import java.io.Serializable;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JTable;
import javax.swing.RowSorter;
import javax.swing.SortOrder;
import javax.swing.plaf.UIResource;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

/*
 * Duplicate member names detected
 */
public final class fz
extends DefaultTableCellRenderer
implements UIResource {
    private boolean a;
    private static volatile /* synthetic */ int[] a;

    public fz() {
        this.setHorizontalAlignment(0);
    }

    public final void setHorizontalTextPosition(int n) {
        this.a = true;
        super.setHorizontalTextPosition(n);
    }

    public final Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl, boolean bl2, int n, int n2) {
        as as2 = null;
        bl2 = false;
        if (jTable != null) {
            Object object2;
            JTableHeader jTableHeader = jTable.getTableHeader();
            if (jTableHeader != null) {
                Color color = null;
                object2 = null;
                if (color == null) {
                    color = jTableHeader.getForeground();
                }
                if (object2 == null) {
                    object2 = jTableHeader.getBackground();
                }
                this.setForeground(color);
                this.setBackground((Color)object2);
                this.setFont(jTableHeader.getFont());
                bl2 = jTableHeader.isPaintingForPrint();
            }
            if (!bl2 && jTable.getRowSorter() != null) {
                Serializable serializable;
                if (!this.a) {
                    this.setHorizontalTextPosition(10);
                }
                int n3 = n2;
                Serializable serializable2 = jTable;
                object2 = null;
                if (serializable2 == null || ((JTable)serializable2).getRowSorter() == null) {
                    serializable = object2;
                } else {
                    List<RowSorter.SortKey> list = ((JTable)serializable2).getRowSorter().getSortKeys();
                    if (list.size() > 0 && list.get(0).getColumn() == ((JTable)serializable2).convertColumnIndexToModel(n3)) {
                        object2 = list.get(0).getSortOrder();
                    }
                    serializable = serializable2 = object2;
                }
                if (serializable != null) {
                    switch (fz.a()[((Enum)((Object)serializable2)).ordinal()]) {
                        case 1: {
                            as2 = new as(true);
                            break;
                        }
                        case 2: {
                            as2 = new as(false);
                            break;
                        }
                        case 3: {
                            as2 = null;
                        }
                    }
                }
            }
        }
        this.setText(object == null ? "" : object.toString());
        this.setIcon(as2);
        if (n2 == 0) {
            this.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 1, Color.white));
        } else if (n2 == jTable.getColumnCount()) {
            this.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, Color.white));
        }
        return this;
    }

    private static /* synthetic */ int[] a() {
        if (a != null) {
            return a;
        }
        int[] nArray = new int[SortOrder.values().length];
        try {
            nArray[SortOrder.ASCENDING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[SortOrder.DESCENDING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[SortOrder.UNSORTED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
        return nArray;
    }
}
