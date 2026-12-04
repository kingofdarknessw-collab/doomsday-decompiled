import java.io.DataOutputStream;

/*
 * Duplicate member names detected
 */
public final class kb {
    public final long a;
    public final long b;
    public final String a;

    private static int a(int n, int n2, int n3) {
        int n4;
        if (n2 < 0 || n2 > 65535) {
            throw new RuntimeException();
        }
        if (n < 0 || n > 31) {
            throw new RuntimeException();
        }
        int n5 = n4 = n3 == 0 ? -763363328 : -226492416;
        if (n3 == 0) {
            n3 = 0;
        } else if (n3 == 16) {
            n3 = 0x200000;
        } else if (n3 == 32) {
            n3 = 0x400000;
        } else if (n3 == 48) {
            n3 = 0x600000;
        } else {
            throw new RuntimeException();
        }
        return n4 | n3 | n2 << 5 | n;
    }

    public static void a(int n, long l, DataOutputStream dataOutputStream) {
        try {
            if (l == 0L) {
                dataOutputStream.writeInt(Integer.reverseBytes(kb.a(n, 0, 0)));
                return;
            }
            long l2 = l & 0xFFFFL;
            long l3 = l & 0xFFFF0000L;
            long l4 = l & 0xFFFF00000000L;
            long l5 = l & 0xFFFF000000000000L;
            if (l2 != 0L || l3 == 0L || l4 == 0L || l5 == 0L) {
                dataOutputStream.writeInt(Integer.reverseBytes(kb.a(n, (int)l2, 0)));
            }
            if (l3 != 0L) {
                dataOutputStream.writeInt(Integer.reverseBytes(kb.a(n, (int)(l3 >>> 16), 16)));
            }
            if (l4 != 0L) {
                dataOutputStream.writeInt(Integer.reverseBytes(kb.a(n, (int)(l4 >>> 32), 32)));
            }
            if (l5 != 0L) {
                dataOutputStream.writeInt(Integer.reverseBytes(kb.a(n, (int)(l5 >>> 48), 48)));
                return;
            }
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public kb(long l, long l2, String string) {
        this.a = l;
        this.b = l2;
        this.a = string;
    }
}
