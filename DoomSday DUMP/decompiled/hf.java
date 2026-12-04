/*
 * Duplicate member names detected
 */
final class hf
extends Thread {
    private /* synthetic */ he a;
    private final /* synthetic */ gg a;

    hf(he he2, gg gg2) {
        this.a = he2;
        this.a = gg2;
    }

    public final void run() {
        if (he.a((he)this.a).a.a.d()) {
            try {
                gi.b(this.a);
                return;
            }
            catch (Exception exception) {
                this.a.a = -1.0;
                exception.printStackTrace();
                return;
            }
        }
        try {
            gi.a(this.a);
            if (he.a((he)this.a).a.a.d()) {
                a.a.a.a(this.a.a, this.a.a);
                return;
            }
        }
        catch (Exception exception) {
            this.a.a = -1.0;
            exception.printStackTrace();
        }
    }
}
