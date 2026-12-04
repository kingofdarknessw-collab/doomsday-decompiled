/*
 * Duplicate member names detected
 */
public final class hn {
    private int a = 0;
    private static int[] a;

    static {
        int[] nArray = new int[256];
        int n = 0;
        while (n < 256) {
            int n2 = n;
            int n3 = 8;
            while (--n3 >= 0) {
                if ((n2 & 1) != 0) {
                    n2 = 0xEDB88320 ^ n2 >>> 1;
                    continue;
                }
                n2 >>>= 1;
            }
            nArray[n] = n2;
            ++n;
        }
        a = nArray;
    }

    public final long a() {
        return (long)this.a & 0xFFFFFFFFL;
    }

    public final void a() {
        this.a = 0;
    }

    public final void a(byte[] byArray, int n, int n2) {
        int n3 = ~this.a;
        while (--n2 >= 0) {
            n3 = a[(n3 ^ byArray[n++]) & 0xFF] ^ n3 >>> 8;
        }
        this.a = ~n3;
    }
}
