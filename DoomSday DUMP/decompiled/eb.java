import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Graphics;
import javax.swing.CellRendererPane;

final class eb
extends CellRendererPane {
    private /* synthetic */ ea a;

    eb(ea ea2) {
        this.a = ea2;
    }

    public final void paintComponent(Graphics graphics, Component component, Container container, int n, int n2, int n3, int n4, boolean bl) {
        if (!ea.a(this.a).isEnabled()) {
            component.setBackground(Color.darkGray);
        }
        super.paintComponent(graphics, component, container, n, n2, n3, n4, bl);
    }
}
