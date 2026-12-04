import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.swing.SwingUtilities;

/*
 * Duplicate member names detected
 */
public final class gd
extends Thread {
    public HashMap a;
    public List a;
    public List b;
    protected final u a;
    public volatile List c;
    private int a = 2000;
    private static Object a = new Object();
    private static String[] a = new String[]{"1.8.9", "1.9.4", "1.12.2", "1.14.4", "1.15.2", "1.16.5", "1.17.1", "1.18.2", "1.19.1", "1.19.2", "1.19.3", "1.19.4", "1.20.1", "1.20.4", "1.20.5", "1.20.6", "1.21.1", "1.21.3", "1.21.4"};

    public gd() {
        this.b = new ArrayList();
        this.a = null;
        this.setName("UpdateProcessThread");
    }

    public gd(u u2) {
        this.b = new ArrayList();
        this.a = u2;
        this.setName("UpdateProcessThread");
    }

    private void a(List object) {
        try {
            this.a.clear();
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                int n;
                object = (fo)iterator.next();
                ((fo)iterator.next()).a = false;
                if (((fo)object).c.length() <= 0 || ((fo)object).a.startsWith("/bin/sh") && ((fo)object).c.startsWith("-c")) continue;
                String string = null;
                String string2 = null;
                int n2 = ((fo)object).c.indexOf("--username ");
                if (n2 >= 0) {
                    n = ((fo)object).c.indexOf(32, n2 += 11);
                    if (n >= 0) {
                        string = ((fo)object).c.substring(n2, n);
                    } else {
                        String string3 = ((fo)object).c;
                        string = string3.substring(n2, string3.length());
                    }
                }
                if ((n = ((fo)object).c.indexOf("--version ")) >= 0) {
                    int n3 = ((fo)object).c.indexOf(" --", n += 10);
                    if (n3 >= 0) {
                        string2 = ((fo)object).c.substring(n, n3);
                    } else {
                        String string4 = ((fo)object).c;
                        string2 = string4.substring(n, string4.length());
                    }
                }
                if (string == null && string2 != null && string2.endsWith(" 2\u0000")) {
                    string2 = null;
                    n = -1;
                }
                if (n < 0 && (n = ((fo)object).c.indexOf("--fml.mcVersion ")) >= 0) {
                    int n4 = ((fo)object).c.indexOf(" --", n += 16);
                    if (n4 >= 0) {
                        string2 = ((fo)object).c.substring(n, n4);
                    } else {
                        String string5 = ((fo)object).c;
                        string2 = string5.substring(n, string5.length());
                    }
                }
                if (string != null || string2 != null) {
                    this.a.add(new fb(((fo)object).b, string2, string));
                    ((fo)object).a = true;
                } else if (((fo)object).c.indexOf("org.multimc.EntryPoint") >= 0) {
                    this.a.add(new fb(((fo)object).b, "MultiMC", "Minecraft"));
                    ((fo)object).a = true;
                } else if (((fo)object).c.indexOf("org.prismlauncher.EntryPoint") >= 0) {
                    this.a.add(new fb(((fo)object).b, "PrismMC", "Minecraft"));
                    ((fo)object).a = true;
                } else if (((fo)object).c.indexOf("lwjgl") >= 0 && ((fo)object).c.indexOf("minecraft") >= 0) {
                    boolean bl = false;
                    int n5 = 0;
                    while (n5 < a.length) {
                        String string6;
                        String string7 = string6 = a[n5];
                        int n6 = 0;
                        int n7 = 0;
                        while (n7 < string7.length()) {
                            if (string7.charAt(n7) == '.') {
                                ++n6;
                            }
                            ++n7;
                        }
                        if (n6 == 1) {
                            string6 = String.valueOf(string6) + ".jar";
                        }
                        if (((fo)object).c.contains(string6)) {
                            this.a.add(new fb(((fo)object).b, a[n5], "Minecraft"));
                            ((fo)object).a = true;
                            bl = true;
                            break;
                        }
                        ++n5;
                    }
                    if (!bl) {
                        this.a.add(new fb(((fo)object).b, "?", "Minecraft"));
                        ((fo)object).a = true;
                    }
                } else if (((fo)object).c.indexOf("forge") >= 0 && ((fo)object).c.indexOf("fml") >= 0) {
                    this.a.add(new fb(((fo)object).b, "Forge", "Minecraft"));
                    ((fo)object).a = true;
                }
                if (this.a.size() <= 0) continue;
                Object object2 = a;
                synchronized (object2) {
                    a.notifyAll();
                }
            }
            if (this.a != null) {
                SwingUtilities.invokeLater(new ge(this));
                return;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void run() {
        try {
            while (true) lbl-1000:
            // 2 sources

            {
                var1_1 = dp.b();
                var2_2 = hj.a();
                this.c = var1_1;
                this.b.clear();
                block6: for (Object var3_3 : var1_1) {
                    if (fy.h()) {
                        if (var3_3.a.equalsIgnoreCase("java.exe") || var3_3.a.equalsIgnoreCase("javaw.exe")) {
                            this.b.add(var3_3);
                            for (Object var5_5 : var2_2) {
                                if (var5_5.b != var3_3.b) continue;
                                if (var3_3.c != null && var3_3.c.length() != 0) continue block6;
                                var3_3.c = var5_5.c;
                                continue block6;
                            }
                            continue;
                        }
                        for (Object var5_5 : var2_2) {
                            if (var5_5.b != var3_3.b) continue;
                            this.b.add(var3_3);
                            if (var3_3.c == null || var3_3.c.length() == 0) {
                                var3_3.c = var5_5.c;
                                System.out.println("Weird java process " + var3_3.b + " " + var3_3.a + " " + var3_3.c);
                            }
                            if (var3_3.c == null || var5_5.c == null || var5_5.c.length() <= var3_3.c.length() + 2) continue block6;
                            System.out.println("Weird 2 java process " + var3_3.b + " " + var3_3.a + " " + var3_3.c);
                            continue block6;
                        }
                        continue;
                    }
                    if (var3_3.a.indexOf("java") >= 0) {
                        this.b.add(var3_3);
                        continue;
                    }
                    var6_6 = var2_2.iterator();
                    while (var6_6.hasNext()) {
                        if (((fo)var6_6.next()).b != var3_3.b) continue;
                        this.b.add(var3_3);
                        continue block6;
                    }
                }
                this.a(var1_1);
                for (Object var3_3 : var1_1) {
                    var5_5 = (cc)this.a.get(var3_3.b);
                    if (var5_5 != null) {
                        if (var3_3 instanceof hj) {
                            if (var5_5.b != null && !var5_5.b.equals(var3_3.a)) {
                                this.a.remove(var3_3.b);
                                var5_5 = null;
                            }
                        } else if (var5_5.a != null && !var5_5.a.equals(var3_3.a)) {
                            this.a.remove(var3_3.b);
                            var5_5 = null;
                        }
                    }
                    if (var5_5 != null) continue;
                    var5_5 = var3_3 instanceof hj != false ? new cc(null, var3_3.a) : new cc(var3_3.a, null);
                    this.a.put(var3_3.b, var5_5);
                }
                if (this.a != null) {
                    SwingUtilities.invokeLater(new gf(this, var1_1));
                }
                var3_3 = u.a;
                synchronized (var3_3) {
                    u.a.wait(this.a);
                    continue;
                }
                break;
            }
        }
        catch (InterruptedException v1) {
            v1.printStackTrace();
            return;
        }
        {
            ** while (true)
        }
    }

    public final void a(int n) {
        this.a = n;
        Object object = u.a;
        synchronized (object) {
            u.a.notify();
            return;
        }
    }

    public final fo a(int n) {
        for (fo fo2 : this.c) {
            if (fo2.b != n) continue;
            return fo2;
        }
        return null;
    }

    public final void a() {
        Object object = a;
        synchronized (object) {
            try {
                if (this.a.size() == 0) {
                    a.wait();
                }
            }
            catch (Exception exception) {}
            return;
        }
    }

    public final void b() {
        Object object = a;
        synchronized (object) {
            try {
                if (this.a.size() == 0) {
                    a.wait(5000L);
                }
            }
            catch (Exception exception) {}
            return;
        }
    }

    public final boolean a(fo fo2) {
        int n = this.a.a.getRowCount() - 1;
        while (n >= 0) {
            fo fo3 = (fo)this.a.a.getValueAt(n, 0);
            if (fo2.equals(fo3)) {
                return true;
            }
            --n;
        }
        return false;
    }
}
