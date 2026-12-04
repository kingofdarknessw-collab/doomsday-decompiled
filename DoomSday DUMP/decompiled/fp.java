/*
 * Duplicate member names detected
 */
public final class fp
extends Enum {
    public static final /* enum */ fp a = new fp("MX", 0);
    public static final /* enum */ fp b = new fp("NS", 1);
    public static final /* enum */ fp c = new fp("A", 2);
    public static final /* enum */ fp d = new fp("AAAA", 3);
    public static final /* enum */ fp e = new fp("CNAME", 4);
    private static final /* synthetic */ fp[] a;

    static {
        a = new fp[]{a, b, c, d, e};
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private fp() {
        void var2_-1;
        void var1_-1;
    }

    public static fp[] a() {
        fp[] fpArray = a;
        int n = fpArray.length;
        fp[] fpArray2 = new fp[n];
        System.arraycopy(a, 0, fpArray2, 0, n);
        return fpArray2;
    }
}
