/*
 * Duplicate member names detected
 */
public final class kc
implements Comparable {
    public final String a;
    private String b;
    public final long a;
    public final boolean a;

    kc(String string, String string2, long l, boolean bl) {
        this.a = string;
        this.b = string2;
        this.a = l;
        this.a = bl;
    }

    public final String toString() {
        if (this.a) {
            return "static " + this.b + ' ' + this.a + " @ 0x" + Long.toHexString(this.a);
        }
        return String.valueOf(this.b) + ' ' + this.a + " @ " + this.a;
    }

    public final /* synthetic */ int compareTo(Object object) {
        kc kc2 = (kc)object;
        object = this;
        if (((kc)object).a != kc2.a) {
            if (((kc)object).a) {
                return -1;
            }
            return 1;
        }
        return Long.compare(((kc)object).a, kc2.a);
    }
}
