import java.awt.event.WindowEvent;
import java.awt.event.WindowStateListener;

/*
 * Duplicate member names detected
 */
final class jl
implements WindowStateListener {
    private final /* synthetic */ a a;
    private final /* synthetic */ au a;

    jl(a a2, au au2) {
        this.a = a2;
        this.a = au2;
    }

    public final void windowStateChanged(WindowEvent windowEvent) {
        if (this.a.getExtendedState() == 6) {
            this.a.a(true);
            return;
        }
        this.a.a(false);
    }
}
