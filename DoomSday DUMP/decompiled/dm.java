import java.awt.Component;
import javax.swing.JComponent;

/*
 * Duplicate member names detected
 */
final class dm {
    JComponent a;
    Component a;

    public dm(JComponent jComponent, Component component) {
        this.a = jComponent;
        this.a = component;
    }
}
