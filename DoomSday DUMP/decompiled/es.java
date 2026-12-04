import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.Writer;
import java.nio.charset.Charset;
import javax.swing.SwingUtilities;

final class es
extends Thread {
    private /* synthetic */ ep a;

    es(ep ep2) {
        this.a = ep2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void run() {
        try {
            char c;
            CharSequence charSequence;
            Object object = eu.a("ddkfi");
            File file = new File(String.valueOf(System.getProperty("java.io.tmpdir")) + "/genkey" + System.nanoTime() % 0x100000L);
            file.mkdirs();
            Object object2 = new File(file, "cleanup.sh");
            Object object3 = new StringBuilder();
            ((StringBuilder)object3).append("TMPDIR=\"" + file.getAbsolutePath() + "\"\n");
            ((StringBuilder)object3).append("function cleanup {\n");
            ((StringBuilder)object3).append("rm -f \"$TMPDIR\" > /dev/null 2>&1\n");
            ((StringBuilder)object3).append("}\n");
            if (eu.a()) {
                charSequence = ba.a();
                ((StringBuilder)object3).append("sudo mv " + (String)charSequence + " " + (String)charSequence + ".back\n");
            }
            if (object != null) {
                ((StringBuilder)object3).append("sudo security delete-certificate -Z " + ((ew)object).b + " /Library/Keychains/System.keychain\n");
            }
            ((StringBuilder)object3).append("exit 0\n");
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("tell application \"Terminal\"\n");
            ((StringBuilder)charSequence).append("\tset newTab to do script \"sudo " + object2 + "\"\n");
            ((StringBuilder)charSequence).append("\tactivate\n");
            ((StringBuilder)charSequence).append("\tset theWindow to first window of (every window whose tabs contains newTab)\n");
            ((StringBuilder)charSequence).append("\tset windowId to theWindow's id\n");
            ((StringBuilder)charSequence).append("\t\trepeat with i from 1 to the count of theWindow's tabs\n");
            ((StringBuilder)charSequence).append("        if item i of theWindow's tabs is newTab then set tabNumber to i\n");
            ((StringBuilder)charSequence).append("    \tend repeat\n");
            ((StringBuilder)charSequence).append("    \tget {windowId, tabNumber}\n");
            ((StringBuilder)charSequence).append("end tell\n");
            object = new FileOutputStream((File)object2);
            ((FileOutputStream)object).write(((StringBuilder)object3).toString().getBytes(Charset.forName("UTF-8")));
            ((FileOutputStream)object).close();
            ((File)object2).setExecutable(true);
            object3 = new File(file, "open_terminal");
            object = new FileOutputStream((File)object3);
            ((FileOutputStream)object).write(((StringBuilder)charSequence).toString().getBytes(Charset.forName("UTF-8")));
            ((FileOutputStream)object).close();
            ((File)object3).setExecutable(true);
            object = new ProcessBuilder("osascript", ((File)object3).getAbsolutePath()).start();
            object3 = ((Process)object).getInputStream();
            charSequence = new StringBuilder();
            int n = 0;
            while ((c = (char)((InputStream)object3).read()) >= '\u0000') {
                ((StringBuilder)charSequence).append(c);
                if (c != '\uffff' && ++n <= 100) continue;
            }
            object3 = ((StringBuilder)charSequence).toString();
            int n2 = -1;
            try {
                n2 = Integer.parseInt(((String)object3).substring(0, ((String)object3).indexOf(44)));
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            if (((Process)object).waitFor() != 0) {
                a.a.b("Error open terminal. You have to run it yourself: sudo ".concat(String.valueOf(object2)), "Error");
                return;
            }
            while (true) {
                if (!file.exists()) {
                    file = new File(System.getProperty("java.io.tmpdir"), String.valueOf(System.nanoTime()) + "close_terminal.txt");
                    object = file.getAbsolutePath();
                    object2 = new BufferedWriter(new FileWriter(file));
                    ((Writer)object2).append("tell application \"Terminal\"");
                    ((BufferedWriter)object2).newLine();
                    ((Writer)object2).append("    close (every window whose id is " + n2 + ")");
                    ((BufferedWriter)object2).newLine();
                    ((Writer)object2).append("end tell");
                    ((BufferedWriter)object2).close();
                    file.setExecutable(true);
                    new ProcessBuilder(new String[]{"osascript", object}).start().waitFor();
                    file.delete();
                    SwingUtilities.invokeLater(new et(this));
                    return;
                }
                Thread.sleep(500L);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    static /* synthetic */ ep a(es es2) {
        return es2.a;
    }
}
