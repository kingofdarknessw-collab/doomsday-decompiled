import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;

/*
 * Duplicate member names detected
 */
public final class kk
implements jy {
    private static NativeLibrary a;

    private static NativeLibrary a() {
        if (a == null) {
            a = NativeLibrary.getInstance((String)"kernel32");
        }
        return a;
    }

    public final void a(long l, byte[] byArray, int n) {
        new Pointer(l).write(0L, byArray, 0, n);
    }

    public final void b(long l, byte[] byArray, int n) {
        new Pointer(l).read(0L, byArray, 0, n);
    }

    public final boolean a(long l, long l2, int[] nArray) {
        Memory memory = new Memory(4L);
        Pointer pointer = kk.a().getFunction("VirtualProtect").invokePointer(new Object[]{new Pointer(l), new Pointer(l2), 32, memory});
        if (nArray != null) {
            nArray[0] = memory.getInt(0L);
        }
        if (pointer == null) {
            return false;
        }
        return Pointer.nativeValue((Pointer)pointer) == 1L;
    }

    public final boolean a(long l, long l2) {
        Pointer pointer = kk.a().getFunction("VirtualFree").invokePointer(new Object[]{new Pointer(l), new Pointer(l2), 32768});
        if (pointer == null) {
            return false;
        }
        return Pointer.nativeValue((Pointer)pointer) == 1L;
    }

    public final long a(long l, long l2, int n) {
        return Pointer.nativeValue((Pointer)kk.a().getFunction("VirtualAlloc").invokePointer(new Object[]{new Pointer(l), new Pointer(l2), n, 4}));
    }

    public final long a(long l, long l2) {
        Pointer pointer = Function.getFunction((Pointer)new Pointer(l)).invokePointer(new Object[]{new Pointer(l2)});
        if (pointer == null) {
            return 0L;
        }
        return Pointer.nativeValue((Pointer)pointer);
    }
}
