import javax.swing.SwingUtilities;

final class gt
extends Thread {
    private /* synthetic */ gp a;

    gt(gp gp2) {
        this.a = gp2;
    }

    public final void run() {
        SwingUtilities.invokeLater(new gu(this));
    }

    static /* synthetic */ gp a(gt gt2) {
        return gt2.a;
    }
}
