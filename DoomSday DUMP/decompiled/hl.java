/*
 * Duplicate member names detected
 */
public final class hl {
    public int a;
    public Object a = null;

    public hl(int n, Object object) {
        this.a = n;
        this.a = object;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.a == 0) {
            stringBuffer.append("VALUE(").append(this.a).append(")");
        } else if (this.a == 1) {
            stringBuffer.append("LEFT BRACE({)");
        } else if (this.a == 2) {
            stringBuffer.append("RIGHT BRACE(})");
        } else if (this.a == 3) {
            stringBuffer.append("LEFT SQUARE([)");
        } else if (this.a == 4) {
            stringBuffer.append("RIGHT SQUARE(])");
        } else if (this.a == 5) {
            stringBuffer.append("COMMA(,)");
        } else if (this.a == 6) {
            stringBuffer.append("COLON(:)");
        } else if (this.a == -1) {
            stringBuffer.append("END OF FILE");
        }
        return stringBuffer.toString();
    }
}
