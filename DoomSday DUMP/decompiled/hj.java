import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

/*
 * Duplicate member names detected
 */
public final class hj
extends fo {
    public static final ArrayList a = new ArrayList(3);
    public static final ArrayList b = new ArrayList(3);
    private static File a;
    public static final String d;

    static {
        String string = System.getProperty("java.io.tmpdir");
        if (string.charAt(string.length() - 1) != File.separatorChar) {
            string = String.valueOf(string) + File.separator;
        }
        d = string;
        a = new File(d);
        a.add(a);
        b.add(d);
    }

    private hj(String string, int n, int n2, String string2, String string3) {
        super(n, n2, string, string2, 0L, string3);
    }

    public final String toString() {
        if (this.b == null) {
            return String.valueOf((int)this.b) + "@" + (String)((Object)this.a);
        }
        return String.valueOf(this.b) + ":" + (int)this.b + "@" + (String)((Object)this.a);
    }

    public static List a() {
        ArrayList<fo> arrayList = new ArrayList<fo>();
        int n = 0;
        while (n < a.size()) {
            Object object = (File)a.get(n);
            String string = (String)b.get(n);
            object = hj.a((File)object, string);
            int n2 = 0;
            while (n2 < object.size()) {
                if (!arrayList.contains(object.get(n2))) {
                    arrayList.add((fo)object.get(n2));
                }
                ++n2;
            }
            ++n;
        }
        return arrayList;
    }

    private static List a(File object, String string) {
        PrintStream printStream = System.err;
        System.setErr(new PrintStream(new bf()));
        try {
            ArrayList<Object> arrayList = new ArrayList<Object>(3);
            object = object.list();
            int n = 0;
            while (object != null && n < ((String[])object).length) {
                String string2;
                File file;
                int n2;
                Object object2;
                Object object3;
                int n3;
                String string3;
                File[] fileArray;
                if (object[n].startsWith("hsperfdata_")) {
                    String string4 = String.valueOf(string) + File.separatorChar + object[n];
                    String[] stringArray = new File(string4);
                    if (stringArray.isDirectory()) {
                        fileArray = object[n].substring(11);
                        String string5 = string4;
                        if (string5.charAt(string5.length() - 1) != File.separatorChar) {
                            string4 = String.valueOf(string4) + File.separatorChar;
                        }
                        stringArray = stringArray.list();
                        int n4 = 0;
                        while (stringArray != null && n4 < stringArray.length) {
                            string3 = "";
                            n3 = 0;
                            try {
                                n3 = Integer.parseInt(stringArray[n4]);
                            }
                            catch (Exception exception) {}
                            try {
                                object3 = new ByteArrayOutputStream();
                                hi.a(String.valueOf(string4) + stringArray[n4], (OutputStream)object3);
                                object2 = new String(((ByteArrayOutputStream)object3).toByteArray());
                                int n5 = ((String)object2).indexOf("sun.rt.javaCommand") + 18 + 1;
                                n2 = ((String)object2).indexOf(0, n5);
                                if (n5 >= 0 && n2 >= 0) {
                                    string3 = ((String)object2).substring(n5, n2);
                                }
                            }
                            catch (Exception exception) {}
                            int n6 = fj.a(n3);
                            object2 = fy.h() ? "javaw.exe" : "java";
                            object3 = new hj((String)object2, n3, n6, (String)fileArray, string3);
                            arrayList.add(object3);
                            ++n4;
                        }
                    }
                } else if (object[n].startsWith(".com_ibm_tools_attach") && (file = new File(string2 = String.valueOf(string) + File.separatorChar + object[n])).isDirectory()) {
                    fileArray = file.listFiles();
                    int n7 = 0;
                    while (fileArray != null && n7 < fileArray.length) {
                        File[] fileArray2;
                        if (fileArray[n7].isDirectory() && (fileArray2 = fileArray[n7].listFiles()) != null && fileArray2.length != 0) {
                            block22: {
                                string3 = "";
                                n3 = 0;
                                try {
                                    n3 = Integer.parseInt(fileArray[n7].getName());
                                    object3 = new File(fileArray[n7], "attachInfo");
                                    if (!((File)object3).exists()) break block22;
                                    try {
                                        object2 = new ByteArrayOutputStream();
                                        hi.a(((File)object3).getAbsolutePath(), (OutputStream)object2);
                                        object3 = new String(((ByteArrayOutputStream)object2).toByteArray());
                                        n2 = ((String)object3).indexOf("displayName=") + 12;
                                        int n8 = ((String)object3).indexOf(10, n2);
                                        if (n2 >= 0 && n8 >= 0) {
                                            string3 = ((String)object3).substring(n2, n8);
                                        }
                                    }
                                    catch (Exception exception) {}
                                }
                                catch (Exception exception) {}
                            }
                            int n9 = fj.a(n3);
                            object2 = fy.h() ? "javaw.exe" : "java";
                            object3 = new hj((String)object2, n3, n9, null, string3);
                            arrayList.add(object3);
                        }
                        ++n7;
                    }
                }
                ++n;
            }
            object = arrayList;
            return object;
        }
        finally {
            System.setErr(printStream);
        }
    }
}
