import java.io.OutputStream;

public final class fx
extends OutputStream {
    public final StringBuilder a = new StringBuilder();

    public final void write(int n) {
        this.a.append((char)n);
    }
}
