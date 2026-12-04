import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/*
 * Duplicate member names detected
 */
public final class fj {
    private static HashMap a = new HashMap();
    private static int a = 62;
    private static int b = 3;
    private static int c = 183;
    private static int d = 40;
    private static int e = 8;
    private static int f = 21;
    private static int g = 20;
    private static int h = 243;
    private static int i = 4;
    private static int j = 2;
    private static Object[] a = new Object[7];
    private static Object[] b = new Object[5];

    public static int a(int n, String string, String string2, String string3, String string4, OutputStream outputStream) {
        long[] lArray = new long[1];
        fj.a[0] = lArray;
        fj.a[1] = new long[]{n};
        fj.a[2] = string;
        fj.a[3] = string2;
        fj.a[4] = string3;
        fj.a[5] = string4;
        fj.a[6] = outputStream;
        Object[] objectArray = a;
        fi.a();
        a.a(objectArray);
        return (int)lArray[0];
    }

    public static void a(List objectArray) {
        try {
            objectArray = new Object[]{new long[]{1L}, objectArray, Object.class, List.class, List.class.getMethod("add", Object.class)};
            fi.a();
            a.a(objectArray);
            return;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    private static int c(int n) {
        File file = new File("/proc/".concat(String.valueOf(n)));
        fl fl2 = (fl)a.get(file.getAbsolutePath());
        long l = file.lastModified();
        if (fl2 != null) {
            if (fl2.a == l) {
                return fl2.a;
            }
            a.remove(file.getAbsolutePath());
        }
        int n2 = 0;
        if (l != 0L) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, "exe"), "r");
                byte[] byArray = new byte[16];
                randomAccessFile.read(byArray);
                Short.reverseBytes(randomAccessFile.readShort());
                short s = Short.reverseBytes(randomAccessFile.readShort());
                randomAccessFile.close();
                if (s == a) {
                    n2 = byArray[i] == j ? 1 : 2;
                } else if (s == b) {
                    n2 = 3;
                } else if (s == c) {
                    n2 = 4;
                } else if (s == d) {
                    n2 = 6;
                } else if (s == e) {
                    n2 = byArray[i] == j ? 7 : 8;
                } else if (s == f) {
                    n2 = 10;
                } else if (s == g) {
                    n2 = 11;
                } else if (s == h) {
                    n2 = byArray[i] == j ? 12 : 13;
                }
            }
            catch (FileNotFoundException fileNotFoundException) {
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        a.put(file.getAbsolutePath(), new fl(l, n2));
        return n2;
    }

    public static int a(int n) {
        if (fy.j() || fy.k()) {
            return fj.c(n);
        }
        Object[] objectArray = new Object[2];
        long[] lArray = new long[]{2L};
        objectArray[0] = lArray;
        objectArray[1] = new long[]{n};
        Object[] objectArray2 = objectArray;
        fi.a();
        a.a(objectArray2);
        return (int)lArray[0];
    }

    public static boolean a(long l, long l2, byte[] byArray, int n, int[] nArray) {
        Object[] objectArray = new Object[7];
        long[] lArray = new long[]{4L};
        objectArray[0] = lArray;
        objectArray[1] = new long[]{l};
        objectArray[2] = new long[]{l2};
        objectArray[3] = byArray;
        objectArray[4] = new long[]{0L};
        objectArray[5] = new long[]{n};
        objectArray[6] = nArray;
        Object[] objectArray2 = objectArray;
        fi.a();
        a.a(objectArray2);
        return lArray[0] == 1L;
    }

    public static fk a(int n, byte[] object, byte[] byArray) {
        long[] lArray = new long[]{3L};
        fj.b[0] = lArray;
        fj.b[1] = new long[]{n};
        fj.b[2] = object;
        fj.b[3] = byArray;
        Object object2 = b;
        fi.a();
        object2 = a.a(object2);
        object = new fk();
        if (object2 != null) {
            object.a = ((long[])object2)[0];
            object.c = ((long[])object2)[1];
        }
        if (b[4] != null) {
            object2 = (byte[])b[4];
            object.a = new String((byte[])object2, Charset.forName("UTF-8"));
        }
        object.b = lArray[0];
        return object;
    }

    public static char[] a(int n) {
        if (fy.j()) {
            try {
                Process process = new ProcessBuilder("pwdx", Integer.toString(n)).start();
                String string = new BufferedReader(new InputStreamReader(process.getInputStream())).readLine();
                int n2 = string.indexOf(": ");
                return string.substring(n2 + 2).toCharArray();
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return null;
            }
        }
        Object[] objectArray = new Object[2];
        long[] lArray = new long[]{5L};
        objectArray[0] = lArray;
        objectArray[1] = new long[]{n};
        Object[] objectArray2 = objectArray;
        fi.a();
        return (char[])a.a(objectArray2);
    }

    public static long a(String objectArray, long l) {
        Object[] objectArray2 = new Object[10];
        long[] lArray = new long[]{6L};
        objectArray2[0] = lArray;
        objectArray2[1] = Arrays.copyOf(objectArray.getBytes(), objectArray.getBytes().length + 1);
        objectArray2[2] = new long[]{l};
        objectArray2[3] = new long[]{0L};
        objectArray2[4] = new long[]{1L};
        objectArray2[5] = new long[1];
        objectArray2[6] = new long[1];
        objectArray2[7] = new long[1];
        objectArray2[8] = new long[1];
        objectArray = objectArray2;
        fi.a();
        a.a(objectArray);
        return lArray[0];
    }

    public static boolean a(long l) {
        Object[] objectArray = new Object[10];
        long[] lArray = new long[]{7L};
        objectArray[0] = lArray;
        objectArray[1] = new long[]{l};
        objectArray[2] = new long[1];
        Object[] objectArray2 = objectArray;
        fi.a();
        a.a(objectArray2);
        return lArray[0] == 1L;
    }

    public static boolean a(long l, byte[] byArray, int n) {
        Object[] objectArray = new Object[10];
        long[] lArray = new long[]{8L};
        objectArray[0] = lArray;
        objectArray[1] = new long[]{l};
        objectArray[2] = byArray;
        objectArray[3] = new long[]{0L};
        objectArray[4] = new long[]{n};
        objectArray[5] = null;
        objectArray[6] = new long[1];
        Object[] objectArray2 = objectArray;
        fi.a();
        a.a(objectArray2);
        return lArray[0] == 1L;
    }

    public static boolean a(long l, byte[] byArray) {
        Object[] objectArray = new Object[10];
        long[] lArray = new long[]{9L};
        objectArray[0] = lArray;
        objectArray[1] = new long[]{l};
        objectArray[2] = byArray;
        objectArray[3] = new long[]{0L};
        objectArray[4] = new long[]{8L};
        objectArray[5] = null;
        objectArray[6] = new long[1];
        Object[] objectArray2 = objectArray;
        fi.a();
        a.a(objectArray2);
        return lArray[0] == 1L;
    }

    public static boolean b(long l) {
        Object[] objectArray = new Object[10];
        long[] lArray = new long[]{10L};
        objectArray[0] = lArray;
        objectArray[1] = new long[]{l};
        Object[] objectArray2 = objectArray;
        fi.a();
        a.a(objectArray2);
        return lArray[0] == 1L;
    }

    public static long a(int n, int n2) {
        Object[] objectArray = new Object[4];
        long[] lArray = new long[]{12L};
        objectArray[0] = lArray;
        objectArray[1] = new long[]{n};
        objectArray[2] = new long[]{0L};
        objectArray[3] = new long[]{n2};
        Object[] objectArray2 = objectArray;
        fi.a();
        a.a(objectArray2);
        return lArray[0];
    }

    public static int a(List objectArray) {
        Object[] objectArray2 = new Object[2];
        long[] lArray = new long[]{16L};
        objectArray2[0] = lArray;
        objectArray2[1] = objectArray;
        objectArray = objectArray2;
        fi.a();
        a.a(objectArray);
        return (int)lArray[0];
    }

    public static char[] b(int n) {
        if (fy.l()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + n + "/cmdline"));
                StringBuilder stringBuilder = new StringBuilder();
                while ((n = bufferedReader.read()) >= 0) {
                    stringBuilder.append((char)n);
                }
                bufferedReader.close();
                return stringBuilder.toString().trim().toCharArray();
            }
            catch (Exception exception) {
                return null;
            }
        }
        Object[] objectArray = new Object[2];
        long[] lArray = new long[]{17L};
        objectArray[0] = lArray;
        objectArray[1] = new long[]{n};
        Object[] objectArray2 = objectArray;
        fi.a();
        return (char[])a.a(objectArray2);
    }

    public static int b(int n) {
        Object[] objectArray = new Object[2];
        long[] lArray = new long[]{18L};
        objectArray[0] = lArray;
        objectArray[1] = new long[]{n};
        Object[] objectArray2 = objectArray;
        fi.a();
        a.a(objectArray2);
        return (int)lArray[0];
    }

    public static int a(Object object, Object object2) {
        object = Arrays.copyOf((char[])object, ((char[])object).length + 1);
        object2 = Arrays.copyOf((char[])object2, ((char[])object2).length + 1);
        Object[] objectArray = new Object[4];
        long[] lArray = new long[]{19L};
        objectArray[0] = lArray;
        char[] cArray = new char[6];
        cArray[0] = 114;
        cArray[1] = 117;
        cArray[2] = 110;
        cArray[3] = 97;
        cArray[4] = 115;
        objectArray[1] = cArray;
        objectArray[2] = object;
        objectArray[3] = object2;
        fi.a();
        a.a(objectArray);
        int n = 0;
        while (n < ((Object)object).length) {
            object[n] = false;
            ++n;
        }
        n = 0;
        while (n < ((Object)object2).length) {
            object2[n] = false;
            ++n;
        }
        return (int)lArray[0];
    }

    public static long a(Object objectArray) {
        Object[] objectArray2 = new Object[2];
        long[] lArray = new long[]{20L};
        objectArray2[0] = lArray;
        objectArray2[1] = objectArray;
        objectArray = objectArray2;
        fi.a();
        a.a(objectArray);
        return lArray[0];
    }

    public static int a(long l) {
        Object[] objectArray = new Object[2];
        long[] lArray = new long[]{21L};
        objectArray[0] = lArray;
        objectArray[1] = new long[]{l};
        Object[] objectArray2 = objectArray;
        fi.a();
        a.a(objectArray2);
        return (int)lArray[0];
    }

    public static long a(byte[] objectArray) {
        Object[] objectArray2 = new Object[2];
        long[] lArray = new long[]{22L};
        objectArray2[0] = lArray;
        objectArray2[1] = objectArray;
        objectArray = objectArray2;
        fi.a();
        a.a(objectArray);
        return lArray[0];
    }

    public static long a(long l) {
        Object[] objectArray = new Object[2];
        long[] lArray = new long[]{23L};
        objectArray[0] = lArray;
        objectArray[1] = new long[]{l};
        Object[] objectArray2 = objectArray;
        fi.a();
        a.a(objectArray2);
        return lArray[0];
    }

    public static void a(String objectArray, ArrayList arrayList) {
        Object[] objectArray2 = new Object[3];
        long[] lArray = new long[]{24L};
        Object[] objectArray3 = new Object[128];
        objectArray2[0] = lArray;
        if (objectArray != null) {
            objectArray = objectArray.getBytes();
            objectArray2[1] = Arrays.copyOf((byte[])objectArray, objectArray.length + 1);
        }
        objectArray2[2] = objectArray3;
        objectArray = objectArray2;
        fi.a();
        a.a(objectArray);
        int n = 0;
        while (n < 128) {
            if (objectArray3[n] != null) {
                arrayList.add((byte[])objectArray3[n]);
            }
            ++n;
        }
    }
}
