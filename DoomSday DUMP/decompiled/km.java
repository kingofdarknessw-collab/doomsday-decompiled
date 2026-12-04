import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;

/*
 * Duplicate member names detected
 */
public final class km {
    public final File a;
    private int a;
    private String b;
    public final String a;
    private static int b;

    private km(File file, int n, String string, String string2) {
        this.a = file;
        this.a = n;
        this.b = string;
        this.a = string2;
    }

    private static boolean a(String stringArray, String stringArray2) {
        stringArray = stringArray.split("\\.");
        stringArray2 = stringArray2.split("\\.");
        if (stringArray.length < 3 || stringArray2.length < 3) {
            return false;
        }
        int n = Integer.parseInt(stringArray[0]);
        int n2 = Integer.parseInt(stringArray2[0]);
        int n3 = Integer.parseInt(stringArray[1]);
        int n4 = Integer.parseInt(stringArray2[1]);
        if (n != n2) {
            return false;
        }
        return n3 <= n4;
    }

    private static int a(byte[] byArray, byte[] byArray2) {
        if (byArray2.length == 0) {
            return -1;
        }
        int n = byArray.length - byArray2.length;
        int n2 = 0;
        while (n2 <= n) {
            block4: {
                int n3 = 0;
                while (n3 < byArray2.length) {
                    if (byArray2[n3] == byArray[n2 + n3]) {
                        ++n3;
                        continue;
                    }
                    break block4;
                }
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    private static int a(byte[] byArray) {
        try {
            int n = ((byArray[63] & 0xFF) << 24) + ((byArray[62] & 0xFF) << 16) + ((byArray[61] & 0xFF) << 8) + (byArray[60] & 0xFF);
            return ((byArray[n + 5] & 0xFF) << 8) + (byArray[n + 4] & 0xFF);
        }
        catch (Exception exception) {
            return 0;
        }
    }

    private static String a(byte[] byArray) {
        String[] stringArray = new String[]{"3.4.0", "5.4.0", "5.0.1", "6.1.1", "6.1.2", "6.1.4"};
        byte[][] byArrayArray = new byte[6][];
        int n = 0;
        while (n < 6) {
            byArrayArray[n] = stringArray[n].getBytes();
            ++n;
        }
        n = 0;
        while (n < 6) {
            if (km.a(byArray, byArrayArray[n]) >= 0) {
                return stringArray[n];
            }
            ++n;
        }
        n = km.a(byArray, "6.1.".getBytes());
        if (n >= 0) {
            int n2 = 0;
            while (byArray[n + n2] != 0) {
                ++n2;
            }
            return new String(byArray, n, n2);
        }
        n = km.a(byArray, "6.1".getBytes());
        if (n >= 0) {
            int n3 = 0;
            while (byArray[n + n3] != 0) {
                ++n3;
            }
            return new String(byArray, n, n3);
        }
        return null;
    }

    private static int[] a(CharSequence charSequence, int n) {
        int n2 = 0;
        int n3 = 0;
        while (n3 < n) {
            if (charSequence.charAt(n3) == '.') {
                ++n2;
            }
            ++n3;
        }
        int[] nArray = new int[n2 + 1];
        n2 = 0;
        int n4 = 0;
        int n5 = 0;
        while (n5 < n) {
            if (charSequence.charAt(n5) == '.') {
                nArray[n4] = Integer.parseInt(charSequence.subSequence(n2, n5).toString());
                n2 = n5 + 1;
                ++n4;
            }
            ++n5;
        }
        nArray[n4] = Integer.parseInt(charSequence.subSequence(n2, n).toString());
        return nArray;
    }

    private static void a(File fileArray, ArrayList arrayList) {
        if (!fileArray.exists()) {
            return;
        }
        if ((fileArray = fileArray.listFiles()) == null) {
            return;
        }
        int n = 0;
        while (n < fileArray.length) {
            if (fileArray[n].getName().endsWith(".dll")) {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(fileArray[n], "r");
                    byte[] byArray = new byte[(int)randomAccessFile.length()];
                    randomAccessFile.readFully(byArray);
                    randomAccessFile.close();
                    int n2 = km.a(byArray);
                    String string = km.a(byArray);
                    if (n2 != 0 && string != null) {
                        String string2;
                        int n3 = n2;
                        if (b == 0) {
                            String string3 = System.getProperty("os.arch").toLowerCase();
                            b = string3.equals("arm") || string3.equals("arm32") || string3.equals("aarch32") || string3.contains("armv7") ? 3 : (string3.equals("arm64") || string3.equals("aarch64") ? 2 : (string3.equals("x86_64") || string3.equals("amd64") || string3.equals("ia64") ? 0 : (string3.equals("x86") || string3.equals("x86_32") || string3.equals("i386") || string3.equals("i486") || string3.equals("i586") || string3.equals("i686") ? 1 : (string3.equals("riscv64") ? 4 : -1))));
                        }
                        if ((n3 == 332 && b == 1 ? true : (n3 == 34404 && b == 0 ? true : (n3 == 43620 && b == 2 ? true : n3 == 448 && b == 3))) && ((string2 = string).equals("3.4.0") ? "3.4.0" : (string2.startsWith("5.") && (km.a(string2, "5.0.1") || km.a(string2, "5.4.0")) ? "4.4.0" : (string2 = string2.startsWith("6.") && km.a(string2, "6.1.4") ? "5.12.1" : null))) != null && byArray.length != 274432) {
                            arrayList.add(new km(fileArray[n], n2, string, string2));
                        }
                    }
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }
            ++n;
        }
    }

    public static km a() {
        Object object = System.getProperty("java.io.tmpdir");
        File file = new File((String)object, "jna");
        object = new File((String)object, "jna-" + System.getProperty("user.name").hashCode());
        ArrayList arrayList = new ArrayList();
        km.a(file, arrayList);
        km.a((File)object, arrayList);
        Collections.sort(arrayList, new kn());
        if (arrayList.size() > 0) {
            return (km)arrayList.get(0);
        }
        return null;
    }

    public final String toString() {
        return "JnaDll [file=" + this.a + ", arch=" + this.a + ", nativeVersion=" + this.b + ", jnaVersion=" + this.a + "]";
    }

    static /* synthetic */ int a(CharSequence object, CharSequence object2) {
        CharSequence charSequence = object;
        CharSequence charSequence2 = object2;
        int n = charSequence2.length();
        CharSequence charSequence3 = charSequence2;
        object = km.a(charSequence, charSequence.length());
        object2 = km.a(charSequence3, n);
        int n2 = Math.min(((Object)object).length, ((Object)object2).length);
        n = 0;
        while (n < n2) {
            Object object3 = object[n];
            Object object4 = object2[n];
            if (object3 != object4) {
                if (object3 > object4) {
                    return 1;
                }
                return -1;
            }
            ++n;
        }
        if (((Object)object).length == ((Object)object2).length) {
            return 0;
        }
        if (((Object)object).length > ((Object)object2).length) {
            Object object5 = object;
            if (object5[((Object)object5).length - 1] == false) {
                return 0;
            }
            return 1;
        }
        Object object6 = object2;
        if (object6[((Object)object6).length - 1] == false) {
            return 0;
        }
        return -1;
    }
}
