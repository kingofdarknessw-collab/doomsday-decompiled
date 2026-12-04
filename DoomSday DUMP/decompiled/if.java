import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/*
 * Duplicate member names detected
 */
public final class if {
    private static Calendar a;
    private String a;
    private int c;
    private long a;
    private int d;
    private int e;
    private short a;
    private short b;
    private byte[] a;
    private String b;
    int a = null;
    int b = null;

    public if(String string) {
        int n = string.length();
        if (n > 65535) {
            throw new IllegalArgumentException("name length is ".concat(String.valueOf(n)));
        }
        this.a = string;
    }

    final void a(int n) {
        this.e = n;
        this.a = (short)(this.a | 8);
    }

    final int a() {
        if ((this.a & 8) == 0) {
            return 0;
        }
        return this.e;
    }

    public final String a() {
        return this.a;
    }

    public final void a() {
        Calendar calendar;
        Calendar calendar2 = calendar = if.b();
        synchronized (calendar) {
            Date date = new Date(1454328000000L);
            calendar.setTime(date);
            this.e = (calendar.get(1) - 1980 & 0x7F) << 25 | calendar.get(2) + 1 << 21 | calendar.get(5) << 16 | calendar.get(11) << 11 | calendar.get(12) << 5 | calendar.get(13) >> 1;
            // ** MonitorExit[var2_2] (shouldn't be in output)
            this.a = (short)(this.a | 8);
            return;
        }
    }

    public final void a(long l) {
        Calendar calendar;
        Calendar calendar2 = calendar = if.a();
        synchronized (calendar) {
            Date date = new Date(l);
            calendar.setTime(date);
            this.e = (calendar.get(1) - 1980 & 0x7F) << 25 | calendar.get(2) + 1 << 21 | calendar.get(5) << 16 | calendar.get(11) << 11 | calendar.get(12) << 5 | calendar.get(13) >> 1;
            // ** MonitorExit[var4_4] (shouldn't be in output)
            this.a = (short)(this.a | 8);
            return;
        }
    }

    public final long a() {
        int n;
        int n2;
        int n3;
        if if_ = this;
        if ((if_.a & 0x10) == 0) {
            if (if_.a == null) {
                if_.a = (short)(if_.a | 0x10);
            } else {
                try {
                    n3 = 0;
                    while (n3 < if_.a.length) {
                        n2 = if_.a[n3++] & 0xFF | (if_.a[n3++] & 0xFF) << 8;
                        n = if_.a[n3++] & 0xFF | (if_.a[n3++] & 0xFF) << 8;
                        if (n2 == 21589 && (if_.a[n3] & 1) != 0) {
                            long l = if_.a[n3 + 1] & 0xFF | (if_.a[n3 + 2] & 0xFF) << 8 | (if_.a[n3 + 3] & 0xFF) << 16 | (if_.a[n3 + 4] & 0xFF) << 24;
                            if_.a(l * 1000L);
                        }
                        n3 += n;
                    }
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {}
                if_.a = (short)(if_.a | 0x10);
            }
        }
        if ((this.a & 8) == 0) {
            return -1L;
        }
        int n4 = 2 * (this.e & 0x1F);
        n3 = this.e >> 5 & 0x3F;
        n2 = this.e >> 11 & 0x1F;
        n = this.e >> 16 & 0x1F;
        int n5 = (this.e >> 21 & 0xF) - 1;
        int n6 = (this.e >> 25 & 0x7F) + 1980;
        try {
            Calendar calendar = a = if.a();
            synchronized (a) {
                a.set(1, n6);
                a.set(2, n5);
                a.set(5, n);
                a.set(11, n2);
                a.set(12, n3);
                a.set(13, n4);
                // ** MonitorExit[var7_9] (shouldn't be in output)
                return a.getTime().getTime();
            }
        }
        catch (RuntimeException runtimeException) {
            this.a = (short)(this.a & 0xFFFFFFF7);
            return -1L;
        }
    }

    private static synchronized Calendar a() {
        if (a == null) {
            a = Calendar.getInstance();
        }
        return a;
    }

    private static synchronized Calendar b() {
        if (a == null) {
            a = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        }
        return a;
    }

    public final void b(long l) {
        if ((l & 0xFFFFFFFF00000000L) != 0L) {
            throw new IllegalArgumentException();
        }
        this.c = (int)l;
        this.a = (short)(this.a | 1);
    }

    public final long b() {
        if ((this.a & 1) != 0) {
            return (long)this.c & 0xFFFFFFFFL;
        }
        return -1L;
    }

    public final void c(long l) {
        this.a = l;
    }

    public final long c() {
        return this.a;
    }

    public final void d(long l) {
        if ((l & 0xFFFFFFFF00000000L) != 0L) {
            throw new IllegalArgumentException();
        }
        this.d = (int)l;
        this.a = (short)(this.a | 4);
    }

    public final long d() {
        if ((this.a & 4) != 0) {
            return (long)this.d & 0xFFFFFFFFL;
        }
        return -1L;
    }

    public final void b(int n) {
        if (n != 0 && n != 8) {
            throw new IllegalArgumentException();
        }
        this.b = (short)n;
    }

    public final int b() {
        return this.b;
    }

    public final void a(byte[] byArray) {
        if (byArray.length > 65535) {
            throw new IllegalArgumentException();
        }
        this.a = byArray;
    }

    public final byte[] a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String toString() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
