import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;

/*
 * Duplicate member names detected
 */
public class ba {
    private static String a;
    private static Boolean a;
    private static String b;
    private static String c;
    private static String d;
    private static File a;

    public static boolean a() {
        if (a != null) {
            return a;
        }
        try {
            Process process = new ProcessBuilder("csrutil", "status").start();
            a = new BufferedReader(new InputStreamReader(process.getInputStream())).readLine().indexOf("enabled") == -1 ? Boolean.TRUE : Boolean.FALSE;
            return a;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            a = Boolean.FALSE;
            return false;
        }
    }

    public static String a() {
        File file = new File(System.getProperty("java.home"), "bin");
        return new File(file, "java").getAbsolutePath();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b() {
        try {
            URI uRI;
            try {
                uRI = ba.class.getProtectionDomain().getCodeSource().getLocation().toURI();
            }
            catch (Throwable throwable) {
                uRI = ba.class.getClassLoader().getClass().getProtectionDomain().getCodeSource().getLocation().toURI();
            }
            try {
                if ((fy.j() || fy.k()) && ba.e().contains("smb-share:server=")) {
                    return true;
                }
                if (uRI.getAuthority() == null) return false;
                InetAddress.getByName(uRI.getAuthority());
                if (!uRI.toString().startsWith("file://")) return false;
                return true;
            }
            catch (Exception exception) {
                return false;
            }
        }
        catch (Exception exception) {}
        return false;
    }

    public static String b() {
        Object object;
        if (a != null) {
            return a;
        }
        object = fy.h() ? ((object = System.getenv("APPDATA")) != null ? new File((String)object, ".minecraft") : new File(System.getProperty("user.home"), ".minecraft")) : (fy.i() ? new File(String.valueOf(System.getProperty("user.home")) + "/Library/Application Support", "minecraft") : new File(System.getProperty("user.home"), ".minecraft"));
        a = ((File)object).getAbsolutePath();
        return a;
    }

    public static String c() {
        if (b == null) {
            b = ba.d();
        }
        return b;
    }

    public static String d() {
        if (c == null) {
            Object object;
            System.getProperty("os.name").toLowerCase();
            object = fy.h() ? ((object = System.getenv("APPDATA")) != null ? new File((String)object, ".minecraft") : new File(System.getProperty("user.home"), ".minecraft")) : (fy.i() ? new File(String.valueOf(System.getProperty("user.home")) + "/Library/Application Support", "minecraft") : new File(System.getProperty("user.home"), ".minecraft"));
            c = new File(((File)object).getAbsolutePath(), "doomsday").getAbsolutePath();
        }
        return c;
    }

    public static String e() {
        if (d == null) {
            try {
                URI uRI;
                try {
                    uRI = ba.class.getProtectionDomain().getCodeSource().getLocation().toURI();
                }
                catch (Throwable throwable) {
                    uRI = ba.class.getClassLoader().getClass().getProtectionDomain().getCodeSource().getLocation().toURI();
                }
                if (uRI.getAuthority() == null) {
                    try {
                        d = new File(uRI).getAbsolutePath();
                        return d;
                    }
                    catch (Exception exception) {}
                }
                try {
                    InetAddress.getByName(uRI.getAuthority());
                    if (uRI.toString().startsWith("file://")) {
                        d = uRI.toString().substring(7);
                        d = "\\\\" + d.replace('/', File.separatorChar);
                        return d;
                    }
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                d = uRI.toString();
                if (d.startsWith("file://")) {
                    d = d.substring(7);
                    if (fy.h() && d.charAt(0) == '/') {
                        d = d.substring(1);
                    }
                    d = d.replace('/', File.separatorChar);
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return d;
    }

    public static File a() {
        if (a == null) {
            try {
                try {
                    a = new File(ba.class.getProtectionDomain().getCodeSource().getLocation().toURI());
                }
                catch (Throwable throwable) {
                    a = new File(ba.class.getClassLoader().getClass().getProtectionDomain().getCodeSource().getLocation().toURI());
                }
            }
            catch (URISyntaxException uRISyntaxException) {
                uRISyntaxException.printStackTrace();
            }
            catch (IllegalArgumentException illegalArgumentException) {
                IllegalArgumentException illegalArgumentException2 = illegalArgumentException;
                if (illegalArgumentException.getMessage().toLowerCase().contains("authority component")) {
                    try {
                        URI uRI;
                        try {
                            uRI = ba.class.getProtectionDomain().getCodeSource().getLocation().toURI();
                        }
                        catch (Throwable throwable) {
                            uRI = ba.class.getClassLoader().getClass().getProtectionDomain().getCodeSource().getLocation().toURI();
                        }
                        try {
                            InetAddress.getByName(uRI.getAuthority());
                            if (uRI.toString().startsWith("file://")) {
                                String string = uRI.toString().substring(7);
                                string = "\\\\".concat(String.valueOf(string));
                                a = new File(string.replace('/', File.separatorChar));
                                return a;
                            }
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                        }
                        a = new File(uRI.toString());
                        return a;
                    }
                    catch (URISyntaxException uRISyntaxException) {
                        uRISyntaxException.printStackTrace();
                    }
                }
                illegalArgumentException2.printStackTrace();
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return a;
    }
}
