/*
 * Duplicate member names detected
 */
final class hd
implements Runnable {
    private /* synthetic */ hc a;
    private final /* synthetic */ gg a;
    private final /* synthetic */ hg a;

    hd(hc hc2, gg gg2, hg hg2) {
        this.a = hc2;
        this.a = gg2;
        this.a = hg2;
    }

    public final void run() {
        gp.a(this.a.a).remove(this.a.b);
        this.a.a.a.remove(this.a.b);
        this.a.a.a.remove(this.a.a);
        this.a.a.a.revalidate();
        this.a.a.a.repaint();
    }
}
