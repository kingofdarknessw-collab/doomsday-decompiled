import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.RectangularShape;
import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JComponent;

/*
 * Duplicate member names detected
 */
public final class dy
extends JButton {
    private Color k = Color.magenta;
    public Color a;
    public Color b;
    public Color c;
    public Color d;
    public Color e;
    public Color f;
    public Color g;
    private Color l;
    public Color h;
    private boolean a;
    public int a = 10;
    private boolean b = false;
    private boolean c = false;
    private boolean d = false;
    private boolean e = true;
    private Color m;
    public Color i;
    private Color n;
    public Color j;

    public dy() {
        this.f = new Color(255, 0, 255);
        this.g = Color.green;
        this.l = Color.white;
        this.h = Color.magenta;
        this.m = Color.white;
        this.i = Color.gray;
        this.n = Color.magenta;
        this.j = Color.LIGHT_GRAY;
        this.setPreferredSize(new Dimension(115, 35));
        this.setForeground(Color.white);
        dz dz2 = new dz(this);
        this.addMouseListener(dz2);
    }

    protected final void paintComponent(Graphics object) {
        super.paintComponent((Graphics)object);
        super.setContentAreaFilled(false);
        Graphics2D graphics2D = (Graphics2D)((Graphics)object).create();
        Object object2 = (Graphics2D)object;
        ((Graphics2D)object2).setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        ((Graphics2D)object2).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        ((Graphics2D)object2).setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        graphics2D.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics2D.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        if (this.d) {
            graphics2D.setPaint(this.j);
        } else if (this.a) {
            if (this.isEnabled()) {
                object2 = new GradientPaint(this.getWidth() / 2, 0.0f, this.a, this.getWidth() / 2, this.getHeight(), this.b);
                graphics2D.setPaint((Paint)object2);
                dy dy2 = this;
                dy2.setForeground(dy2.m);
                if (this.c) {
                    object2 = new GradientPaint(this.getWidth() / 2, 0.0f, this.f, this.getWidth() / 2, this.getHeight(), this.g);
                    graphics2D.setPaint((Paint)object2);
                    dy dy3 = this;
                    dy3.setForeground(dy3.h);
                } else if (this.b) {
                    object2 = new GradientPaint(this.getWidth() / 2, 0.0f, this.a, this.getWidth() / 2, this.getHeight(), this.b);
                    graphics2D.setPaint((Paint)object2);
                    dy dy4 = this;
                    dy4.setForeground(dy4.m);
                }
            } else {
                object2 = new GradientPaint(this.getWidth() / 2, 0.0f, this.d, this.getWidth() / 2, this.getHeight(), this.e);
                graphics2D.setPaint((Paint)object2);
                dy dy5 = this;
                dy5.setForeground(dy5.i);
            }
        } else if (this.isEnabled()) {
            if (this.c) {
                graphics2D.setPaint(this.l);
                graphics2D.fillRoundRect(0, 0, this.getWidth(), this.getHeight(), this.a, this.a);
                dy dy6 = this;
                dy6.setForeground(dy6.h);
            } else if (this.b) {
                graphics2D.drawRoundRect(0, 0, this.getWidth() - 1, this.getHeight() - 1, this.a, this.a);
                graphics2D.setPaint(this.k);
                dy dy7 = this;
                dy7.setForeground(dy7.m);
            } else {
                graphics2D.setPaint(this.k);
            }
        } else {
            graphics2D.setPaint(this.c);
            dy dy8 = this;
            dy8.setForeground(dy8.i);
        }
        if (this.isSelected()) {
            graphics2D.setPaint(this.n);
            dy dy9 = this;
            dy9.setForeground(dy9.m);
        }
        if (this.e) {
            graphics2D.fillRoundRect(0, 0, this.getWidth(), this.getHeight(), this.a, this.a);
        }
        graphics2D.drawRoundRect(0, 0, this.getWidth() - 1, this.getHeight() - 1, this.a, this.a);
        graphics2D.setPaint(Color.BLACK);
        Object object3 = this.getFont();
        Object object4 = this.getText();
        Object object5 = new Rectangle(this.getWidth(), this.getHeight());
        object2 = object;
        Object object6 = new FontRenderContext(null, true, true);
        object6 = ((Font)object3).getStringBounds((String)object4, (FontRenderContext)object6);
        int n = (int)Math.round(((RectangularShape)object6).getWidth());
        int n2 = (int)Math.round(((RectangularShape)object6).getHeight());
        int n3 = (int)Math.round(((RectangularShape)object6).getX());
        int n4 = (int)Math.round(((RectangularShape)object6).getY());
        n = ((Rectangle)object5).width / 2 - n / 2 - n3;
        n4 = ((Rectangle)object5).height / 2 - n2 / 2 - n4;
        ((Graphics)object2).setFont((Font)object3);
        ((Graphics)object2).drawString((String)object4, ((Rectangle)object5).x + n, ((Rectangle)object5).y + n4);
        object4 = new Rectangle(0, 0, this.getWidth(), this.getHeight());
        object5 = object;
        object2 = this;
        try {
            object3 = new FontRenderContext(null, true, true);
            object = ((Component)object2).getFont().getStringBounds(((AbstractButton)object2).getText(), (FontRenderContext)object3);
            Math.round(((RectangularShape)object).getWidth());
            Math.round(((RectangularShape)object).getHeight());
            Math.round(((RectangularShape)object).getX());
            Math.round(((RectangularShape)object).getY());
            int cfr_ignored_0 = ((Rectangle)object4).width;
            int cfr_ignored_1 = ((Rectangle)object4).height;
            ((AbstractButton)object2).getIcon().paintIcon((Component)object2, (Graphics)object5, ((AbstractButton)object2).getIconTextGap(), ((JComponent)object2).getHeight() / 3);
        }
        catch (Exception exception) {}
        graphics2D.dispose();
    }

    static /* synthetic */ void a(dy dy2, boolean bl) {
        dy2.c = bl;
    }

    static /* synthetic */ void a(dy dy2) {
        dy2.b = true;
    }

    static /* synthetic */ void b(dy dy2, boolean bl) {
        dy2.d = bl;
    }
}
