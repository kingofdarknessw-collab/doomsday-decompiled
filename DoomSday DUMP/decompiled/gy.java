import javax.swing.SwingUtilities;

final class gy
implements go {
    final /* synthetic */ gp a;

    gy(gp gp2) {
        this.a = gp2;
    }

    public final void a(gg gg2, int n) {
        if (gp.a(this.a).get(gg2.b) == null) {
            SwingUtilities.invokeLater(new gz(this, gg2, n));
        }
    }
}
