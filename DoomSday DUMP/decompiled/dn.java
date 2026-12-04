/*
 * Duplicate member names detected
 */
final class dn {
    public dt a;
    public String a;

    public dn(dt dt2) {
        this.a = dt2;
        this.a = (String)dt2.get("id");
    }

    public final String toString() {
        return this.a;
    }
}
