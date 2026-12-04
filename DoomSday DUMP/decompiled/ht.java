/*
 * Duplicate member names detected
 */
final class ht {
    short[] a;
    private short[] b;
    byte[] a;
    private int[] a;
    private int b;
    int a;
    private int c;
    private /* synthetic */ hs a;

    ht(hs hs2, int n, int n2, int n3) {
        this.a = hs2;
        this.b = n2;
        this.c = n3;
        this.a = new short[n];
        this.a = new int[n3];
    }

    final void a() {
        int n = 0;
        while (n < this.a.length) {
            this.a[n] = 0;
            ++n;
        }
        this.b = null;
        this.a = null;
    }

    final void a(int n) {
        this.a.a.a(this.b[n] & 0xFFFF, this.a[n]);
    }

    final void a(short[] sArray, byte[] byArray) {
        this.b = sArray;
        this.a = byArray;
    }

    public final void b() {
        int[] nArray = new int[this.c];
        int n = 0;
        this.b = new short[this.a.length];
        int n2 = 0;
        while (n2 < this.c) {
            nArray[n2] = n;
            n += this.a[n2] << 15 - n2;
            ++n2;
        }
        n2 = 0;
        while (n2 < this.a) {
            n = this.a[n2];
            if (n > 0) {
                this.b[n2] = hs.a(nArray[n - 1]);
                int n3 = n - 1;
                nArray[n3] = nArray[n3] + (1 << 16 - n);
            }
            ++n2;
        }
    }

    private void a(int[] nArray) {
        int n;
        this.a = new byte[this.a.length];
        int n2 = nArray.length / 2;
        int n3 = (n2 + 1) / 2;
        int n4 = 0;
        int n5 = 0;
        while (n5 < this.c) {
            this.a[n5] = 0;
            ++n5;
        }
        int[] nArray2 = new int[n2];
        int[] nArray3 = nArray2;
        nArray2[n2 - 1] = 0;
        while (--n2 >= 0) {
            if (nArray[2 * n2 + 1] != -1) {
                n = nArray3[n2] + 1;
                if (n > this.c) {
                    n = this.c;
                    ++n4;
                }
                int n6 = n;
                nArray3[nArray[2 * n2 + 1]] = n6;
                nArray3[nArray[2 * n2]] = n6;
                continue;
            }
            n = nArray3[n2];
            int n7 = n - 1;
            this.a[n7] = this.a[n7] + 1;
            this.a[nArray[2 * n2]] = (byte)nArray3[n2];
        }
        if (n4 == 0) {
            return;
        }
        n2 = this.c - 1;
        while (true) {
            if (this.a[--n2] == 0) {
                continue;
            }
            do {
                int n8 = n2++;
                this.a[n8] = this.a[n8] - 1;
                int n9 = n2;
                this.a[n9] = this.a[n9] + 1;
            } while ((n4 -= 1 << this.c - 1 - n2) > 0 && n2 < this.c - 1);
            if (n4 <= 0) break;
        }
        int n10 = this.c - 1;
        this.a[n10] = this.a[n10] + n4;
        int n11 = this.c - 2;
        this.a[n11] = this.a[n11] - n4;
        n = 2 * n3;
        n2 = this.c;
        while (n2 != 0) {
            n3 = this.a[n2 - 1];
            while (n3 > 0) {
                if (nArray[(n4 = 2 * nArray[n++]) + 1] != -1) continue;
                this.a[nArray[n4]] = (byte)n2;
                --n3;
            }
            --n2;
        }
    }

    final void c() {
        int n;
        int n2 = this.a.length;
        int[] nArray = new int[n2];
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        while (n5 < n2) {
            short s = this.a[n5];
            if (s != 0) {
                n4 = n3++;
                while (n4 > 0 && this.a[nArray[n = (n4 - 1) / 2]] > s) {
                    nArray[n4] = nArray[n];
                    n4 = n;
                }
                nArray[n4] = n5;
                n4 = n5;
            }
            ++n5;
        }
        while (n3 < 2) {
            n5 = n4 < 2 ? ++n4 : 0;
            nArray[n3++] = n5;
        }
        this.a = Math.max(n4 + 1, this.b);
        n5 = n3;
        int[] nArray2 = new int[4 * n3 - 2];
        int[] nArray3 = new int[2 * n3 - 1];
        n = n5;
        n2 = 0;
        while (n2 < n3) {
            nArray2[2 * n2] = n5 = nArray[n2];
            nArray2[2 * n2 + 1] = -1;
            nArray3[n2] = this.a[n5] << 8;
            int n6 = nArray[n6] = n2++;
        }
        do {
            n2 = nArray[0];
            n5 = nArray[--n3];
            int n7 = 0;
            int n8 = 1;
            while (n8 < n3) {
                if (n8 + 1 < n3 && nArray3[nArray[n8]] > nArray3[nArray[n8 + 1]]) {
                    ++n8;
                }
                nArray[n7] = nArray[n8];
                n7 = n8;
                n8 = (n8 << 1) + 1;
            }
            int n9 = nArray3[n5];
            while ((n8 = n7) > 0 && nArray3[nArray[n7 = (n8 - 1) / 2]] > n9) {
                nArray[n8] = nArray[n7];
            }
            nArray[n8] = n5;
            n7 = nArray[0];
            n5 = n++;
            nArray2[2 * n5] = n2;
            nArray2[2 * n5 + 1] = n7;
            n8 = Math.min(nArray3[n2] & 0xFF, nArray3[n7] & 0xFF);
            nArray3[n5] = n9 = nArray3[n2] + nArray3[n7] - n8 + 1;
            n7 = 0;
            n8 = 1;
            while (n8 < n3) {
                if (n8 + 1 < n3 && nArray3[nArray[n8]] > nArray3[nArray[n8 + 1]]) {
                    ++n8;
                }
                nArray[n7] = nArray[n8];
                n7 = n8;
                n8 = (n7 << 1) + 1;
            }
            while ((n8 = n7) > 0 && nArray3[nArray[n7 = (n8 - 1) / 2]] > n9) {
                nArray[n8] = nArray[n7];
            }
            nArray[n8] = n5;
        } while (n3 > 1);
        if (nArray[0] != nArray2.length / 2 - 1) {
            throw new RuntimeException("Weird!");
        }
        this.a(nArray2);
    }

    final int a() {
        int n = 0;
        int n2 = 0;
        while (n2 < this.a.length) {
            n += this.a[n2] * this.a[n2];
            ++n2;
        }
        return n;
    }

    final void a(ht ht2) {
        byte by = -1;
        int n = 0;
        while (n < this.a) {
            int n2;
            int n3 = 1;
            byte by2 = this.a[n];
            if (by2 == 0) {
                n2 = 138;
            } else {
                n2 = 6;
                if (by != by2) {
                    byte by3 = by2;
                    ht2.a[by3] = (short)(ht2.a[by3] + 1);
                    n3 = 0;
                }
            }
            by = by2;
            ++n;
            while (n < this.a && by == this.a[n]) {
                ++n;
                if (++n3 >= n2) break;
            }
            if (n3 < 3) {
                byte by4 = by;
                ht2.a[by4] = (short)(ht2.a[by4] + n3);
                continue;
            }
            if (by != 0) {
                ht2.a[16] = (short)(ht2.a[16] + 1);
                continue;
            }
            if (n3 <= 10) {
                ht2.a[17] = (short)(ht2.a[17] + 1);
                continue;
            }
            ht2.a[18] = (short)(ht2.a[18] + 1);
        }
    }

    final void b(ht ht2) {
        byte by = -1;
        int n = 0;
        while (n < this.a) {
            int n2;
            int n3 = 1;
            byte by2 = this.a[n];
            if (by2 == 0) {
                n2 = 138;
            } else {
                n2 = 6;
                if (by != by2) {
                    ht2.a(by2);
                    n3 = 0;
                }
            }
            by = by2;
            ++n;
            while (n < this.a && by == this.a[n]) {
                ++n;
                if (++n3 >= n2) break;
            }
            if (n3 < 3) {
                while (n3-- > 0) {
                    ht2.a(by);
                }
                continue;
            }
            if (by != 0) {
                ht2.a(16);
                this.a.a.a(n3 - 3, 2);
                continue;
            }
            if (n3 <= 10) {
                ht2.a(17);
                this.a.a.a(n3 - 3, 3);
                continue;
            }
            ht2.a(18);
            this.a.a.a(n3 - 11, 7);
        }
    }
}
