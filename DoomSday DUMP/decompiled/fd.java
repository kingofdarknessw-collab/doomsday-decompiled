import java.awt.Component;
import java.awt.Rectangle;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;

/*
 * Duplicate member names detected
 */
public final class fd
extends JScrollPane {
    protected Component a;
    protected int a = 100;
    protected int b = 50;
    protected int c = 8;
    protected int d = 10;

    public fd() {
    }

    public fd(Component component) {
        this(component, 0);
    }

    public final void a(Component component) {
        this.b(component);
    }

    private void b(Component component) {
        this.a = component;
        this.setBorder(null);
        fd fd2 = this;
        fd2.setViewport(fd2.createViewport());
        fd fd3 = this;
        fd3.setVerticalScrollBar(fd3.createVerticalScrollBar());
        fd fd4 = this;
        fd4.setHorizontalScrollBar(fd4.createHorizontalScrollBar());
        JScrollBar jScrollBar = this.getVerticalScrollBar();
        jScrollBar.setOpaque(false);
        jScrollBar.setUI(new ff(this));
        jScrollBar = this.getHorizontalScrollBar();
        jScrollBar.setOpaque(false);
        jScrollBar.setUI(new ff(this));
        this.setLayout(new fe(this));
        fd fd5 = this;
        fd5.setComponentZOrder(fd5.getVerticalScrollBar(), 0);
        fd fd6 = this;
        fd6.setComponentZOrder(fd6.getHorizontalScrollBar(), 1);
        fd fd7 = this;
        fd7.setComponentZOrder(fd7.getViewport(), 2);
        this.viewport.setView(component);
    }

    public fd(Component component, byte by) {
        this.b(component);
    }

    static /* synthetic */ boolean a(fd fd2) {
        Rectangle rectangle = fd2.viewport.getViewRect();
        return fd2.viewport.getViewSize().getHeight() > rectangle.getHeight();
    }

    static /* synthetic */ boolean b(fd fd2) {
        Rectangle rectangle = fd2.viewport.getViewRect();
        return fd2.viewport.getViewSize().getWidth() > rectangle.getWidth();
    }
}
