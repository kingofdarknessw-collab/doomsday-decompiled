import java.awt.Graphics;
import java.awt.Rectangle;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.plaf.basic.ComboPopup;
import javax.swing.plaf.metal.MetalComboBoxUI;

/*
 * Duplicate member names detected
 */
public final class ea
extends MetalComboBoxUI {
    public int a = -1;

    public ea() {
        this.currentValuePane = new eb(this);
    }

    public final JButton a() {
        return this.arrowButton;
    }

    public final fc a() {
        return (fc)this.popup;
    }

    public final ComboPopup a() {
        return this.popup;
    }

    public final JList a() {
        return this.listBox;
    }

    public final void paintCurrentValueBackground(Graphics graphics, Rectangle rectangle, boolean bl) {
    }

    protected final ComboPopup createPopup() {
        return new fc(this.comboBox);
    }

    static /* synthetic */ JComboBox a(ea ea2) {
        return ea2.comboBox;
    }
}
