/*
 * Duplicate member names detected
 */
public final class hm {
    private int a = 1;

    public final void a() {
        this.a = 1;
    }

    public final void a(byte[] byArray, int n, int n2) {
        int n3 = this.a & 0xFFFF;
        int n4 = this.a >>> 16;
        while (n2 > 0) {
            int n5 = 3800;
            if (3800 > n2) {
                n5 = n2;
            }
            n2 -= n5;
            while (--n5 >= 0) {
                n4 += (n3 += byArray[n++] & 0xFF);
            }
            n3 %= 65521;
            n4 %= 65521;
        }
        this.a = n4 << 16 | n3;
    }

    public final long a() {
        return (long)this.a & 0xFFFFFFFFL;
    }
}
