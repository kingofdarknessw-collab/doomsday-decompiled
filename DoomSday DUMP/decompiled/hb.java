import java.awt.Color;

/*
 * Duplicate member names detected
 */
final class hb
implements Runnable {
    private /* synthetic */ ha a;
    private final /* synthetic */ gg a;

    hb(ha ha2, gg gg2) {
        this.a = ha2;
        this.a = gg2;
    }

    public final void run() {
        hg hg2 = (hg)gp.a(this.a.a).get(this.a.b);
        String string = Integer.toString(this.a.a() / 1024);
        hg2.a.setText(String.valueOf(string) + " KB");
        if (this.a.a >= 0.0) {
            hg2.b.setText("Downloading...");
            if (hg2.a && gp.a) {
                hg2.b.setForeground(new Color(144, 220, 255));
            } else {
                hg2.b.setForeground(new Color(124, 180, 255));
            }
        } else if (this.a.a != null) {
            hg2.b.setText("Delete");
            if (hg2.a && gp.a) {
                hg2.b.setForeground(new Color(255, 180, 134));
            } else {
                hg2.b.setForeground(new Color(255, 120, 104));
            }
        } else if (this.a.a != null) {
            hg2.b.setText("Delete");
            if (hg2.a && gp.a) {
                hg2.b.setForeground(new Color(255, 180, 134));
            } else {
                hg2.b.setForeground(new Color(255, 120, 104));
            }
        } else if (this.a.a != null) {
            hg2.b.setText("Download");
            if (hg2.a && gp.a) {
                hg2.b.setForeground(new Color(144, 220, 255));
            } else {
                hg2.b.setForeground(new Color(124, 180, 255));
            }
        } else {
            this.a.a.a.remove(hg2.b);
            this.a.a.a.remove(hg2.a);
            this.a.a.a.revalidate();
            this.a.a.a.repaint();
        }
        this.a.a.a.repaint();
    }
}
