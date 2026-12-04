import java.io.InputStream;

public class hw
extends InputStream {
    protected InputStream a;

    protected hw(InputStream inputStream) {
        this.a = inputStream;
    }

    public int read() {
        return this.a.read();
    }

    public int read(byte[] byArray) {
        return this.read(byArray, 0, byArray.length);
    }

    public int read(byte[] byArray, int n, int n2) {
        return this.a.read(byArray, n, n2);
    }

    public long skip(long l) {
        return this.a.skip(l);
    }

    public int available() {
        return this.a.available();
    }

    public void close() {
        this.a.close();
    }

    public synchronized void mark(int n) {
        this.a.mark(n);
    }

    public synchronized void reset() {
        this.a.reset();
    }

    public boolean markSupported() {
        return this.a.markSupported();
    }
}
