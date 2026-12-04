/*
 * Duplicate member names detected
 */
final class db
implements Runnable {
    private /* synthetic */ da a;
    private final /* synthetic */ int a;

    db(da da2, int n) {
        this.a = da2;
        this.a = n;
    }

    public final void run() {
        int n = this.a.a.d.getSelectedIndex();
        this.a.a.d.removeItemAt(this.a + 1);
        if (this.a.a.d.getItemCount() == 1) {
            this.a.a.d.removeItemAt(0);
        } else if (this.a == 0) {
            this.a.a.d.removeItemAt(0);
            at at2 = (gg)this.a.a.d.getItemAt(0);
            at2 = new gh((gg)at2, "Latest (" + at2 + ")");
            this.a.a.d.insertItemAt(at2, 0);
        }
        if (n == 0 && this.a.a.d.getItemCount() > 0) {
            this.a.a.d.setSelectedIndex(0);
        }
    }
}
