import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.Path2D;
import javax.swing.JComponent;
import javax.swing.plaf.metal.MetalComboBoxIcon;
import javax.swing.plaf.metal.MetalLookAndFeel;

/*
 * Duplicate member names detected
 */
public final class as
extends MetalComboBoxIcon {
    private Path2D.Double a;
    private Polygon a;

    public as(boolean bl) {
        if (bl) {
            this.a = new Path2D.Double();
            this.a.moveTo(5.0, -1.0);
            this.a.lineTo(11.0, 5.0);
            this.a.lineTo(0.0, 5.0);
            this.a.closePath();
            int[] nArray = new int[3];
            nArray[0] = 5;
            nArray[1] = 11;
            int[] nArray2 = new int[3];
            nArray2[1] = 5;
            nArray2[2] = 5;
            this.a = new Polygon(nArray, nArray2, 3);
            return;
        }
        this.a = new Path2D.Double();
        this.a.moveTo(1.0, 0.0);
        this.a.lineTo(11.0, 0.0);
        this.a.lineTo(5.0, 4.0);
        this.a.closePath();
        int[] nArray = new int[3];
        nArray[2] = 5;
        this.a = new Polygon(new int[]{1, 11, 5}, nArray, 3);
    }

    public final void paintIcon(Component component, Graphics graphics, int n, int n2) {
        component = (JComponent)component;
        Graphics2D graphics2D = (Graphics2D)graphics;
        graphics.translate(n, n2);
        graphics.setColor(component.isEnabled() ? Color.white : MetalLookAndFeel.getControlShadow());
        graphics2D.fill(this.a);
        graphics2D.fill(this.a);
        graphics.translate(-n, -n2);
    }
}
