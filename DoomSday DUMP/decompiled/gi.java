import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.zip.ZipInputStream;

/*
 * Duplicate member names detected
 */
public final class gi {
    private static byte[] a;
    private static byte[] b;
    private static String a;
    private static String b;
    private static String c;
    private static int a;
    private static int b;
    private static Comparator a;
    private static HashMap a;
    public static ArrayList a;
    public static ArrayList b;
    public static ArrayList c;
    public static ArrayList d;
    public static ArrayList e;
    private static boolean a;

    static {
        byte[] byArray = new byte[4];
        byArray[0] = -91;
        byArray[1] = 22;
        byArray[2] = -60;
        a = byArray;
        byte[] byArray2 = new byte[16];
        byArray2[0] = 42;
        byArray2[1] = 3;
        byArray2[2] = -80;
        byArray2[3] = -64;
        byArray2[5] = 2;
        byArray2[7] = -48;
        byArray2[12] = 20;
        byArray2[13] = 44;
        byArray2[14] = -32;
        byArray2[15] = 1;
        b = byArray2;
        a = "doomsdayclient.com";
        b = "doomsdayclient.xyz";
        c = null;
        a = 3;
        b = 0;
        a = new gj();
        a = new HashMap();
        e = new ArrayList();
        d = new ArrayList();
        c = new ArrayList();
        b = new ArrayList();
        a = new ArrayList();
        try {
            gi.c();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    private static void a(gg gg2, int n) {
        Iterator iterator = a.iterator();
        while (iterator.hasNext()) {
            ((go)iterator.next()).a(gg2, n);
        }
    }

    private static void b(gg gg2, int n) {
        Iterator iterator = b.iterator();
        while (iterator.hasNext()) {
            ((go)iterator.next()).a(gg2, n);
        }
    }

    private static void c(gg gg2) {
        Iterator iterator = d.iterator();
        while (iterator.hasNext()) {
            ((gn)iterator.next()).a(gg2);
        }
    }

    private static void a(gg gg2, Exception exception) {
        Iterator iterator = d.iterator();
        while (iterator.hasNext()) {
            ((gn)iterator.next()).a(gg2, exception);
        }
    }

    public static byte[] a(gg gg2) {
        if (gg2.a) {
            return null;
        }
        int n = e.indexOf(gg2);
        if (n == -1) {
            throw new RuntimeException("Version not found");
        }
        if (gg2.a == null) {
            throw new RuntimeException("URL not defined");
        }
        try {
            Object object;
            gg2.a = true;
            gi.c(gg2);
            Object object2 = null;
            if (gg2.a.a != null) {
                int n2;
                HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(gg2.a.a.toString()).openConnection();
                if (httpURLConnection.getResponseCode() != 200) {
                    throw new RuntimeException("Http error: " + httpURLConnection.getResponseCode());
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                object = new byte[1024];
                object2 = new ByteArrayOutputStream();
                int n3 = 0;
                while ((n2 = bufferedInputStream.read((byte[])object)) > 0) {
                    ((ByteArrayOutputStream)object2).write((byte[])object, 0, n2);
                    n3 += n2;
                    gg2.a = httpURLConnection.getContentLength() != 1 ? (double)n3 / (double)httpURLConnection.getContentLength() : 0.1;
                }
                try {
                    httpURLConnection.disconnect();
                }
                catch (Exception exception) {}
                object2 = ((ByteArrayOutputStream)object2).toByteArray();
            } else {
                object = null;
                int n4 = 0;
                while (n4 < a) {
                    try {
                        bj bj2 = bj.a(gi.a(n4, gg2.a.b.toString()), a, b, gg2.a.c, new gk(gg2));
                        if (bj2.c != bj2.c.length) {
                            throw new RuntimeException("Http error: received size doesn't match: " + bj2.c + " != " + bj2.c.length);
                        }
                        if (bj2.b != 200) {
                            throw new RuntimeException("Http error: " + bj2.b);
                        }
                        object2 = bj2.c;
                        b = n4;
                        break;
                    }
                    catch (Throwable throwable) {
                        ++n4;
                    }
                }
                if (object != null) {
                    hi.a(object);
                }
            }
            gg2.a = -1.0;
            object = hi.a(object2);
            gg2.a((byte[])object2, (String)object);
            if (!gg2.a()) {
                gg2.a(null, null);
            }
            gg2.a = false;
            gi.a(gg2, null);
            gi.b(gg2, n);
            return object2;
        }
        catch (Throwable throwable) {
            gg2.a = false;
            gg2.a = -1.0;
            Exception exception = new Exception(throwable);
            gi.a(gg2, exception);
            throw exception;
        }
    }

    public static byte[] b(gg gg2) {
        if (gg2.a) {
            return null;
        }
        int n = e.indexOf(gg2);
        if (n == -1) {
            throw new RuntimeException("Version not found");
        }
        if (gg2.a == null) {
            throw new RuntimeException("URL not defined");
        }
        try {
            Object object;
            gg2.a = true;
            gi.c(gg2);
            Object object2 = null;
            if (gg2.a.a != null) {
                int n2;
                HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(gg2.a.a.toString()).openConnection();
                if (httpURLConnection.getResponseCode() != 200) {
                    throw new RuntimeException("Http error: " + httpURLConnection.getResponseCode());
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                object = new byte[1024];
                object2 = new ByteArrayOutputStream();
                int n3 = 0;
                while ((n2 = bufferedInputStream.read((byte[])object)) > 0) {
                    ((ByteArrayOutputStream)object2).write((byte[])object, 0, n2);
                    n3 += n2;
                    gg2.a = httpURLConnection.getContentLength() != 1 ? (double)n3 / (double)httpURLConnection.getContentLength() : 0.1;
                }
                try {
                    httpURLConnection.disconnect();
                }
                catch (Exception exception) {}
                object2 = ((ByteArrayOutputStream)object2).toByteArray();
            } else {
                object = null;
                int n4 = 0;
                while (n4 < a) {
                    try {
                        bj bj2 = bj.a(gi.a(n4, gg2.a.b.toString()), a, b, gg2.a.c, new gl(gg2));
                        if (bj2.c != bj2.c.length) {
                            throw new RuntimeException("Http error: received size doesn't match: " + bj2.c + " != " + bj2.c.length);
                        }
                        if (bj2.b != 200) {
                            throw new RuntimeException("Http error: " + bj2.b);
                        }
                        object2 = bj2.c;
                        b = n4;
                        break;
                    }
                    catch (Throwable throwable) {
                        ++n4;
                    }
                }
                if (object != null) {
                    hi.a(object);
                }
            }
            gg2.a = -1.0;
            object = hi.a(object2);
            gg2.a((byte[])object2, (String)object);
            if (!gg2.a()) {
                gg2.a(null, null);
            } else {
                a.a.a.a(gg2.a, gg2.a);
            }
            gg2.a = false;
            gi.a(gg2, null);
            gi.b(gg2, n);
            return object2;
        }
        catch (Throwable throwable) {
            gg2.a = false;
            gg2.a = -1.0;
            Exception exception = new Exception(throwable);
            gi.a(gg2, exception);
            throw exception;
        }
    }

    public static void a() {
        int n = 0;
        while (n < e.size()) {
            gg gg2 = (gg)e.get(n);
            if (gg2.a != null && gg2.a.length > 0) {
                a.a.a.a(gg2.a, gg2.a);
            }
            ++n;
        }
    }

    public static byte[] a(gg gg2, File file) {
        if (gg2.a) {
            return null;
        }
        int n = e.indexOf(gg2);
        if (n == -1) {
            throw new RuntimeException("Version not found");
        }
        if (gg2.a == null) {
            throw new RuntimeException("URL not defined");
        }
        if (!file.exists() && !file.mkdirs()) {
            throw new RuntimeException("Error create directory ".concat(String.valueOf(file)));
        }
        if (file.isFile()) {
            throw new RuntimeException(file + " should be a folder");
        }
        try {
            Object object;
            Object object2;
            gg2.a = true;
            gi.c(gg2);
            Object object3 = null;
            if (gg2.a.a != null) {
                int n2;
                object2 = (HttpURLConnection)new URL(gg2.a.a.toString()).openConnection();
                if (((HttpURLConnection)object2).getResponseCode() != 200) {
                    throw new RuntimeException("Http error: " + ((HttpURLConnection)object2).getResponseCode());
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(((URLConnection)object2).getInputStream());
                object = new byte[1024];
                object3 = new ByteArrayOutputStream();
                int n3 = 0;
                while ((n2 = bufferedInputStream.read((byte[])object)) > 0) {
                    ((ByteArrayOutputStream)object3).write((byte[])object, 0, n2);
                    n3 += n2;
                    gg2.a = ((URLConnection)object2).getContentLength() != 1 ? (double)n3 / (double)((URLConnection)object2).getContentLength() : 0.1;
                }
                try {
                    ((HttpURLConnection)object2).disconnect();
                }
                catch (Exception exception) {}
                object3 = ((ByteArrayOutputStream)object3).toByteArray();
            } else {
                object = null;
                int n4 = 0;
                while (n4 < a) {
                    try {
                        object2 = bj.a(gi.a(n4, gg2.a.b.toString()), a, b, gg2.a.c, new gm(gg2));
                        if (((bj)object2).c != ((bj)object2).c.length) {
                            throw new RuntimeException("Http error: received size doesn't match: " + ((bj)object2).c + " != " + ((bj)object2).c.length);
                        }
                        if (((bj)object2).b != 200) {
                            throw new RuntimeException("Http error: " + ((bj)object2).b);
                        }
                        object3 = ((bj)object2).c;
                        b = n4;
                        break;
                    }
                    catch (Throwable throwable) {
                        ++n4;
                    }
                }
                if (object != null) {
                    hi.a(object);
                }
            }
            gg2.a = -1.0;
            object = new File(file, gg2.a);
            object2 = new FileOutputStream((File)object);
            ((FileOutputStream)object2).write((byte[])object3);
            ((FileOutputStream)object2).close();
            Object object4 = object;
            gg2.a((File)object4, (int)((File)object4).length(), gi.a((File)object));
            if (!gg2.b()) {
                gg2.a.delete();
                gg2.a((File)null, 0, (String)null);
            }
            gg2.a = false;
            gi.a(gg2, null);
            gi.b(gg2, n);
            return object3;
        }
        catch (Throwable throwable) {
            gg2.a = false;
            gg2.a = -1.0;
            Exception exception = new Exception(throwable);
            gi.a(gg2, exception);
            throw exception;
        }
    }

    public static void a(gg gg2) {
        gg2.a(null, null);
        int n = e.indexOf(gg2);
        try {
            a.a.a.j(gg2.a);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        if (gg2.c()) {
            if (n >= 0) {
                e.remove(n);
                gi.a(gg2, n);
                return;
            }
        } else {
            gi.b(gg2, n);
        }
    }

    public static void b(gg gg2) {
        gg2.a.delete();
        gg2.a((File)null, 0, (String)null);
        int n = e.indexOf(gg2);
        if (gg2.c()) {
            if (n >= 0) {
                e.remove(n);
                gi.a(gg2, n);
                return;
            }
        } else {
            gi.b(gg2, n);
        }
    }

    public static byte[] c(gg gg2) {
        if (gg2.a != null) {
            return gg2.a;
        }
        if (gg2.a != null) {
            byte[] byArray = hi.a(gg2.a);
            gg gg3 = gg2;
            gg3.a(gg3.a, byArray.length, hi.a(byArray));
            if (!gg2.b()) {
                gg2.a.delete();
                gg2.a((File)null, 0, (String)null);
                int n = e.indexOf(gg2);
                gi.b(gg2, n);
                throw new RuntimeException("Corrupted update file, please redownload " + gg2.b);
            }
            return byArray;
        }
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void d(gg gg2) {
        int n;
        if (e.size() > 0) {
            n = Collections.binarySearch(e, gg2, a);
            if (n >= 0) return;
            n ^= 0xFFFFFFFF;
        } else {
            n = 0;
        }
        e.add(n, gg2);
        Iterator iterator = c.iterator();
        while (iterator.hasNext()) {
            ((go)iterator.next()).a(gg2, n);
        }
    }

    private static void d() {
        int n = e.size() - 1;
        while (n >= 0) {
            if (((gg)e.get(n)).c()) {
                gi.a((gg)e.remove(n), n);
            }
            --n;
        }
    }

    private static void a(bj object) {
        String[] stringArray;
        object = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(((bj)object).c)));
        while ((stringArray = ((BufferedReader)object).readLine()) != null) {
            if ((stringArray = stringArray.split(";")).length < 4) continue;
            try {
                int n;
                Object object2 = stringArray[0];
                int n2 = be.a((String)object2);
                String string = stringArray[1];
                int n3 = Integer.parseInt(stringArray[3]);
                String string2 = stringArray[4];
                bn bn2 = new bn(null, a, "/download/".concat(String.valueOf(object2)));
                if (stringArray.length >= 6 && stringArray[5].length() > 0) {
                    bn2 = new bn(stringArray[5], null, null);
                }
                object2 = (n = gi.a(string)) >= 0 ? (gg)e.get(n) : new gg(string, n2, (String)object2);
                n2 = ((gg)object2).a(bn2, n3, string2) ? 1 : 0;
                if (!((gg)object2).a()) {
                    try {
                        a.a.a.j(((gg)object2).a);
                    }
                    catch (Throwable throwable) {
                        throwable.printStackTrace();
                    }
                    ((gg)object2).a(null, null);
                    if (n >= 0) {
                        gi.b((gg)object2, n);
                        n2 = 0;
                    }
                }
                if (!((gg)object2).b()) {
                    if (((gg)object2).a != null) {
                        ((gg)object2).a.delete();
                    }
                    ((gg)object2).a((File)null, 0, (String)null);
                    if (n >= 0) {
                        gi.b((gg)object2, n);
                        n2 = 0;
                    }
                }
                if (n == -1) {
                    gi.d((gg)object2);
                    continue;
                }
                if (n2 == 0) continue;
                gi.b((gg)object2, n);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    private static String a(int n, String string) {
        if (n != 0 && n == b) {
            n = 0;
        } else if (n == 0 && b != 0) {
            n = b;
        }
        if (n == 0) {
            if (string == null || n != b) {
                return a;
            }
            return string;
        }
        if (n == 1) {
            return b;
        }
        if (n == 2 && c != null) {
            return c;
        }
        if (string == null) {
            return a;
        }
        return string;
    }

    public static void b() {
        int n = 0;
        while (n < e.size()) {
            ((gg)e.get(n)).a((bn)null, 0, (String)null);
            ++n;
        }
        n = 0;
        while (n < a) {
            try {
                Object object = "/download/version_manifest.csv";
                object = bj.a(gi.a(n, null), a, b, (CharSequence)object);
                if (((bj)object).c != ((bj)object).c.length) {
                    throw new RuntimeException("Http error: received size doesn't match: " + ((bj)object).c + " != " + ((bj)object).c.length);
                }
                if (((bj)object).b != 200) {
                    throw new RuntimeException("Http error: " + ((bj)object).b);
                }
                gi.a((bj)object);
                gi.d();
                b = n;
                return;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                ++n;
            }
        }
    }

    private static String a(File file) {
        Object object = (kb)a.get(file);
        long l = file.length();
        if (l >= Integer.MAX_VALUE) {
            return null;
        }
        if (object != null && (((kb)object).a != file.lastModified() || ((kb)object).b != l)) {
            a.remove(file);
            object = null;
        }
        if (object == null) {
            object = new RandomAccessFile(file, "r");
            byte[] byArray = new byte[(int)l];
            ((RandomAccessFile)object).readFully(byArray);
            ((RandomAccessFile)object).close();
            object = new kb(file.lastModified(), l, hi.a(byArray));
            a.put(file, object);
            return ((kb)object).a;
        }
        return ((kb)object).a;
    }

    public static void c() {
        be[] beArray;
        try {
            if (!a) {
                a = true;
                if (ba.a() == null) {
                    return;
                }
                ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(ba.a())));
                beArray = be.a(zipInputStream);
                zipInputStream.close();
                if (beArray != null) {
                    int n = 0;
                    while (n < beArray.length) {
                        if (!beArray[n].a()) {
                            String string = hi.a(beArray[n].a);
                            gg gg2 = new gg(beArray[n].b, beArray[n].a, beArray[n].a);
                            gg2.a(beArray[n].a, string);
                            gi.d(gg2);
                        }
                        ++n;
                    }
                }
            }
        }
        catch (IOException iOException) {}
        int n = 0;
        while (n < e.size()) {
            ((gg)e.get(n)).a((File)null, 0, (String)null);
            ++n;
        }
        Object object = ba.c();
        beArray = be.a(new File((String)object));
        new ArrayList();
        if (beArray != null) {
            int n2 = 0;
            while (n2 < beArray.length) {
                if (!beArray[n2].a()) {
                    int n3 = gi.a(beArray[n2].b);
                    object = n3 >= 0 ? (gg)e.get(n3) : new gg(beArray[n2].b, beArray[n2].a, beArray[n2].a);
                    boolean bl = false;
                    try {
                        bl = ((gg)object).a(beArray[n2].a, (int)beArray[n2].a.length(), gi.a(beArray[n2].a));
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                    if (!((gg)object).a()) {
                        try {
                            a.a.a.j(((gg)object).a);
                        }
                        catch (Throwable throwable) {
                            throwable.printStackTrace();
                        }
                        ((gg)object).a(null, null);
                        if (n3 >= 0) {
                            gi.b((gg)object, n3);
                            bl = false;
                        }
                    }
                    if (!((gg)object).b()) {
                        if (((gg)object).a != null) {
                            ((gg)object).a.delete();
                        }
                        ((gg)object).a((File)null, 0, (String)null);
                        if (n3 >= 0) {
                            gi.b((gg)object, n3);
                            bl = false;
                        }
                    }
                    if (n3 == -1) {
                        gi.d((gg)object);
                    } else if (bl) {
                        gi.b((gg)object, n3);
                    }
                }
                ++n2;
            }
        }
        gi.d();
    }

    private static int a(String string) {
        int n = 0;
        while (n < e.size()) {
            if (((gg)gi.e.get((int)n)).b.equals(string)) {
                return n;
            }
            ++n;
        }
        return -1;
    }

    public static gg a() {
        if (e.size() == 0) {
            return null;
        }
        gg gg2 = (gg)e.get(0);
        int n = 0;
        while (n < e.size()) {
            gg gg3 = (gg)e.get(n);
            if (gg3.a > gg2.a) {
                gg2 = gg3;
            }
            ++n;
        }
        return gg2;
    }
}
