import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Window;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.Serializable;
import java.io.Writer;
import java.lang.management.ManagementFactory;
import java.lang.reflect.Method;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.prefs.Preferences;
import javax.accessibility.Accessible;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.metal.MetalComboBoxButton;
import javax.swing.text.JTextComponent;

/*
 * Duplicate member names detected
 */
public class a
extends JFrame {
    public static int a = 436562;
    public static final String a = "470e13ca087cf48d28e211e995a198ec22c2f70e".toLowerCase();
    public static boolean a;
    public static a a;
    private static String g;
    private static String h;
    private static String i;
    public static final int b;
    public static final boolean b;
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static boolean c;
    public static String f;
    public static ee a;
    public static ArrayList a;
    public static byte[] a;
    public static byte[] b;
    public static byte[] c;
    public static byte[] d;
    public static Class a;
    private static Method a;
    public static boolean d;
    public static boolean e;
    public static boolean f;
    private static boolean h;
    public static boolean g;
    public static int c;
    public final au a;
    public final ex a;
    public final fr a;
    public Font a;
    public int d;
    public gd a;
    public static Color a;
    public static Color b;
    public static Color c;
    public static Color d;
    static Color e;
    static Color f;
    public Color g;
    public Color h;
    private JCheckBox a;
    private fd a;

    static {
        g = null;
        h = null;
        i = ManagementFactory.getRuntimeMXBean().getName();
        b = Integer.parseInt(i.substring(0, i.indexOf(64)));
        b = "net.java.y";
        c = "net.java.w";
        d = "/net/java/b";
        e = "/net/java/c";
        b = a.b();
        a = new ArrayList();
        c = -1;
        a = new Color(29, 29, 31);
        b = new Color(99, 99, 101);
        c = new Color(79, 79, 81);
        d = new Color(45, 45, 46);
        e = new Color(60, 60, 61);
        f = new Color(80, 80, 81);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean b() {
        PrintStream printStream = System.err;
        synchronized (printStream) {
            if (fy.h() || fy.k()) {
                PrintStream printStream2 = System.err;
                System.setErr(new PrintStream(new bf()));
                Preferences preferences = Preferences.systemRoot();
                try {
                    preferences.put("isRunWithRoot21", "isRunWithRoot21");
                    preferences.remove("isRunWithRoot21");
                    preferences.flush();
                }
                catch (Exception exception) {
                    System.setErr(printStream2);
                    return false;
                }
                catch (Throwable throwable) {
                    System.setErr(printStream2);
                    throw throwable;
                }
                System.setErr(printStream2);
                return true;
            }
            try {
                Process process = Runtime.getRuntime().exec("id -u");
                return new BufferedReader(new InputStreamReader(process.getInputStream())).readLine().equals("0");
            }
            catch (Throwable throwable) {
                PrintStream printStream3 = System.err;
                System.setErr(new PrintStream(new bf()));
                Preferences preferences = Preferences.systemRoot();
                try {
                    preferences.put("isRunWithRoot21", "isRunWithRoot21");
                    preferences.remove("isRunWithRoot21");
                    preferences.flush();
                }
                catch (Exception exception) {
                    System.setErr(printStream3);
                    return false;
                }
                catch (Throwable throwable2) {
                    System.setErr(printStream3);
                    throw throwable2;
                }
                System.setErr(printStream3);
                return true;
            }
        }
    }

    public static void a(File file) {
        if (fy.h()) {
            return;
        }
        try {
            new ProcessBuilder("chmod", "a+rwx", file.getAbsolutePath()).start().waitFor();
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    public static Object a(Object object) {
        try {
            return a.invoke(null, object);
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public static native Object n(Object var0);

    public static void a(byte[] byArray, String object) {
        object = hi.a(hi.a(((String)object).getBytes(Charset.forName("UTF-8"))));
        int n = 0;
        while (n < byArray.length) {
            int n2 = n;
            byArray[n2] = (byte)(byArray[n2] ^ object[n % ((Object)object).length]);
            ++n;
        }
    }

    /*
     * WARNING - void declaration
     */
    public static void main(String[] object) {
        Object object2;
        String string;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        boolean bl = false;
        boolean bl2 = false;
        if (object != null) {
            int n = 0;
            while (n < ((Object)object).length) {
                if (((String)object[n]).startsWith("--offsets")) {
                    d = true;
                    DataOutputStream dataOutputStream = new DataOutputStream(System.out);
                    object6 = kf.a();
                    dataOutputStream.writeLong(((kf)object6).a);
                    dataOutputStream.writeLong(((kf)object6).a);
                    dataOutputStream.writeLong(((kf)object6).b);
                    dataOutputStream.writeLong(((kf)object6).c);
                    dataOutputStream.writeLong(((kf)object6).d);
                    dataOutputStream.writeLong(((kf)object6).e);
                    dataOutputStream.writeLong(((kf)object6).f);
                    dataOutputStream.writeLong(((kf)object6).g);
                    dataOutputStream.writeLong(((kf)object6).h);
                    dataOutputStream.writeLong(((kf)object6).i);
                    dataOutputStream.writeLong(((kf)object6).j);
                    dataOutputStream.writeLong(((kf)object6).k);
                    dataOutputStream.writeLong(((kf)object6).l);
                    dataOutputStream.writeLong(((kf)object6).m);
                    dataOutputStream.writeLong(((kf)object6).n);
                    dataOutputStream.writeLong(((kf)object6).o);
                    dataOutputStream.writeLong(((kf)object6).p);
                    dataOutputStream.writeLong(((kf)object6).q);
                    dataOutputStream.writeLong(((kf)object6).r);
                    System.out.flush();
                    System.exit(0);
                } else if (((String)object[n]).startsWith("--justwait")) {
                    Thread.sleep(2000L);
                    System.exit(0);
                } else if (((String)object[n]).startsWith("--attach")) {
                    e = true;
                } else if (((String)object[n]).equalsIgnoreCase("--nostd")) {
                    bl = true;
                } else if (((String)object[n]).equalsIgnoreCase("--std")) {
                    bl2 = true;
                }
                ++n;
            }
        }
        Object string2 = System.getProperty("os.name").toLowerCase();
        object6 = System.getProperty("os.version").toLowerCase();
        if (!(object6 != null && ((String)object6).contains("android") || ((String)string2).contains("win") || !((String)string2).contains("linux"))) {
            try {
                if (System.console() == null && !bl2) {
                    System.setErr(new PrintStream(new bf()));
                    System.setOut(new PrintStream(new bf()));
                }
            }
            catch (Throwable throwable) {}
        }
        if (bl) {
            System.setErr(new PrintStream(new bf()));
            System.setOut(new PrintStream(new bf()));
        }
        if (fy.k()) {
            System.out.println("Hello Android user :)");
        } else if (fy.c()) {
            System.out.println("Hello ARM user, you are cool :)");
        } else if (fy.g()) {
            System.out.println("Hello RISC-V user, you are amazing!");
        } else {
            System.out.println("Hello :)");
        }
        if (b == null) {
            b = fi.a((String)object[1], "\\b");
            a.a(b, (String)object[1]);
        }
        if (a == null) {
            a = fi.a((String)object[2], "\\c");
            a.a(a, (String)object[2]);
        }
        if (c == null) {
            c = fi.a((String)object[3], "\\d");
            a.a(c, (String)object[3]);
        }
        try {
            if (d == null && (d = fi.a((String)object[4], "\\d")) != null) {
                a.a(d, (String)object[4]);
            }
        }
        catch (Throwable throwable) {}
        if (f == null && ((Object)object).length > 5) {
            f = object[5];
        }
        if (a == null) {
            a = a.class;
        }
        if (a == null) {
            try {
                a = a.getDeclaredMethod("n", Object.class);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        try {
            fy.i();
        }
        catch (Exception exception) {}
        bl = false;
        Object object7 = null;
        string2 = null;
        object6 = null;
        if (((Object)object).length > 0) {
            int n = 0;
            while (n < ((Object)object).length) {
                if (((String)object[n]).equalsIgnoreCase("--autoinject")) {
                    h = true;
                } else if (((String)object[n]).equalsIgnoreCase("--allowrestart")) {
                    f = true;
                } else if (((String)object[n]).equalsIgnoreCase("--printbase")) {
                    g = true;
                } else if (((String)object[n]).startsWith("--ishellcode=")) {
                    h = object[n];
                } else if (((String)object[n]).startsWith("--jvmti=")) {
                    g = object[n];
                } else if (((String)object[n]).startsWith("--jattach=")) {
                    string2 = object[n];
                } else if (((String)object[n]).startsWith("--jattachnatives=")) {
                    object6 = ((String)object[n]).substring(17);
                } else if (((String)object[n]).equalsIgnoreCase("--printprops")) {
                    for (Map.Entry entry : System.getProperties().entrySet()) {
                        object5 = entry.getKey();
                        Object object8 = entry.getValue();
                        System.out.println(object5 + " >>> " + object8);
                    }
                } else if (((String)object[n]).equalsIgnoreCase("--patched")) {
                    a = true;
                } else if (((String)object[n]).equalsIgnoreCase("--printenv")) {
                    for (Map.Entry<Object, Object> n2 : System.getenv().entrySet()) {
                        object5 = (String)n2.getKey();
                        String n3 = (String)n2.getValue();
                        System.out.println(String.valueOf(object5) + " >>> " + n3);
                    }
                } else if (((String)object[n]).equalsIgnoreCase("--printarch")) {
                    System.out.println("OS: " + fi.a());
                    System.out.println("Version: " + fi.b());
                    System.out.println("Arch: " + fi.c());
                } else if (((String)object[n]).equalsIgnoreCase("--forcenative")) {
                    bl = true;
                } else if (((String)object[n]).startsWith("--killpid=")) {
                    object4 = ((String)object[n]).substring(10);
                    try {
                        int string3 = Integer.parseInt((String)object4);
                        object3 = fy.h() ? new ProcessBuilder("taskkill", "/PID", Integer.toString(string3), "/F") : new ProcessBuilder("kill", Integer.toString(string3));
                        ((ProcessBuilder)object3).start();
                    }
                    catch (Throwable throwable) {
                        JOptionPane.showMessageDialog(null, String.valueOf(throwable.getMessage()) + " " + throwable);
                    }
                } else if (((String)object[n]).startsWith("--postkillpid=")) {
                    object4 = ((String)object[n]).substring(14);
                    try {
                        int n4 = Integer.parseInt((String)object4);
                        a.add(n4);
                    }
                    catch (Throwable throwable) {}
                } else if (((String)object[n]).startsWith("--tmpdirpath=")) {
                    object4 = ((String)object[n]).substring(13);
                    String n2 = new String(b.a((String)object4), Charset.forName("UTF-8"));
                    if (!hj.b.contains(n2)) {
                        hj.b.add(n2);
                        hj.a.add(new File(n2));
                    }
                } else if (((String)object[n]).startsWith("--deletefile=")) {
                    object4 = ((String)object[n]).substring(13);
                    try {
                        hi.a(new File((String)object4));
                    }
                    catch (Exception exception) {}
                } else if (((String)object[n]).startsWith("--plns")) {
                    c = true;
                } else if (((String)object[n]).startsWith("--msgport=")) {
                    object4 = ((String)object[n]).substring(10);
                    try {
                        int string4;
                        Object object8;
                        int dataOutputStream = Integer.parseInt((String)object4);
                        object3 = new Socket("localhost", dataOutputStream);
                        object5 = new DataInputStream(((Socket)object3).getInputStream());
                        if (fy.i()) {
                            int bl3 = ((DataInputStream)object5).readInt();
                            object8 = new File(System.getProperty("java.io.tmpdir"), String.valueOf(System.nanoTime()) + "close_terminal.txt");
                            string = ((File)object8).getAbsolutePath();
                            object2 = new BufferedWriter(new FileWriter((File)object8));
                            ((Writer)object2).append("tell application \"Terminal\"");
                            ((BufferedWriter)object2).newLine();
                            ((Writer)object2).append("    close (every window whose id is " + bl3 + ")");
                            ((BufferedWriter)object2).newLine();
                            ((Writer)object2).append("end tell");
                            ((BufferedWriter)object2).close();
                            ((File)object8).setExecutable(true);
                            new ProcessBuilder("osascript", string).start().waitFor();
                            ((File)object8).delete();
                        }
                        if ((string4 = ((DataInputStream)object5).readInt()) != 0) {
                            object7 = new byte[string4];
                            ((DataInputStream)object5).readFully((byte[])object7);
                        }
                        if (((String)(object8 = ((DataInputStream)object5).readUTF())).length() > 0) {
                            new iz((String)object8).start();
                        }
                        ((Socket)object3).close();
                    }
                    catch (Throwable throwable) {
                        JOptionPane.showMessageDialog(null, String.valueOf(throwable.getMessage()) + " " + throwable);
                    }
                } else {
                    ((String)object[n]).startsWith("--dontsaveconfig");
                }
                ++n;
            }
        }
        if (!fy.h() && b) {
            a = new ee();
            a.start();
        }
        if (object != null && ((Object)object).length == 2) {
            new jf((String[])object).start();
        }
        au au2 = new au((byte[])object7);
        if (g != null) {
            ij.b(g);
            return;
        }
        if (h != null) {
            ij.a(h);
            return;
        }
        if (string2 != null) {
            block115: {
                if (object6 != null) {
                    try {
                        System.load((String)object6);
                        break block115;
                    }
                    catch (Throwable throwable) {
                        JOptionPane.showMessageDialog(null, String.valueOf(throwable.getMessage()) + " " + throwable);
                    }
                }
                fi.a();
            }
            object4 = ((String)string2).substring(10);
            try {
                int n = Integer.parseInt((String)object4);
                object3 = new Socket("localhost", n);
                object5 = new DataInputStream(((Socket)object3).getInputStream());
                DataOutputStream dataOutputStream = new DataOutputStream(((Socket)object3).getOutputStream());
                int n3 = ((DataInputStream)object5).readInt();
                string = ((DataInputStream)object5).readUTF();
                object2 = ((DataInputStream)object5).readUTF();
                object7 = ((DataInputStream)object5).readUTF();
                string2 = ((DataInputStream)object5).readUTF();
                if (((String)object2).length() == 0) {
                    object2 = null;
                }
                if (((String)object7).length() == 0) {
                    object7 = null;
                }
                if (((String)string2).length() == 0) {
                    string2 = null;
                }
                object = new fx();
                int n6 = fj.a(n3, string, (String)object2, (String)object7, (String)string2, (OutputStream)object);
                dataOutputStream.writeInt(n6);
                dataOutputStream.writeUTF(((fx)object).a.toString());
                dataOutputStream.flush();
                ((Socket)object3).close();
            }
            catch (Throwable throwable) {
                JOptionPane.showMessageDialog(null, String.valueOf(throwable.getMessage()) + " " + throwable);
            }
            System.exit(0);
        }
        if (bl) {
            fi.a();
        }
        if (au2.c() && !b) {
            c.a(null);
            if (a.size() > 0) {
                new fn().start();
                return;
            }
        } else {
            if (!h) {
                object4 = new a(au2);
                ((Component)object4).addComponentListener(new bh((a)object4));
                boolean bl3 = au2.a() == -1;
                a.a(au2.a(), (Window)object4);
                if (bl3) {
                    au2.a("monitor_index", "-1");
                }
                c = ((a)object4).b();
                ((a)object4).d = au2.a();
                ((Window)object4).setVisible(true);
                ((Window)object4).addWindowStateListener(new jl((a)object4, au2));
                return;
            }
            object4 = new gd();
            ((Thread)object4).start();
            ((gd)object4).b();
            if (((gd)object4).a.size() == 0) {
                System.out.println("Minecraft processes not found");
                System.exit(0);
            }
            fi.a();
            object3 = ((gd)object4).a.iterator();
            while (object3.hasNext()) {
                int n = ((fb)object3.next()).a;
                fo fo2 = ((gd)object4).a(n);
                if (fo2 != null) {
                    String string3 = fo2.b;
                } else {
                    Object var7_28 = null;
                }
                string = au2.a();
                object2 = new jm();
                byte[] byArray = fi.a(au2, (cb)object2);
                if (byArray == null) {
                    return;
                }
                string2 = au2.j();
                if (string.equals("jvmti_agent")) {
                    void var7_29;
                    is.a(n, (String)var7_29, byArray, (String)string2, null, (cb)object2);
                    continue;
                }
                if (string.equals("shellcode")) {
                    is.a(n, byArray, (String)string2, (cb)object2);
                    continue;
                }
                if (string.equals("restart")) {
                    string2 = String.valueOf(string2) + " --doomsdayversion=" + hi.a(au2.g());
                    is.a(n, (String)string2, (cb)object2);
                    continue;
                }
                if (string.equals("restart 2")) {
                    string2 = String.valueOf(string2) + " --doomsdayversion=" + hi.a(au2.g());
                    is.b(n, (String)string2, (cb)object2);
                    continue;
                }
                System.out.println("Unknown injection ".concat(String.valueOf(string)));
            }
            System.out.println("Exit");
            System.exit(0);
        }
    }

    public static void a(int n, Window window) {
        if (n == -1) {
            window.setVisible(true);
            return;
        }
        GraphicsDevice[] graphicsDeviceArray = GraphicsEnvironment.getLocalGraphicsEnvironment().getScreenDevices();
        if (n >= 0 && n < graphicsDeviceArray.length) {
            int n2 = graphicsDeviceArray[n].getDefaultConfiguration().getBounds().width;
            int n3 = graphicsDeviceArray[n].getDefaultConfiguration().getBounds().height;
            window.setLocation(n2 / 2 - window.getSize().width / 2 + graphicsDeviceArray[n].getDefaultConfiguration().getBounds().x, n3 / 2 - window.getSize().height / 2 + graphicsDeviceArray[n].getDefaultConfiguration().getBounds().y);
            window.setVisible(true);
        }
    }

    private a(au au2) {
        Object object;
        block11: {
            this.a = new Font("Arial", 1, 18);
            this.g = Color.white;
            this.h = new Color(220, 220, 220);
            this.a = new fd();
            this.a = au2;
            a = this;
            Serializable serializable = new ArrayList<Image>();
            serializable.add(bo.k().getImage());
            serializable.add(bo.j().getImage());
            serializable.add(bo.i().getImage());
            serializable.add(bo.h().getImage());
            serializable.add(bo.g().getImage());
            this.setIconImages((List<? extends Image>)((Object)serializable));
            try {
                if (!fy.h()) {
                    serializable = this.getClass().getClassLoader().loadClass("java.awt.Taskbar");
                    object = ((Class)serializable).getMethod("getTaskbar", new Class[0]).invoke(null, new Object[0]);
                    ((Class)serializable).getMethod("setIconImage", Image.class).invoke(object, bo.g().getImage());
                }
            }
            catch (ClassNotFoundException classNotFoundException) {
            }
            catch (NoClassDefFoundError noClassDefFoundError) {
            }
            catch (NoSuchMethodError noSuchMethodError) {
            }
            catch (UnsupportedOperationException unsupportedOperationException) {
            }
            catch (Throwable throwable) {
                serializable = throwable;
                if (throwable.getCause() != null && ((Throwable)serializable).getCause() instanceof UnsupportedOperationException) break block11;
                ((Throwable)serializable).printStackTrace();
            }
        }
        this.setBackground(new Color(45, 45, 46));
        this.setDefaultCloseOperation(1);
        if (au2.a()) {
            this.setExtendedState(6);
        } else {
            this.setExtendedState(0);
        }
        this.a = a.a();
        this.a.setFocusable(false);
        this.addWindowListener(new jn(au2));
        this.setTitle(au2.c());
        UIManager.put("ToolTip.background", new ColorUIResource(240, 240, 240));
        UIManager.put("ToolTip.font", new FontUIResource(new Font(this.a.getName(), 0, this.a.getSize())));
        if (!fy.k()) {
            object = new Random();
            int n = 880 + (((Random)object).nextInt(7) + 1);
            int n2 = 695 + (((Random)object).nextInt(7) + 1);
            this.setSize(n, n2);
        } else {
            this.setSize(710, 530);
        }
        this.setMinimumSize(new Dimension(400, 300));
        this.setLocationRelativeTo(null);
        this.a = new ex(this);
        this.a = new fr(this);
        a a2 = this;
        a2.setContentPane(a2.a);
        this.a = new gd(this.a.a);
    }

    public final JComboBox a(Object ... object) {
        object = new JComboBox<Object>((E[])object);
        ea ea2 = new ea();
        ((JComboBox)object).setUI(ea2);
        ((JComboBox)object).addActionListener(new jp((JComboBox)object));
        ((JComboBox)object).setRenderer(new jq());
        ((JComponent)object).setForeground(Color.WHITE);
        ((JComponent)object).setFont(new Font(this.a.getName(), 1, this.a.getSize()));
        ((JComponent)object).setBackground(e);
        ((JComponent)object).setBorder(new fq(2, Color.gray));
        JComponent jComponent = (MetalComboBoxButton)ea2.a();
        Object object2 = BorderFactory.createEmptyBorder(0, 4, 0, 3);
        jComponent.setBorder(new CompoundBorder(BorderFactory.createMatteBorder(0, 1, 0, 0, Color.white), (Border)object2));
        ((AbstractButton)jComponent).setContentAreaFilled(false);
        ((Component)object).setFocusable(false);
        object2 = new jr((JComboBox)object, ea2);
        ((Component)object).addMouseListener((MouseListener)object2);
        ((MetalComboBoxButton)jComponent).setComboIcon(new as(false));
        jComponent = (JComponent)((Object)ea2.a());
        ea2.a().setBackground(Color.DARK_GRAY);
        ea2.a().addMouseListener((MouseListener)object2);
        ea2.a().addListSelectionListener(new js(ea2));
        ea2.a().addMouseMotionListener(new ja(ea2));
        ea2.a().setCellRenderer(new jb(ea2, (JComboBox)object));
        jComponent.setBorder(BorderFactory.createEmptyBorder());
        return object;
    }

    private int b() {
        int n;
        block4: {
            n = 0;
            try {
                GraphicsDevice[] graphicsDeviceArray = GraphicsEnvironment.getLocalGraphicsEnvironment().getScreenDevices();
                int n2 = 0;
                while (n2 < graphicsDeviceArray.length) {
                    if (graphicsDeviceArray[n2] == GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice()) {
                        return n2;
                    }
                    ++n2;
                }
            }
            catch (Exception exception) {
                if (this.a == null) break block4;
                n = this.a.a();
            }
        }
        return n;
    }

    public final int a() {
        int n;
        block4: {
            n = 0;
            try {
                GraphicsDevice[] graphicsDeviceArray = GraphicsEnvironment.getLocalGraphicsEnvironment().getScreenDevices();
                int n2 = Integer.MIN_VALUE;
                int n3 = 0;
                while (n3 < graphicsDeviceArray.length) {
                    GraphicsDevice graphicsDevice = graphicsDeviceArray[n3];
                    Point point = this.getLocationOnScreen();
                    int n4 = point.x;
                    int n5 = point.y;
                    Rectangle rectangle = new Rectangle();
                    Rectangle.intersect(graphicsDevice.getDefaultConfiguration().getBounds(), new Rectangle(n4, n5, this.getWidth(), this.getHeight()), rectangle);
                    int n6 = rectangle.width * rectangle.height;
                    if (n6 > n2 && n6 > 0) {
                        n2 = n6;
                        n = n3;
                    }
                    ++n3;
                }
            }
            catch (Exception exception) {
                if (this.a == null) break block4;
                n = this.a.a();
            }
        }
        return n;
    }

    public static JCheckBox a() {
        JCheckBox jCheckBox = new JCheckBox();
        jCheckBox.setBackground(d);
        jCheckBox.setIcon(bo.o());
        jCheckBox.setSelectedIcon(bo.n());
        jCheckBox.setBorder(null);
        return jCheckBox;
    }

    public final JTextField a() {
        JTextField jTextField = new JTextField();
        jTextField.setFont(new Font(this.a.getName(), 0, this.a.getSize()));
        jTextField.setCaretColor(Color.white);
        jTextField.setBorder(new fq(2, Color.gray));
        jTextField.setBackground(a);
        jTextField.setForeground(Color.white);
        if (fy.i()) {
            jTextField.addMouseListener(new jc());
        }
        return jTextField;
    }

    public final void a(JTextField jTextField) {
        jTextField.setFont(new Font(this.a.getName(), 0, this.a.getSize()));
        jTextField.setCaretColor(Color.white);
        jTextField.setBorder(new fq(2, Color.gray));
        jTextField.setBackground(a);
        jTextField.setForeground(Color.white);
    }

    public final JLabel a(String object) {
        object = new JLabel((String)object);
        ((JComponent)object).setFont(this.a);
        ((JComponent)object).setForeground(this.g);
        return object;
    }

    private JTextArea a(String object) {
        object = new JTextArea((String)object);
        ((JTextArea)object).setLineWrap(true);
        ((JTextArea)object).setWrapStyleWord(true);
        ((JTextArea)object).setFont(new Font(this.a.getName(), 0, (int)((float)this.a.getSize())));
        ((JComponent)object).setForeground(Color.white);
        ((JTextComponent)object).setEditable(false);
        ((JComponent)object).setBorder(null);
        ((JComponent)object).setBackground(d);
        return object;
    }

    public static JPanel a(LayoutManager object) {
        object = new JPanel((LayoutManager)object);
        ((JComponent)object).setBackground(d);
        return object;
    }

    public static JPanel a() {
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        jPanel.setBackground(d);
        return jPanel;
    }

    public final void a(String string, String string2) {
        this.a(string, string2, 0, false);
    }

    public final void b(String string, String string2) {
        this.a(string, string2, 1, false);
    }

    public static boolean a() {
        if (a.a.a.a.a.getText().startsWith("Wait")) {
            return false;
        }
        if (a.a.a.a.size() > 0) {
            return true;
        }
        return a.a.a != null && a.a.a.a != null && a.a.a.a.e.isSelected();
    }

    public final void a(String object, String string, ActionListener object2, ActionListener object3) {
        Accessible accessible = bo.d();
        String string2 = null;
        String string3 = null;
        ActionListener actionListener = object3;
        Object object4 = object2;
        object2 = string;
        string = object;
        object = this;
        JDialog jDialog = new JDialog();
        jDialog.setTitle((String)object2);
        jDialog.setModal(true);
        jDialog.setLocationRelativeTo((Component)object);
        object2 = new JLabel();
        ((JLabel)object2).setIcon((Icon)((Object)accessible));
        object3 = new JPanel(new BorderLayout());
        ((JComponent)object3).setBorder(new EmptyBorder(8, 8, 8, 8));
        ((JComponent)object3).setBackground(new Color(29, 29, 31));
        accessible = new JPanel(new FlowLayout());
        ((JComponent)((Object)accessible)).setBackground(new Color(29, 29, 31));
        ((Container)((Object)accessible)).add((Component)object2);
        ((Container)object3).add((Component)((Object)accessible), "West");
        object2 = new JPanel();
        accessible = new dy();
        if (string3 == null) {
            ((AbstractButton)((Object)accessible)).setText("Yes");
            ((JComponent)((Object)accessible)).setPreferredSize(new Dimension(70, 30));
        } else {
            ((AbstractButton)((Object)accessible)).setText(string3);
            if (string3.length() > 10) {
                ((JComponent)((Object)accessible)).setPreferredSize(new Dimension(180, 35));
                ((Component)((Object)accessible)).setSize(180, 35);
            }
        }
        ((JComponent)((Object)accessible)).setFont(((a)object).a);
        ((dy)accessible).a = new Color(0, 100, 255);
        ((dy)accessible).b = new Color(0, 100, 255);
        ((JComponent)((Object)accessible)).setBorder(BorderFactory.createEmptyBorder());
        ((dy)accessible).d = new Color(66, 91, 129);
        ((dy)accessible).e = new Color(66, 91, 129);
        ((dy)accessible).f = new Color(71, 145, 255);
        ((dy)accessible).g = new Color(71, 145, 255);
        ((dy)accessible).h = Color.WHITE;
        ((dy)accessible).j = new Color(91, 165, 255);
        ((JComponent)((Object)accessible)).setFont(new Font(((a)object).a.getName(), 0, ((a)object).a.getSize()));
        ((dy)accessible).a = 16;
        ((AbstractButton)((Object)accessible)).addActionListener(new jd(jDialog, (ActionListener)object4));
        ((Container)object2).add((Component)((Object)accessible));
        object4 = new dy();
        if (string2 == null) {
            ((AbstractButton)object4).setText("No");
        } else {
            ((AbstractButton)object4).setText(string2);
        }
        ((JComponent)object4).setFont(new Font(((a)object).a.getName(), 0, ((a)object).a.getSize()));
        ((dy)object4).a = d;
        ((dy)object4).b = d;
        ((JComponent)object4).setPreferredSize(new Dimension(70, 30));
        ((JComponent)object4).setBorder(BorderFactory.createEmptyBorder());
        ((dy)object4).d = a;
        ((dy)object4).e = a;
        ((dy)object4).f = c;
        ((dy)object4).g = c;
        ((dy)object4).h = Color.WHITE;
        ((dy)object4).j = b;
        ((AbstractButton)object4).addActionListener(new je(jDialog, actionListener));
        ((Container)object2).add((Component)object4);
        ((JComponent)object2).setBackground(new Color(29, 29, 31));
        ((JComponent)object2).setBorder(new EmptyBorder(5, 0, 0, 0));
        ((Container)object3).add((Component)object2, "South");
        object2 = ((a)object).a(string);
        ((JComponent)object2).setBackground(new Color(29, 29, 31));
        if (string.length() < 100) {
            ((Container)object3).add((Component)object2);
        } else if (fy.l()) {
            ((a)object).a.a((Component)object2);
            ((Container)object3).add(((a)object).a);
        } else {
            ((Container)object3).add(new fd((Component)object2));
        }
        jDialog.setContentPane((Container)object3);
        jDialog.setDefaultCloseOperation(2);
        if (string.length() < 60) {
            jDialog.setMinimumSize(new Dimension(320, 160));
        } else if (string.length() < 100) {
            jDialog.setMinimumSize(new Dimension(360, 180));
        } else if (string.length() < 150) {
            jDialog.setMinimumSize(new Dimension(400, 200));
        } else {
            jDialog.setMinimumSize(new Dimension(430, 215));
        }
        jDialog.setResizable(true);
        jDialog.setLocationRelativeTo(null);
        jDialog.pack();
        a.a(((a)object).a(), jDialog);
    }

    public final bb a(String string, String object, int n, boolean bl) {
        JDialog jDialog = new JDialog(a);
        if (0L > 0L) {
            new jg(jDialog).start();
        }
        jDialog.setTitle((String)object);
        jDialog.setModal(true);
        object = new JLabel();
        if (n == 0) {
            ((JLabel)object).setIcon(bo.a());
        } else if (n == 1) {
            ((JLabel)object).setIcon(bo.c());
        } else if (n == 2) {
            ((JLabel)object).setIcon(bo.b());
        } else if (n == 3) {
            ((JLabel)object).setIcon(bo.d());
        } else if (n == 4) {
            ((JLabel)object).setIcon(bo.f());
        } else if (n == 5) {
            ((JLabel)object).setIcon(null);
        }
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setBorder(new EmptyBorder(8, 8, 8, 8));
        jPanel.setBackground(new Color(29, 29, 31));
        JComponent jComponent = new JPanel(new FlowLayout());
        jComponent.setBackground(new Color(29, 29, 31));
        jComponent.add((Component)object);
        jPanel.add((Component)jComponent, "West");
        jComponent = new JPanel();
        dy dy2 = new dy();
        dy2.setText("OK");
        dy2.setFont(this.a);
        dy2.a = new Color(0, 100, 255);
        dy2.b = new Color(0, 100, 255);
        dy2.setBorder(BorderFactory.createEmptyBorder());
        dy2.d = new Color(66, 91, 129);
        dy2.e = new Color(66, 91, 129);
        dy2.f = new Color(71, 145, 255);
        dy2.g = new Color(71, 145, 255);
        dy2.h = Color.WHITE;
        dy2.j = new Color(91, 165, 255);
        dy2.setFont(new Font(this.a.getName(), 0, this.a.getSize()));
        dy2.a = 16;
        dy2.setPreferredSize(new Dimension(70, 30));
        dy2.addActionListener(new ji(jDialog));
        jComponent.add(dy2);
        jComponent.setBackground(new Color(29, 29, 31));
        jComponent.setBorder(new EmptyBorder(5, 0, 0, 0));
        jPanel.add((Component)jComponent, "South");
        jComponent = this.a(string);
        jComponent.setBackground(new Color(29, 29, 31));
        if (fy.l()) {
            this.a.a(jComponent);
            jPanel.add(this.a);
        } else {
            jPanel.add(new fd(jComponent));
        }
        jDialog.setContentPane(jPanel);
        jDialog.setDefaultCloseOperation(2);
        if (string.length() < 60) {
            jDialog.setMinimumSize(new Dimension(340, 170));
        } else if (string.length() < 100) {
            jDialog.setMinimumSize(new Dimension(370, 185));
        } else if (string.length() < 150) {
            jDialog.setMinimumSize(new Dimension(400, 200));
        } else {
            jDialog.setMinimumSize(new Dimension(430, 215));
        }
        jDialog.setResizable(true);
        jDialog.setLocationRelativeTo(null);
        jDialog.pack();
        if (bl) {
            SwingUtilities.invokeLater(new jj(this, jDialog));
        } else {
            a.a(this.a(), jDialog);
        }
        return new jk(jDialog, (JLabel)object, (JTextArea)jComponent, dy2);
    }

    public final aq a() {
        JTextField jTextField = this.a();
        Container container = this;
        JComponent jComponent = new dy();
        ((AbstractButton)jComponent).setText("...");
        jComponent.setFont(container.a);
        jComponent.setPreferredSize(new Dimension(35, 35));
        ((dy)jComponent).a = new Color(0, 100, 215);
        ((dy)jComponent).b = new Color(0, 100, 215);
        jComponent.setBorder(BorderFactory.createEmptyBorder());
        ((dy)jComponent).b = a;
        ((dy)jComponent).a = a;
        jComponent.setBorder(new fq(2, Color.gray));
        ((dy)jComponent).f = new Color(90, 90, 90);
        ((dy)jComponent).g = new Color(100, 100, 100);
        ((dy)jComponent).h = Color.WHITE;
        ((dy)jComponent).j = new Color(130, 130, 130);
        ((dy)jComponent).c = a;
        ((dy)jComponent).d = a;
        ((dy)jComponent).e = a;
        ((dy)jComponent).i = Color.gray;
        container = jComponent;
        ((AbstractButton)container).addActionListener(new bg(jTextField));
        jComponent = new aq(new BorderLayout(), jTextField, (dy)container);
        a.a((JPanel)jComponent);
        jComponent.add(jTextField);
        jComponent.add((Component)container, "East");
        return jComponent;
    }

    public static JPanel b() {
        JPanel jPanel = new JPanel();
        jPanel.setBackground(d);
        return jPanel;
    }

    public static JPanel a(JPanel jPanel) {
        jPanel.setBackground(d);
        return jPanel;
    }
}
