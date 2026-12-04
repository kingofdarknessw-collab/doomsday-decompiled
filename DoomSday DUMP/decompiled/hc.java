import javax.swing.SwingUtilities;

final class hc
implements go {
    final /* synthetic */ gp a;

    hc(gp gp2) {
        this.a = gp2;
    }

    public final void a(gg gg2, int n) {
        hg hg2 = (hg)gp.a(this.a).get(gg2.b);
        SwingUtilities.invokeLater(new hd(this, gg2, hg2));
    }
}
