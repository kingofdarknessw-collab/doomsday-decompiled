import javax.swing.JDialog;

final class jh
implements Runnable {
    private final /* synthetic */ JDialog a;

    jh(JDialog jDialog) {
        this.a = jDialog;
    }

    public final void run() {
        this.a.setVisible(false);
    }
}
