import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Insets;
import javax.swing.border.Border;

/*
 * Duplicate member names detected
 */
public final class fq
implements Border {
    private int a;
    private Color a;

    public fq(int n, Color color) {
        this.a = n;
        this.a = color;
    }

    public final Insets getBorderInsets(Component component) {
        return new Insets(this.a, this.a, this.a, this.a);
    }

    public final boolean isBorderOpaque() {
        return true;
    }

    public final void paintBorder(Component component, Graphics graphics, int n, int n2, int n3, int n4) {
        graphics.setColor(this.a);
        int n5 = this.a;
        int n6 = n5 / 2;
        int n7 = n5;
        graphics.fillArc(n, n2, n7, n7, 90, 90);
        graphics.fillRect(n + n6, n2, n3 - n5, n6);
        int n8 = n5;
        graphics.fillArc(n + n3 - n5, n2, n8, n8, 0, 90);
        graphics.fillRect(n + n3 - n6, n2 + n6, n6, n4 - n5);
        if (n5 == 2) {
            graphics.fillArc(n + n3 - n5, n2 + n4 - n5, n5 + 1, n5 + 1, 270, 90);
            graphics.fillRect(n + n6, n2 + n4 - n6, n3 - n5, n6);
            graphics.fillArc(n, n2 + n4 - n5, n5 + 1, n5 + 1, 180, 90);
            graphics.fillRect(n, n2 + n6, n6, n4 - n5);
            return;
        }
        int n9 = n5;
        graphics.fillArc(n + n3 - n5, n2 + n4 - n5, n9, n9, 270, 90);
        graphics.fillRect(n + n6, n2 + n4 - n6, n3 - n5, n6);
        int n10 = n5;
        graphics.fillArc(n, n2 + n4 - n5, n10, n10, 180, 90);
        graphics.fillRect(n, n2 + n6, n6, n4 - n5);
    }
}
