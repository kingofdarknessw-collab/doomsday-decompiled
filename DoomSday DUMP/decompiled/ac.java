/*
 * Duplicate member names detected
 */
final class ac
implements Runnable {
    private /* synthetic */ ab a;
    private final /* synthetic */ int a;

    ac(ab ab2, int n) {
        this.a = ab2;
        this.a = n;
    }

    public final void run() {
        int n = this.a.a.c.getSelectedIndex();
        this.a.a.c.removeItemAt(this.a + 1);
        if (this.a.a.c.getItemCount() == 1) {
            this.a.a.c.removeItemAt(0);
        } else if (this.a == 0) {
            this.a.a.c.removeItemAt(0);
            at at2 = (gg)this.a.a.c.getItemAt(0);
            at2 = new gh((gg)at2, "Latest (" + at2 + ")");
            this.a.a.c.insertItemAt(at2, 0);
        }
        if (n == 0 && this.a.a.c.getItemCount() > 0) {
            this.a.a.c.setSelectedIndex(0);
        }
    }
}
