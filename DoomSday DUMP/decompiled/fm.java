/*
 * Duplicate member names detected
 */
public final class fm
extends RuntimeException {
    private int a;
    private Object a;
    private int b;

    public fm(int n, int n2, Object object) {
        this.b = n;
        this.a = n2;
        this.a = object;
    }

    public final String getMessage() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.a == 0) {
            stringBuffer.append("Unexpected character (").append(this.a).append(") at position ").append(this.b).append(".");
        } else if (this.a == 1) {
            stringBuffer.append("Unexpected token ").append(this.a).append(" at position ").append(this.b).append(".");
        } else if (this.a == 2) {
            stringBuffer.append("Unexpected exception at position ").append(this.b).append(": ").append(this.a);
        } else {
            stringBuffer.append("Unkown error at position ").append(this.b).append(".");
        }
        return stringBuffer.toString();
    }
}
