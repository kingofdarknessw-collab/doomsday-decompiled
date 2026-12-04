import java.util.Arrays;
import java.util.Random;

/*
 * Duplicate member names detected
 */
public final class aw {
    private fp a;
    private byte[] a;
    private byte[] b;
    private int a;
    private boolean a;
    private byte[] c;
    private byte[] d;

    public aw(fp fp2, byte[] byArray) {
        this.a = fp2;
        this.c = (byte[])byArray.clone();
        this.a = new byte[0];
        this.b();
        this.a();
    }

    public aw(byte[] object, int n) {
        boolean bl;
        int n2;
        this.a = n;
        aw aw2 = this;
        byte[] byArray = object;
        object = aw2;
        int n3 = ((aw)object).a;
        byte[] byArray2 = byArray;
        aw aw3 = aw2;
        if (byArray2[n3] != 0) {
            aw3.a = true;
            byte[] byArray3 = new byte[byArray2.length];
            int n4 = aw3.a(byArray2, n3, byArray3, 0);
            aw3.a = Arrays.copyOf(byArray3, n4 - 1);
            aw3.b();
            aw.a(byArray3);
        }
        int n5 = n2 = byArray[((aw)object).a++] << 8 | byArray[((aw)object).a++];
        Object object2 = object;
        switch (n5) {
            case 28: {
                ((aw)object2).a = fp.d;
                bl = true;
                break;
            }
            case 1: {
                ((aw)object2).a = fp.c;
                bl = true;
                break;
            }
            case 2: {
                ((aw)object2).a = fp.b;
                bl = true;
                break;
            }
            case 15: {
                ((aw)object2).a = fp.a;
                bl = true;
                break;
            }
            case 5: {
                ((aw)object2).a = fp.e;
                bl = true;
                break;
            }
            default: {
                ((aw)object2).a = -1;
                bl = false;
            }
        }
        if (bl) {
            byte[] byArray4;
            if ((byArray[((aw)object).a++] << 8 | byArray[((aw)object).a++]) != 1) {
                ((aw)object).a = -1;
                return;
            }
            ++((aw)object).a;
            ++((aw)object).a;
            ++((aw)object).a;
            ++((aw)object).a;
            ++((aw)object).a;
            byte[] byArray5 = byArray;
            object2 = object;
            if (byArray5[((aw)object2).a] == 0) {
                byArray4 = new byte[]{};
            } else {
                ((aw)object2).a = true;
                if (((aw)object2).a == fp.c) {
                    byArray4 = ((aw)object2).a(byArray5, ((aw)object2).a);
                } else if (((aw)object2).a == fp.d) {
                    byArray4 = ((aw)object2).b(byArray5, ((aw)object2).a);
                } else if (((aw)object2).a == fp.b) {
                    ++((aw)object2).a;
                    byte[] byArray6 = new byte[byArray5.length];
                    int n6 = super.a(byArray5, ((aw)object2).a, byArray6, 0);
                    byArray5 = Arrays.copyOf(byArray6, n6 - 1);
                    aw.a(byArray6);
                    byArray4 = byArray5;
                } else if (((aw)object2).a == fp.a) {
                    ++((aw)object2).a;
                    ++((aw)object2).a;
                    ++((aw)object2).a;
                    byte[] byArray7 = new byte[byArray5.length];
                    int n7 = super.a(byArray5, ((aw)object2).a, byArray7, 0);
                    byArray5 = Arrays.copyOf(byArray7, n7 - 1);
                    aw.a(byArray7);
                    byArray4 = byArray5;
                } else {
                    ++((aw)object2).a;
                    byte[] byArray8 = new byte[byArray5.length];
                    int n8 = super.a(byArray5, ((aw)object2).a, byArray8, 0);
                    byArray5 = Arrays.copyOf(byArray8, n8 - 1);
                    aw.a(byArray8);
                    byArray4 = byArray5;
                }
            }
            ((aw)object).c = byArray4;
        }
    }

    private void a() {
        this.d = new byte[this.c.length];
        new Random().nextBytes(this.d);
        int n = 0;
        while (n < this.c.length) {
            int n2 = n;
            this.c[n2] = (byte)(this.c[n2] ^ this.d[n]);
            ++n;
        }
    }

    public final int a() {
        return this.a;
    }

    public final byte[] a() {
        byte[] byArray = new byte[this.c.length];
        int n = 0;
        while (n < byArray.length) {
            byArray[n] = (byte)(this.c[n] ^ this.d[n]);
            ++n;
        }
        return byArray;
    }

    private void b() {
        this.b = new byte[this.a.length];
        new Random().nextBytes(this.b);
        int n = 0;
        while (n < this.a.length) {
            int n2 = n;
            this.a[n2] = (byte)(this.a[n2] ^ this.b[n]);
            ++n;
        }
    }

    private static void a(byte[] byArray) {
        int n = 0;
        while (n < byArray.length) {
            byArray[n] = 0;
            ++n;
        }
    }

    private int a(byte[] byArray, int n, byte[] byArray2, int n2) {
        while (byArray[n] != 0) {
            if ((byArray[n] & 0xC0) == 192) {
                this.a += 2;
                this.a = false;
                byte by = byArray[n + 1];
                n = (byArray[n] & 0x3F) << 8 | by;
                continue;
            }
            int n3 = byArray[n] & 0xFF;
            int n4 = 1;
            while (n4 <= n3) {
                byArray2[n2++] = byArray[n4 + n];
                ++n4;
            }
            if (this.a) {
                this.a += n3 + 1;
            }
            byArray2[n2++] = 46;
            n = n + n3 + 1;
        }
        return n2;
    }

    private byte[] a(byte[] byArray, int n) {
        if (byArray[n] == 0) {
            return new byte[0];
        }
        int n2 = byArray[n] & 0xFF;
        ++n;
        byte[] byArray2 = new byte[n2];
        int n3 = 0;
        while (n3 < n2) {
            byArray2[n3] = byArray[n3 + n];
            ++n3;
        }
        if (this.a) {
            this.a += n2 + 1;
        }
        return byArray2;
    }

    private byte[] b(byte[] byArray, int n) {
        if (byArray[n] == 0) {
            return new byte[0];
        }
        int n2 = byArray[n] & 0xFF;
        byte[] byArray2 = new byte[n2];
        ++n;
        int n3 = 0;
        while (n3 < n2) {
            byArray2[n3] = byArray[n3 + n];
            ++n3;
        }
        if (this.a) {
            this.a += n2 + 1;
        }
        return byArray2;
    }
}
