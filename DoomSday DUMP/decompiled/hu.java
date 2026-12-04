import java.io.OutputStream;

/*
 * Duplicate member names detected
 */
public class hu
extends hx {
    private byte[] a;
    protected hp a = new byte[4096];

    private void b() {
        while (!this.a.b()) {
            int n = this.a.a(this.a, 0, this.a.length);
            if (n <= 0) break;
            this.a.write(this.a, 0, n);
        }
        if (!this.a.b()) {
            throw new Error("Can't deflate all input?");
        }
    }

    public hu(OutputStream outputStream, hp hp2) {
        this(outputStream, hp2, 0);
    }

    private hu(OutputStream outputStream, hp hp2, byte by) {
        super(outputStream);
        this.a = hp2;
    }

    public void flush() {
        this.a.b();
        this.b();
        this.a.flush();
    }

    public void a() {
        this.a.c();
        while (!this.a.a()) {
            int n = this.a.a(this.a, 0, this.a.length);
            if (n <= 0) break;
            this.a.write(this.a, 0, n);
        }
        if (!this.a.a()) {
            throw new Error("Can't deflate all input?");
        }
        this.a.flush();
    }

    public void close() {
        this.a();
        this.a.close();
    }

    public void write(int n) {
        byte[] byArray = new byte[1];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)n;
        this.write(byArray2, 0, 1);
    }

    public void write(byte[] byArray, int n, int n2) {
        this.a.a(byArray, n, n2);
        this.b();
    }
}
