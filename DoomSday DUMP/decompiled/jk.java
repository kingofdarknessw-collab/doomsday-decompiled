import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextArea;

/*
 * Duplicate member names detected
 */
final class jk
extends bb {
    private final /* synthetic */ JDialog a;
    private final /* synthetic */ JLabel a;
    private final /* synthetic */ JTextArea a;
    private final /* synthetic */ dy a;

    jk(JDialog jDialog, JLabel jLabel, JTextArea jTextArea, dy dy2) {
        this.a = jDialog;
        this.a = jLabel;
        this.a = jTextArea;
        this.a = dy2;
    }

    public final void a(int n) {
        if (n == 0) {
            this.a.setIcon(bo.a());
            return;
        }
        if (n == 1) {
            this.a.setIcon(bo.c());
            return;
        }
        if (n == 2) {
            this.a.setIcon(bo.b());
            return;
        }
        if (n == 3) {
            this.a.setIcon(bo.d());
            return;
        }
        if (n == 4) {
            this.a.setIcon(bo.f());
            return;
        }
        if (n == 5) {
            this.a.setIcon(null);
        }
    }

    public final JTextArea a() {
        return this.a;
    }

    public final dy a() {
        return this.a;
    }

    public final JDialog a() {
        return this.a;
    }
}
