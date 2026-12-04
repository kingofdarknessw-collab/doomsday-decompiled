/*
 * Duplicate member names detected
 */
final class cz
implements Runnable {
    private /* synthetic */ cy a;
    private final /* synthetic */ gg a;
    private final /* synthetic */ int a;

    cz(cy cy2, gg gg2, int n) {
        this.a = cy2;
        this.a = gg2;
        this.a = n;
    }

    public final void run() {
        gh gh2;
        int n = this.a.a.d.getSelectedIndex();
        if (this.a.a.d.getItemCount() == 0) {
            gh2 = new gh(this.a, "Latest (" + this.a + ")");
            this.a.a.d.insertItemAt(gh2, 0);
        }
        if (this.a == 0) {
            this.a.a.d.removeItemAt(0);
            gh2 = new gh(this.a, "Latest (" + this.a + ")");
            this.a.a.d.insertItemAt(gh2, 0);
        }
        this.a.a.d.insertItemAt(this.a, this.a + 1);
        if (n <= 0) {
            this.a.a.d.setSelectedIndex(0);
        }
    }
}
