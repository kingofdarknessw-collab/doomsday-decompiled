import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;

/*
 * Duplicate member names detected
 */
final class fs
implements MouseListener {
    private boolean a;
    private boolean b;
    private final /* synthetic */ JButton a;
    private final /* synthetic */ ImageIcon a;
    private final /* synthetic */ ImageIcon b;
    private final /* synthetic */ ImageIcon c;

    fs(JButton jButton, ImageIcon imageIcon, ImageIcon imageIcon2, ImageIcon imageIcon3) {
        this.a = jButton;
        this.a = imageIcon;
        this.b = imageIcon2;
        this.c = imageIcon3;
    }

    private void a() {
        if (this.a) {
            this.a.setIcon(this.a);
            return;
        }
        if (this.b) {
            this.a.setIcon(this.b);
            return;
        }
        this.a.setIcon(this.c);
    }

    public final void mouseReleased(MouseEvent mouseEvent) {
        this.a = false;
        this.b = false;
        this.a();
    }

    public final void mousePressed(MouseEvent mouseEvent) {
        this.a = true;
        this.a();
    }

    public final void mouseExited(MouseEvent mouseEvent) {
        this.b = false;
        this.a();
    }

    public final void mouseEntered(MouseEvent mouseEvent) {
        this.b = true;
        this.a();
    }

    public final void mouseClicked(MouseEvent mouseEvent) {
    }
}
