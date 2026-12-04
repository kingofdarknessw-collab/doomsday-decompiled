/*
 * Duplicate member names detected
 */
public final class hy {
    private static final int[] a = new int[]{3, 4, 5, 6, 7, 8, 9, 10, 11, 13, 15, 17, 19, 23, 27, 31, 35, 43, 51, 59, 67, 83, 99, 115, 131, 163, 195, 227, 258};
    private static final int[] b;
    private static final int[] c;
    private static final int[] d;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private boolean a;
    private long a;
    private long b;
    private boolean b;
    private ie a;
    private ic a;
    private hz a;
    private ia a;
    private ia b;
    private hm a;

    static {
        int[] nArray = new int[29];
        nArray[8] = 1;
        nArray[9] = 1;
        nArray[10] = 1;
        nArray[11] = 1;
        nArray[12] = 2;
        nArray[13] = 2;
        nArray[14] = 2;
        nArray[15] = 2;
        nArray[16] = 3;
        nArray[17] = 3;
        nArray[18] = 3;
        nArray[19] = 3;
        nArray[20] = 4;
        nArray[21] = 4;
        nArray[22] = 4;
        nArray[23] = 4;
        nArray[24] = 5;
        nArray[25] = 5;
        nArray[26] = 5;
        nArray[27] = 5;
        b = nArray;
        c = new int[]{1, 2, 3, 4, 5, 7, 9, 13, 17, 25, 33, 49, 65, 97, 129, 193, 257, 385, 513, 769, 1025, 1537, 2049, 3073, 4097, 6145, 8193, 12289, 16385, 24577};
        int[] nArray2 = new int[30];
        nArray2[4] = 1;
        nArray2[5] = 1;
        nArray2[6] = 2;
        nArray2[7] = 2;
        nArray2[8] = 3;
        nArray2[9] = 3;
        nArray2[10] = 4;
        nArray2[11] = 4;
        nArray2[12] = 5;
        nArray2[13] = 5;
        nArray2[14] = 6;
        nArray2[15] = 6;
        nArray2[16] = 7;
        nArray2[17] = 7;
        nArray2[18] = 8;
        nArray2[19] = 8;
        nArray2[20] = 9;
        nArray2[21] = 9;
        nArray2[22] = 10;
        nArray2[23] = 10;
        nArray2[24] = 11;
        nArray2[25] = 11;
        nArray2[26] = 12;
        nArray2[27] = 12;
        nArray2[28] = 13;
        nArray2[29] = 13;
        d = nArray2;
    }

    public hy() {
        this(false);
    }

    public hy(boolean bl) {
        this.b = bl;
        this.a = new hm();
        this.a = new ie();
        this.a = new ic();
        this.a = bl ? 2 : 0;
    }

    protected final void finalize() {
    }

    public final boolean a() {
        return this.a == 12 && this.a.b() == 0;
    }

    public final int a() {
        return this.a.b();
    }

    public final int b() {
        return (int)(this.b - (long)this.a.b());
    }

    public final int c() {
        return (int)this.a;
    }

    public final int a(byte[] byArray, int n, int n2) {
        boolean bl;
        block40: {
            block39: {
                if (n2 == 0) {
                    return 0;
                }
                if (n < 0) break block39;
                int n3 = n;
                if (n3 <= n3 + n2 && n + n2 <= byArray.length) break block40;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        int n4 = 0;
        do {
            if (this.a != 11) {
                int n5 = this.a.a(byArray, n, n2);
                this.a.a(byArray, n, n5);
                n += n5;
                n4 += n5;
                this.a += (long)n5;
                if ((n2 -= n5) == 0) {
                    return n4;
                }
            }
            hy hy2 = this;
            switch (hy2.a) {
                case 0: {
                    int n6 = hy2.a.a(16);
                    if (n6 < 0) {
                        bl = false;
                        break;
                    }
                    hy2.a.a(16);
                    n6 = (n6 << 8 | n6 >> 8) & 0xFFFF;
                    if (n6 % 31 != 0) {
                        throw new ho("Header checksum illegal");
                    }
                    if ((n6 & 0xF00) != 2048) {
                        throw new ho("Compression Method unknown");
                    }
                    if ((n6 & 0x20) == 0) {
                        hy2.a = 2;
                    } else {
                        hy2.a = 1;
                        hy2.c = 32;
                    }
                    bl = true;
                    break;
                }
                case 1: {
                    bl = hy2.d();
                    break;
                }
                case 11: {
                    bl = hy2.f();
                    break;
                }
                case 2: {
                    if (hy2.a) {
                        if (hy2.b) {
                            hy2.a = 12;
                            bl = false;
                            break;
                        }
                        hy2.a.a();
                        hy2.c = 32;
                        hy2.a = 11;
                        bl = true;
                        break;
                    }
                    int n6 = hy2.a.a(3);
                    if (n6 < 0) {
                        bl = false;
                        break;
                    }
                    hy2.a.a(3);
                    if ((n6 & 1) != 0) {
                        hy2.a = true;
                    }
                    switch (n6 >> 1) {
                        case 0: {
                            hy2.a.a();
                            hy2.a = 3;
                            break;
                        }
                        case 1: {
                            hy2.a = ia.a;
                            hy2.b = ia.b;
                            hy2.a = 7;
                            break;
                        }
                        case 2: {
                            hy2.a = new hz();
                            hy2.a = 6;
                            break;
                        }
                        default: {
                            throw new ho("Unknown block type ".concat(String.valueOf(n6)));
                        }
                    }
                    bl = true;
                    break;
                }
                case 3: {
                    hy2.f = hy2.a.a(16);
                    if (hy2.f < 0) {
                        bl = false;
                        break;
                    }
                    hy2.a.a(16);
                    hy2.a = 4;
                }
                case 4: {
                    int n6 = hy2.a.a(16);
                    if (n6 < 0) {
                        bl = false;
                        break;
                    }
                    hy2.a.a(16);
                    if (n6 != (hy2.f ^ 0xFFFF)) {
                        throw new ho("broken uncompressed block");
                    }
                    hy2.a = 5;
                }
                case 5: {
                    int n6 = hy2.a.a(hy2.a, hy2.f);
                    hy2.f -= n6;
                    if (hy2.f == 0) {
                        hy2.a = 2;
                        bl = true;
                        break;
                    }
                    if (hy2.a.a()) {
                        bl = false;
                        break;
                    }
                    bl = true;
                    break;
                }
                case 6: {
                    if (!hy2.a.a(hy2.a)) {
                        bl = false;
                        break;
                    }
                    hy2.a = hy2.a.a();
                    hy2.b = hy2.a.b();
                    hy2.a = 7;
                }
                case 7: 
                case 8: 
                case 9: 
                case 10: {
                    bl = hy2.e();
                    break;
                }
                case 12: {
                    bl = false;
                    break;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
        } while (bl || this.a.b() > 0 && this.a != 11);
        return n4;
    }

    public final boolean b() {
        return this.a == 1 && this.c == 0;
    }

    public final boolean c() {
        return this.a.a();
    }

    public final void a() {
        this.a = this.b ? 2 : 0;
        hy hy2 = this;
        hy2.a = 0L;
        hy2.b = 0L;
        this.a.b();
        this.a.a();
        this.a = null;
        this.a = null;
        this.b = null;
        this.a = false;
        this.a.a();
    }

    public final void a(byte[] byArray, int n) {
        this.a.a(byArray, 0, n);
        this.b += (long)n;
    }

    private boolean d() {
        while (this.c > 0) {
            int n = this.a.a(8);
            if (n < 0) {
                return false;
            }
            this.a.a(8);
            this.b = this.b << 8 | n;
            this.c -= 8;
        }
        return false;
    }

    private boolean e() {
        int n = this.a.a();
        while (n >= 258) {
            switch (this.a) {
                case 7: {
                    int n2;
                    while (((n2 = this.a.a(this.a)) & 0xFFFFFF00) == 0) {
                        this.a.a(n2);
                        if (--n >= 258) continue;
                        return true;
                    }
                    if (n2 < 257) {
                        if (n2 < 0) {
                            return false;
                        }
                        this.b = null;
                        this.a = null;
                        this.a = 2;
                        return true;
                    }
                    try {
                        this.d = a[n2 - 257];
                        this.c = b[n2 - 257];
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw new ho("Illegal rep length code");
                    }
                }
                case 8: {
                    int n2;
                    if (this.c > 0) {
                        this.a = 8;
                        n2 = this.a.a(this.c);
                        if (n2 < 0) {
                            return false;
                        }
                        this.a.a(this.c);
                        this.d += n2;
                    }
                    this.a = 9;
                }
                case 9: {
                    int n2 = this.b.a(this.a);
                    if (n2 < 0) {
                        return false;
                    }
                    try {
                        this.e = c[n2];
                        this.c = d[n2];
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw new ho("Illegal rep dist code");
                    }
                }
                case 10: {
                    int n2;
                    if (this.c > 0) {
                        this.a = 10;
                        n2 = this.a.a(this.c);
                        if (n2 < 0) {
                            return false;
                        }
                        this.a.a(this.c);
                        this.e += n2;
                    }
                    this.a.a(this.d, this.e);
                    n -= this.d;
                    this.a = 7;
                    break;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
        }
        return true;
    }

    private boolean f() {
        while (this.c > 0) {
            int n = this.a.a(8);
            if (n < 0) {
                return false;
            }
            this.a.a(8);
            this.b = this.b << 8 | n;
            this.c -= 8;
        }
        if ((int)this.a.a() != this.b) {
            throw new ho("Adler chksum doesn't match: " + Integer.toHexString((int)this.a.a()) + " vs. " + Integer.toHexString(this.b));
        }
        this.a = 12;
        return false;
    }
}
