/*
 * Duplicate member names detected
 */
final class hs {
    private static final int[] a;
    hv a;
    private ht a;
    private ht b;
    private ht c;
    private short[] a;
    private byte[] a;
    private int a;
    private int b;
    private static short[] b;
    private static byte[] b;
    private static short[] c;
    private static byte[] c;

    static {
        int[] nArray = new int[19];
        nArray[0] = 16;
        nArray[1] = 17;
        nArray[2] = 18;
        nArray[4] = 8;
        nArray[5] = 7;
        nArray[6] = 9;
        nArray[7] = 6;
        nArray[8] = 10;
        nArray[9] = 5;
        nArray[10] = 11;
        nArray[11] = 4;
        nArray[12] = 12;
        nArray[13] = 3;
        nArray[14] = 13;
        nArray[15] = 2;
        nArray[16] = 14;
        nArray[17] = 1;
        nArray[18] = 15;
        a = nArray;
        b = new short[286];
        b = new byte[286];
        int n = 0;
        while (n < 144) {
            int n2 = n;
            hs.b[n2] = hs.a(n2 + 48 << 8);
            hs.b[n++] = 8;
        }
        while (n < 256) {
            int n3 = n;
            hs.b[n3] = hs.a(n3 + 256 << 7);
            hs.b[n++] = 9;
        }
        while (n < 280) {
            int n4 = n;
            hs.b[n4] = hs.a(n4 + -256 << 9);
            hs.b[n++] = 7;
        }
        while (n < 286) {
            int n5 = n;
            hs.b[n5] = hs.a(n5 + -88 << 8);
            hs.b[n++] = 8;
        }
        c = new short[30];
        c = new byte[30];
        n = 0;
        while (n < 30) {
            int n6 = n;
            hs.c[n6] = hs.a(n6 << 11);
            hs.c[n] = 5;
            ++n;
        }
    }

    static short a(int n) {
        return (short)("\u0000\b\u0004\f\u0002\n\u0006\u000e\u0001\t\u0005\r\u0003\u000b\u0007\u000f".charAt(n & 0xF) << 12 | "\u0000\b\u0004\f\u0002\n\u0006\u000e\u0001\t\u0005\r\u0003\u000b\u0007\u000f".charAt(n >> 4 & 0xF) << 8 | "\u0000\b\u0004\f\u0002\n\u0006\u000e\u0001\t\u0005\r\u0003\u000b\u0007\u000f".charAt(n >> 8 & 0xF) << 4 | "\u0000\b\u0004\f\u0002\n\u0006\u000e\u0001\t\u0005\r\u0003\u000b\u0007\u000f".charAt(n >> 12));
    }

    public hs(hv hv2) {
        this.a = hv2;
        this.a = new ht(this, 286, 257, 15);
        this.b = new ht(this, 30, 1, 15);
        this.c = new ht(this, 19, 4, 7);
        this.a = new short[16384];
        this.a = new byte[16384];
    }

    public final void a() {
        this.a = 0;
        this.b = 0;
        this.a.a();
        this.b.a();
        this.c.a();
    }

    private static int a(int n) {
        if (n == 255) {
            return 285;
        }
        int n2 = 257;
        while (n >= 8) {
            n2 += 4;
            n >>= 1;
        }
        return n2 + n;
    }

    private static int b(int n) {
        int n2 = 0;
        while (n >= 4) {
            n2 += 2;
            n >>= 1;
        }
        return n2 + n;
    }

    private void b() {
        int n = 0;
        while (n < this.a) {
            int n2 = this.a[n] & 0xFF;
            int n3 = this.a[n];
            int n4 = n3;
            --n4;
            if (n3 != 0) {
                int n5 = hs.a(n2);
                this.a.a(n5);
                n5 = (n5 - 261) / 4;
                if (n5 > 0 && n5 <= 5) {
                    this.a.a(n2 & (1 << n5) - 1, n5);
                }
                n2 = hs.b(n4);
                this.b.a(n2);
                n5 = n2 / 2 - 1;
                if (n5 > 0) {
                    this.a.a(n4 & (1 << n5) - 1, n5);
                }
            } else {
                this.a.a(n2);
            }
            ++n;
        }
        this.a.a(256);
    }

    public final void a(byte[] byArray, int n, int n2, boolean bl) {
        this.a.a(0 + (bl ? 1 : 0), 3);
        this.a.b();
        this.a.a(n2);
        this.a.a(~n2);
        this.a.a(byArray, n, n2);
        this.a();
    }

    public final void b(byte[] object, int n, int n2, boolean bl) {
        this.a.a[256] = (short)(this.a.a[256] + 1);
        this.a.c();
        this.b.c();
        this.a.a(this.c);
        this.b.a(this.c);
        this.c.c();
        int n3 = 4;
        int n4 = 18;
        while (n4 > n3) {
            if (this.c.a[a[n4]] > 0) {
                n3 = n4 + 1;
            }
            --n4;
        }
        n4 = 14 + n3 * 3 + this.c.a() + this.a.a() + this.b.a() + this.b;
        int n5 = this.b;
        int n6 = 0;
        while (n6 < 286) {
            n5 += this.a.a[n6] * b[n6];
            ++n6;
        }
        n6 = 0;
        while (n6 < 30) {
            n5 += this.b.a[n6] * c[n6];
            ++n6;
        }
        if (n4 >= n5) {
            n4 = n5;
        }
        if (n >= 0 && n2 + 4 < n4 >> 3) {
            this.a((byte[])object, n, n2, bl);
            return;
        }
        if (n4 == n5) {
            this.a.a(2 + (bl ? 1 : 0), 3);
            this.a.a(b, b);
            this.b.a(c, c);
            this.b();
            this.a();
            return;
        }
        this.a.a(4 + (bl ? 1 : 0), 3);
        hs hs2 = this;
        n = n3;
        object = hs2;
        hs2.c.b();
        object.a.b();
        object.b.b();
        object.a.a(object.a.a - 257, 5);
        object.a.a(object.b.a - 1, 5);
        object.a.a(n - 4, 4);
        n2 = 0;
        while (n2 < n) {
            object.a.a(object.c.a[a[n2]], 3);
            ++n2;
        }
        object.a.b(object.c);
        object.b.b(object.c);
        this.b();
        this.a();
    }

    public final boolean a() {
        return this.a == 16384;
    }

    public final boolean a(int n) {
        this.a[this.a] = 0;
        this.a[this.a++] = (byte)n;
        int n2 = n;
        this.a.a[n2] = (short)(this.a.a[n2] + 1);
        return this.a == 16384;
    }

    public final boolean a(int n, int n2) {
        this.a[this.a] = (short)n;
        this.a[this.a++] = (byte)(n2 - 3);
        int n3 = n2 = hs.a(n2 - 3);
        this.a.a[n3] = (short)(this.a.a[n3] + 1);
        if (n2 >= 265 && n2 < 285) {
            this.b += (n2 - 261) / 4;
        }
        int n4 = n = hs.b(n - 1);
        this.b.a[n4] = (short)(this.b.a[n4] + 1);
        if (n >= 4) {
            this.b += n / 2 - 1;
        }
        return this.a == 16384;
    }
}
