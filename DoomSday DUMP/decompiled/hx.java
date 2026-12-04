import java.io.IOException;
import java.io.OutputStream;

public class hx
extends OutputStream {
    protected OutputStream a;

    public hx(OutputStream outputStream) {
        this.a = outputStream;
    }

    public void write(int n) {
        this.a.write(n);
    }

    public void write(byte[] byArray) {
        this.write(byArray, 0, byArray.length);
    }

    public void write(byte[] byArray, int n, int n2) {
        if ((n | n2 | byArray.length - (n2 + n) | n + n2) < 0) {
            throw new IndexOutOfBoundsException();
        }
        int n3 = 0;
        while (n3 < n2) {
            this.write(byArray[n + n3]);
            ++n3;
        }
    }

    public void flush() {
        this.a.flush();
    }

    public void close() {
        try {
            this.flush();
        }
        catch (IOException iOException) {}
        this.a.close();
    }
}
