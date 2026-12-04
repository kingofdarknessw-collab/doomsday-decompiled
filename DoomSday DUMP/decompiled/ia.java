/*
 * Duplicate member names detected
 */
final class ia {
    private short[] a;
    static ia a;
    static ia b;

    static {
        try {
            byte[] byArray = new byte[288];
            int n = 0;
            while (n < 144) {
                byArray[n++] = 8;
            }
            while (n < 256) {
                byArray[n++] = 9;
            }
            while (n < 280) {
                byArray[n++] = 7;
            }
            while (n < 288) {
                byArray[n++] = 8;
            }
            a = new ia(byArray);
            byArray = new byte[32];
            n = 0;
            while (n < 32) {
                byArray[n++] = 5;
            }
            b = new ia(byArray);
            return;
        }
        catch (ho ho2) {
            throw new Error("InflaterHuffmanTree: static tree length illegal");
        }
    }

    ia(byte[] byArray) {
        this.a(byArray);
    }

    private void a(byte[] byArray) {
        int n;
        int n2;
        int n3;
        int n4;
        int[] nArray = new int[16];
        int[] nArray2 = new int[16];
        int n5 = 0;
        while (n5 < byArray.length) {
            n4 = byArray[n5];
            if (n4 > 0) {
                int n6 = n4;
                nArray[n6] = nArray[n6] + 1;
            }
            ++n5;
        }
        n5 = 0;
        n4 = 512;
        int n7 = 1;
        while (n7 <= 15) {
            nArray2[n7] = n5;
            n5 += nArray[n7] << 16 - n7;
            if (n7 >= 10) {
                n3 = nArray2[n7] & 0x1FF80;
                n2 = n5 & 0x1FF80;
                n4 += n2 - n3 >> 16 - n7;
            }
            ++n7;
        }
        if (n5 != 65536) {
            throw new ho("Code lengths don't add up properly.");
        }
        this.a = new short[n4];
        n7 = 512;
        n3 = 15;
        while (n3 >= 10) {
            n2 = n5 & 0x1FF80;
            n = (n5 -= nArray[n3] << 16 - n3) & 0x1FF80;
            while (n < n2) {
                this.a[hs.a((int)n)] = (short)(-n7 << 4 | n3);
                n7 += 1 << n3 - 9;
                n += 128;
            }
            --n3;
        }
        n3 = 0;
        while (n3 < byArray.length) {
            n2 = byArray[n3];
            if (n2 != 0) {
                n5 = nArray2[n2];
                n4 = hs.a(n5);
                if (n2 <= 9) {
                    do {
                        this.a[n4] = (short)(n3 << 4 | n2);
                    } while ((n4 += 1 << n2) < 512);
                } else {
                    n = this.a[n4 & 0x1FF];
                    int n8 = 1 << (n & 0xF);
                    n = -(n >> 4);
                    do {
                        this.a[n | n4 >> 9] = (short)(n3 << 4 | n2);
                    } while ((n4 += 1 << n2) < n8);
                }
                nArray2[n2] = n5 + (1 << 16 - n2);
            }
            ++n3;
        }
    }

    final int a(ie ie2) {
        int n = ie2.a(9);
        if (n >= 0) {
            if ((n = this.a[n]) >= 0) {
                ie2.a(n & 0xF);
                return n >> 4;
            }
            int n2 = -(n >> 4);
            n &= 0xF;
            if ((n = ie2.a(n)) >= 0) {
                n = this.a[n2 | n >> 9];
                ie2.a(n & 0xF);
                return n >> 4;
            }
            int n3 = ie2.a();
            n = ie2.a(n3);
            if (((n = this.a[n2 | n >> 9]) & 0xF) <= n3) {
                ie2.a(n & 0xF);
                return n >> 4;
            }
            return -1;
        }
        int n4 = ie2.a();
        n = ie2.a(n4);
        if ((n = this.a[n]) >= 0 && (n & 0xF) <= n4) {
            ie2.a(n & 0xF);
            return n >> 4;
        }
        return -1;
    }
}
