import java.io.File;
import javax.swing.Icon;

/*
 * Duplicate member names detected
 */
public final class gg
implements at {
    public final String a;
    public final String b;
    public final int a;
    public volatile double a;
    public volatile boolean a;
    public byte[] a;
    private String c;
    protected File a;
    private int b;
    private String d;
    protected bn a = -1.0;
    private int c;
    private String e;

    public gg(String string, int n, String string2) {
        this.b = string;
        this.a = n;
        this.a = string2;
    }

    public final int a() {
        if (this.a != null) {
            return this.a.length;
        }
        if (this.a != null) {
            return this.b;
        }
        if (this.a != null) {
            return this.c;
        }
        return 0;
    }

    public final boolean a(byte[] byArray, String string) {
        boolean bl = false;
        if (!gg.a(this.a, byArray)) {
            this.a = byArray;
            bl = true;
        }
        if (!gg.a(this.c, string)) {
            this.c = string;
            bl = true;
        }
        return bl;
    }

    public final boolean a(File file, int n, String string) {
        boolean bl = false;
        if (!gg.a(this.a, file)) {
            this.a = file;
            bl = true;
        }
        if (this.b != n) {
            this.b = n;
            bl = true;
        }
        if (!gg.a(this.d, string)) {
            this.d = string;
            bl = true;
        }
        return bl;
    }

    private static boolean a(Object object, Object object2) {
        if (object == object2) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (object2 == null) {
            return false;
        }
        return object.equals(object2);
    }

    public final boolean a() {
        if (this.c == null || this.e == null) {
            return true;
        }
        return this.c.equals(this.e);
    }

    public final boolean b() {
        if (this.d == null || this.e == null) {
            return true;
        }
        return this.d.equals(this.e);
    }

    public final boolean a(bn bn2, int n, String string) {
        boolean bl = false;
        if (!gg.a(this.a, bn2)) {
            this.a = bn2;
            bl = true;
        }
        if (this.c != n) {
            this.c = n;
            bl = true;
        }
        if (!gg.a(this.e, string)) {
            this.e = string;
            bl = true;
        }
        return bl;
    }

    public final boolean c() {
        return this.a == null && this.a == null && this.a == null;
    }

    public final String toString() {
        return this.b;
    }

    public final boolean d() {
        return this.a != null || this.a != null;
    }

    public final Icon a() {
        if (!this.d()) {
            return bo.e();
        }
        return null;
    }
}
