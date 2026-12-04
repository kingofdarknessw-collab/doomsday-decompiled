import java.lang.reflect.Field;
import sun.misc.Unsafe;

/*
 * Duplicate member names detected
 */
public final class kp
implements ju {
    private static Unsafe a = kp.a();
    private ko a;
    private int a;
    private int b;
    private int c;

    public kp() {
        if (fy.f()) {
            this.a = new ks();
            this.a = 9;
            this.b = 10;
            this.c = 11;
            return;
        }
        if (fy.e()) {
            this.a = new kr();
            this.a = 192;
            this.b = 125;
            this.c = 91;
            return;
        }
        if (fy.d()) {
            this.a = new kq();
            this.a = 222;
            this.b = 226;
            this.c = 215;
            return;
        }
        throw new RuntimeException();
    }

    public final void a(long l, byte[] byArray, int n) {
        int n2 = 0;
        int n3 = 0;
        while (n3 < n) {
            a.putByte(l + (long)n2, byArray[n3]);
            ++n2;
            ++n3;
        }
    }

    private static Unsafe a() {
        try {
            Field field = Unsafe.class.getDeclaredField("theUnsafe");
            field.setAccessible(true);
            return (Unsafe)field.get(null);
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final long a(long l, int n, int n2) {
        return this.a.a(this.a, l, n, n2);
    }

    public final int a(long l, long l2, int n) {
        return (int)this.a.b(this.b, l, l2, n);
    }

    public final int a(long l, long l2) {
        return (int)this.a.b(this.c, l, l2);
    }

    public final long a(long l, long l2, long l3) {
        return this.a.a(l, l2, l3);
    }
}
