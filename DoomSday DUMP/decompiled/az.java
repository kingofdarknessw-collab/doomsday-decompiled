/*
 * Duplicate member names detected
 */
public final class az {
    private byte[] a;
    private int a;
    private int b;
    private int c;
    private byte[] b;
    private int d;
    private int e;
    private int f;
    private byte[] c;
    private int g;
    private int h;
    private int i;
    private int j;
    private short[][] a;
    private short[] a = new short[192];
    private short[] b;
    private short[] c;
    private short[] d;
    private short[] e;
    private short[] f;
    private short[][] b = new short[12];
    private short[] g;
    private short[] h;
    private short[] i;
    private short[][] c = new short[12];
    private short[][] d = new short[12];
    private short[] j;
    private int k;
    private short[] k = 0;
    private short[][] e = new short[12];
    private short[][] f = new short[192];
    private short[] l;
    private int l = 0;
    private int m = -1;
    private int n = -1;
    private int o;

    private void a() {
        this.b();
        this.b = null;
    }

    private void b() {
        int n = this.a - this.c;
        if (n == 0) {
            return;
        }
        int n2 = 0;
        while (n2 < n) {
            this.b[n2 + this.d] = this.a[this.c + n2];
            ++n2;
        }
        this.d += n;
        if (this.a >= this.b) {
            this.a = 0;
        }
        this.c = this.a;
    }

    private byte a(int n) {
        if ((n = this.a - n - 1) < 0) {
            n += this.b;
        }
        return this.a[n];
    }

    private int a() {
        return this.c[this.g++] & 0xFF;
    }

    private int a(Object object, int n) {
        short[] sArray = (short[])object;
        object = sArray;
        short s = sArray[n];
        int n2 = (this.e >>> 11) * s;
        if ((this.f ^ Integer.MIN_VALUE) < (n2 ^ Integer.MIN_VALUE)) {
            this.e = n2;
            object[n] = (short)(s + (2048 - s >>> 5));
            if ((this.e & 0xFF000000) == 0) {
                this.f = this.f << 8 | this.a();
                this.e <<= 8;
            }
            return 0;
        }
        this.e -= n2;
        this.f -= n2;
        short s2 = s;
        object[n] = (short)(s2 - (s2 >>> 5));
        if ((this.e & 0xFF000000) == 0) {
            this.f = this.f << 8 | this.a();
            this.e <<= 8;
        }
        return 1;
    }

    private static void a(Object object) {
        object = (short[])object;
        int n = 0;
        while (n < ((Object)object).length) {
            object[n] = 1024;
            ++n;
        }
    }

    public az() {
        this.b = new short[4][];
        this.g = new short[114];
        this.h = new short[16];
        this.i = new short[2];
        this.c = new short[16][];
        this.d = new short[16][];
        this.j = new short[256];
        this.k = new short[2];
        this.e = new short[16][];
        this.f = new short[16][];
        this.l = new short[256];
        int n = 0;
        while (n < 4) {
            this.b[n] = new short[64];
            ++n;
        }
    }

    private int a(Object object) {
        object = (short[])object;
        int n = 31 - az.a(((Object)object).length);
        int n2 = 1;
        int n3 = n;
        while (n3 != 0) {
            n2 = (n2 << 1) + this.a(object, n2);
            --n3;
        }
        return n2 - (1 << n);
    }

    private static int a(int n) {
        if (n == 0) {
            return 32;
        }
        int n2 = 1;
        if (n >>> 16 == 0) {
            n2 += 16;
            n <<= 16;
        }
        if (n >>> 24 == 0) {
            n2 += 8;
            n <<= 8;
        }
        if (n >>> 28 == 0) {
            n2 += 4;
            n <<= 4;
        }
        if (n >>> 30 == 0) {
            n2 += 2;
            n <<= 2;
        }
        return n2 - (n >>> 31);
    }

    private boolean a(byte[] byArray, byte[] byArray2) {
        long l = byArray2.length;
        Object object = byArray;
        az az2 = this;
        this.c = object;
        az2.g = 13;
        object = byArray2;
        az2 = this;
        az2.a();
        az2.b = object;
        az2 = this;
        object = az2;
        az2.c = 0;
        object.a = 0;
        az.a(az2.a);
        az.a(az2.f);
        az.a(az2.b);
        az.a(az2.c);
        az.a(az2.d);
        az.a(az2.e);
        az.a(az2.g);
        object = az2;
        int n = 1 << object.h + object.i;
        int n2 = 0;
        while (n2 < n) {
            az.a(object.a[n2]);
            ++n2;
        }
        int n3 = 0;
        while (n3 < 4) {
            az.a(az2.b[n3]);
            ++n3;
        }
        az.a(az2.i);
        int n4 = 0;
        while (n4 < az2.k) {
            az.a(az2.c[n4]);
            az.a(az2.d[n4]);
            ++n4;
        }
        az.a(az2.j);
        az.a(az2.k);
        n4 = 0;
        while (n4 < az2.l) {
            az.a(az2.e[n4]);
            az.a(az2.f[n4]);
            ++n4;
        }
        az.a(az2.l);
        az.a(az2.h);
        az az3 = az2;
        az2.f = 0;
        az3.e = -1;
        n = 0;
        while (n < 5) {
            az3.f = az3.f << 8 | az3.a();
            ++n;
        }
        int n5 = 0;
        n = 0;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        long l2 = 0L;
        int n9 = 0;
        while (l < 0L || l2 < l) {
            int n10 = (int)l2 & this.o;
            az az4 = this;
            if (az4.a(az4.a, (n5 << 4) + n10) == 0) {
                int n11;
                int n12;
                short[] sArray = this.a[(((int)l2 & this.j) << this.h) + ((n9 & 0xFF) >>> 8 - this.h)];
                if (!(n5 < 7)) {
                    n12 = this.a(n);
                    n10 = 1;
                    do {
                        n4 = n12 >> 7 & 1;
                        n12 = (byte)(n12 << 1);
                        n2 = this.a(sArray, (n4 + 1 << 8) + n10);
                        n10 = n10 << 1 | n2;
                        if (n4 == n2) continue;
                        while (n10 < 256) {
                            n10 = n10 << 1 | this.a(sArray, n10);
                        }
                        break;
                    } while (n10 < 256);
                    n9 = (byte)n10;
                } else {
                    n12 = 1;
                    while ((n12 = n12 << 1 | this.a(sArray, n12)) < 256) {
                    }
                    n9 = (byte)n12;
                }
                n10 = n9;
                az az5 = this;
                az5.a[az5.a++] = n10;
                if (az5.a >= az5.b) {
                    az5.b();
                }
                n5 = (n11 = n5) < 4 ? 0 : (n11 < 10 ? n11 - 3 : n11 - 6);
                ++l2;
                continue;
            }
            az az6 = this;
            if (az6.a(az6.b, n5) == 1) {
                n9 = 0;
                az az7 = this;
                if (az7.a(az7.c, n5) == 0) {
                    az az8 = this;
                    if (az8.a(az8.f, (n5 << 4) + n10) == 0) {
                        n5 = n5 < 7 ? 9 : 11;
                        n9 = 1;
                    }
                } else {
                    int n13;
                    az az9 = this;
                    if (az9.a(az9.d, n5) == 0) {
                        n13 = n6;
                    } else {
                        az az10 = this;
                        if (az10.a(az10.e, n5) == 0) {
                            n13 = n7;
                        } else {
                            n13 = n8;
                            n8 = n7;
                        }
                        n7 = n6;
                    }
                    n6 = n;
                    n = n13;
                }
                if (n9 == 0) {
                    int n14;
                    az az11 = this;
                    if (az11.a(az11.k, 0) == 0) {
                        az az12 = this;
                        n14 = az12.a(az12.e[n10]);
                    } else {
                        az az13 = this;
                        if (az13.a(az13.k, 1) == 0) {
                            az az14 = this;
                            n14 = 8 + az14.a(az14.f[n10]);
                        } else {
                            az az15 = this;
                            n14 = 8 + (8 + az15.a(az15.l));
                        }
                    }
                    n9 = n14;
                    n9 += 2;
                    n5 = n5 < 7 ? 8 : 11;
                }
            } else {
                int n15;
                n8 = n7;
                n7 = n6;
                n6 = n;
                az az16 = this;
                if (az16.a(az16.i, 0) == 0) {
                    az az17 = this;
                    n15 = az17.a(az17.c[n10]);
                } else {
                    az az18 = this;
                    if (az18.a(az18.i, 1) == 0) {
                        az az19 = this;
                        n15 = 8 + az19.a(az19.d[n10]);
                    } else {
                        az az20 = this;
                        n15 = 8 + (8 + az20.a(az20.j));
                    }
                }
                n9 = n15;
                n5 = n5 < 7 ? 7 : 10;
                az az21 = this;
                n15 = n9 += 2;
                n10 = az21.a(az21.b[(n15 -= 2) < 4 ? n15 : 3]);
                if (n10 >= 4) {
                    int n16;
                    int n17;
                    n4 = (n10 >> 1) - 1;
                    n = (2 | n10 & 1) << n4;
                    if (n10 < 14) {
                        n2 = 1;
                        n15 = 0;
                        n17 = 0;
                        while (n17 < n4) {
                            az az22 = this;
                            n16 = az22.a(az22.g, n - n10 - 1 + n2);
                            n2 = (n2 << 1) + n16;
                            n15 |= n16 << n17;
                            ++n17;
                        }
                        n += n15;
                    } else {
                        n10 = n4 - 4;
                        az az23 = this;
                        n4 = 0;
                        while (n10 != 0) {
                            az23.e >>>= 1;
                            n = az23.f - az23.e >>> 31;
                            az23.f -= az23.e & n - 1;
                            n4 = n4 << 1 | 1 - n;
                            if ((az23.e & 0xFF000000) == 0) {
                                az23.f = az23.f << 8 | az23.a();
                                az23.e <<= 8;
                            }
                            --n10;
                        }
                        int n18 = n + (n4 << 4);
                        az az24 = this;
                        short[] sArray = az24.h;
                        az23 = az24;
                        short[] sArray2 = sArray;
                        n10 = 31 - az.a(sArray2.length);
                        n = 1;
                        n2 = 0;
                        n17 = 0;
                        while (n17 < n10) {
                            n16 = az23.a(sArray2, n);
                            n = (n << 1) + n16;
                            n2 |= n16 << n17;
                            ++n17;
                        }
                        n = n18 + n2;
                        if (n < 0) {
                            if (n == -1) break;
                            return false;
                        }
                    }
                } else {
                    n = n10;
                }
            }
            if ((long)n >= l2 || n >= this.n) {
                return false;
            }
            n4 = n9;
            n10 = n;
            az az25 = this;
            if ((n10 = az25.a - n10 - 1) < 0) {
                n10 += az25.b;
            }
            while (n4 != 0) {
                if (n10 >= az25.b) {
                    n10 = 0;
                }
                az25.a[az25.a++] = az25.a[n10++];
                if (az25.a >= az25.b) {
                    az25.b();
                }
                --n4;
            }
            l2 += (long)n9;
            n9 = this.a(0);
        }
        this.b();
        this.a();
        this.c = null;
        return true;
    }

    private static void b(Object object) {
        object = (short[])object;
        int n = 0;
        while (n < ((Object)object).length) {
            object[n] = false;
            ++n;
        }
    }

    private static void c(Object object) {
        object = (short[][])object;
        int n = 0;
        while (n < ((Object)object).length) {
            if (object[n] != null) {
                az.b(object[n]);
            }
            ++n;
        }
    }

    private void c() {
        byte[] byArray = this.a;
        int n = 0;
        while (n < byArray.length) {
            byArray[n] = 0;
            ++n;
        }
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.b = null;
        this.e = 0;
        this.f = 0;
        this.c = null;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        az.c(this.a);
        az.b(this.a);
        az.b(this.b);
        az.b(this.b);
        az.b(this.c);
        az.b(this.d);
        az.b(this.e);
        az.b(this.f);
        az.c(this.b);
        az.b(this.g);
        az.b(this.h);
        az.b(this.i);
        az.c(this.c);
        az.c(this.d);
        az.b(this.j);
        this.k = 0;
        az.b(this.k);
        az.c(this.e);
        az.c(this.f);
        az.b(this.l);
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
    }

    public static byte[] a(byte[] byArray) {
        az az2 = null;
        try {
            boolean bl;
            boolean bl2;
            Object object = new byte[5];
            int n = 0;
            while (n < 5) {
                object[n] = byArray[n];
                ++n;
            }
            az2 = new az();
            byte[] byArray2 = object;
            object = az2;
            int n2 = byArray2[0] & 0xFF;
            int n3 = n2 % 9;
            int n4 = (n2 /= 9) % 5;
            n2 /= 5;
            int n5 = 0;
            int n6 = 0;
            while (n6 < 4) {
                n5 += (byArray2[n6 + 1] & 0xFF) << (n6 << 3);
                ++n6;
            }
            int n7 = n3;
            int n8 = n4;
            n4 = n2;
            n3 = n8;
            n2 = n7;
            byArray2 = object;
            if (n2 > 8 || n3 > 4 || n4 > 4) {
                bl2 = false;
            } else {
                n6 = n2;
                byte[] byArray3 = byArray2;
                if (byArray2.a == null || byArray3.h != n6 || byArray3.i != n3) {
                    byArray3.i = n3;
                    byArray3.j = (1 << n3) - 1;
                    byArray3.h = n6;
                    n3 = 1 << byArray3.h + byArray3.i;
                    byArray3.a = new short[n3][];
                    n6 = 0;
                    while (n6 < n3) {
                        byArray3.a[n6] = new short[768];
                        ++n6;
                    }
                }
                n2 = 1 << n4;
                n3 = byArray2.k;
                while (n3 < n2) {
                    byArray2.c[n3] = new short[8];
                    byArray2.d[n3] = new short[8];
                    ++n3;
                }
                byArray2.k = n3;
                n3 = byArray2.l;
                while (n3 < n2) {
                    byArray2.e[n3] = new short[8];
                    byArray2.f[n3] = new short[8];
                    ++n3;
                }
                byArray2.l = n3;
                byArray2.o = n2 - 1;
                bl2 = true;
            }
            if (!bl2) {
                bl = false;
            } else {
                n2 = n5;
                byArray2 = object;
                if (n2 < 0) {
                    bl = false;
                } else {
                    if (byArray2.m != n2) {
                        byArray2.m = n2;
                        byArray2.n = Math.max(byArray2.m, 1);
                        n4 = Math.max(byArray2.n, 4096);
                        byte[] byArray4 = byArray2;
                        if (byArray4.a == null || byArray4.b != n4) {
                            byArray4.a = new byte[n4];
                        }
                        byArray4.b = n4;
                        byArray4.a = 0;
                        byArray4.c = 0;
                    }
                    bl = true;
                }
            }
            if (!bl) {
                throw new IllegalArgumentException();
            }
            long l = 0L;
            int n9 = 0;
            while (n9 < 8) {
                int n10 = byArray[n9 + 5] & 0xFF;
                l |= (long)n10 << (n9 << 3);
                ++n9;
            }
            byte[] byArray5 = new byte[(int)l];
            if (!az2.a(byArray, byArray5)) {
                az2.c();
                return null;
            }
            byArray = byArray5;
            az2.c();
            return byArray;
        }
        catch (Throwable throwable) {
            if (az2 != null) {
                az2.c();
            }
            throw throwable;
        }
    }
}
