import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Executors;

/*
 * Duplicate member names detected
 */
public final class au {
    private String a;
    private String b;
    private boolean a;
    private int a;
    private String c;
    private String d;
    private String e;
    private String f;
    private boolean b;
    private boolean c;
    private String g;
    private String h;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private String i;
    private boolean h;
    private int b;
    private boolean i;
    private Properties a;
    private Properties b;
    private Properties c;
    private boolean j;
    private static String[] a = new String[]{"Thread", "DoPrivileged", "GetSystemPackage", "IsInterrupted", "IsThreadAlive", "MonitorWait", "MonitorNotify", "Sleep", "StartThread"};
    public volatile dw a;
    private static boolean k;

    static {
        String[] stringArray = new String[]{"None", "MonitorNotify", "LWJGL"};
    }

    private static String a(Properties properties, String string, String string2) {
        string2 = properties.getProperty(string, string2);
        properties.put(string, string2);
        return string2;
    }

    public au(byte[] byArray) {
        new Object();
        Collections.synchronizedList(new ArrayList());
        this.a = new Properties();
        this.b = new Properties();
        this.c = new Properties();
        Executors.newFixedThreadPool(8);
        new HashMap();
        new Object();
        Properties properties = new Properties();
        try {
            if (byArray != null) {
                properties.load(new ByteArrayInputStream(byArray));
            } else {
                properties.load(new ByteArrayInputStream(fi.a("f")));
            }
        }
        catch (Exception exception) {}
        this.c = (Properties)properties.clone();
        this.a = au.a(properties, "window_title", "");
        this.b = au.a(properties, "opened_tab", fy.k() ? "install" : "inject");
        this.a = au.a(properties, "window_maximized", "false").equals("true");
        this.c = au.a(properties, "inject_mode", "shellcode");
        this.d = au.a(properties, "show_process_mode", "java");
        String string = au.a(properties, "monitor_index", "-1");
        try {
            this.a = Integer.parseInt(string);
        }
        catch (Exception exception) {}
        this.e = au.a(properties, "inject_attach_mode", "Thread");
        au.a(properties, "inject_second_hook_mode", "None");
        au.a(properties, "inject_run_in_a_new_thread", "true").equalsIgnoreCase("true");
        this.f = au.a(properties, "inject_arguments", "");
        this.b = au.a(properties, "check_update_automatically", "true").equals("true");
        au.a(properties, "silent_mode", "false").equals("true");
        this.j = au.a(properties, "extended_mode", "false").equals("true");
        au.a(properties, "loader_library_directory", "$loader$");
        au.a(properties, "loader_library_name", "loader_natives");
        this.c = au.a(properties, "run_as_admin", "false").equalsIgnoreCase("true");
        au.a(properties, "install_library_directory", "$config$");
        au.a(properties, "install_library_name", "doomsday_natives");
        this.h = au.a(properties, "install_version_name", "$latest$");
        this.g = au.a(properties, "inject_version_name", "$latest$");
        au.a(properties, "hide_all_rdll_strings", "false").equalsIgnoreCase("true");
        au.a(properties, "hide_rdll_strings", "true").equalsIgnoreCase("true");
        au.a(properties, "show_process_bitness", "false").equalsIgnoreCase("true");
        this.d = au.a(properties, "install_as_mod", "false").equalsIgnoreCase("true");
        this.e = au.a(properties, "install_advanced_settings", "false").equalsIgnoreCase("true");
        this.f = au.a(properties, "install_create_instance", "true").equalsIgnoreCase("true");
        this.g = au.a(properties, "save_updates_in_loader", "false").equalsIgnoreCase("true");
        au.a(properties, "inject_macos_arm_shellcode", "");
        this.i = au.a(properties, "install_launcher_location", "$default$");
        string = au.a(properties, "auto_save_config", "false");
        this.h = string.equalsIgnoreCase("true");
        string = au.a(properties, "inject_timeout", "20");
        try {
            this.b = Integer.parseInt(string);
        }
        catch (Exception exception) {}
        au.a(properties, "dev_extended_mode", "false").equalsIgnoreCase("true");
        this.i = au.a(properties, "show_success_inject_message", "true").equalsIgnoreCase("true");
        this.a = properties;
        if (byArray == null) {
            this.b.putAll((Map<?, ?>)this.a);
        }
    }

    public static String a(int n) {
        return a[n];
    }

    public static int a(String string) {
        int n = 0;
        while (n < a.length) {
            if (a[n].equals(string)) {
                return n;
            }
            ++n;
        }
        return 0;
    }

    public final String a() {
        return this.c;
    }

    public final void a(String string) {
        this.c = string;
        this.a("inject_mode", string);
    }

    public final String b() {
        return this.d;
    }

    public final void b(String string) {
        this.d = string;
        this.a("show_process_mode", string);
    }

    public final String c() {
        return this.a;
    }

    public final void c(String string) {
        this.a = string;
        this.a("window_title", string);
    }

    public final String d() {
        return this.b;
    }

    public final void d(String string) {
        this.b = string;
        this.a("opened_tab", string);
    }

    public final boolean a() {
        return this.a;
    }

    public final void a(boolean bl) {
        this.a = bl;
        this.a("window_maximized", Boolean.toString(bl));
    }

    public final int a() {
        return this.a;
    }

    public final void a(int n, int n2) {
        this.a = n;
        if (n == n2) {
            this.a("monitor_index", "-1");
            return;
        }
        this.a("monitor_index", Integer.toString(n));
    }

    public final void e(String string) {
        this.e = string;
        this.a("inject_attach_mode", string);
    }

    public final String e() {
        return this.e;
    }

    public final void f(String string) {
        this.f = string;
        this.a("inject_arguments", string);
    }

    public final String f() {
        return this.f;
    }

    public final boolean b() {
        return this.b;
    }

    public final void b(boolean bl) {
        this.b = bl;
        this.a("check_update_automatically", Boolean.toString(bl));
    }

    public final void c(boolean bl) {
        this.c = bl;
        this.a("run_as_admin", Boolean.toString(bl));
    }

    public final boolean c() {
        return this.c;
    }

    public final Boolean a() {
        return this.h;
    }

    public final void a(Boolean bl) {
        this.h = bl;
        if (bl == null) {
            this.a("auto_save_config", (String)null);
            return;
        }
        this.a("auto_save_config", bl.toString());
    }

    public final boolean d() {
        return this.g;
    }

    public final void d(boolean bl) {
        this.g = bl;
        this.a("save_updates_in_loader", Boolean.toString(bl));
    }

    public final String g() {
        return this.g;
    }

    public final void g(String string) {
        this.g = string;
        this.a("inject_version_name", string);
    }

    public final String h() {
        return this.h;
    }

    public final void h(String string) {
        this.h = string;
        this.a("install_version_name", string);
    }

    public final void e(boolean bl) {
        this.a("show_process_bitness", Boolean.toString(bl));
    }

    public final void i(String string) {
        this.i = string;
        this.a("install_launcher_location", string);
    }

    public final String i() {
        return this.i;
    }

    public final void f(boolean bl) {
        this.d = bl;
        this.a("install_as_mod", Boolean.toString(bl));
    }

    public final boolean e() {
        return this.d;
    }

    public final void g(boolean bl) {
        this.e = bl;
        this.a("install_advanced_settings", Boolean.toString(bl));
    }

    public final boolean f() {
        return this.e;
    }

    public final void h(boolean bl) {
        this.f = bl;
        this.a("install_create_instance", Boolean.toString(this.e));
    }

    public final int b() {
        return this.b;
    }

    public final boolean g() {
        return this.f;
    }

    public final boolean h() {
        return this.i;
    }

    public final void a(String string, byte[] byArray) {
        try {
            if (this.a == null) {
                this.a = new dw();
                this.a.start();
            }
            au.a();
            this.a.a(string, byArray);
            return;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final void j(String string) {
        try {
            if (this.a == null) {
                this.a = new dw();
                this.a.start();
            }
            au.a();
            this.a.a(string);
            return;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    private boolean k() {
        return !this.b.equals(this.a);
    }

    public final void a(String string, String string2) {
        Properties properties = this.a;
        synchronized (properties) {
            if (string2 == null) {
                this.a.remove(string);
            } else if (!this.a.get(string).equals(string2)) {
                this.a.put(string, string2);
            }
            return;
        }
    }

    public final String a(String string) {
        String string2 = this.f;
        string2 = String.valueOf(string2) + "--configstorage=" + hi.a(string);
        return String.valueOf(string2) + " --doomsdayversion=" + hi.a(this.h);
    }

    public final String j() {
        String string = this.f;
        if (!string.isEmpty()) {
            string = String.valueOf(string) + " ";
        }
        if (ba.e() != null) {
            string = String.valueOf(string) + " --loaderpath=" + hi.a(ba.e());
        }
        string = String.valueOf(string) + " --loaderpid=" + a.b;
        if (a.a != null) {
            string = String.valueOf(string) + " --loaderkill=" + a.a.a;
        }
        if (fy.h()) {
            if (dp.a == 0) {
                dp.a();
            }
            string = String.valueOf(string) + " --explorerpid=" + dp.a;
        }
        return String.valueOf(string) + " --loaderstarttime=" + ManagementFactory.getRuntimeMXBean().getStartTime();
    }

    public final byte[] a() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Properties properties = new Properties();
            for (Map.Entry<Object, Object> entry : this.c.entrySet()) {
                if (entry.getValue() == null) continue;
                properties.put(entry.getKey(), entry.getValue());
            }
            for (Map.Entry<Object, Object> entry : this.a.entrySet()) {
                if (entry.getValue() == null || entry.getValue().equals(this.b.get(entry.getKey()))) continue;
                properties.put(entry.getKey(), entry.getValue());
            }
            properties.store(byteArrayOutputStream, null);
            return byteArrayOutputStream.toByteArray();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public final boolean i() {
        return this.j;
    }

    private static void a() {
        if (!k) {
            cv.a();
            if (fy.h()) {
                Object object = new ArrayList();
                fj.a(object);
                String string = ba.a().getAbsolutePath();
                String string2 = string.substring(string.indexOf(":") + 1);
                Iterator iterator = object.iterator();
                while (iterator.hasNext()) {
                    Object[] objectArray = (Object[])iterator.next();
                    char[] cArray = (char[])objectArray[0];
                    object = (char[])objectArray[1];
                    String string3 = new String(cArray);
                    object = new String((char[])object);
                    int n = ((int[])objectArray[2])[0];
                    if (!string3.equalsIgnoreCase("file") || !((String)object).endsWith(string2)) continue;
                    if (fj.b((long)n)) {
                        System.out.println("File " + (String)object + " closed");
                        k = true;
                        continue;
                    }
                    System.out.println("File " + (String)object + " not closed");
                }
                return;
            }
            if (fy.j() || fy.k()) {
                File[] fileArray = new File("/proc/self/fd").listFiles();
                int n = 0;
                while (n < fileArray.length) {
                    try {
                        int n2 = Integer.parseInt(fileArray[n].getName());
                        String string = fileArray[n].getCanonicalPath();
                        if (string.equals(ba.e())) {
                            int n3 = fj.b(n2);
                            if (n3 == 0) {
                                k = true;
                                System.out.println("File " + string + " closed");
                            } else {
                                System.out.println("File " + string + " not closed: " + n3);
                            }
                        }
                    }
                    catch (Exception exception) {}
                    ++n;
                }
                return;
            }
            if (fy.i()) {
                try {
                    String string;
                    Process process = new ProcessBuilder("lsof", "-Ffn", "-p", Integer.toString(a.b)).start();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                    String string4 = ba.e();
                    String string5 = null;
                    while ((string = bufferedReader.readLine()) != null) {
                        String string6;
                        if (string.indexOf(string4) > 0 && (string6 = string5) != null) {
                            try {
                                int n = Integer.parseInt(string6.substring(1));
                                int n4 = fj.b(n);
                                if (n4 == 0) {
                                    k = true;
                                    System.out.println("File " + n + " " + string4 + " closed");
                                    return;
                                }
                                System.out.println("File " + n + " " + string4 + " not closed: " + n4);
                                return;
                            }
                            catch (Exception exception) {}
                        }
                        string5 = string;
                    }
                    return;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
    }

    public final boolean j() {
        try {
            au.a();
            System.out.println("Save config anyChanged " + this.k());
            if (this.k()) {
                this.a("f", this.a());
                this.b = (Properties)this.a.clone();
            }
            return true;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return false;
        }
    }
}
