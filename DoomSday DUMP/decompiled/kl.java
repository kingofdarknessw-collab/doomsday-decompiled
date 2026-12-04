import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.HashMap;

/*
 * Duplicate member names detected
 */
public final class kl
extends ClassLoader
implements jy {
    private HashMap a;
    private Class a;
    private Method a = new HashMap();
    private Method b;
    private Method c;
    private Method d;
    private Method e;
    private Method f;
    private static kl a;

    private kl() {
    }

    public final synchronized Class loadClass(String string) {
        Class<?> clazz = this.findLoadedClass(string);
        if (clazz == null) {
            byte[] byArray = (byte[])this.a.get(string);
            clazz = (Class<?>)byArray;
            if (byArray == null) {
                return super.loadClass(string);
            }
            return this.defineClass(string, (byte[])clazz, 0, ((Object)clazz).length);
        }
        return clazz;
    }

    public final long a(long l, long l2, int n) {
        try {
            Object[] objectArray = new Object[]{l, l2, (long)n, 4L};
            return (Long)kl.a.a.invoke(null, new Object[]{objectArray});
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final boolean a(long l, long l2, int[] nArray) {
        try {
            Object[] objectArray = new Object[]{l, l2, 32L, nArray};
            return kl.a.b.invoke(null, new Object[]{objectArray}) == Boolean.TRUE;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final boolean a(long l, long l2) {
        try {
            Object[] objectArray = new Object[]{l, l2, 32768L};
            return kl.a.c.invoke(null, new Object[]{objectArray}) == Boolean.TRUE;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final void a(long l, byte[] byArray, int n) {
        try {
            kl.a.d.invoke(null, l, byArray, 0, n);
            return;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final void b(long l, byte[] byArray, int n) {
        try {
            kl.a.e.invoke(null, l, byArray, 0, n);
            return;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final long a(long l, long l2) {
        try {
            return (Long)kl.a.f.invoke(null, l, l2);
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public static kl a() {
        if (a != null) {
            return a;
        }
        Object object = km.a();
        if (object == null) {
            throw new RuntimeException("Jna library not found");
        }
        a = new kl();
        System.setProperty("jna.nounpack", Boolean.TRUE.toString());
        System.setProperty("jna.boot.library.path", ((km)object).a.getParent());
        System.setProperty("jna.boot.library.name", ((km)object).a.getName().substring(0, ((km)object).a.getName().lastIndexOf(46)));
        String string = System.getProperty("java.io.tmpdir");
        System.setProperty("java.io.tmpdir", String.valueOf(string) + File.separator + "tmp");
        try {
            Object object2 = az.a(a.c);
            object2 = new ByteArrayInputStream((byte[])object2);
            DataInputStream dataInputStream = new DataInputStream((InputStream)object2);
            object2 = dataInputStream;
            int n = dataInputStream.read();
            int n2 = 0;
            while (n2 < n) {
                String string2 = ((DataInputStream)object2).readUTF();
                int n3 = ((FilterInputStream)object2).read();
                boolean bl = !string2.equals(((km)object).a);
                int n4 = 0;
                while (n4 < n3) {
                    String string3 = ((DataInputStream)object2).readUTF();
                    int n5 = ((DataInputStream)object2).readInt();
                    if (bl) {
                        ((FilterInputStream)object2).skip(n5);
                    } else {
                        byte[] byArray = new byte[n5];
                        ((DataInputStream)object2).readFully(byArray);
                        kl.a.a.put(string3.replace('\\', '.'), byArray);
                    }
                    ++n4;
                }
                ++n2;
            }
            a.a = a.loadClass("com.sun.jna.Native");
            kl.a.a = kl.a.a.getDeclaredMethod("VirtualAlloc", Object.class);
            kl.a.b = kl.a.a.getDeclaredMethod("VirtualProtect", Object.class);
            kl.a.c = kl.a.a.getDeclaredMethod("VirtualFree", Object.class);
            kl.a.f = kl.a.a.getDeclaredMethod("invoke", Long.TYPE, Long.TYPE);
            kl.a.e = kl.a.a.getDeclaredMethod("read", Long.TYPE, byte[].class, Integer.TYPE, Integer.TYPE);
            kl.a.d = kl.a.a.getDeclaredMethod("write", Long.TYPE, byte[].class, Integer.TYPE, Integer.TYPE);
            kl.a.a.getName();
            object = a;
            return object;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
        finally {
            System.setProperty("java.io.tmpdir", string);
        }
    }

    public static void main(String[] object) {
        object = kl.a();
        long l = ((kl)object).a(0L, 16534L, 4096);
        System.out.println(Long.toHexString(l));
        byte[] byArray = new byte[8];
        byArray[0] = 72;
        byArray[1] = -57;
        byArray[2] = -64;
        byArray[3] = 35;
        byArray[4] = 49;
        byArray[7] = -61;
        byte[] byArray2 = byArray;
        ((kl)object).a(l, byArray2, 8);
        ((kl)object).a(l, 16534L, null);
        System.out.println(String.valueOf(Long.toHexString(l)) + " " + Long.toHexString(((kl)object).a(l, 0L)));
        ((kl)object).a(l, 1174L);
        ((kl)object).b(l, byArray2, 8);
    }
}
