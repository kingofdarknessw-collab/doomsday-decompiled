import java.util.Iterator;
import javax.swing.SwingUtilities;

/*
 * Duplicate member names detected
 */
final class bu
extends cu {
    private final /* synthetic */ u a;
    private final /* synthetic */ Iterator a;
    private final /* synthetic */ cb a;
    private final /* synthetic */ boolean a;
    private final /* synthetic */ int a;
    private final /* synthetic */ String b;

    bu(u u2, Iterator iterator, cb cb2, boolean bl, int n, String string) {
        this.a = u2;
        this.a = iterator;
        this.a = cb2;
        this.a = bl;
        this.a = n;
        this.b = string;
    }

    public final void run() {
        block17: {
            Object object = this.a.a;
            try {
                fi.a();
                this.a.a = true;
                this.a = this.a.a();
                System.out.println();
                System.out.println();
                System.out.println();
                byte[] byArray = fi.a((a)object, this.a);
                if (byArray == null) {
                    return;
                }
                try {
                    object = ((a)object).a.j();
                    if (this.a) {
                        object = String.valueOf(object) + " --waitinjectmode";
                    }
                    if (((String)((Object)this.a)).equals("jvmti_agent")) {
                        if (fy.i()) {
                            char[] cArray = fj.b(this.a);
                            if (new String(cArray).trim().contains("-XX:+DisableAttach")) {
                                is.a(this.a, (String)object, this.a);
                            } else {
                                is.a(this.a, this.b, byArray, (String)object, null, this.a);
                            }
                        } else {
                            is.a(this.a, this.b, byArray, (String)object, null, this.a);
                        }
                        break block17;
                    }
                    if (((String)((Object)this.a)).equals("shellcode")) {
                        is.a(this.a, byArray, (String)object, this.a);
                        break block17;
                    }
                    if (((String)((Object)this.a)).equals("restart")) {
                        is.a(this.a, (String)object, this.a);
                        break block17;
                    }
                    if (((String)((Object)this.a)).equals("restart 2")) {
                        is.b(this.a, (String)object, this.a);
                        break block17;
                    }
                    throw new RuntimeException("Unknown injection " + (String)((Object)this.a));
                }
                catch (Exception exception) {
                    this.a.b(null, exception);
                    exception.printStackTrace();
                    return;
                }
            }
            finally {
                if (!this.a.hasNext()) {
                    this.a.a = false;
                    SwingUtilities.invokeLater(new bv(this.a));
                }
            }
        }
    }
}
