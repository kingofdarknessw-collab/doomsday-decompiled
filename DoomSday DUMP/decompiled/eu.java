import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.nio.charset.Charset;
import java.util.ArrayList;

/*
 * Duplicate member names detected
 */
public final class eu {
    private static String a = "# Check if the certificate is already present in the system keychain\nsecurity find-certificate -Z -p -c \"$CERT\" /Library/Keychains/System.keychain > /dev/null 2>&1\nif [ $? -eq 0 ]; then\n    echo Certificate has already been generated and installed\n    exit 0\nfi\n\n# Create the certificate template\ncat <<EOF >$TMPDIR/$CERT.tmpl\n[ req ]\ndefault_bits       = 2048        # RSA key size\nencrypt_key        = no          # Protect private key\ndefault_md         = sha512      # MD to use\nprompt             = no          # Prompt for DN\ndistinguished_name = codesign_dn # DN template\n[ codesign_dn ]\ncommonName         = \"$CERT\"\n[ codesign_reqext ]\nkeyUsage           = critical,digitalSignature\nextendedKeyUsage   = critical,codeSigning\nEOF\n\necho Generating and installing \"$CERT\" certificate\n\n# Generate a new certificate\nopenssl req -new -newkey rsa:2048 -x509 -days 3650 -nodes -config \"$TMPDIR/$CERT.tmpl\" -extensions codesign_reqext -batch -out \"$TMPDIR/$CERT.cer\" -keyout \"$TMPDIR/$CERT.key\" > /dev/null 2>&1\n[ $? -eq 0 ] || error Something went wrong when generating the certificate\n\n# Install the certificate in the system keychain\nsudo security authorizationdb read com.apple.trust-settings.admin > \"$TMPDIR/rights\"\nsudo security authorizationdb write com.apple.trust-settings.admin allow\nsudo security add-trusted-cert -d -r trustRoot -p codeSign -k /Library/Keychains/System.keychain \"$TMPDIR/$CERT.cer\" > /dev/null 2>&1\nresult=$?\nsudo security authorizationdb write com.apple.trust-settings.admin < \"$TMPDIR/rights\"\n[ $result -eq 0 ] || error Something went wrong when installing the certificate\n\n# Install the key for the certificate in the system keychain\nsudo security import \"$TMPDIR/$CERT.key\" -A -k /Library/Keychains/System.keychain > /dev/null 2>&1\n[ $? -eq 0 ] || error Something went wrong when installing the key\n\n# Kill task_for_pid access control daemon\nsudo pkill -f /usr/libexec/taskgated > /dev/null 2>&1\n";
    private static String b = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<!DOCTYPE plist PUBLIC \"-//Apple//DTD PLIST 1.0//EN\" \"http://www.apple.com/DTDs/PropertyList-1.0.dtd\">\n<plist version=\"1.0\">\n<dict>\n    <key>com.apple.security.cs.debugger</key>\n    <true/>\n</dict>\n</plist>\n</pre>";

    public static boolean a() {
        Object object = eu.a();
        object = new File((String)object);
        return new File(((File)object).getParentFile(), "java.backup").exists();
    }

    private static String a() {
        File file = new File(System.getProperty("java.home"), "bin");
        return new File(file, "java").getAbsolutePath();
    }

    public static boolean a(au au2) {
        char c;
        Object object = eu.a();
        Object object2 = new File(String.valueOf(System.getProperty("java.io.tmpdir")) + "/genkey" + System.nanoTime() % 0x100000L);
        ((File)object2).mkdirs();
        File file = new File((File)object2, "genkey.sh");
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = eu.a("ddkfi") != null;
        stringBuilder.append("#!/bin/bash\n");
        stringBuilder.append("CERT=ddkfi\n");
        stringBuilder.append("TMPDIR=" + ((File)object2).getAbsolutePath() + '\n');
        stringBuilder.append("function error() {\n    echo error: \"$@\" 1>&2\n    exit 1\n}\n\nfunction cleanup {\n    # Remove generated files\n    rm -rf \"$TMPDIR\" > /dev/null 2>&1\n}\n\ntrap cleanup EXIT\n\n");
        if (!bl) {
            stringBuilder.append(a);
        }
        Object object3 = new File((File)object2, "entitlement.xml");
        FileOutputStream fileOutputStream = new FileOutputStream((File)object3);
        fileOutputStream.write(b.getBytes(Charset.forName("UTF-8")));
        fileOutputStream.close();
        stringBuilder.append("sudo cp " + (String)object + " " + (String)object + ".back\n");
        stringBuilder.append("sudo /usr/bin/codesign --entitlements " + ((File)object3).getAbsolutePath() + " --force --sign \"ddkfi\" \"" + (String)object + "\"\n");
        CharSequence charSequence = ap.a(hj.d);
        Object object4 = ba.e();
        object3 = new ServerSocket(0);
        stringBuilder.append('\"');
        stringBuilder.append((String)object);
        stringBuilder.append('\"');
        stringBuilder.append(" -jar \"");
        stringBuilder.append((String)object4);
        stringBuilder.append('\"');
        stringBuilder.append(" --msgport=");
        stringBuilder.append(((ServerSocket)object3).getLocalPort());
        stringBuilder.append(" --postkillpid=");
        stringBuilder.append(a.b);
        stringBuilder.append(" --tmpdirpath=");
        stringBuilder.append((String)charSequence);
        stringBuilder.append(" --patched");
        stringBuilder.append(" > /dev/null 2>&1 &\n");
        stringBuilder.append("exit 0\n");
        fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(stringBuilder.toString().getBytes(Charset.forName("UTF-8")));
        fileOutputStream.close();
        file.setExecutable(true);
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("tell application \"Terminal\"\n");
        ((StringBuilder)charSequence).append("\tset newTab to do script \"sudo " + file + "\"\n");
        ((StringBuilder)charSequence).append("\tactivate\n");
        ((StringBuilder)charSequence).append("\tset theWindow to first window of (every window whose tabs contains newTab)\n");
        ((StringBuilder)charSequence).append("\tset windowId to theWindow's id\n");
        ((StringBuilder)charSequence).append("\t\trepeat with i from 1 to the count of theWindow's tabs\n");
        ((StringBuilder)charSequence).append("        if item i of theWindow's tabs is newTab then set tabNumber to i\n");
        ((StringBuilder)charSequence).append("    \tend repeat\n");
        ((StringBuilder)charSequence).append("    \tget {windowId, tabNumber}\n");
        ((StringBuilder)charSequence).append("end tell\n");
        object4 = new File((File)object2, "open_terminal");
        fileOutputStream = new FileOutputStream((File)object4);
        fileOutputStream.write(((StringBuilder)charSequence).toString().getBytes(Charset.forName("UTF-8")));
        fileOutputStream.close();
        ((File)object4).setExecutable(true);
        object = new ProcessBuilder("osascript", ((File)object4).getAbsolutePath()).start();
        object2 = ((Process)object).getInputStream();
        stringBuilder = new StringBuilder();
        int n = 0;
        while ((c = (char)((InputStream)object2).read()) >= '\u0000') {
            stringBuilder.append(c);
            if (c == '\uffff' || ++n > 100) break;
        }
        object2 = stringBuilder.toString();
        int n2 = -1;
        try {
            n2 = Integer.parseInt(((String)object2).substring(0, ((String)object2).indexOf(44)));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        int n3 = n2;
        new ev((ServerSocket)object3, n3, au2).start();
        if (((Process)object).waitFor() != 0) {
            a.a.b("Error open terminal. You have to run it yourself: sudo ".concat(String.valueOf(file)), "Error");
        }
        return true;
    }

    private static Boolean a(String object) {
        block6: {
            try {
                int n;
                object = Runtime.getRuntime().exec("codesign -dv --verbose=4 ".concat(String.valueOf(object)));
                Object object2 = ((Process)object).getInputStream();
                Object object3 = new ByteArrayOutputStream();
                while ((n = ((InputStream)object2).read()) != -1) {
                    ((ByteArrayOutputStream)object3).write(n);
                }
                object2 = ((Process)object).getErrorStream();
                while ((n = ((InputStream)object2).read()) != -1) {
                    ((ByteArrayOutputStream)object3).write(n);
                }
                object = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(((ByteArrayOutputStream)object3).toByteArray())));
                object2 = new StringBuilder();
                while ((object3 = ((BufferedReader)object).readLine()) != null) {
                    ((StringBuilder)object2).append((String)object3);
                    if (!((String)object3).startsWith("Authority") && !((String)object3).startsWith("authority")) continue;
                    return ((String)object3).split("=")[1].equalsIgnoreCase("ddkfi");
                }
                if (((StringBuilder)object2).length() != 0) break block6;
                return null;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return Boolean.FALSE;
            }
        }
        return Boolean.FALSE;
    }

    private static String a(String object) {
        Object object2;
        block6: {
            try {
                int n;
                object = new ProcessBuilder(new String[]{"/usr/bin/codesign", "-d", "--entitlements", "-", object}).start();
                object2 = ((Process)object).getInputStream();
                Object object3 = new ByteArrayOutputStream();
                while ((n = ((InputStream)object2).read()) != -1) {
                    ((ByteArrayOutputStream)object3).write(n);
                }
                object2 = ((Process)object).getErrorStream();
                while ((n = ((InputStream)object2).read()) != -1) {
                    ((ByteArrayOutputStream)object3).write(n);
                }
                object = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(((ByteArrayOutputStream)object3).toByteArray())));
                object2 = new StringBuilder();
                while ((object3 = ((BufferedReader)object).readLine()) != null) {
                    ((StringBuilder)object2).append((String)object3);
                    ((StringBuilder)object2).append('\n');
                }
                if (((StringBuilder)object2).indexOf(": code object is not signed at all") == -1) break block6;
                return null;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }
        return ((StringBuilder)object2).toString();
    }

    public static boolean a(String object) {
        return eu.a((String)object).indexOf("com.apple.security.cs.debugger") != -1 && ((object = eu.a((String)object)) == null || ((Boolean)object).booleanValue());
    }

    public static ew a(String string) {
        try {
            String string2;
            Process process = new ProcessBuilder("security", "find-certificate", "-a", "-c", string, "-Z", "/Library/Keychains/System.keychain").start();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            ArrayList<ew> arrayList = new ArrayList<ew>();
            ew ew2 = new ew();
            while ((string2 = bufferedReader.readLine()) != null) {
                if (string2.startsWith("SHA-256")) {
                    if (ew2.c != null) {
                        arrayList.add(ew2);
                        ew2 = new ew();
                    }
                    String string3 = string2;
                    ew2.c = string3.substring(string3.indexOf(": ") + 2);
                }
                if (string2.startsWith("SHA-1")) {
                    if (ew2.b != null) {
                        arrayList.add(ew2);
                        ew2 = new ew();
                    }
                    String string4 = string2;
                    ew2.b = string4.substring(string4.indexOf(": ") + 2);
                }
                if (!string2.trim().startsWith("\"alis\"")) continue;
                String string5 = string2;
                ew2.a = string5.substring(string5.indexOf("=\"") + 2, string2.length() - 1);
            }
            if (ew2.a != null) {
                arrayList.add(ew2);
            }
            int n = 0;
            while (n < arrayList.size()) {
                if (((ew)arrayList.get((int)n)).a.equals(string)) {
                    return (ew)arrayList.get(n);
                }
                ++n;
            }
            process.waitFor();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return null;
    }
}
