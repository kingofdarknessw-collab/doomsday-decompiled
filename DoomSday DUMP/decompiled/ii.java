import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Enumeration;
import java.util.Vector;

/*
 * Duplicate member names detected
 */
public final class ii
extends hu {
    private Vector a;
    private hn a;
    private if a;
    private int a;
    private int b;
    private int c = 0;
    private byte[] a = new byte[0];
    private int d = 8;

    public ii(OutputStream outputStream) {
        super(outputStream, new hp(true));
    }

    public final void b() {
        ((hp)((Object)this.a)).a(9);
    }

    private void a(int n) {
        ((OutputStream)((Object)this.a)).write(n & 0xFF);
        ((OutputStream)((Object)this.a)).write(n >> 8 & 0xFF);
    }

    private void b(int n) {
        this.a(n);
        this.a(n >> 16);
    }

    public final void a(if if_) {
        byte[] byArray;
        if (this.a == null) {
            throw new ig("ZipOutputStream was finished");
        }
        int n = if_.b();
        int n2 = 0;
        if (n == -1) {
            n = this.d;
        }
        if (n == 0) {
            if (if_.c() >= 0L) {
                if (if_.b() < 0L) {
                    if if_2 = if_;
                    if_2.b(if_2.c());
                } else if (if_.b() != if_.c()) {
                    throw new ig("Method STORED, but compressed size != size");
                }
            } else {
                if if_3 = if_;
                if_3.c(if_3.b());
            }
            if (if_.b() < 0L) {
                throw new ig("Method STORED, but size not set");
            }
            if (if_.d() < 0L) {
                throw new ig("Method STORED, but crc not set");
            }
        } else if (n == 8 && (if_.c() < 0L || if_.b() < 0L || if_.d() < 0L)) {
            n2 = 8;
        }
        if (this.a != null) {
            this.c();
        }
        if (if_.a() < 0L) {
            if_.a(System.currentTimeMillis());
        }
        if_.a = n2;
        if_.b = this.c;
        if_.b(n);
        this.a = n;
        this.b(67324752);
        this.a(n == 0 ? 10 : 20);
        this.a(n2);
        this.a(n);
        this.b(if_.a());
        if ((n2 & 8) == 0) {
            this.b((int)if_.d());
            this.b((int)if_.c());
            this.b((int)if_.b());
        } else {
            this.b(0);
            this.b(0);
            this.b(0);
        }
        try {
            byArray = if_.a().getBytes("UTF-8");
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            throw new Error();
        }
        if (byArray.length > 65535) {
            throw new ig("Name too long.");
        }
        byte[] byArray2 = if_.a();
        if (byArray2 == null) {
            byArray2 = new byte[]{};
        }
        this.a(byArray.length);
        this.a(byArray2.length);
        ((OutputStream)((Object)this.a)).write(byArray);
        ((OutputStream)((Object)this.a)).write(byArray2);
        this.c += 30 + byArray.length + byArray2.length;
        this.a = if_;
        this.a.a();
        if (n == 8) {
            ((hp)((Object)this.a)).a();
        }
        this.b = 0;
    }

    public final void c() {
        int n;
        if (this.a == null) {
            throw new ig("No open entry");
        }
        if (this.a == 8) {
            super.a();
        }
        int n2 = n = this.a == 8 ? ((hp)((Object)this.a)).a() : this.b;
        if (this.a.b() < 0L) {
            this.a.b((long)this.b);
        } else if (this.a.b() != (long)this.b) {
            throw new ig("size was " + this.b + ", but I expected " + this.a.b());
        }
        if (this.a.c() < 0L) {
            this.a.c(n);
        } else if (this.a.c() != (long)n) {
            throw new ig("compressed size was " + n + ", but I expected " + this.a.b());
        }
        if (this.a.d() < 0L) {
            this.a.d(this.a.a());
        } else if (this.a.d() != this.a.a()) {
            throw new ig("crc was " + Long.toString(this.a.a(), 16) + ", but I expected " + Long.toString(this.a.d(), 16));
        }
        this.c += n;
        if (this.a == 8 && (this.a.a & 8) != 0) {
            this.b(134695760);
            ii ii2 = this;
            ii2.b((int)ii2.a.d());
            ii ii3 = this;
            ii3.b((int)ii3.a.c());
            ii ii4 = this;
            ii4.b((int)ii4.a.b());
            this.c += 16;
        }
        this.a.addElement(this.a);
        this.a = null;
    }

    public final void write(byte[] byArray, int n, int n2) {
        if (this.a == null) {
            throw new ig("No open entry.");
        }
        switch (this.a) {
            case 8: {
                super.write(byArray, n, n2);
                break;
            }
            case 0: {
                ((OutputStream)((Object)this.a)).write(byArray, n, n2);
            }
        }
        this.a.a(byArray, n, n2);
        this.b += n2;
    }

    public final void a() {
        if (this.a == null) {
            return;
        }
        if (this.a != null) {
            this.c();
        }
        int n = 0;
        int n2 = 0;
        Enumeration enumeration = this.a.elements();
        while (enumeration.hasMoreElements()) {
            byte[] byArray;
            if if_ = (if)enumeration.nextElement();
            int n3 = if_.b();
            this.b(33639248);
            this.a(n3 == 0 ? 10 : 20);
            this.a(n3 == 0 ? 10 : 20);
            this.a(if_.a);
            this.a(n3);
            this.b(if_.a());
            this.b((int)if_.d());
            this.b((int)if_.c());
            this.b((int)if_.b());
            try {
                byArray = if_.a().getBytes("UTF-8");
            }
            catch (UnsupportedEncodingException unsupportedEncodingException) {
                throw new Error();
            }
            if (byArray.length > 65535) {
                throw new ig("Name too long.");
            }
            byte[] byArray2 = if_.a();
            if (byArray2 == null) {
                byArray2 = new byte[]{};
            }
            Object object = if_.b();
            try {
                object = object != null ? ((String)object).getBytes("UTF-8") : new byte[]{};
            }
            catch (UnsupportedEncodingException unsupportedEncodingException) {
                throw new Error();
            }
            if (((Object)object).length > 65535) {
                throw new ig("Comment too long.");
            }
            this.a(byArray.length);
            this.a(byArray2.length);
            this.a(((Object)object).length);
            this.a(0);
            this.a(0);
            this.b(0);
            this.b(if_.b);
            ((OutputStream)((Object)this.a)).write(byArray);
            ((OutputStream)((Object)this.a)).write(byArray2);
            ((OutputStream)((Object)this.a)).write((byte[])object);
            ++n;
            n2 += 46 + byArray.length + byArray2.length + ((Object)object).length;
        }
        this.b(101010256);
        this.a(0);
        this.a(0);
        this.a(n);
        this.a(n);
        this.b(n2);
        ii ii2 = this;
        ii2.b(ii2.c);
        ii ii3 = this;
        ii3.a(ii3.a.length);
        ((OutputStream)((Object)this.a)).write(this.a);
        ((OutputStream)((Object)this.a)).flush();
        this.a = null;
    }
}
