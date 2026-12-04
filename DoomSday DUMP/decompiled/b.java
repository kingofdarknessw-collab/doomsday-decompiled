import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 * Duplicate member names detected
 */
public final class b {
    private byte[] a;
    private int a = new byte[32];
    private int b;
    private static byte[] b;
    private static byte[] c;
    private static byte[] d;
    private static byte[] e;
    private static byte[] f;
    private static byte[] g;
    private static byte[] h;
    private static byte[] i;

    public static String a(int n) {
        switch (n) {
            case 1: {
                return "x64";
            }
            case 2: {
                return "x86_64 x32-ABI";
            }
            case 3: {
                return "x32";
            }
            case 4: {
                return "ARM64";
            }
            case 5: {
                return "ARM thumb";
            }
            case 6: {
                return "ARM";
            }
            case 7: {
                return "MIPS 64";
            }
            case 8: {
                return "MIPS N32 ABI";
            }
            case 9: {
                return "MIPS O32 ABI";
            }
            case 10: {
                return "PowerPC 64-bit";
            }
            case 11: {
                return "PowerPC";
            }
            case 12: {
                return "RISC-V 64";
            }
            case 13: {
                return "RISC-V 32";
            }
        }
        return "?";
    }

    public static byte[] a(String object) {
        byte[] byArray = ((String)object).getBytes(Charset.forName("UTF-8"));
        object = byArray;
        byte[] byArray2 = new byte[byArray.length];
        int n = ((Object)object).length;
        while (n - 1 > 0 && object[n - 1] == 61) {
            --n;
        }
        if (n - 1 == 0) {
            return null;
        }
        byte[] byArray3 = new byte[n * 3 / 4];
        int n2 = 0;
        while (n2 < n) {
            if (object[n2] == 43) {
                byArray2[n2] = 62;
            } else if (object[n2] == 47) {
                byArray2[n2] = 63;
            } else if (object[n2] < 58) {
                byArray2[n2] = (byte)(object[n2] + 52 - 48);
            } else if (object[n2] < 91) {
                byArray2[n2] = (byte)(object[n2] - 65);
            } else if (object[n2] < 123) {
                byArray2[n2] = (byte)(object[n2] + 26 - 97);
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

    public b(byte by) {
        this();
    }

    public final int a() {
        return this.a;
    }

    public final byte[] a() {
        return this.a;
    }

    private b() {
    }

    public final void a() {
        b b2 = this;
        int n = b2.a + 16384;
        b b3 = b2;
        if (n - b3.a.length > 0) {
            int n2 = b3.a.length << 1;
            if (n2 - n < 0) {
                n2 = n;
            }
            if (n2 - 0x7FFFFFF7 > 0) {
                if (n < 0) {
                    throw new OutOfMemoryError();
                }
                n2 = n > 0x7FFFFFF7 ? Integer.MAX_VALUE : 0x7FFFFFF7;
            }
            byte[] byArray = b3.a;
            b3.a = Arrays.copyOf(b3.a, n2);
            int n3 = 0;
            while (n3 < byArray.length) {
                byArray[n3] = 0;
                ++n3;
            }
        }
    }

    private int e() {
        if (this.b < this.a.length) {
            return this.a[this.b++];
        }
        return -1;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public final byte[] a(int n, int n2) {
        int n3 = n;
        return Arrays.copyOfRange(this.a, n3, n3 + n2);
    }

    public final int a(byte by, int n) {
        while (n < this.a) {
            if (this.a[n] == by) {
                return n;
            }
            ++n;
        }
        return -1;
    }

    public final byte a(int n) {
        return this.a[n];
    }

    public final int a(int n, int n2) {
        return Integer.parseInt(this.a(n, n2 - n));
    }

    public final String a(int n, int n2) {
        return new String(this.a, n, n2, hi.a);
    }

    public final int a(byte[] byArray, int n, int n2) {
        if (byArray.length == 0) {
            return -1;
        }
        n2 -= byArray.length;
        while (n <= n2) {
            block4: {
                int n3 = 0;
                while (n3 < byArray.length) {
                    byte by = this.a[n + n3];
                    byte by2 = byArray[n3];
                    boolean bl = by2 < 32 || by < 32 ? by2 == by : Character.toUpperCase(by2) == Character.toUpperCase(by);
                    if (bl) {
                        ++n3;
                        continue;
                    }
                    break block4;
                }
                return n;
            }
            ++n;
        }
        return -1;
    }

    public final int a(byte[] byArray, int n) {
        return this.a(byArray, n, this.a);
    }

    public final String a() {
        StringBuilder stringBuilder = new StringBuilder();
        int n = this.b;
        while (true) {
            int n2;
            if ((n2 = this.e()) == -1) {
                this.a(n, this.b);
                return stringBuilder.toString();
            }
            if (n2 == 13) {
                if (this.e() != 10) {
                    --this.b;
                }
                this.a(n, this.b);
                return stringBuilder.toString();
            }
            if (n2 == 10) {
                this.a(n, this.b);
                return stringBuilder.toString();
            }
            stringBuilder.append((char)n2);
        }
    }

    public final void a(int n, int n2) {
        System.arraycopy(this.a, n2, this.a, n, this.a.length - n2);
        if (this.a > n && this.a < n2) {
            this.a = n;
        }
        if (this.b > n && this.b < n2) {
            this.b = n;
        }
        if (this.a >= n2) {
            this.a -= n2 - n;
        }
        if (this.b >= n2) {
            this.b -= n2 - n;
        }
    }

    public final void b() {
        b b2 = this;
        this.a = 0;
        b2.b = 0;
        int n = 0;
        while (n < this.a.length) {
            this.a[n] = 0;
            ++n;
        }
    }

    public final void a(int n) {
        this.b += n;
    }

    public final void b(int n) {
        this.b = n;
    }

    public final void c(int n) {
        this.a = n;
    }

    public final int d() {
        return this.a - this.b;
    }

    public final String toString() {
        return new String(this.a, 0, this.a);
    }

    public static void a(Object object, Writer writer) {
        if (object == null) {
            writer.write("null");
            return;
        }
        if (object instanceof String) {
            writer.write(34);
            writer.write(b.a((String)object));
            writer.write(34);
            return;
        }
        if (object instanceof Double) {
            if (((Double)object).isInfinite() || ((Double)object).isNaN()) {
                writer.write("null");
                return;
            }
            writer.write(object.toString());
            return;
        }
        if (object instanceof Float) {
            if (((Float)object).isInfinite() || ((Float)object).isNaN()) {
                writer.write("null");
                return;
            }
            writer.write(object.toString());
            return;
        }
        if (object instanceof Number) {
            writer.write(object.toString());
            return;
        }
        if (object instanceof Boolean) {
            writer.write(object.toString());
            return;
        }
        if (object instanceof dv) {
            ((dv)object).a(writer);
            return;
        }
        if (object instanceof ds) {
            writer.write(((ds)object).a());
            return;
        }
        if (object instanceof Map) {
            dt.a((Map)object, writer);
            return;
        }
        if (object instanceof Collection) {
            dr.a((Collection)object, writer);
            return;
        }
        if (object instanceof byte[]) {
            dr.a((byte[])object, writer);
            return;
        }
        if (object instanceof short[]) {
            dr.a((short[])object, writer);
            return;
        }
        if (object instanceof int[]) {
            dr.a((int[])object, writer);
            return;
        }
        if (object instanceof long[]) {
            dr.a((long[])object, writer);
            return;
        }
        if (object instanceof float[]) {
            dr.a((float[])object, writer);
            return;
        }
        if (object instanceof double[]) {
            dr.a((double[])object, writer);
            return;
        }
        if (object instanceof boolean[]) {
            dr.a((boolean[])object, writer);
            return;
        }
        if (object instanceof char[]) {
            dr.a((char[])object, writer);
            return;
        }
        if (object instanceof Object[]) {
            dr.a((Object[])object, writer);
            return;
        }
        writer.write(object.toString());
    }

    public static String a(String string) {
        if (string == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        b.a(string, stringBuffer);
        return stringBuffer.toString();
    }

    private static void a(String string, StringBuffer stringBuffer) {
        int n = string.length();
        int n2 = 0;
        while (n2 < n) {
            char c = string.charAt(n2);
            if (c == '\"') {
                stringBuffer.append("\\\"");
            } else if (c == '\\') {
                stringBuffer.append("\\\\");
            } else if (c == '\b') {
                stringBuffer.append("\\b");
            } else if (c == '\f') {
                stringBuffer.append("\\f");
            } else if (c == '\n') {
                stringBuffer.append("\\n");
            } else if (c == '\r') {
                stringBuffer.append("\\r");
            } else if (c == '\t') {
                stringBuffer.append("\\t");
            } else if (c == '/') {
                stringBuffer.append("/");
            } else if (c >= '\u0000' && c <= '\u001f' || c >= '\u007f' && c <= '\u009f' || c >= '\u2000' && c <= '\u20ff') {
                String string2 = Integer.toHexString(c);
                stringBuffer.append("\\u");
                int n3 = 0;
                while (n3 < 4 - string2.length()) {
                    stringBuffer.append('0');
                    ++n3;
                }
                stringBuffer.append(string2.toUpperCase());
            } else {
                stringBuffer.append(c);
            }
            ++n2;
        }
    }

    public static ArrayList a(String object, String string, File file) {
        if (a.g) {
            System.out.println();
            System.out.println(ap.a((String)object));
            System.out.println();
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        string = ap.a(string);
        String string2 = null;
        String string3 = null;
        if (fy.h()) {
            object = Pattern.compile("\"([^\"]*)\"|(\\S+)").matcher((CharSequence)object);
            boolean bl = false;
            while (((Matcher)object).find()) {
                String string4 = ((Matcher)object).group(1) != null ? ((Matcher)object).group(1) : ((Matcher)object).group(2);
                if ("-cp".equals(string2) || "-classpath".equals(string2)) {
                    string4 = String.valueOf(string4) + ';' + file.getAbsolutePath();
                } else if (string3 == null && string2 != null && !string2.startsWith("--") && !string4.startsWith("-")) {
                    string2 = string4;
                    string3 = string4;
                    arrayList.add(a.b);
                    arrayList.add("--mainClass");
                    arrayList.add(string2);
                    arrayList.add("--doomsdayargs=".concat(String.valueOf(string)));
                    if (a.f != null) {
                        arrayList.add("--stored=" + a.f.trim());
                    } else {
                        arrayList.add("--stored=STORED");
                    }
                    bl = true;
                    string2 = string4;
                    continue;
                }
                if (a.e && string4.contains("DisableAttach")) continue;
                arrayList.add(string4);
                string2 = string4;
            }
            if (!bl) {
                return null;
            }
            return arrayList;
        }
        StringTokenizer stringTokenizer = new StringTokenizer((String)object, "\u0000");
        boolean bl = false;
        while (stringTokenizer.hasMoreTokens()) {
            String string5 = stringTokenizer.nextToken();
            if ("-cp".equals(string2) || "-classpath".equals(string2)) {
                string5 = String.valueOf(string5) + ':' + file.getAbsolutePath();
            } else if (string3 == null && string2 != null && !string2.startsWith("--") && !string5.startsWith("-")) {
                String string6 = string5;
                string3 = string5;
                arrayList.add(a.b);
                arrayList.add("--mainClass");
                arrayList.add(string6);
                arrayList.add("--doomsdayargs=".concat(String.valueOf(string)));
                arrayList.add("--stored=" + a.f.trim());
                bl = true;
                continue;
            }
            if (a.e && string5.contains("DisableAttach")) continue;
            arrayList.add(string5);
            string2 = string5;
        }
        if (!bl) {
            return null;
        }
        return arrayList;
    }

    public static ArrayList b(String object, String string, File file) {
        if (a.g) {
            System.out.println();
            System.out.println(ap.a((String)object));
            System.out.println();
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        if (fy.h()) {
            arrayList = new ArrayList();
            object = Pattern.compile("\"([^\"]*)\"|(\\S+)").matcher((CharSequence)object);
            boolean bl = false;
            while (((Matcher)object).find()) {
                String string2 = ((Matcher)object).group(1) != null ? ((Matcher)object).group(1) : ((Matcher)object).group(2);
                arrayList.add(string2);
                if (string2.endsWith("java") || string2.endsWith(".exe")) {
                    arrayList.add("-javaagent:" + file.getAbsolutePath() + "=" + ap.a(string));
                    bl = true;
                }
                if (bl || !string2.trim().startsWith("-Xmx") && !string2.trim().endsWith("-Xms")) continue;
                arrayList.add("-javaagent:" + file.getAbsolutePath() + "=" + ap.a(string));
                bl = true;
            }
            if (!bl) {
                return null;
            }
            return arrayList;
        }
        string = ap.a(string);
        object = new StringTokenizer((String)object, "\u0000");
        boolean bl = false;
        while (((StringTokenizer)object).hasMoreTokens()) {
            String string3 = ((StringTokenizer)object).nextToken();
            if (a.e && string3.contains("DisableAttach")) continue;
            arrayList.add(string3);
            if (string3.endsWith("java") || string3.endsWith(".exe")) {
                arrayList.add("-javaagent:" + file.getAbsolutePath() + "=" + string);
                bl = true;
            }
            if (bl || !string3.trim().startsWith("-Xmx") && !string3.trim().endsWith("-Xms")) continue;
            arrayList.add("-javaagent:" + file.getAbsolutePath() + "=" + string);
            bl = true;
        }
        if (!bl) {
            return null;
        }
        return arrayList;
    }

    public static byte[] b() {
        if (c == null) {
            c = b.b("dylib_aarch64");
        }
        return c;
    }

    public static byte[] c() {
        if (b == null) {
            b = b.b("dylib_x86_64");
        }
        return b;
    }

    public static byte[] d() {
        if (d == null) {
            d = b.b("so_x86_64");
        }
        return d;
    }

    public static byte[] e() {
        if (e == null) {
            e = b.b("so_i386");
        }
        return e;
    }

    public static byte[] f() {
        if (e == null) {
            e = b.b("so_aarch64");
        }
        return e;
    }

    public static byte[] g() {
        if (f == null) {
            f = b.b("dll_i386");
        }
        return f;
    }

    public static byte[] h() {
        if (g == null) {
            g = b.b("dll_x86_64");
        }
        return g;
    }

    public static byte[] i() {
        if (h == null) {
            h = b.b("dll_aarch64");
        }
        return h;
    }

    public static byte[] j() {
        byte[] byArray = null;
        if (fy.h()) {
            if (fy.d()) {
                byArray = b.i();
            } else if (fy.e()) {
                byArray = b.g();
            } else if (fy.f()) {
                byArray = b.h();
            }
        } else if (fy.j() || fy.k()) {
            if (fy.d()) {
                byArray = b.f();
            } else if (fy.e()) {
                byArray = b.e();
            } else if (fy.f()) {
                byArray = b.d();
            }
        } else if (fy.i()) {
            if (fy.d()) {
                byArray = b.b();
            } else if (fy.f()) {
                byArray = b.c();
            }
        }
        return byArray;
    }

    private static byte[] b(String string) {
        try {
            if (i == null) {
                i = az.a(a.b);
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(i));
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
