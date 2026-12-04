import com.sun.jna.Function;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;

public final class kj
implements ju {
    private static NativeLibrary a;

    public kj() {
        kj.a();
    }

    private static NativeLibrary a() {
        if (a == null) {
            try {
                a = NativeLibrary.getInstance((String)"libdyld.dylib");
                System.out.println("Libc1");
            }
            catch (Throwable throwable) {
                try {
                    a = NativeLibrary.getInstance((String)"/usr/lib/system/libdyld.dylib");
                    System.out.println("Libc2");
                }
                catch (Throwable throwable2) {
                    a = NativeLibrary.getInstance((String)"/usr/lib/libSystem.B.dylib");
                    System.out.println("Libc3");
                }
            }
        }
        return a;
    }

    public final void a(long l, byte[] byArray, int n) {
        new Pointer(l).write(0L, byArray, 0, n);
    }

    public final int a(long l, long l2, int n) {
        Pointer pointer = kj.a().getFunction("mprotect").invokePointer(new Object[]{new Pointer(l), new Pointer(l2), n});
        if (pointer == null) {
            return 0;
        }
        return (int)Pointer.nativeValue((Pointer)pointer);
    }

    public final int a(long l, long l2) {
        Pointer pointer = kj.a().getFunction("munmap").invokePointer(new Object[]{new Pointer(l), new Pointer(l2)});
        if (pointer == null) {
            return 0;
        }
        return (int)Pointer.nativeValue((Pointer)pointer);
    }

    public final long a(long l, int n, int n2) {
        Pointer pointer = kj.a().getFunction("mmap").invokePointer(new Object[]{new Pointer(0L), new Pointer(l), n, n2, -1, new Pointer(0L)});
        if (pointer == null) {
            return 0L;
        }
        return Pointer.nativeValue((Pointer)pointer);
    }

    public final long a(long l, long l2, long l3) {
        Pointer pointer = Function.getFunction((Pointer)new Pointer(l)).invokePointer(new Object[]{new Pointer(l2), new Pointer(l3), new Pointer(0L), new Pointer(0L)});
        if (pointer == null) {
            return 0L;
        }
        return Pointer.nativeValue((Pointer)pointer);
    }
}
