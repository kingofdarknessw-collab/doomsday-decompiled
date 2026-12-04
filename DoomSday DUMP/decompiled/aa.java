/*
 * Duplicate member names detected
 */
final class aa
implements Runnable {
    private /* synthetic */ z a;
    private final /* synthetic */ gg a;
    private final /* synthetic */ int a;

    aa(z z2, gg gg2, int n) {
        this.a = z2;
        this.a = gg2;
        this.a = n;
    }

    public final void run() {
        gh gh2;
        int n = this.a.a.c.getSelectedIndex();
        if (this.a.a.c.getItemCount() == 0) {
            gh2 = new gh(this.a, "Latest (" + this.a + ")");
            this.a.a.c.insertItemAt(gh2, 0);
        }
        if (this.a == 0) {
            this.a.a.c.removeItemAt(0);
            gh2 = new gh(this.a, "Latest (" + this.a + ")");
            this.a.a.c.insertItemAt(gh2, 0);
        }
        this.a.a.c.insertItemAt(this.a, this.a + 1);
        if (n <= 0) {
            this.a.a.c.setSelectedIndex(0);
        }
    }
}
