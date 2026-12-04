import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Duplicate member names detected
 */
public final class i
implements ActionListener {
    protected u a;
    protected volatile cu a;
    protected volatile ir a;

    public i(u u2) {
        this.a = u2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.a.setEnabled(false);
        this.a.b.setEnabled(false);
        this.a.a.a.a.a.setEnabled(false);
        try {
            int n = Integer.parseInt(this.a.a.getText());
            Object object = this.a.a.a.a(n);
            if (object != null && !((String)(object = ((fo)object).c)).contains("--version") && (((String)object).contains("MinecraftLauncher.exe") && fy.h() || ((String)object).contains("MutliMC.exe") && fy.h() || ((String)object).contains("MutliMC") && !fy.h() || ((String)object).contains("MinecraftLauncher") && !fy.h() || ((String)object).contains("SKLauncher") || ((String)object).contains("GDLauncher.exe") && fy.h() || ((String)object).contains("GDLauncher") && !fy.h() || ((String)object).startsWith("org.tlauncher.tlauncher.rmo.TLauncher") || ((String)object).startsWith("org.jackhuang.hmcl.Main") || ((String)object).startsWith("net.minecraft.bootstrap.Bootstrap") || ((String)object).startsWith("ru.turikhay.bootstrap.Bootstrap") || ((String)object).endsWith("Launcher.jar") && fy.h() || ((String)object).endsWith("Launcher.exe") && fy.h())) {
                this.a.a.a("It looks like you want to inject into the minecraft launcher. This is not possible, you must be injected into the running minecraft! Regardless, do you want to continue?", "Warn", new j(this, n), new k(this));
                return;
            }
            object = (cc)this.a.a.a.a.get(n);
            if (object != null && ((cc)object).a > 0) {
                if (((cc)object).a == 1) {
                    object = "You have already injected the process once. Do you want to inject again?";
                } else if (((cc)object).a == 2) {
                    object = "You have already injected the process twice. Do you want to inject again?";
                } else {
                    if (((cc)object).a == 25) {
                        this.a.a.a("Please, stop! I don't know what can happen...", "Please...");
                        return;
                    }
                    if (((cc)object).a == 28) {
                        this.a.a.a("Are you shure?", "Too much");
                        return;
                    }
                    if (((cc)object).a == 32) {
                        this.a.a.a("Dude?", "Too much");
                        return;
                    }
                    if (((cc)object).a == 35) {
                        this.a.a.a("Ok. Do whatever you want", "Toooo much");
                        return;
                    }
                    object = "You have already injected the process " + ((cc)object).a + " times. Do you want to inject again?";
                }
                this.a.a.a((String)object, "Warn", new l(this, n), new m(this));
                return;
            }
            this.a(n);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            this.a.a.setEnabled(true);
            this.a.b.setEnabled(true);
            this.a.a.a.a.a.setEnabled(a.a());
            return;
        }
    }

    private void a(int n2) {
        a a2 = this.a.a;
        Object object = (cc)a2.a.a.get(n2);
        Object object2 = a2.a.a(n2);
        object2 = object2 != null ? ((fo)object2).b : null;
        bb bb2 = this.a.a.a("", "", 5, true);
        bb2.a().setDefaultCloseOperation(0);
        bb2.a().setAlwaysOnTop(true);
        bb2.a().setVisible(false);
        object = new n(this, bb2, (cc)object);
        bb2.a().setText("Starting...");
        this.a = new p(this, a2, (cb)object, n2, (String)object2);
        this.a = new r(this, (cb)object);
        this.a.start();
        this.a.start();
    }

    static /* synthetic */ void a(i i2, int n) {
        i2.a(n);
    }
}
