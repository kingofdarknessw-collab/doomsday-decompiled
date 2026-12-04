/*
 * Duplicate member names detected
 */
final class ic {
    private byte[] a;
    private int a = 0;
    private int b = 0;

    ic() {
    }

    public final void a(int n) {
        if (this.b++ == 32768) {
            throw new IllegalStateException("Window full");
        }
        this.a[this.a++] = (byte)n;
        this.a &= Short.MAX_VALUE;
    }

    private void b(int n, int n2) {
        while (n2-- > 0) {
            this.a[this.a++] = this.a[n++];
            this.a &= Short.MAX_VALUE;
            n &= Short.MAX_VALUE;
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void a(int var1_1, int var2_2) {
        block2: {
            if ((this.b += var1_1) > 32768) {
                throw new IllegalStateException("Window full");
            }
            var3_3 = this.a - var2_2 & 32767;
            var4_4 = 32768 - var1_1;
            if (var3_3 > var4_4 || this.a >= var4_4) break block2;
            if (var1_1 > var2_2) ** GOTO lbl11
            System.arraycopy(this.a, var3_3, this.a, this.a, var1_1);
            this.a += var1_1;
            return;
lbl-1000:
            // 1 sources

            {
                this.a[this.a++] = this.a[var3_3++];
lbl11:
                // 2 sources

                ** while (var1_1-- > 0)
            }
lbl12:
            // 1 sources

            return;
        }
        this.b(var3_3, var1_1);
    }

    public final int a(ie ie2, int n) {
        int n2;
        int n3;
        if ((n = Math.min(Math.min(n, 32768 - this.b), ie2.b())) > (n3 = 32768 - this.a)) {
            n2 = ie2.a(this.a, this.a, n3);
            if (n2 == n3) {
                n2 += ie2.a(this.a, 0, n - n3);
            }
        } else {
            n2 = ie2.a(this.a, this.a, n);
        }
        this.a = this.a + n2 & Short.MAX_VALUE;
        this.b += n2;
        return n2;
    }

    public final int a() {
        return 32768 - this.b;
    }

    public final int b() {
        return this.b;
    }

    public final int a(byte[] byArray, int n, int n2) {
        int n3 = this.a;
        if (n2 > this.b) {
            n2 = this.b;
        } else {
            n3 = this.a - this.b + n2 & Short.MAX_VALUE;
        }
        int n4 = n2;
        int n5 = n2 - n3;
        if (n5 > 0) {
            System.arraycopy(this.a, 32768 - n5, byArray, n, n5);
            n += n5;
            n2 = n3;
        }
        System.arraycopy(this.a, n3 - n2, byArray, n, n2);
        this.b -= n4;
        if (this.b < 0) {
            throw new IllegalStateException();
        }
        return n4;
    }

    public final void a() {
        ic ic2 = this;
        ic2.a = 0;
        ic2.b = 0;
    }
}
