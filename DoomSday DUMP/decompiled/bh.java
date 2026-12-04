import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import javax.swing.UIManager;

public final class bh
implements ComponentListener {
    private a a;

    public bh(a a2) {
        this.a = a2;
    }

    public final void componentShown(ComponentEvent componentEvent) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            if (this.a.a.b()) {
                new bi().start();
            }
            new fn().start();
            this.a.a.start();
            if (!fy.a()) {
                if (fy.g()) {
                    this.a.a("Wow, you are using RISCV64 system. Very cool. RISCV is future. Unfortunately this arch is not supported for now. Let me know if you need run DoomsDay on this arch. 04.12.2022", "Warning");
                    return;
                }
                this.a.a("Your system  is not supported (" + fi.a() + ", " + fi.b() + ", " + fi.c() + ")", "Warning");
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void componentResized(ComponentEvent componentEvent) {
        try {
            int n;
            if (componentEvent.getComponent().isVisible() && (n = this.a.a()) != this.a.d && n != a.c) {
                this.a.a.a(n, a.c);
                return;
            }
        }
        catch (Exception exception) {}
    }

    public final void componentMoved(ComponentEvent componentEvent) {
        try {
            int n;
            if (componentEvent.getComponent().isVisible() && (n = this.a.a()) != this.a.d) {
                this.a.a.a(n, a.c);
                return;
            }
        }
        catch (Exception exception) {}
    }

    public final void componentHidden(ComponentEvent componentEvent) {
    }
}
