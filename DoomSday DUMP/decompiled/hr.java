/*
 * Duplicate member names detected
 */
final class hr
implements hq {
    private int b;
    private short[] a;
    private short[] b;
    private int c;
    private int d;
    private boolean a;
    private int e;
    private int f;
    private int g;
    private byte[] a;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private byte[] b;
    private long a;
    private int m;
    private int n;
    private hv a;
    private hs a;
    private hm a;

    hr(hv hv2) {
        this.a = hv2;
        this.a = new hs(hv2);
        this.a = new hm();
        this.a = new byte[65536];
        this.a = new short[32768];
        this.b = new short[32768];
        hr hr2 = this;
        hr2.f = 1;
        hr2.e = 1;
    }

    public final void a() {
        this.a.a();
        this.a.a();
        hr hr2 = this;
        hr2.f = 1;
        hr2.e = 1;
        this.g = 0;
        this.a = 0L;
        this.a = false;
        this.d = 2;
        int n = 0;
        while (n < 32768) {
            this.a[n] = 0;
            ++n;
        }
        n = 0;
        while (n < 32768) {
            this.b[n] = 0;
            ++n;
        }
    }

    public final void b() {
        this.a.a();
    }

    public final int a() {
        return (int)this.a.a();
    }

    public final void a(int n) {
        this.k = hq.a[n];
        this.i = hq.b[n];
        this.j = hq.c[n];
        this.h = hq.d[n];
        if (hq.e[n] != this.l) {
            switch (this.l) {
                case 0: {
                    if (this.f > this.e) {
                        this.a.a(this.a, this.e, this.f - this.e, false);
                        this.e = this.f;
                    }
                    this.c();
                    break;
                }
                case 1: {
                    if (this.f <= this.e) break;
                    this.a.b(this.a, this.e, this.f - this.e, false);
                    this.e = this.f;
                    break;
                }
                case 2: {
                    if (this.a) {
                        this.a.a(this.a[this.f - 1] & 0xFF);
                    }
                    if (this.f > this.e) {
                        this.a.b(this.a, this.e, this.f - this.e, false);
                        this.e = this.f;
                    }
                    this.a = false;
                    this.d = 2;
                }
            }
            this.l = e[n];
        }
    }

    private void c() {
        this.b = this.a[this.f] << 5 ^ this.a[this.f + 1];
    }

    private int b() {
        short s;
        int n = (this.b << 5 ^ this.a[this.f + 2]) & Short.MAX_VALUE;
        this.b[this.f & Short.MAX_VALUE] = s = this.a[n];
        this.a[n] = (short)this.f;
        this.b = n;
        return s & 0xFFFF;
    }

    private void d() {
        int n;
        System.arraycopy(this.a, 32768, this.a, 0, 32768);
        this.c -= 32768;
        this.f -= 32768;
        this.e -= 32768;
        int n2 = 0;
        while (n2 < 32768) {
            n = this.a[n2] & 0xFFFF;
            this.a[n2] = n >= 32768 ? (short)(n - 32768) : (short)0;
            ++n2;
        }
        n2 = 0;
        while (n2 < 32768) {
            n = this.b[n2] & 0xFFFF;
            this.b[n2] = n >= 32768 ? (short)(n - 32768) : (short)0;
            ++n2;
        }
    }

    private boolean a(int n) {
        int n2 = this.h;
        int n3 = this.j;
        short[] sArray = this.b;
        int n4 = this.f;
        int n5 = this.f + this.d;
        int n6 = Math.max(this.d, 2);
        int n7 = Math.max(this.f - 32506, 0);
        int n8 = n4 + 258 - 1;
        byte by = this.a[n5 - 1];
        byte by2 = this.a[n5];
        if (n6 >= this.k) {
            n2 >>= 2;
        }
        if (n3 > this.g) {
            n3 = this.g;
        }
        do {
            if (this.a[n + n6] != by2 || this.a[n + n6 - 1] != by || this.a[n] != this.a[n4] || this.a[n + 1] != this.a[n4 + 1]) continue;
            int n9 = n + 2;
            n4 += 2;
            while (this.a[++n4] == this.a[++n9] && this.a[++n4] == this.a[++n9] && this.a[++n4] == this.a[++n9] && this.a[++n4] == this.a[++n9] && this.a[++n4] == this.a[++n9] && this.a[++n4] == this.a[++n9] && this.a[++n4] == this.a[++n9] && this.a[++n4] == this.a[++n9] && n4 < n8) {
            }
            if (n4 > n5) {
                this.c = n;
                n5 = n4;
                n6 = n4 - this.f;
                if (n6 >= n3) break;
                by = this.a[n5 - 1];
                by2 = this.a[n5];
            }
            n4 = this.f;
        } while ((n = sArray[n & Short.MAX_VALUE] & 0xFFFF) > n7 && --n2 != 0);
        this.d = Math.min(n6, this.g);
        return this.d >= 3;
    }

    /*
     * Unable to fully structure code
     */
    public final boolean a(boolean var1_1, boolean var2_2) {
        do {
            var3_4 = this;
            if (var3_4.f >= 65274) {
                var3_4.d();
            }
            while (var3_4.g < 262 && var3_4.m < var3_4.n) {
                var4_9 = 65536 - var3_4.g - var3_4.f;
                if (var4_9 > var3_4.n - var3_4.m) {
                    var4_9 = var3_4.n - var3_4.m;
                }
                System.arraycopy(var3_4.b, var3_4.m, var3_4.a, var3_4.f + var3_4.g, var4_9);
                var3_4.a.a(var3_4.b, var3_4.m, var4_9);
                var3_4.m += var4_9;
                var3_4.a += (long)var4_9;
                var3_4.g += var4_9;
            }
            if (var3_4.g >= 3) {
                var3_4.c();
            }
            var3_5 = var1_1 != false && this.m == this.n ? 1 : 0;
            switch (this.l) {
                case 0: {
                    var5_10 = var2_2;
                    var4_9 = var3_5;
                    var3_6 = this;
                    if (var4_9 == 0 && var3_6.g == 0) {
                        v0 = false;
                    } else {
                        var3_6.f += var3_6.g;
                        var3_6.g = 0;
                        var6_11 = var3_6.f - var3_6.e;
                        if (var6_11 >= hq.a || var3_6.e < 32768 && var6_11 >= 32506 || var4_9 != 0) {
                            var7_12 = (int)var5_10;
                            if (var6_11 > hq.a) {
                                var6_11 = hq.a;
                                var7_12 = 0;
                            }
                            var3_6.a.a(var3_6.a, var3_6.e, var6_11, (boolean)var7_12);
                            var3_6.e += var6_11;
                            v0 = var7_12 == 0;
                        } else {
                            v0 = true;
                        }
                    }
                    var3_3 = v0;
                    break;
                }
                case 1: {
                    var5_10 = var2_2;
                    var4_9 = var3_5;
                    var3_7 = this;
                    if (var3_7.g >= 262 || var4_9 != 0) ** GOTO lbl83
                    v1 = false;
                    ** GOTO lbl85
lbl-1000:
                    // 1 sources

                    {
                        if (var3_7.g == 0) {
                            var3_7.a.b(var3_7.a, var3_7.e, var3_7.f - var3_7.e, var5_10);
                            var3_7.e = var3_7.f;
                            v1 = false;
                        } else {
                            if (var3_7.f > 65274) {
                                var3_7.d();
                            }
                            if (var3_7.g >= 3 && (var6_11 = var3_7.b()) != 0 && var3_7.f - var6_11 <= 32506 && var3_7.a(var6_11)) {
                                var7_12 = (int)var3_7.a.a(var3_7.f - var3_7.c, var3_7.d);
                                var3_7.g -= var3_7.d;
                                if (var3_7.d <= var3_7.i && var3_7.g >= 3) {
                                    while (--var3_7.d > 0) {
                                        ++var3_7.f;
                                        var3_7.b();
                                    }
                                    ++var3_7.f;
                                } else {
                                    var3_7.f += var3_7.d;
                                    if (var3_7.g >= 2) {
                                        var3_7.c();
                                    }
                                }
                                var3_7.d = 2;
                                if (var7_12 == 0) {
                                    continue;
                                }
                            } else {
                                var3_7.a.a(var3_7.a[var3_7.f] & 255);
                                ++var3_7.f;
                                --var3_7.g;
                            }
                            if (!var3_7.a.a()) continue;
                            var7_12 = var5_10 != false && var3_7.g == 0 ? 1 : 0;
                            var3_7.a.b(var3_7.a, var3_7.e, var3_7.f - var3_7.e, (boolean)var7_12);
                            var3_7.e = var3_7.f;
                            v1 = var7_12 == 0;
                        }
                        ** GOTO lbl85
lbl83:
                        // 3 sources

                        ** while (var3_7.g >= 262 || var4_9 != 0)
                    }
lbl84:
                    // 1 sources

                    v1 = true;
lbl85:
                    // 4 sources

                    var3_3 = v1;
                    break;
                }
                case 2: {
                    var5_10 = var2_2;
                    var4_9 = var3_5;
                    var3_8 = this;
                    if (var3_8.g >= 262 || var4_9 != 0) ** GOTO lbl140
                    v2 = false;
                    ** GOTO lbl142
lbl-1000:
                    // 1 sources

                    {
                        if (var3_8.g == 0) {
                            if (var3_8.a) {
                                var3_8.a.a(var3_8.a[var3_8.f - 1] & 255);
                            }
                            var3_8.a = false;
                            var3_8.a.b(var3_8.a, var3_8.e, var3_8.f - var3_8.e, var5_10);
                            var3_8.e = var3_8.f;
                            v2 = false;
                        } else {
                            if (var3_8.f >= 65274) {
                                var3_8.d();
                            }
                            var6_11 = var3_8.c;
                            var7_12 = var3_8.d;
                            if (var3_8.g >= 3 && (var8_13 = var3_8.b()) != 0 && var3_8.f - var8_13 <= 32506 && var3_8.a(var8_13) && var3_8.d <= 5 && var3_8.d == 3 && var3_8.f - var3_8.c > 4096) {
                                var3_8.d = 2;
                            }
                            if (var7_12 >= 3 && var3_8.d <= var7_12) {
                                var3_8.a.a(var3_8.f - 1 - var6_11, var7_12);
                                var7_12 -= 2;
                                do {
                                    ++var3_8.f;
                                    --var3_8.g;
                                    if (var3_8.g < 3) continue;
                                    var3_8.b();
                                } while (--var7_12 > 0);
                                ++var3_8.f;
                                --var3_8.g;
                                var3_8.a = false;
                                var3_8.d = 2;
                            } else {
                                if (var3_8.a) {
                                    var3_8.a.a(var3_8.a[var3_8.f - 1] & 255);
                                }
                                var3_8.a = true;
                                ++var3_8.f;
                                --var3_8.g;
                            }
                            if (!var3_8.a.a()) continue;
                            var8_13 = var3_8.f - var3_8.e;
                            if (var3_8.a) {
                                --var8_13;
                            }
                            var4_9 = var5_10 != false && var3_8.g == 0 && var3_8.a == false ? 1 : 0;
                            var3_8.a.b(var3_8.a, var3_8.e, var8_13, (boolean)var4_9);
                            var3_8.e += var8_13;
                            v2 = var4_9 == 0;
                        }
                        ** GOTO lbl142
lbl140:
                        // 2 sources

                        ** while (var3_8.g >= 262 || var4_9 != 0)
                    }
lbl141:
                    // 1 sources

                    v2 = true;
lbl142:
                    // 4 sources

                    var3_3 = v2;
                    break;
                }
                default: {
                    throw new Error();
                }
            }
        } while (this.a.a() && var3_3);
        return var3_3;
    }

    public final void a(byte[] byArray, int n, int n2) {
        if (this.m < this.n) {
            throw new IllegalStateException("Old input was not completely processed");
        }
        n2 = n + n2;
        if (n < 0 || n > n2 || n2 > byArray.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.b = byArray;
        this.m = n;
        this.n = n2;
    }

    public final boolean a() {
        return this.n == this.m;
    }
}
