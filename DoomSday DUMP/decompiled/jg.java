import javax.swing.JDialog;
import javax.swing.SwingUtilities;

final class jg
extends Thread {
    private final /* synthetic */ JDialog a;

    jg(JDialog jDialog) {
        this.a = jDialog;
    }

    public final void run() {
        try {
            Thread.sleep(0L);
            SwingUtilities.invokeLater(new jh(this.a));
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }
}
