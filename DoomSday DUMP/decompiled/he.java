import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JLabel;

/*
 * Duplicate member names detected
 */
final class he
implements MouseListener {
    private /* synthetic */ gp a;
    private final /* synthetic */ JLabel a;
    private final /* synthetic */ gg a;
    private final /* synthetic */ hg a;
    private final /* synthetic */ Font a;
    private final /* synthetic */ Font b;

    he(gp gp2, JLabel jLabel, gg gg2, hg hg2, Font font, Font font2) {
        this.a = gp2;
        this.a = jLabel;
        this.a = gg2;
        this.a = hg2;
        this.a = font;
        this.b = font2;
    }

    public final void mouseReleased(MouseEvent mouseEvent) {
        if (this.a.getText().equals("Delete")) {
            if (this.a.a != null) {
                gi.b(this.a);
            }
            if (this.a.a != null) {
                gi.a(this.a);
            }
        } else if (this.a.getText().equals("Download")) {
            he he2 = this;
            new hf(he2, he2.a).start();
        }
        this.a.a.repaint();
    }

    public final void mousePressed(MouseEvent mouseEvent) {
    }

    public final void mouseExited(MouseEvent mouseEvent) {
        this.a.a = false;
        if (this.a == this.b) {
            if (this.a.getText().equals("Delete")) {
                this.a.setForeground(new Color(255, 120, 104));
            } else if (this.a.getText().equals("Download") || this.a.getText().equals("Downloading...")) {
                this.a.setForeground(new Color(124, 180, 255));
            }
        } else {
            this.a.setFont(this.a);
        }
        this.a.a.repaint();
    }

    public final void mouseEntered(MouseEvent mouseEvent) {
        this.a.a = true;
        if (this.a == this.b) {
            if (this.a.getText().equals("Delete")) {
                this.a.setForeground(new Color(255, 180, 134));
            } else if (this.a.getText().equals("Download") || this.a.getText().equals("Downloading...")) {
                this.a.setForeground(new Color(144, 220, 255));
            }
        } else {
            this.a.setFont(this.b);
        }
        this.a.a.repaint();
    }

    public final void mouseClicked(MouseEvent mouseEvent) {
    }

    static /* synthetic */ gp a(he he2) {
        return he2.a;
    }
}
