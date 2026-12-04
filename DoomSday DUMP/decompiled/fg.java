import javax.swing.BorderFactory;
import javax.swing.JButton;

final class fg
extends JButton {
    private fg() {
        this.setOpaque(false);
        this.setFocusable(false);
        this.setFocusPainted(false);
        this.setBorderPainted(false);
        this.setBorder(BorderFactory.createEmptyBorder());
    }

    /* synthetic */ fg(byte by) {
        this();
    }
}
