import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

public final class ks
extends ko {
    private static int a = 1;
    private static int b = 2;
    private static int c = 6;
    private static int d = 7;
    private static int e = 8;
    private static int f = 9;
    private static int g = 10;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(DataOutputStream dataOutputStream, int n, long l) {
        if (n >= e) {
            if (l > 0xFFFFFFFFL || l < 0L) {
                dataOutputStream.write(73);
                if (n == g) {
                    dataOutputStream.write(186);
                } else if (n == e) {
                    dataOutputStream.write(184);
                } else {
                    if (n != f) throw new RuntimeException("Unknown register");
                    dataOutputStream.write(185);
                }
            } else {
                dataOutputStream.write(73);
                dataOutputStream.write(199);
                if (n == g) {
                    dataOutputStream.write(194);
                } else if (n == e) {
                    dataOutputStream.write(192);
                } else {
                    if (n != f) throw new RuntimeException("Unknown register");
                    dataOutputStream.write(193);
                }
            }
        } else if (l > 0xFFFFFFFFL || l < 0L) {
            dataOutputStream.write(72);
            if (n == 0) {
                dataOutputStream.write(184);
            } else if (n == a) {
                dataOutputStream.write(185);
            } else if (n == d) {
                dataOutputStream.write(191);
            } else if (n == c) {
                dataOutputStream.write(190);
            } else {
                if (n != b) throw new RuntimeException("Unknown register");
                dataOutputStream.write(186);
            }
        } else {
            dataOutputStream.write(72);
            dataOutputStream.write(199);
            if (n == 0) {
                dataOutputStream.write(192);
            } else if (n == a) {
                dataOutputStream.write(193);
            } else if (n == d) {
                dataOutputStream.write(199);
            } else if (n == c) {
                dataOutputStream.write(198);
            } else {
                if (n != b) throw new RuntimeException("Unknown register");
                dataOutputStream.write(194);
            }
        }
        if (l > 0xFFFFFFFFL || l < 0L) {
            dataOutputStream.writeLong(Long.reverseBytes(l));
            return;
        }
        dataOutputStream.writeInt(Integer.reverseBytes((int)l));
    }

    private static byte[] c(long l, long l2, long l3) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(-217112838);
            ks.a(dataOutputStream, 0, l);
            ks.a(dataOutputStream, d, l2);
            ks.a(dataOutputStream, c, l3);
            dataOutputStream.writeShort(3845);
            dataOutputStream.write(195);
            return byteArrayOutputStream.toByteArray();
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    private static byte[] c(long l, long l2, long l3, long l4) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(-217112838);
            ks.a(dataOutputStream, 0, l);
            ks.a(dataOutputStream, d, l2);
            ks.a(dataOutputStream, c, l3);
            ks.a(dataOutputStream, b, l4);
            dataOutputStream.writeShort(3845);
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
            dataOutputStream.writeInt(-217112838);
            ks.a(dataOutputStream, g, l4);
            ks.a(dataOutputStream, e, -1L);
            ks.a(dataOutputStream, f, 0L);
            ks.a(dataOutputStream, 0, l);
            ks.a(dataOutputStream, d, 0L);
            ks.a(dataOutputStream, c, l2);
            ks.a(dataOutputStream, b, l3);
            dataOutputStream.writeShort(3845);
            dataOutputStream.write(195);
            return byteArrayOutputStream.toByteArray();
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final byte[] b(long l, long l2, long l3, long l4) {
        return ks.c(l, l2, l3, l4);
    }

    public final byte[] b(long l, long l2, long l3) {
        return ks.c(l, l2, l3);
    }

    public final byte[] a(long l, long l2, long l3) {
        return ks.d(l, l2, l3);
    }

    private static byte[] d(long l, long l2, long l3) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(-217112838);
            ks.a(dataOutputStream, 0, l);
            ks.a(dataOutputStream, d, l2);
            ks.a(dataOutputStream, c, l3);
            ks.a(dataOutputStream, b, 0L);
            ks.a(dataOutputStream, a, 0L);
            dataOutputStream.writeShort(65504);
            dataOutputStream.write(195);
            return byteArrayOutputStream.toByteArray();
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final byte[] a(long l, long l2, long l3, long l4) {
        return ks.d(l, l2, l3, l4);
    }

    public static void main(String[] objectArray) {
        Object[] objectArray2 = objectArray = (Object[])ks.c(11L, 140737353826304L, 24576L);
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
}
