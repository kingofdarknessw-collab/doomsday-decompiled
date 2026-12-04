import java.awt.Color;
import java.awt.Desktop;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.net.URI;
import javax.swing.JLabel;

/*
 * Duplicate member names detected
 */
final class cs
implements MouseListener {
    private final /* synthetic */ StringBuilder a;
    private final /* synthetic */ Font a;
    private final /* synthetic */ Font b;
    private final /* synthetic */ JLabel a;

    cs(StringBuilder stringBuilder, Font font, Font font2, JLabel jLabel) {
        this.a = stringBuilder;
        this.a = font;
        this.b = font2;
        this.a = jLabel;
    }

    public final void mouseClicked(MouseEvent mouseEvent) {
    }

    public final void mousePressed(MouseEvent mouseEvent) {
    }

    public final void mouseReleased(MouseEvent mouseEvent) {
        try {
            Desktop.getDesktop().browse(new URI("http://" + this.a.toString()));
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    public final void mouseExited(MouseEvent mouseEvent) {
        if (this.a == this.b) {
            this.a.setForeground(new Color(124, 180, 255));
            return;
        }
        this.a.setFont(this.a);
    }

    public final void mouseEntered(MouseEvent mouseEvent) {
        if (this.a == this.b) {
            this.a.setForeground(new Color(144, 220, 255));
            return;
        }
        this.a.setFont(this.b);
    }
}
