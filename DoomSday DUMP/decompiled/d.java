import javax.swing.SwingUtilities;

final class d
extends Thread {
    private /* synthetic */ c a;

    d(c c2) {
        this.a = c2;
    }

    public final void run() {
        try {
            Thread.sleep(3500L);
        }
        catch (Exception exception) {}
        SwingUtilities.invokeLater(new e(this));
    }

    static /* synthetic */ c a(d d2) {
        return d2.a;
    }
}
