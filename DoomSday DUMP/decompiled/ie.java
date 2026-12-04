/*
 * Duplicate member names detected
 */
final class ie {
    private byte[] a;
    private int a = 0;
    private int b = 0;
    private int c = 0;
    private int d = 0;

    public final int a(int n) {
        if (this.d < n) {
            if (this.a == this.b) {
                return -1;
            }
            this.c |= (this.a[this.a++] & 0xFF | (this.a[this.a++] & 0xFF) << 8) << this.d;
            this.d += 16;
        }
        return this.c & (1 << n) - 1;
    }

    public final void a(int n) {
        this.c >>>= n;
        this.d -= n;
    }

    public final int a() {
        return this.d;
    }

    public final int b() {
        return this.b - this.a + (this.d >> 3);
    }

    public final void a() {
        this.c >>= this.d & 7;
        this.d &= 0xFFFFFFF8;
    }

    public final boolean a() {
        return this.a == this.b;
    }

    public final int a(byte[] byArray, int n, int n2) {
        if (n2 < 0) {
            throw new IllegalArgumentException("length negative");
        }
        if ((this.d & 7) != 0) {
            throw new IllegalStateException("Bit buffer is not aligned!");
        }
        int n3 = 0;
        while (this.d > 0 && n2 > 0) {
            byArray[n++] = (byte)this.c;
            this.c >>>= 8;
            this.d -= 8;
            --n2;
            ++n3;
        }
        if (n2 == 0) {
            return n3;
        }
        int n4 = this.b - this.a;
        if (n2 > n4) {
            n2 = n4;
        }
        System.arraycopy(this.a, this.a, byArray, n, n2);
        this.a += n2;
        if ((this.a - this.b & 1) != 0) {
            this.c = this.a[this.a++] & 0xFF;
            this.d = 8;
        }
        return n3 + n2;
    }

    public final void b() {
        ie ie2 = this;
        ie ie3 = this;
        ie3.d = 0;
        ie3.c = 0;
        ie2.b = 0;
        ie2.a = 0;
    }

    public final void a(byte[] byArray, int n, int n2) {
        if (this.a < this.b) {
            throw new IllegalStateException("Old input was not completely processed");
        }
        int n3 = n2;
        if (n3 < 0 || n3 > byArray.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if ((n2 & 1) != 0) {
            ++n;
            this.c |= (byArray[0] & 0xFF) << this.d;
            this.d += 8;
        }
        this.a = byArray;
        this.a = n;
        this.b = n3;
    }
}
