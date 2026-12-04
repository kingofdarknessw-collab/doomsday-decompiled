import java.io.IOException;
import java.io.InputStream;

/*
 * Duplicate member names detected
 */
public class ib
extends hw {
    protected hy a;
    protected byte[] a;
    protected int a;
    private byte[] b = new byte[1];

    public ib(InputStream inputStream, hy hy2) {
        this(inputStream, hy2, 0);
    }

    private ib(InputStream inputStream, hy hy2, byte by) {
        super(inputStream);
        if (inputStream == null) {
            throw new NullPointerException("in may not be null");
        }
        if (hy2 == null) {
            throw new NullPointerException("inf may not be null");
        }
        this.a = hy2;
        this.a = new byte[4096];
    }

    public int available() {
        if (this.a == null) {
            throw new IOException("stream closed");
        }
        if (this.a.a()) {
            return 0;
        }
        return 1;
    }

    public synchronized void close() {
        if (this.a != null) {
            ((InputStream)((Object)this.a)).close();
        }
        this.a = null;
    }

    public int read() {
        ib ib2 = this;
        if (ib2.read(ib2.b, 0, 1) > 0) {
            return this.b[0] & 0xFF;
        }
        return -1;
    }

    public int read(byte[] byArray, int n, int n2) {
        if (this.a == null) {
            throw new IOException("stream closed");
        }
        if (n2 == 0) {
            return 0;
        }
        while (true) {
            int n3;
            try {
                n3 = this.a.a(byArray, n, n2);
            }
            catch (ho ho2) {
                throw new ig(ho2.getMessage());
            }
            if (n3 > 0) {
                return n3;
            }
            if (this.a.b() | this.a.a()) {
                return -1;
            }
            if (!this.a.c()) break;
            ib ib2 = this;
            if (ib2.a == null) {
                throw new ig("InflaterInputStream is closed");
            }
            ib2.a = ((InputStream)((Object)ib2.a)).read(ib2.a, 0, ib2.a.length);
            if (ib2.a < 0) {
                throw new ig("Deflated stream ends early.");
            }
            ib2.a.a(ib2.a, ib2.a);
        }
        throw new Error("Don't know what to do");
    }

    public long skip(long l) {
        if (this.a == null) {
            throw new IOException("stream closed");
        }
        if (l < 0L) {
            throw new IllegalArgumentException();
        }
        if (l == 0L) {
            return 0L;
        }
        int n = (int)Math.min(l, 2048L);
        byte[] byArray = new byte[n];
        long l2 = 0L;
        while (l > 0L) {
            if ((n = this.read(byArray, 0, n)) <= 0) break;
            l -= (long)n;
            l2 += (long)n;
            n = (int)Math.min(l, 2048L);
        }
        return l2;
    }

    public boolean markSupported() {
        return false;
    }

    public void mark(int n) {
    }

    public void reset() {
        throw new IOException("reset not supported");
    }
}
