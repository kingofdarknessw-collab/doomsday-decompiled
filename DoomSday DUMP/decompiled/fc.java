import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.plaf.basic.BasicComboPopup;

public final class fc
extends BasicComboPopup {
    public fc(JComboBox jComboBox) {
        super(jComboBox);
    }

    public final fd a() {
        return (fd)this.scroller;
    }

    protected final JScrollPane createScroller() {
        fd fd2 = new fd(this.list, 0);
        fd2.setHorizontalScrollBar(null);
        return fd2;
    }
}
