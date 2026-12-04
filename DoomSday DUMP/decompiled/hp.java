/*
 * Duplicate member names detected
 */
public final class hp {
    private int a;
    private boolean a;
    private int b;
    private long a;
    private hv a;
    private hr a = new hr(this.a);

    public hp() {
        this(false);
    }

    public hp(boolean bl) {
        this.a = bl;
        this.a(6);
        this.a();
    }

    public final void a() {
        this.b = this.a ? 16 : 0;
        this.a = 0L;
        this.a.a();
        this.a.a();
    }

    public final int a() {
        return (int)this.a;
    }

    protected final void finalize() {
    }

    final void b() {
        this.b |= 4;
    }

    public final void c() {
        this.b |= 0xC;
    }

    public final boolean a() {
        return this.b == 30 && this.a.a();
    }

    public final boolean b() {
        return this.a.a();
    }

    public final void a(byte[] byArray, int n, int n2) {
        if ((this.b & 8) != 0) {
            throw new IllegalStateException("finish()/end() already called");
        }
        this.a.a(byArray, n, n2);
    }

    public final void a(int n) {
        if (n == -1) {
            n = 6;
        } else if (n < 0 || n > 9) {
            throw new IllegalArgumentException();
        }
        if (this.a != n) {
            this.a = n;
            this.a.a(n);
        }
    }

    public final int a(byte[] byArray, int n, int n2) {
        int n3;
        int n4 = n2;
        if (this.b == 127) {
            throw new IllegalStateException("Deflater closed");
        }
        if (this.b < 16) {
            n3 = this.a - 1 >> 1;
            if (n3 < 0 || n3 > 3) {
                n3 = 3;
            }
            n3 = 0x7800 | n3 << 6;
            if ((this.b & 1) != 0) {
                n3 |= 0x20;
            }
            n3 += 31 - n3 % 31;
            this.a.b(n3);
            if ((this.b & 1) != 0) {
                n3 = this.a.a();
                this.a.b();
                this.a.b(n3 >> 16);
                this.a.b(n3 & 0xFFFF);
            }
            this.b = 0x10 | this.b & 0xC;
        }
        while (true) {
            n3 = this.a.a(byArray, n, n2);
            n += n3;
            this.a += (long)n3;
            if ((n2 -= n3) == 0 || this.b == 30) break;
            if (this.a.a((this.b & 4) != 0, (this.b & 8) != 0)) continue;
            if (this.b == 16) {
                return n4 - n2;
            }
            if (this.b == 20) {
                if (this.a != 0) {
                    n3 = 8 + (-this.a.a & 7);
                    while (n3 > 0) {
                        this.a.a(2, 10);
                        n3 -= 10;
                    }
                }
                this.b = 16;
                continue;
            }
            if (this.b != 28) continue;
            this.a.b();
            if (!this.a) {
                n3 = this.a.a();
                this.a.b(n3 >> 16);
                this.a.b(n3 & 0xFFFF);
            }
            this.b = 30;
        }
        return n4 - n2;
    }
}
