import java.awt.Color;
import java.awt.Component;
import java.text.NumberFormat;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/*
 * Duplicate member names detected
 */
final class ai
extends DefaultTableCellRenderer {
    private /* synthetic */ ah a;
    private final /* synthetic */ a a;

    ai(ah ah2, a a2) {
        this.a = ah2;
        this.a = a2;
    }

    public final Component getTableCellRendererComponent(JTable component, Object object, boolean bl, boolean bl2, int n, int n2) {
        component = super.getTableCellRendererComponent((JTable)component, object, bl, false, n, n2);
        object = (fo)ah.a((ah)this.a).a.getValueAt(n, 0);
        if (n2 == 1 && ((fo)object).a) {
            component = ah.a((ah)this.a).a;
        }
        if ((object = (cc)this.a.a.a.get(((fo)object).b)) != null) {
            if (((cc)object).a > 8) {
                if (bl) {
                    component.setBackground(new Color(240, 158, 40));
                } else {
                    component.setBackground(new Color(180, 120, 0));
                }
            } else if (((cc)object).a > 0) {
                if (bl) {
                    component.setBackground(new Color(30, 200, 30));
                } else {
                    component.setBackground(new Color(0, 165, 0));
                }
            } else if (((cc)object).b > 0) {
                if (bl) {
                    component.setBackground(new Color(225, 40, 40));
                } else {
                    component.setBackground(new Color(160, 0, 0));
                }
            } else if (bl) {
                component.setBackground(new Color(0, 100, 255));
            } else {
                component.setBackground(a.d);
            }
        } else if (bl) {
            component.setBackground(new Color(0, 100, 255));
        } else {
            component.setBackground(a.d);
        }
        if (n2 == 6) {
            try {
                object = (DefaultTableCellRenderer)component;
                NumberFormat numberFormat = NumberFormat.getInstance();
                long l = Long.parseLong(((JLabel)object).getText());
                if (l != 0L) {
                    ((JLabel)object).setText(String.valueOf(numberFormat.format(l / 1024L)) + " KB");
                } else {
                    ((JLabel)object).setText("");
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return component;
    }
}
