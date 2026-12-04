import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.Rectangle;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneLayout;
import javax.swing.Scrollable;

final class fe
extends ScrollPaneLayout {
    private /* synthetic */ fd a;

    fe(fd fd2) {
        this.a = fd2;
    }

    public final void layoutContainer(Container serializable) {
        Object object;
        Object object2 = (JScrollPane)serializable;
        this.vsbPolicy = ((JScrollPane)object2).getVerticalScrollBarPolicy();
        this.hsbPolicy = ((JScrollPane)object2).getHorizontalScrollBarPolicy();
        Rectangle rectangle = ((JScrollPane)serializable).getBounds();
        ((JScrollPane)serializable).getBounds().y = 0;
        ((JScrollPane)serializable).getBounds().x = 0;
        Insets insets = serializable.getInsets();
        rectangle.x = insets.left;
        rectangle.y = insets.top;
        rectangle.width -= insets.left + insets.right;
        rectangle.height -= insets.top + insets.bottom;
        boolean bl = ((Component)object2).getComponentOrientation().isLeftToRight();
        Rectangle rectangle2 = new Rectangle(0, rectangle.y, 0, 0);
        if (this.colHead != null && this.colHead.isVisible()) {
            int n;
            rectangle2.height = n = Math.min(rectangle.height, this.colHead.getPreferredSize().height);
            rectangle.y += n;
            rectangle.height -= n;
        }
        Rectangle rectangle3 = new Rectangle(0, 0, 0, 0);
        if (this.rowHead != null && this.rowHead.isVisible()) {
            int n;
            rectangle3.width = n = Math.min(rectangle.width, this.rowHead.getPreferredSize().width);
            rectangle.width -= n;
            if (bl) {
                rectangle3.x = rectangle.x;
                rectangle.x += n;
            } else {
                rectangle3.x = rectangle.x + rectangle.width;
            }
        }
        if ((object = ((JScrollPane)object2).getViewportBorder()) != null) {
            serializable = object.getBorderInsets((Component)serializable);
            rectangle.x += ((Insets)serializable).left;
            rectangle.y += ((Insets)serializable).top;
            rectangle.width -= ((Insets)serializable).left + ((Insets)serializable).right;
            rectangle.height -= ((Insets)serializable).top + ((Insets)serializable).bottom;
        } else {
            serializable = new Insets(0, 0, 0, 0);
        }
        if (this.viewport != null) {
            this.viewport.setBounds(rectangle);
        }
        if ((object2 = this.viewport != null ? this.viewport.getView() : null) != null) {
            ((Component)object2).getPreferredSize();
        } else {
            new Dimension(0, 0);
        }
        if (this.viewport != null) {
            this.viewport.toViewCoordinates(rectangle.getSize());
        } else {
            new Dimension(0, 0);
        }
        if (!(rectangle.width < 0 || rectangle.height < 0) && object2 instanceof Scrollable) {
            object2 = (Scrollable)object2;
            object2.getScrollableTracksViewportWidth();
            object2.getScrollableTracksViewportHeight();
        }
        boolean bl2 = fd.a(this.a);
        bl = fd.b(this.a);
        object = new Rectangle();
        new Rectangle().width = this.a.d;
        ((Rectangle)object).height = rectangle.height - (bl ? ((Rectangle)object).width : 0);
        ((Rectangle)object).x = rectangle.x + rectangle.width - ((Rectangle)object).width;
        ((Rectangle)object).y = rectangle.y;
        if (this.vsb != null) {
            this.vsb.setBounds((Rectangle)object);
        }
        Rectangle rectangle4 = new Rectangle();
        new Rectangle().height = this.a.d;
        rectangle4.width = rectangle.width - (bl2 ? rectangle4.height : 0);
        rectangle4.x = rectangle.x;
        rectangle4.y = rectangle.y + rectangle.height - rectangle4.height;
        if (this.hsb != null) {
            this.hsb.setBounds(rectangle4);
        }
        ((Rectangle)object).height = rectangle.height + ((Insets)serializable).top + ((Insets)serializable).bottom;
        rectangle4.width = rectangle.width + ((Insets)serializable).left + ((Insets)serializable).right;
        rectangle3.height = rectangle.height + ((Insets)serializable).top + ((Insets)serializable).bottom;
        rectangle3.y = rectangle.y - ((Insets)serializable).top;
        rectangle2.width = rectangle.width + ((Insets)serializable).left + ((Insets)serializable).right;
        rectangle2.x = rectangle.x - ((Insets)serializable).left;
        if (this.rowHead != null) {
            this.rowHead.setBounds(rectangle3);
        }
        if (this.colHead != null) {
            this.colHead.setBounds(rectangle2);
        }
    }
}
