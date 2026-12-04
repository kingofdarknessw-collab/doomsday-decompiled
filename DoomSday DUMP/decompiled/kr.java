import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

public final class kr
extends ko {
    private static byte[] c(long l, long l2, long l3, long l4) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(-217112837);
            dataOutputStream.write(85);
            dataOutputStream.write(184);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l));
            dataOutputStream.write(185);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l2));
            dataOutputStream.write(186);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l3));
            dataOutputStream.writeShort(35301);
            dataOutputStream.write(87);
            dataOutputStream.write(191);
            dataOutputStream.writeInt(Integer.reverseBytes(-1));
            dataOutputStream.write(86);
            dataOutputStream.write(190);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l4));
            dataOutputStream.write(83);
            dataOutputStream.write(187);
            dataOutputStream.writeInt(Integer.reverseBytes(0));
            dataOutputStream.write(104);
            dataOutputStream.writeInt(Integer.reverseBytes(0));
            dataOutputStream.write(85);
            dataOutputStream.writeInt(-1955847164);
            dataOutputStream.writeInt(1711215888);
            dataOutputStream.write(0);
            dataOutputStream.write(0);
            dataOutputStream.write(0);
            dataOutputStream.write(93);
            dataOutputStream.write(131);
            dataOutputStream.write(196);
            dataOutputStream.write(4);
            dataOutputStream.write(91);
            dataOutputStream.write(94);
            dataOutputStream.write(95);
            dataOutputStream.write(93);
            dataOutputStream.write(195);
            return byteArrayOutputStream.toByteArray();
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    private static byte[] d(long l, long l2, long l3, long l4) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(-217112837);
            dataOutputStream.write(85);
            dataOutputStream.write(184);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l));
            dataOutputStream.write(185);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l3));
            dataOutputStream.write(186);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l4));
            dataOutputStream.writeShort(35301);
            dataOutputStream.write(83);
            dataOutputStream.write(187);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l2));
            dataOutputStream.writeInt(1711215888);
            dataOutputStream.write(0);
            dataOutputStream.write(0);
            dataOutputStream.write(0);
            dataOutputStream.write(91);
            dataOutputStream.write(93);
            dataOutputStream.write(195);
            return byteArrayOutputStream.toByteArray();
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    private static byte[] c(long l, long l2, long l3) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(-217112837);
            dataOutputStream.write(184);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l));
            dataOutputStream.write(186);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l2));
            dataOutputStream.write(185);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l3));
            dataOutputStream.writeShort(34778);
            dataOutputStream.writeInt(1711215888);
            dataOutputStream.write(0);
            dataOutputStream.write(0);
            dataOutputStream.write(0);
            dataOutputStream.writeShort(34778);
            dataOutputStream.write(195);
            return byteArrayOutputStream.toByteArray();
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final byte[] a(long l, long l2, long l3) {
        return kr.d(l, l2, l3);
    }

    private static byte[] d(long l, long l2, long l3) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(-217112837);
            dataOutputStream.write(184);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l));
            dataOutputStream.write(104);
            dataOutputStream.writeInt(Integer.reverseBytes(0));
            dataOutputStream.write(104);
            dataOutputStream.writeInt(Integer.reverseBytes(0));
            dataOutputStream.write(104);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l3));
            dataOutputStream.write(104);
            dataOutputStream.writeInt(Integer.reverseBytes((int)l2));
            dataOutputStream.writeShort(65488);
            dataOutputStream.write(131);
            dataOutputStream.write(196);
            dataOutputStream.write(16);
            dataOutputStream.write(195);
            return byteArrayOutputStream.toByteArray();
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final byte[] a(long l, long l2, long l3, long l4) {
        return kr.c(l, l2, l3, l4);
    }

    public static void main(String[] objectArray) {
        Object[] objectArray2 = objectArray = (Object[])kr.d(1448436203L, 1448436203L, 0L);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('\"');
        int n = 0;
        while (n < objectArray2.length) {
            String string = Integer.toHexString(objectArray2[n] & 0xFF);
            if (string.length() == 1) {
                string = "0".concat(String.valueOf(string));
            }
            stringBuilder.append("\\x");
            stringBuilder.append(string);
            ++n;
        }
        stringBuilder.append('\"');
        System.out.println(stringBuilder.toString());
        System.out.println();
        System.out.println(objectArray.length);
    }

    public final byte[] b(long l, long l2, long l3, long l4) {
        return kr.d(l, l2, l3, l4);
    }

    public final byte[] b(long l, long l2, long l3) {
        return kr.c(l, l2, l3);
    }
}
