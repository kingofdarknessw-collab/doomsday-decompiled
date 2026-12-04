import javax.swing.SwingUtilities;

/*
 * Duplicate member names detected
 */
final class p
extends cu {
    private /* synthetic */ i a;
    private final /* synthetic */ a a;
    private final /* synthetic */ cb a;
    private final /* synthetic */ int a;
    private final /* synthetic */ String b;

    p(i i2, a a2, cb cb2, int n, String string) {
        this.a = i2;
        this.a = a2;
        this.a = cb2;
        this.a = n;
        this.b = string;
    }

    public final void run() {
        block11: {
            try {
                fi.a();
                this.a.a.a = true;
                this.a = this.a.a.a();
                byte[] byArray = fi.a(this.a, this.a);
                if (byArray == null) {
                    return;
                }
                try {
                    String string = this.a.a.j();
                    if (((String)((Object)this.a)).equals("jvmti_agent")) {
                        is.a(this.a, this.b, byArray, string, null, this.a);
                        break block11;
                    }
                    if (((String)((Object)this.a)).equals("shellcode")) {
                        is.a(this.a, byArray, string, this.a);
                        break block11;
                    }
                    if (((String)((Object)this.a)).equals("restart")) {
                        string = String.valueOf(string) + " --doomsdayversion=" + hi.a(this.a.a.g());
                        is.a(this.a, string, this.a);
                        break block11;
                    }
                    if (((String)((Object)this.a)).equals("restart 2")) {
                        string = String.valueOf(string) + " --doomsdayversion=" + hi.a(this.a.a.g());
                        is.b(this.a, string, this.a);
                        break block11;
                    }
                    throw new RuntimeException("Unknown injection " + (String)((Object)this.a));
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return;
                }
            }
            finally {
                this.a.a.a = false;
                SwingUtilities.invokeLater(new q(this));
            }
        }
    }

    static /* synthetic */ i a(p p2) {
        return p2.a;
    }
}
