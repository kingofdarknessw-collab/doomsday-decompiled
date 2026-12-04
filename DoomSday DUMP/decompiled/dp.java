import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

/*
 * Duplicate member names detected
 */
public final class dp
extends fo {
    public static int a;
    private static HashMap a;

    static {
        a = new HashMap();
    }

    private dp(String string, int n, int n2, String string2, long l, String string3) {
        super(n, n2, string, string2, l, string3);
    }

    public final String toString() {
        String string = String.valueOf(this.b) + "@" + (String)this.a + " " + this.b;
        return String.valueOf(string) + " " + this.a + " KB";
    }

    public static List a() {
        return dp.c();
    }

    private static List c() {
        ArrayList<Object[]> arrayList = new ArrayList<Object[]>();
        ArrayList arrayList2 = new ArrayList();
        fi.a();
        fj.a(arrayList2);
        int n = 0;
        while (n < arrayList2.size()) {
            Object[] objectArray;
            Object object = (Object[])arrayList2.get(n);
            int n2 = 0;
            String string = "";
            int n3 = 0;
            String string2 = "";
            String string3 = "";
            String string4 = "";
            long l = 0L;
            if (object[0] != null && object[0] instanceof int[] && (objectArray = (int[])object[0]).length > 0) {
                n2 = objectArray[0];
            }
            if (object[1] != null && object[1] instanceof char[] && (string = new String((char[])object[1])).equals("explorer.exe")) {
                a = n2;
            }
            if (object[2] != null && object[2] instanceof int[] && (objectArray = (int[])object[2]).length > 0) {
                n3 = objectArray[0];
            }
            if (object[3] != null && object[3] instanceof char[]) {
                string2 = new String((char[])object[3]);
            }
            if (object[4] != null && object[4] instanceof char[]) {
                string3 = new String((char[])object[4]);
            }
            if (object[5] != null && object[5] instanceof long[]) {
                long[] lArray = (long[])object[5];
                objectArray = lArray;
                if (lArray.length > 0) {
                    l = objectArray[0];
                }
            }
            char[] cArray = fj.b(n2);
            objectArray = cArray;
            if (cArray != null) {
                string4 = new String((char[])objectArray);
            }
            object = !string3.isEmpty() && !string2.isEmpty() ? String.valueOf(string3) + "\\" + string2 : "";
            int n4 = 0;
            if (n3 == 34404) {
                n4 = 1;
            } else if (n3 == 448) {
                n4 = 6;
            } else if (n3 == 43620) {
                n4 = 4;
            } else if (n3 == 332) {
                n4 = 3;
            }
            object = new dp(string, n2, n4, (String)object, l, string4);
            arrayList.add((Object[])object);
            ++n;
        }
        return arrayList;
    }

    private static List d() {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        try {
            Object object = "f,rss,user,pid,command";
            object = new ProcessBuilder(new String[]{"ps", "-e", "-o", object}).start();
            object = new Scanner(((Process)object).getInputStream());
            if (((Scanner)object).hasNextLine()) {
                ((Scanner)object).nextLine();
            }
            while (((Scanner)object).hasNextLine()) {
                String string;
                long l;
                Object object2;
                String string2;
                int n;
                block22: {
                    String string3 = ((Scanner)object).nextLine().trim();
                    n = string3.indexOf(32);
                    int n2 = dp.a(string3, n);
                    int n3 = string3.indexOf(32, n2);
                    int n4 = dp.a(string3, n3);
                    int n5 = string3.indexOf(32, n4);
                    int n6 = dp.a(string3, n5);
                    int n7 = string3.indexOf(32, n6);
                    int n8 = dp.a(string3, n7);
                    string3.substring(0, n);
                    String string4 = string3.substring(n2, n3);
                    string2 = string3.substring(n4, n5);
                    object2 = string3.substring(n6, n7);
                    string3 = string3.substring(n8);
                    l = 0L;
                    try {
                        l = Long.parseLong(string4) << 10;
                    }
                    catch (Exception exception) {}
                    n = 0;
                    try {
                        n = Integer.parseInt((String)object2);
                    }
                    catch (Exception exception) {}
                    string = "";
                    try {
                        if (string3.startsWith("[") && string3.endsWith("]") || string3.startsWith("(") && string3.endsWith(")")) {
                            object2 = string3;
                            break block22;
                        }
                        object2 = new File("/proc/" + n + "/exe");
                        ((File)object2).lastModified();
                        File file = null;
                        try {
                            file = ((File)object2).getCanonicalFile();
                        }
                        catch (Exception exception) {}
                        int n9 = 0;
                        if (file != null) {
                            n6 = string3.indexOf(file.getAbsolutePath());
                            if (n6 < 0) {
                                n6 = string3.indexOf(file.getName());
                                if (n6 >= 0) {
                                    n9 = n6 + file.getName().length();
                                }
                            } else {
                                n9 = n6 + file.getAbsolutePath().length();
                            }
                        }
                        if (n9 == 0) {
                            n6 = dp.a(string3);
                            if (n6 < 0) {
                                object2 = string3;
                            } else {
                                object2 = string3.substring(0, n6);
                                string = string3.substring(n6 + 1);
                            }
                        } else {
                            if (n9 + 1 < string3.length()) {
                                string = string3.substring(n9 + 1);
                            }
                            object2 = string3.substring(0, n9);
                        }
                    }
                    catch (Throwable throwable) {
                        System.out.println("Error parse proc: ".concat(String.valueOf(string3)));
                        throwable.printStackTrace();
                        object2 = string3;
                        string = string3;
                    }
                }
                int n10 = n;
                object2 = new dp((String)object2, n10, fj.a(n10), string2, l, string);
                arrayList.add(object2);
            }
            ((Scanner)object).close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return arrayList;
    }

    private static void a() {
        a.clear();
        try {
            Object object = "pid,comm";
            object = new ProcessBuilder(new String[]{"ps", "-e", "-o", object}).start();
            object = new Scanner(((Process)object).getInputStream());
            if (((Scanner)object).hasNextLine()) {
                ((Scanner)object).nextLine();
            }
            while (((Scanner)object).hasNextLine()) {
                String string = ((Scanner)object).nextLine().trim();
                int n = dp.a(string);
                int n2 = dp.a(string, n);
                String string2 = string.substring(0, n);
                string = string.substring(n2);
                Integer n3 = 0;
                try {
                    n3 = Integer.parseInt(string2);
                }
                catch (Exception exception) {}
                a.put(n3, string);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static List e() {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        dp.a();
        try {
            Object object = "f,rss,user,pid,command";
            object = new ProcessBuilder(new String[]{"ps", "-e", "-o", object}).start();
            object = new Scanner(((Process)object).getInputStream());
            if (((Scanner)object).hasNextLine()) {
                ((Scanner)object).nextLine();
            }
            while (((Scanner)object).hasNextLine()) {
                Object object2 = ((Scanner)object).nextLine().trim();
                int n = ((String)object2).indexOf(32);
                int n2 = dp.a((String)object2, n);
                int n3 = ((String)object2).indexOf(32, n2);
                int n4 = dp.a((String)object2, n3);
                int n5 = ((String)object2).indexOf(32, n4);
                int n6 = dp.a((String)object2, n5);
                int n7 = ((String)object2).indexOf(32, n6);
                int n8 = dp.a((String)object2, n7);
                ((String)object2).substring(0, n);
                Object object3 = ((String)object2).substring(n2, n3);
                String string = ((String)object2).substring(n4, n5);
                String string2 = ((String)object2).substring(n6, n7);
                object2 = ((String)object2).substring(n8);
                long l = 0L;
                try {
                    l = Long.parseLong((String)object3) << 10;
                }
                catch (Exception exception) {}
                object3 = 0;
                try {
                    object3 = Integer.parseInt(string2);
                }
                catch (Exception exception) {}
                string2 = (String)a.get(object3);
                String string3 = "";
                if (string2 == null) {
                    n5 = dp.a((String)object2);
                    if (n5 < 0) {
                        string2 = object2;
                    } else {
                        string2 = ((String)object2).substring(0, n5);
                        string3 = ((String)object2).substring(n5 + 1);
                    }
                } else {
                    n5 = ((String)object2).indexOf(string2);
                    n5 = n5 < 0 ? dp.a((String)object2) : (n5 += string2.length());
                    if (n5 >= 0 && n5 + 1 < ((String)object2).length()) {
                        string3 = ((String)object2).substring(n5 + 1);
                    }
                }
                n5 = 0;
                if (fi.a == 0) {
                    new dq().start();
                } else if (fi.a == 2) {
                    n5 = fj.a((Integer)object3);
                }
                object2 = new dp(string2, ((Integer)object3).intValue(), n5, string, l, string3);
                arrayList.add(object2);
            }
            ((Scanner)object).close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return arrayList;
    }

    private static int a(String string) {
        int n = 0;
        while (n < string.length()) {
            if (Character.isWhitespace(string.charAt(n))) {
                return n;
            }
            ++n;
        }
        return -1;
    }

    private static int a(String string, int n) {
        while (n < string.length()) {
            if (!Character.isWhitespace(string.charAt(n))) {
                return n;
            }
            ++n;
        }
        return -1;
    }

    public static List b() {
        if (fy.h()) {
            return dp.c();
        }
        if (fy.i()) {
            return dp.e();
        }
        return dp.d();
    }
}
