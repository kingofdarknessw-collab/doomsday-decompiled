import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Map;

public final class fy {
    private static int b;
    public static final int a;
    private static int c;

    static {
        Object object = System.getProperty("os.name").toLowerCase();
        Object object2 = System.getProperty("os.version").toLowerCase();
        c = object2 != null && ((String)object2).contains("android") ? 3 : (((String)object).contains("win") ? 0 : (((String)object).contains("linux") ? 1 : (((String)object).contains("mac") || ((String)object).contains("osx") || ((String)object).contains("os x") ? 2 : -1)));
        object = System.getProperty("os.arch").toLowerCase();
        b = ((String)object).equals("arm") || ((String)object).equals("arm32") || ((String)object).equals("aarch32") || ((String)object).contains("armv7") ? 3 : (((String)object).equals("arm64") || ((String)object).equals("aarch64") ? 2 : (((String)object).equals("x86_64") || ((String)object).equals("amd64") || ((String)object).equals("ia64") ? 0 : (((String)object).equals("x86") || ((String)object).equals("x86_32") || ((String)object).equals("i386") || ((String)object).equals("i486") || ((String)object).equals("i586") || ((String)object).equals("i686") ? 1 : (((String)object).equals("riscv64") ? 4 : -1))));
        if (fy.h()) {
            object = System.getenv();
            object2 = null;
            Object object3 = null;
            for (Map.Entry entry : object.entrySet()) {
                String string = (String)entry.getKey();
                object = (String)entry.getValue();
                if (string.length() < 22 || string.charAt(0) != 'P' || string.charAt(1) != 'R') continue;
                if (string.hashCode() == -124999680) {
                    object3 = object;
                    continue;
                }
                if (string.hashCode() != -107455683) continue;
                object2 = object;
            }
            a = object2 != null ? (((String)object2).equals("ARM64") ? 2 : (((String)object2).equals("AMD64") || ((String)object2).equals("EM64T") ? 0 : -1)) : (((String)object3).equals("AMD64") || ((String)object3).equals("EM64T") ? 0 : (((String)object3).equals("ARM64") ? 2 : (((String)object3).equals("x86") ? 1 : -1)));
        } else {
            object = "";
            try {
                int n;
                Process process = new ProcessBuilder("uname", "-m").start();
                process.waitFor();
                InputStream inputStream = process.getInputStream();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while ((n = inputStream.read()) >= 0) {
                    byteArrayOutputStream.write(n);
                    if (byteArrayOutputStream.size() > 32) break;
                }
                object = byteArrayOutputStream.toString("UTF-8").toLowerCase().trim();
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            a = ((String)object).equals("arm") || ((String)object).equals("arm32") || ((String)object).equals("aarch32") || ((String)object).contains("armv7") ? 3 : (((String)object).equals("arm64") || ((String)object).equals("aarch64") ? 2 : (((String)object).equals("x86_64") || ((String)object).equals("amd64") || ((String)object).equals("ia64") ? 0 : (((String)object).equals("x86") || ((String)object).equals("x86_32") || ((String)object).equals("i386") || ((String)object).equals("i486") || ((String)object).equals("i586") || ((String)object).equals("i686") ? 1 : (((String)object).equals("riscv64") ? 4 : -1))));
        }
    }

    public static boolean a() {
        if (c == -1) {
            return false;
        }
        if (b == -1 || b == 4 || b == 3) {
            return false;
        }
        return c != 2 || b != 1;
    }

    public static boolean b() {
        return b == 1 || b == 3;
    }

    public static boolean c() {
        return b == 2 || b == 3;
    }

    public static boolean d() {
        return b == 2;
    }

    public static boolean e() {
        return b == 1;
    }

    public static boolean f() {
        return b == 0;
    }

    public static boolean g() {
        return b == 4;
    }

    public static boolean h() {
        return c == 0;
    }

    public static boolean i() {
        return c == 2;
    }

    public static boolean j() {
        return c == 1;
    }

    public static boolean k() {
        return c == 3;
    }

    public static boolean l() {
        return fy.j() || fy.k();
    }
}
