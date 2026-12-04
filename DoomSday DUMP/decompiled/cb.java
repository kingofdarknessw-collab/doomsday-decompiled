import java.net.ServerSocket;
import java.net.Socket;

/*
 * Duplicate member names detected
 */
public abstract class cb {
    private static volatile int a;
    public volatile ServerSocket a;
    public volatile ServerSocket b;
    public volatile Socket a;
    public volatile Socket b;
    public volatile boolean a;
    public Thread a;
    public Thread b;
    private Object a;
    private volatile Throwable a;
    private volatile long a = new Object();

    public cb() {
        ++a;
    }

    public final synchronized void b(String object, Throwable throwable) {
        if (this.a) {
            return;
        }
        if (throwable != null) {
            this.a = true;
            this.d();
        }
        this.a((String)object, throwable);
        this.a = throwable;
        if (this.a != null) {
            object = this.a;
            synchronized (object) {
                this.a.notifyAll();
                return;
            }
        }
    }

    public final void c() {
        try {
            this.a.interrupt();
        }
        catch (Throwable throwable) {}
        try {
            this.b.interrupt();
        }
        catch (Throwable throwable) {}
        this.d();
    }

    private void d() {
        try {
            this.a.close();
        }
        catch (Throwable throwable) {}
        try {
            this.b.close();
        }
        catch (Throwable throwable) {}
        try {
            this.a.close();
        }
        catch (Throwable throwable) {}
        try {
            this.b.close();
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void a(String var1, Throwable var2);

    public abstract void a(long var1);

    public final synchronized void b(long l) {
        this.a = true;
        this.d();
        this.a(l);
        this.a = l;
        Object object = this.a;
        synchronized (object) {
            this.a.notifyAll();
            return;
        }
    }
}
