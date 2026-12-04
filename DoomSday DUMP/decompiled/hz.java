/*
 * Duplicate member names detected
 */
final class hz {
    private static final int[] a = new int[]{3, 3, 11};
    private static final int[] b = new int[]{2, 3, 7};
    private byte[] a;
    private byte[] b;
    private ia a;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private byte a;
    private int g;
    private static final int[] c;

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
        c = nArray;
    }

    /*
     * Unable to fully structure code
     */
    public final boolean a(ie var1_1) {
        while (true) {
            switch (this.a) {
                case 0: {
                    this.b = var1_1.a(5);
                    if (this.b < 0) {
                        return false;
                    }
                    this.b += 257;
                    var1_1.a(5);
                    this.a = 1;
                }
                case 1: {
                    this.c = var1_1.a(5);
                    if (this.c < 0) {
                        return false;
                    }
                    ++this.c;
                    var1_1.a(5);
                    this.e = this.b + this.c;
                    this.b = new byte[this.e];
                    this.a = 2;
                }
                case 2: {
                    this.d = var1_1.a(4);
                    if (this.d < 0) {
                        return false;
                    }
                    this.d += 4;
                    var1_1.a(4);
                    this.a = new byte[19];
                    this.g = 0;
                    this.a = 3;
                }
                case 3: {
                    while (this.g < this.d) {
                        var2_2 = var1_1.a(3);
                        if (var2_2 < 0) {
                            return false;
                        }
                        var1_1.a(3);
                        this.a[hz.c[this.g]] = (byte)var2_2;
                        ++this.g;
                    }
                    this.a = new ia(this.a);
                    this.a = null;
                    this.g = 0;
                    this.a = 4;
                }
                case 4: {
                    while (((var2_2 = this.a.a(var1_1)) & -16) == 0) {
                        this.b[this.g++] = this.a = (byte)var2_2;
                        if (this.g != this.e) continue;
                        return true;
                    }
                    if (var2_2 < 0) {
                        return false;
                    }
                    if (var2_2 >= 17) {
                        this.a = 0;
                    } else if (this.g == 0) {
                        throw new ho();
                    }
                    this.f = var2_2 - 16;
                    this.a = 5;
                }
                case 5: {
                    var2_2 = hz.b[this.f];
                    var3_3 = var1_1.a(var2_2);
                    if (var3_3 < 0) {
                        return false;
                    }
                    var1_1.a(var2_2);
                    if (this.g + (var3_3 += hz.a[this.f]) <= this.e) ** GOTO lbl64
                    throw new ho();
lbl-1000:
                    // 1 sources

                    {
                        this.b[this.g++] = this.a;
lbl64:
                        // 2 sources

                        ** while (var3_3-- > 0)
                    }
lbl65:
                    // 1 sources

                    if (this.g == this.e) {
                        return true;
                    }
                    this.a = 4;
                }
            }
        }
    }

    public final ia a() {
        byte[] byArray = new byte[this.b];
        System.arraycopy(this.b, 0, byArray, 0, this.b);
        return new ia(byArray);
    }

    public final ia b() {
        byte[] byArray = new byte[this.c];
        System.arraycopy(this.b, this.b, byArray, 0, this.c);
        return new ia(byArray);
    }
}
