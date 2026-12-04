import java.util.List;

/*
 * Duplicate member names detected
 */
final class gf
implements Runnable {
    private /* synthetic */ gd a;
    private final /* synthetic */ List a;

    gf(gd gd2, List list) {
        this.a = gd2;
        this.a = list;
    }

    public final void run() {
        List list = a.a.a.a.a.getSelectedIndex() == 0 ? this.a.b : this.a;
        for (fo fo2 : list) {
            if (this.a.a(fo2) || fo2.b == a.b) continue;
            try {
                Object[] objectArray = new Object[7];
                objectArray[0] = fo2;
                objectArray[2] = fo2.b;
                objectArray[3] = fo2.a();
                objectArray[4] = fo2.a;
                objectArray[5] = fo2.b;
                objectArray[6] = fo2.a;
                this.a.a.a.addRow(objectArray);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        int n = this.a.a.a.getRowCount() - 1;
        while (n >= 0) {
            fo fo3 = (fo)this.a.a.a.getValueAt(n, 0);
            int n2 = list.indexOf(fo3);
            if (n2 < 0) {
                this.a.a.a.removeRow(n);
            } else {
                fo fo4 = (fo)list.get(n2);
                this.a.a.a.setValueAt(fo4.b, n, 2);
                this.a.a.a.setValueAt(fo4.a(), n, 3);
                this.a.a.a.setValueAt(fo4.a, n, 4);
                this.a.a.a.setValueAt(fo4.b, n, 5);
                this.a.a.a.setValueAt(fo4.a, n, 6);
            }
            --n;
        }
        this.a.a.a.repaint();
        this.a.a.a.repaint();
    }
}
