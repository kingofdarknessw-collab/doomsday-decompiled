import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.Iterator;

public final class kq
extends ko {
    private static int a = 1;
    private static int b = 2;
    private static int c = 3;
    private static int d = 4;
    private static int e = 5;
    private static int f = 8;

    private static int a(int n, int n2, int n3) {
        int n4;
        if (n2 < 0 || n2 > 65535) {
            System.out.println(n2);
            throw new RuntimeException("Invalid value");
        }
        if (n < 0 || n > 31) {
            throw new RuntimeException("Invalid register");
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
            throw new RuntimeException("Invalid shift");
        }
        return n4 | n3 | n2 << 5 | n;
    }

    private static void a(int n, long l, ArrayList arrayList) {
        if (l == 0L) {
            arrayList.add(kq.a(n, 0, 0));
            return;
        }
        long l2 = l & 0xFFFFL;
        long l3 = l & 0xFFFF0000L;
        long l4 = l & 0xFFFF00000000L;
        long l5 = l & 0xFFFF000000000000L;
        if (l2 != 0L || l3 == 0L || l4 == 0L || l5 == 0L) {
            arrayList.add(kq.a(n, (int)l2, 0));
        }
        if (l3 != 0L) {
            arrayList.add(kq.a(n, (int)(l3 >>> 16), 16));
        }
        if (l4 != 0L) {
            arrayList.add(kq.a(n, (int)(l4 >>> 32), 32));
        }
        if (l5 != 0L) {
            arrayList.add(kq.a(n, (int)(l5 >>> 48), 48));
        }
    }

    public final byte[] a(long l, long l2, long l3) {
        long l4 = l3;
        long l5 = l2;
        long l6 = l;
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        kq.a(6, l6, arrayList);
        kq.a(0, l5, arrayList);
        kq.a(1, l4, arrayList);
        kq.a(2, 0L, arrayList);
        kq.a(3, 0L, arrayList);
        arrayList.add(-700514112);
        arrayList.add(-698416192);
        return kq.a(arrayList);
    }

    public final byte[] a(long l, long l2, long l3, long l4) {
        long l5 = l4;
        long l6 = l3;
        long l7 = l2;
        long l8 = l;
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        kq.a(0, 0L, arrayList);
        kq.a(a, l7, arrayList);
        kq.a(b, l6, arrayList);
        kq.a(c, l5, arrayList);
        kq.a(d, -1L, arrayList);
        kq.a(e, 0L, arrayList);
        kq.a(f, l8, arrayList);
        arrayList.add(-738197503);
        arrayList.add(-698416192);
        return kq.a(arrayList);
    }

    public final byte[] b(long l, long l2, long l3, long l4) {
        long l5 = l4;
        long l6 = l3;
        long l7 = l2;
        long l8 = l;
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        kq.a(0, l7, arrayList);
        kq.a(a, l6, arrayList);
        kq.a(b, l5, arrayList);
        kq.a(f, l8, arrayList);
        arrayList.add(-738197503);
        arrayList.add(-698416192);
        return kq.a(arrayList);
    }

    public final byte[] b(long l, long l2, long l3) {
        long l4 = l3;
        long l5 = l2;
        long l6 = l;
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        kq.a(0, l5, arrayList);
        kq.a(a, l4, arrayList);
        kq.a(f, l6, arrayList);
        arrayList.add(-738197503);
        arrayList.add(-698416192);
        return kq.a(arrayList);
    }

    private static byte[] a(ArrayList serializable) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            Iterator iterator = ((ArrayList)serializable).iterator();
            while (iterator.hasNext()) {
                serializable = (Integer)iterator.next();
                dataOutputStream.writeInt(Integer.reverseBytes((Integer)serializable));
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static String a(byte[] byArray) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('\"');
        int n = 0;
        while (n < byArray.length) {
            String string = Integer.toHexString(byArray[n] & 0xFF);
            if (string.length() == 1) {
                string = "0".concat(String.valueOf(string));
            }
            stringBuilder.append("\\x");
            stringBuilder.append(string);
            if ((n + 1) % 4 == 0) {
                stringBuilder.append("\"\n\"");
            }
            ++n;
        }
        return stringBuilder.substring(0, stringBuilder.length() - 1);
    }

    public static void main(String[] object) {
        object = new ArrayList();
        kq.a(16, 365072222328L, (ArrayList)object);
        object.add(-702610944);
        object = kq.a((ArrayList)object);
        System.out.println(kq.a((byte[])object));
        System.out.println();
        System.out.println(((String[])object).length);
    }
}
