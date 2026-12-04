import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.Writer;
import java.net.ServerSocket;
import java.net.SocketException;
import java.nio.charset.Charset;
import javax.swing.JButton;

/*
 * Duplicate member names detected
 */
public final class c
implements ActionListener {
    JButton a;
    au a;

    public c(JButton jButton, au au2) {
        this.a = jButton;
        this.a = au2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.setEnabled(false);
        this.a.setIcon(bo.j);
        this.a.repaint();
        new d(this).start();
        new f(this).start();
    }

    private static int a(au au2) {
        if (au2 != null) {
            int n = 0;
            while (n < 4) {
                try {
                    ServerSocket serverSocket = new ServerSocket(0);
                    new g(serverSocket, au2).start();
                    return serverSocket.getLocalPort();
                }
                catch (SocketException socketException) {
                }
                catch (Exception exception) {
                    break;
                }
                ++n;
            }
        }
        return 0;
    }

    public static void a(au object) {
        block12: {
            try {
                char c2;
                String string = ba.e();
                if (fy.h()) {
                    int n = c.a((au)object);
                    String string2 = String.valueOf(System.getProperty("java.home")) + File.separator + "bin" + File.separator + "javaw.exe";
                    if (n != 0) {
                        fj.a(string2.toCharArray(), ("-jar \"" + ba.a().getAbsolutePath() + "\" --msgport=" + n + " --postkillpid=" + a.b).toCharArray());
                        return;
                    }
                    fj.a(string2.toCharArray(), ("-jar \"" + ba.a().getAbsolutePath() + "\" --postkillpid=" + a.b).toCharArray());
                    return;
                }
                if (fy.j() || fy.k()) {
                    String string3 = "pkexec";
                    String string4 = String.valueOf(System.getProperty("java.home")) + File.separatorChar + "bin" + File.separatorChar + "java";
                    String string5 = ap.a(hj.d);
                    int n = c.a((au)object);
                    ProcessBuilder processBuilder = n != 0 ? new ProcessBuilder(string3, "env", "DISPLAY=" + System.getenv("DISPLAY"), "XAUTHORITY=" + System.getenv("XAUTHORITY"), string4, "-jar", string, "--postkillpid=" + a.b, "--tmpdirpath=".concat(String.valueOf(string5)), "--msgport=".concat(String.valueOf(n))) : new ProcessBuilder(string3, "env", "DISPLAY=" + System.getenv("DISPLAY"), "XAUTHORITY=" + System.getenv("XAUTHORITY"), string4, "-jar", string, "--postkillpid=" + a.b, "--tmpdirpath=".concat(String.valueOf(string5)));
                    StringBuilder stringBuilder = new StringBuilder();
                    String[] stringArray = processBuilder.command().toArray(new String[0]);
                    n = 0;
                    while (n < stringArray.length) {
                        stringBuilder.append(stringArray[n]);
                        stringBuilder.append(" ");
                        ++n;
                    }
                    System.out.println(stringBuilder);
                    Runtime.getRuntime().exec(stringArray);
                    return;
                }
                if (!fy.i()) break block12;
                ServerSocket serverSocket = new ServerSocket(0);
                serverSocket.setSoTimeout(7500);
                File file = new File(System.getProperty("java.io.tmpdir"), String.valueOf(System.nanoTime()) + "run_sudo.txt");
                Object object2 = file.getAbsolutePath();
                Appendable appendable = new BufferedWriter(new FileWriter(file));
                ((Writer)appendable).append("tell application \"Terminal\"");
                ((BufferedWriter)appendable).newLine();
                Object object3 = ap.a(hj.d);
                String string6 = ba.a();
                File file2 = null;
                if (string.indexOf(32) >= 0 || string6.indexOf(32) >= 0) {
                    file2 = new File(System.getProperty("java.io.tmpdir"), String.valueOf(System.nanoTime()) + "run_sudo_bash.sh");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append('\"');
                    stringBuilder.append(string6);
                    stringBuilder.append('\"');
                    stringBuilder.append(" -jar \"");
                    stringBuilder.append(string);
                    stringBuilder.append('\"');
                    stringBuilder.append(" --msgport=");
                    stringBuilder.append(serverSocket.getLocalPort());
                    stringBuilder.append(" --postkillpid=");
                    stringBuilder.append(a.b);
                    stringBuilder.append(" --tmpdirpath=");
                    stringBuilder.append((String)object3);
                    stringBuilder.append(" > /dev/null 2>&1 &");
                    object3 = new FileOutputStream(file2);
                    ((FileOutputStream)object3).write(stringBuilder.toString().getBytes(Charset.forName("UTF-8")));
                    ((FileOutputStream)object3).close();
                    ((Writer)appendable).append("\tset newTab to do script \"sudo bash " + file2.getAbsolutePath() + "\"");
                } else {
                    ((Writer)appendable).append("\tset newTab to do script \"sudo bash -c \\\"" + string6 + " -jar " + string + " --msgport=" + serverSocket.getLocalPort() + " --postkillpid=" + a.b + " --tmpdirpath=" + (String)object3 + " > /dev/null 2>&1 &\\\"\"");
                }
                ((BufferedWriter)appendable).newLine();
                ((Writer)appendable).append("\tactivate");
                ((BufferedWriter)appendable).newLine();
                ((Writer)appendable).append("\tset theWindow to first window of (every window whose tabs contains newTab)");
                ((BufferedWriter)appendable).newLine();
                ((Writer)appendable).append("    \tset windowId to theWindow's id");
                ((BufferedWriter)appendable).newLine();
                ((Writer)appendable).append("    \trepeat with i from 1 to the count of theWindow's tabs");
                ((BufferedWriter)appendable).newLine();
                ((Writer)appendable).append("        if item i of theWindow's tabs is newTab then set tabNumber to i");
                ((BufferedWriter)appendable).newLine();
                ((Writer)appendable).append("    \tend repeat");
                ((BufferedWriter)appendable).newLine();
                ((Writer)appendable).append("    \tget {windowId, tabNumber}");
                ((BufferedWriter)appendable).newLine();
                ((Writer)appendable).append("end tell");
                ((BufferedWriter)appendable).close();
                file.setExecutable(true);
                object3 = new ProcessBuilder(new String[]{"osascript", object2}).start();
                object2 = ((Process)object3).getInputStream();
                appendable = new StringBuilder();
                int n = 0;
                while ((c2 = (char)((InputStream)object2).read()) >= '\u0000') {
                    ((StringBuilder)appendable).append(c2);
                    if (c2 == '\uffff' || ++n > 100) break;
                }
                object2 = ((StringBuilder)appendable).toString();
                int n2 = -1;
                try {
                    n2 = Integer.parseInt(((String)object2).substring(0, ((String)object2).indexOf(44)));
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                int n3 = n2;
                File file3 = file2;
                object = new h(serverSocket, n3, (au)object, file3);
                ((Thread)object).start();
                n3 = ((Process)object3).waitFor();
                System.out.println("WAIT CODE ".concat(String.valueOf(n3)));
                file.delete();
                if (n3 != 0) {
                    serverSocket.close();
                    ((Thread)object).stop();
                    a.a.b("Error open terminal. You have to run it yourself: sudo \"" + string6 + "\" -jar \"" + string + "\"", "Error");
                    return;
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }
}
