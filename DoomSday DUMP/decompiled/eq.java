import javax.swing.SwingUtilities;

final class eq
extends Thread {
    private /* synthetic */ ep a;

    eq(ep ep2) {
        this.a = ep2;
    }

    public final void run() {
        try {
            Thread.sleep(2000L);
            SwingUtilities.invokeLater(new er(this));
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    static /* synthetic */ ep a(eq eq2) {
        return eq2.a;
    }
}
