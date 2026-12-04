/*
 * Duplicate member names detected
 */
public final class fb {
    public final int a;
    private String a;
    private String b;

    public fb(int n, String string, String string2) {
        this.a = n;
        this.a = string;
        this.b = string2;
    }

    public final String toString() {
        String string = "";
        if (this.a != null) {
            string = String.valueOf(string) + this.a;
        }
        if (this.a != null && this.b != null) {
            string = String.valueOf(string) + " - ";
        }
        if (this.b != null) {
            string = String.valueOf(string) + this.b;
        }
        return string;
    }
}
