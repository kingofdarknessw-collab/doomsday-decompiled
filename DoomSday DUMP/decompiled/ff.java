import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.plaf.basic.BasicScrollBarUI;

final class ff
extends BasicScrollBarUI {
    private fd a;

    public ff(fd fd2) {
        this.a = fd2;
    }

    protected final JButton createDecreaseButton(int n) {
        return new fg(0);
    }

    protected final JButton createIncreaseButton(int n) {
        return new fg(0);
    }

    protected final void paintTrack(Graphics graphics, JComponent jComponent, Rectangle rectangle) {
    }

    protected final void paintThumb(Graphics graphics, JComponent jComponent, Rectangle rectangle) {
        int n = this.isThumbRollover() ? this.a.a : this.a.b;
        int n2 = this.scrollbar.getOrientation();
        int n3 = rectangle.x;
        int n4 = rectangle.y;
        int n5 = Math.max(n2 == 1 ? this.a.c : rectangle.width, this.a.c);
        int n6 = Math.max(n2 == 1 ? rectangle.height : this.a.c, this.a.c);
        if (n2 == 1 && this.a.a.getHeight() <= this.a.getHeight()) {
            return;
        }
        if (n2 == 0 && this.a.a.getWidth() <= this.a.getWidth()) {
            return;
        }
        graphics = (Graphics2D)graphics.create();
        graphics.setColor(new Color(this.thumbColor.getRed(), this.thumbColor.getGreen(), this.thumbColor.getBlue(), n));
        graphics.fillRect(n3, n4, n5, n6);
        graphics.dispose();
    }

    protected final void setThumbBounds(int n, int n2, int n3, int n4) {
        super.setThumbBounds(n, n2, n3, n4);
        this.a.repaint();
    }
}
