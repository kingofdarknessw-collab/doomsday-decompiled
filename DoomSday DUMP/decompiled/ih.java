import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;

/*
 * Duplicate member names detected
 */
public final class ih
extends ib {
    private hn a;
    private if a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private boolean a = null;

    public ih(InputStream inputStream) {
        super(inputStream, new hy(true));
    }

    private void a() {
        ih ih2 = this;
        int n = ((InputStream)((Object)this.a)).read((byte[])this.a, 0, ((hn)this.a).length);
        ih2.a = (hn)n;
        ih2.f = n;
    }

    private int a(byte[] byArray, int n, int n2) {
        if (this.f <= 0) {
            this.a();
            if (this.f <= 0) {
                return -1;
            }
        }
        if (n2 > this.f) {
            n2 = this.f;
        }
        System.arraycopy(this.a, (int)(this.a - this.f), byArray, n, n2);
        this.f -= n2;
        return n2;
    }

    private void a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        while (n2 > 0) {
            int n3 = this.a(byArray, n, n2);
            if (n3 == -1) {
                throw new EOFException();
            }
            n += n3;
            n2 -= n3;
        }
    }

    private int a() {
        if (this.f <= 0) {
            this.a();
            if (this.f <= 0) {
                throw new ig("EOF in header");
            }
        }
        return this.a[this.a - this.f--] & 0xFF;
    }

    private int b() {
        return this.a() | this.a() << 8;
    }

    private int c() {
        return this.b() | this.b() << 16;
    }

    public final if a() {
        int n;
        if (this.a == null) {
            throw new IOException("Stream closed.");
        }
        if (this.a != null) {
            this.b();
        }
        if ((long)(n = this.c()) == 33639248L) {
            this.close();
            return null;
        }
        if ((long)n != 67324752L) {
            throw new ig("Wrong Local header signature: " + Integer.toHexString(n));
        }
        this.b();
        this.e = this.b();
        this.d = this.b();
        n = this.c();
        int n2 = this.c();
        this.b = this.c();
        this.c = this.c();
        int n3 = this.b();
        int n4 = this.b();
        if (this.d == 0 && this.b != this.c) {
            throw new ig("Stored, but compressed != uncompressed");
        }
        Object object = new byte[n3];
        this.a((byte[])object);
        try {
            object = new String((byte[])object, "UTF-8");
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            throw new Error();
        }
        this.a = new if((String)object);
        this.a = false;
        this.a.b(this.d);
        if ((this.e & 8) == 0) {
            this.a.d((long)n2 & 0xFFFFFFFFL);
            this.a.b((long)this.c & 0xFFFFFFFFL);
            this.a.c((long)this.b & 0xFFFFFFFFL);
        }
        this.a.a(n);
        if (n4 > 0) {
            byte[] byArray = new byte[n4];
            this.a(byArray);
            this.a.a(byArray);
        }
        if (this.d == 8 && this.f > 0) {
            System.arraycopy(this.a, (int)(this.a - this.f), this.a, 0, this.f);
            this.a = (hn)this.f;
            this.f = 0;
            ((hy)((Object)this.a)).a((byte[])this.a, (int)this.a);
        }
        return this.a;
    }

    private void b() {
        if (this.a == null) {
            throw new IOException("Stream closed.");
        }
        if (this.a == null) {
            return;
        }
        if (this.d == 8) {
            if ((this.e & 8) != 0) {
                byte[] byArray = new byte[2048];
                while (this.read(byArray) > 0) {
                }
                return;
            }
            this.b -= ((hy)((Object)this.a)).b();
            this.f = ((hy)((Object)this.a)).a();
        }
        if (this.f > this.b && this.b >= 0) {
            this.f -= this.b;
        } else {
            this.b -= this.f;
            this.f = 0;
            while (this.b != 0) {
                long l = ((InputStream)((Object)this.a)).skip((long)this.b & 0xFFFFFFFFL);
                if (l <= 0L) {
                    throw new ig("zip archive ends early.");
                }
                this.b = (int)((long)this.b - l);
            }
        }
        this.c = 0;
        this.a.a();
        if (this.d == 8) {
            ((hy)((Object)this.a)).a();
        }
        this.a = null;
        this.a = true;
    }

    public final int available() {
        if (this.a) {
            return 0;
        }
        return 1;
    }

    public final int read() {
        byte[] byArray = new byte[1];
        if (this.read(byArray, 0, 1) <= 0) {
            return -1;
        }
        return byArray[0] & 0xFF;
    }

    public final int read(byte[] byArray, int n, int n2) {
        if (n2 == 0) {
            return 0;
        }
        if (this.a == null) {
            throw new IOException("Stream closed.");
        }
        if (this.a == null) {
            return -1;
        }
        boolean bl = false;
        switch (this.d) {
            case 8: {
                n2 = super.read(byArray, n, n2);
                if (n2 >= 0) break;
                if (!((hy)((Object)this.a)).a()) {
                    throw new ig("Inflater not finished!?");
                }
                this.f = ((hy)((Object)this.a)).a();
                if ((this.e & 8) != 0) {
                    ih ih2 = this;
                    if ((long)ih2.c() != 134695760L) {
                        throw new ig("Data descriptor signature not found");
                    }
                    ih2.a.d((long)ih2.c() & 0xFFFFFFFFL);
                    ih2.b = ih2.c();
                    ih2.c = ih2.c();
                    ih2.a.b((long)ih2.c & 0xFFFFFFFFL);
                    ih2.a.c((long)ih2.b & 0xFFFFFFFFL);
                }
                if (((hy)((Object)this.a)).b() != this.b || ((hy)((Object)this.a)).c() != this.c) {
                    throw new ig("size mismatch: " + this.b + ";" + this.c + " <-> " + ((hy)((Object)this.a)).b() + ";" + ((hy)((Object)this.a)).c());
                }
                ((hy)((Object)this.a)).a();
                bl = true;
                break;
            }
            case 0: {
                if (n2 > this.b && this.b >= 0) {
                    n2 = this.b;
                }
                if ((n2 = this.a(byArray, n, n2)) > 0) {
                    this.b -= n2;
                    this.c -= n2;
                }
                if (this.b == 0) {
                    bl = true;
                    break;
                }
                if (n2 >= 0) break;
                throw new ig("EOF in stored block");
            }
        }
        if (n2 > 0) {
            this.a.a(byArray, n, n2);
        }
        if (bl) {
            if ((this.a.a() & 0xFFFFFFFFL) != this.a.d()) {
                throw new ig("CRC mismatch");
            }
            this.a.a();
            this.a = null;
            this.a = true;
        }
        return n2;
    }

    public final void close() {
        super.close();
        this.a = null;
        this.a = null;
        this.a = true;
    }
}
