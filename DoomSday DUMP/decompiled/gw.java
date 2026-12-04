import java.awt.Color;

/*
 * Duplicate member names detected
 */
final class gw
implements Runnable {
    private /* synthetic */ gv a;
    private final /* synthetic */ hg a;

    gw(gv gv2, hg hg2) {
        this.a = gv2;
        this.a = hg2;
    }

    public final void run() {
        this.a.b.setText("Downloading...");
        if (this.a.a && gp.a) {
            this.a.b.setForeground(new Color(144, 220, 255));
        } else {
            this.a.b.setForeground(new Color(124, 180, 255));
        }
        this.a.a.a.repaint();
    }
}
