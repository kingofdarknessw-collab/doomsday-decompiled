import java.awt.Color;

/*
 * Duplicate member names detected
 */
final class gx
implements Runnable {
    private /* synthetic */ gv a;
    private final /* synthetic */ Exception a;
    private final /* synthetic */ hg a;

    gx(gv gv2, Exception exception, hg hg2) {
        this.a = gv2;
        this.a = exception;
        this.a = hg2;
    }

    public final void run() {
        if (this.a != null) {
            this.a.b.setText("Download");
            if (this.a.a && gp.a) {
                this.a.b.setForeground(new Color(144, 220, 255));
            } else {
                this.a.b.setForeground(new Color(124, 180, 255));
            }
        } else {
            this.a.b.setText("Delete");
            if (this.a.a && gp.a) {
                this.a.b.setForeground(new Color(255, 180, 134));
            } else {
                this.a.b.setForeground(new Color(255, 120, 104));
            }
        }
        this.a.a.a.repaint();
    }
}
