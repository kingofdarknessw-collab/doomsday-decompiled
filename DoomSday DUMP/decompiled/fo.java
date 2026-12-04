/*
 * Duplicate member names detected
 */
public abstract class fo {
    public final int b;
    private int a;
    public final String a;
    public final long a;
    public final String b;
    public String c;
    public boolean a;

    public fo(int n, int n2, String string, String string2, long l, String string3) {
        this.b = n;
        this.a = n2;
        this.a = string;
        this.b = string2;
        this.a = l;
        this.c = string3;
    }

    public int hashCode() {
        return this.b;
    }

    public final String a() {
        String string = b.a(this.a);
        if (string.equals("?")) {
            return "";
        }
        return string;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        object = (fo)object;
        return this.b == ((fo)object).b;
    }
}
