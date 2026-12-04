package net.java;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import net.java.l;

public class k {
    private static byte[] a;
    private static byte[] b;
    private static byte[] c;
    private static byte[] d;
    private static byte[] e;
    private static byte[] f;
    private static byte[] g;
    private static byte[] h;

    public static byte[] a() {
        if (b == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('d');
            stringBuilder.append('y');
            stringBuilder.append('l');
            stringBuilder.append('i');
            stringBuilder.append('b');
            stringBuilder.append('_');
            stringBuilder.append('a');
            stringBuilder.append('a');
            stringBuilder.append('r');
            stringBuilder.append('c');
            stringBuilder.append('h');
            stringBuilder.append('6');
            stringBuilder.append('4');
            b = k.a(stringBuilder.toString());
        }
        return b;
    }

    public static byte[] b() {
        if (a == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('d');
            stringBuilder.append('y');
            stringBuilder.append('l');
            stringBuilder.append('i');
            stringBuilder.append('b');
            stringBuilder.append('_');
            stringBuilder.append('x');
            stringBuilder.append('8');
            stringBuilder.append('6');
            stringBuilder.append('_');
            stringBuilder.append('6');
            stringBuilder.append('4');
            a = k.a(stringBuilder.toString());
        }
        return a;
    }

    public static byte[] c() {
        if (c == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('s');
            stringBuilder.append('o');
            stringBuilder.append('_');
            stringBuilder.append('x');
            stringBuilder.append('8');
            stringBuilder.append('6');
            stringBuilder.append('_');
            stringBuilder.append('6');
            stringBuilder.append('4');
            c = k.a(stringBuilder.toString());
        }
        return c;
    }

    public static byte[] d() {
        if (d == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('s');
            stringBuilder.append('o');
            stringBuilder.append('_');
            stringBuilder.append('i');
            stringBuilder.append('3');
            stringBuilder.append('8');
            stringBuilder.append('6');
            d = k.a(stringBuilder.toString());
        }
        return d;
    }

    public static byte[] e() {
        if (d == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('s');
            stringBuilder.append('o');
            stringBuilder.append('_');
            stringBuilder.append('a');
            stringBuilder.append('a');
            stringBuilder.append('r');
            stringBuilder.append('c');
            stringBuilder.append('h');
            stringBuilder.append('6');
            stringBuilder.append('4');
            d = k.a(stringBuilder.toString());
        }
        return d;
    }

    public static byte[] f() {
        if (e == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('d');
            stringBuilder.append('l');
            stringBuilder.append('l');
            stringBuilder.append('_');
            stringBuilder.append('i');
            stringBuilder.append('3');
            stringBuilder.append('8');
            stringBuilder.append('6');
            e = k.a(stringBuilder.toString());
        }
        return e;
    }

    public static byte[] g() {
        if (f == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('d');
            stringBuilder.append('l');
            stringBuilder.append('l');
            stringBuilder.append('_');
            stringBuilder.append('x');
            stringBuilder.append('8');
            stringBuilder.append('6');
            stringBuilder.append('_');
            stringBuilder.append('6');
            stringBuilder.append('4');
            f = k.a(stringBuilder.toString());
        }
        return f;
    }

    public static byte[] h() {
        if (g == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('d');
            stringBuilder.append('l');
            stringBuilder.append('l');
            stringBuilder.append('_');
            stringBuilder.append('a');
            stringBuilder.append('a');
            stringBuilder.append('r');
            stringBuilder.append('c');
            stringBuilder.append('h');
            stringBuilder.append('6');
            stringBuilder.append('4');
            g = k.a(stringBuilder.toString());
        }
        return g;
    }

    private static byte[] a(String string) {
        try {
            if (h == null) {
                h = l.b(l.b());
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(h));
            int n = 0;
            while (n < 8) {
                String string2 = dataInputStream.readUTF();
                byte[] byArray = new byte[dataInputStream.readInt()];
                dataInputStream.readFully(byArray);
                if (string2.equals(string)) {
                    return byArray;
                }
                ++n;
            }
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
        return null;
    }
}
