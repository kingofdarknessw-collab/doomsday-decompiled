import javax.swing.SwingUtilities;

final class gv
implements gn {
    final /* synthetic */ gp a;

    gv(gp gp2) {
        this.a = gp2;
    }

    public final void a(gg object) {
        hg hg2 = (hg)gp.a(this.a).get(((gg)object).b);
        if (hg2 != null) {
            ((gg)object).a = 0.0;
            Object object2 = hg2;
            object = this.a.a;
            ((gb)object).a.add(object2);
            object2 = ((gb)object).a;
            synchronized (object2) {
                ((gb)object).a.notify();
            }
            SwingUtilities.invokeLater(new gw(this, hg2));
        }
    }

    public final void a(gg object, Exception exception) {
        object = (hg)gp.a(this.a).get(((gg)object).b);
        if (object != null) {
            SwingUtilities.invokeLater(new gx(this, exception, (hg)object));
        }
    }
}
