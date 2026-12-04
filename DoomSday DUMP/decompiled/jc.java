import java.awt.KeyboardFocusManager;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowEvent;

final class jc
implements MouseListener {
    jc() {
    }

    public final void mouseReleased(MouseEvent mouseEvent) {
    }

    public final void mousePressed(MouseEvent mouseEvent) {
    }

    public final void mouseExited(MouseEvent mouseEvent) {
    }

    public final void mouseEntered(MouseEvent mouseEvent) {
    }

    public final void mouseClicked(MouseEvent mouseEvent) {
        if (KeyboardFocusManager.getCurrentKeyboardFocusManager().getFocusOwner() != mouseEvent.getComponent()) {
            if (!a.a.isFocused()) {
                a.a.dispatchEvent(new WindowEvent(a.a, 207));
            }
            mouseEvent.getComponent().requestFocus();
        }
    }
}
