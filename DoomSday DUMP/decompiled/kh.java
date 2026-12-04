import java.util.NoSuchElementException;
import java.util.Set;

/*
 * Duplicate member names detected
 */
public final class kh {
    private static final kc[] a = new kc[0];
    private String a;
    private String b;
    public final int a;
    private kc[] b;

    kh(String string, String string2, int n, Set set) {
        this.a = string;
        this.b = string2;
        this.a = n;
        this.b = set == null ? a : set.toArray(new kc[0]);
    }

    public final kc a(String string) {
        kc[] kcArray = this.b;
        int n = this.b.length;
        int n2 = 0;
        while (n2 < n) {
            kc kc2 = kcArray[n2];
            if (kc2.a.equals(string)) {
                return kc2;
            }
            ++n2;
        }
        throw new NoSuchElementException("No such field: ".concat(String.valueOf(string)));
    }

    public final long a(String object) {
        object = this.a((String)object);
        if (!((kc)object).a) {
            return ((kc)object).a;
        }
        throw new IllegalArgumentException("Instance field expected");
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder(this.a);
        if (this.b != null) {
            stringBuilder.append(" extends ").append(this.b);
        }
        stringBuilder.append(" @ ").append(this.a).append('\n');
        kc[] kcArray = this.b;
        int n = this.b.length;
        int n2 = 0;
        while (n2 < n) {
            kc kc2 = kcArray[n2];
            stringBuilder.append("  ").append(kc2).append('\n');
            ++n2;
        }
        return stringBuilder.toString();
    }
}
