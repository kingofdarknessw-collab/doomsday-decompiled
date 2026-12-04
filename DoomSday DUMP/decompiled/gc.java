import java.awt.Dimension;
import javax.swing.JPanel;

final class gc
implements Runnable {
    private final /* synthetic */ hg a;

    gc(hg hg2) {
        this.a = hg2;
    }

    public final void run() {
        JPanel jPanel = this.a.c;
        if (this.a.a.a == -1.0) {
            jPanel.setPreferredSize(new Dimension(0, 1));
        } else {
            jPanel.setPreferredSize(new Dimension((int)((double)jPanel.getParent().getWidth() * this.a.a.a), 1));
        }
        jPanel.getParent().repaint();
        jPanel.revalidate();
    }
}
