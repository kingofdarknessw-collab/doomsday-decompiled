final class gu
implements Runnable {
    private /* synthetic */ gt a;

    gu(gt gt2) {
        this.a = gt2;
    }

    public final void run() {
        gt.a((gt)this.a).a.removeAll();
        int n = 0;
        while (n < gi.e.size()) {
            gt.a(this.a).a((gg)gi.e.get(n), n);
            ++n;
        }
        gt.a((gt)this.a).a.repaint();
    }
}
