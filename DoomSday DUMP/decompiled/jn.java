import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

final class jn
implements WindowListener {
    private final /* synthetic */ au a;

    jn(au au2) {
        this.a = au2;
    }

    public final void windowOpened(WindowEvent windowEvent) {
    }

    public final void windowIconified(WindowEvent windowEvent) {
    }

    public final void windowDeiconified(WindowEvent windowEvent) {
    }

    public final void windowDeactivated(WindowEvent windowEvent) {
    }

    public final void windowClosing(WindowEvent object) {
        if (this.a.a().booleanValue()) {
            object = new jo(this.a);
            ((Thread)object).setDaemon(false);
            ((Thread)object).start();
            return;
        }
        System.exit(0);
    }

    public final void windowClosed(WindowEvent windowEvent) {
    }

    public final void windowActivated(WindowEvent windowEvent) {
    }
}
