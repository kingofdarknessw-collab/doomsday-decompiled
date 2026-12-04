/*
 * Duplicate member names detected
 */
class id {
    private byte[] a;
    private int b;
    private int c;
    private int d;
    int a = new byte[65536];

    public final void a() {
        id id2 = this;
        this.a = 0;
        id2.c = 0;
        id2.b = 0;
    }

    public final void a(int n) {
        this.a[this.c++] = (byte)n;
        this.a[this.c++] = (byte)(n >> 8);
    }

    public final void a(byte[] byArray, int n, int n2) {
        System.arraycopy(byArray, n, this.a, this.c, n2);
        this.c += n2;
    }

    public final void b() {
        if (this.a > 0) {
            this.a[this.c++] = (byte)this.d;
            if (this.a > 8) {
                this.a[this.c++] = (byte)(this.d >>> 8);
            }
        }
        this.d = 0;
        this.a = 0;
    }

    public final void a(int n, int n2) {
        this.d |= n << this.a;
        this.a += n2;
        if (this.a >= 16) {
            this.a[this.c++] = (byte)this.d;
            this.a[this.c++] = (byte)(this.d >>> 8);
            this.d >>>= 16;
            this.a -= 16;
        }
    }

    public final void b(int n) {
        this.a[this.c++] = (byte)(n >> 8);
        this.a[this.c++] = (byte)n;
    }

    public final boolean a() {
        return this.c == 0;
    }

    public final int a(byte[] byArray, int n, int n2) {
        if (this.a >= 8) {
            this.a[this.c++] = (byte)this.d;
            this.d >>>= 8;
            this.a -= 8;
        }
        if (n2 > this.c - this.b) {
            n2 = this.c - this.b;
            System.arraycopy(this.a, this.b, byArray, n, n2);
            this.b = 0;
            this.c = 0;
        } else {
            System.arraycopy(this.a, this.b, byArray, n, n2);
            this.b += n2;
        }
        return n2;
    }
}
