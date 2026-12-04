import java.awt.event.ActionListener;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileTime;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.zip.ZipEntry;
import javax.swing.AbstractButton;

/*
 * Duplicate member names detected
 */
public final class hi {
    static Charset a = Charset.forName("UTF-8");
    private static long[] a;

    static {
        long[] lArray = new long[256];
        long l = 6074001001750140548L;
        int n = 0;
        while (n < 256) {
            int n2 = 0;
            while (n2 < 31) {
                l = l >>> 7 ^ l;
                l = l << 11 ^ l;
                l = l >>> 10 ^ l;
                ++n2;
            }
            lArray[n] = l;
            ++n;
        }
        a = lArray;
    }

    public static void a(AbstractButton abstractButton) {
        ActionListener[] actionListenerArray = abstractButton.getActionListeners();
        int n = actionListenerArray.length - 1;
        while (n >= 0) {
            abstractButton.removeActionListener(actionListenerArray[n]);
            --n;
        }
    }

    public static String a(byte[] byArray) {
        return hi.a(byArray, byArray.length);
    }

    private static String a(byte[] byArray, int n) {
        Object object = null;
        try {
            object = MessageDigest.getInstance("SHA-1");
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            noSuchAlgorithmException.printStackTrace();
        }
        ((MessageDigest)object).update(byArray, 0, n);
        byArray = ((MessageDigest)object).digest();
        object = new StringBuilder();
        n = 0;
        while (n < byArray.length) {
            ((StringBuilder)object).append(Integer.toString((byArray[n] & 0xFF) + 256, 16).substring(1));
            ++n;
        }
        return ((StringBuilder)object).toString();
    }

    private static File a(File file) {
        String string = file.getParent();
        StringBuilder stringBuilder = new StringBuilder();
        Random random = new Random();
        int n = 0;
        while (n < file.getName().length()) {
            char c = (char)random.nextInt(26);
            c = random.nextBoolean() ? (char)(c + 97) : (char)(c + 65);
            stringBuilder.append(c);
            ++n;
        }
        return new File(string, stringBuilder.toString());
    }

    public static void a(File file) {
        Serializable serializable = new Random();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        byte[] byArray = new byte[(int)file.length()];
        serializable.nextBytes(byArray);
        fileOutputStream.write(byArray);
        fileOutputStream.close();
        serializable = hi.a(file);
        hi.a(file, (File)serializable);
    }

    private static boolean a(File file, File object) {
        boolean bl;
        try {
            File file2 = object;
            object = file.toPath();
            Path path = file2.toPath();
            Files.move((Path)object, path, StandardCopyOption.ATOMIC_MOVE);
            Files.delete(path);
            object = new Random();
            file2.setLastModified(System.currentTimeMillis() - 86400000L - (long)((Random)object).nextInt(86400000));
            Files.createDirectory(path, new FileAttribute[0]);
            file2.setLastModified(System.currentTimeMillis() - 86400000L - (long)((Random)object).nextInt(86400000));
            Files.delete(path);
            bl = true;
        }
        catch (NoClassDefFoundError noClassDefFoundError) {
            bl = file.delete();
        }
        catch (NoSuchMethodError noSuchMethodError) {
            bl = file.delete();
        }
        catch (Throwable throwable) {
            bl = file.delete();
            throwable.printStackTrace();
        }
        return bl;
    }

    public static void a(ZipEntry zipEntry) {
        try {
            ZipEntry zipEntry2 = zipEntry;
            try {
                FileTime fileTime = FileTime.fromMillis(1454328000000L);
                zipEntry2.setCreationTime(fileTime);
                zipEntry2.setLastAccessTime(fileTime);
                zipEntry2.setLastModifiedTime(fileTime);
            }
            catch (NoClassDefFoundError noClassDefFoundError) {
            }
            catch (NoSuchMethodError noSuchMethodError) {
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            zipEntry2.setTime(1454328000000L);
        }
        catch (NoClassDefFoundError noClassDefFoundError) {
        }
        catch (NoSuchMethodError noSuchMethodError) {
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        zipEntry.setTime(1454328000000L);
    }

    public static void a(String object, OutputStream outputStream) {
        try {
            try {
                Files.copy(Paths.get((String)object, new String[0]), outputStream);
                return;
            }
            catch (NoClassDefFoundError noClassDefFoundError) {
                return;
            }
            catch (Throwable throwable) {
                object = throwable;
                if (!throwable.getClass().getName().equals("java.nio.file.AccessDeniedException")) {
                    ((Throwable)object).printStackTrace();
                }
                return;
            }
        }
        catch (NoClassDefFoundError noClassDefFoundError) {
            return;
        }
        catch (Throwable throwable) {
            object = throwable;
            if (!throwable.getClass().getName().equals("java.nio.file.AccessDeniedException")) {
                ((Throwable)object).printStackTrace();
            }
            return;
        }
    }

    public static boolean a(String string) {
        block3: {
            try {
                Paths.get(string, new String[0]);
            }
            catch (NoClassDefFoundError noClassDefFoundError) {
            }
            catch (Throwable throwable) {
                if (!throwable.getClass().getName().equals("java.nio.file.InvalidPathException")) break block3;
                return false;
            }
        }
        return true;
    }

    public static void a(File file, File file2) {
        hi.a(file2, hi.a(file));
    }

    public static Object[] a(Object[] objectArray) {
        Object[] objectArray2 = new Object[objectArray.length];
        int n = 0;
        while (n < objectArray.length) {
            objectArray2[n] = objectArray[n];
            ++n;
        }
        return objectArray2;
    }

    public static void a(File object, byte[] byArray) {
        object = new FileOutputStream((File)object);
        ((FileOutputStream)object).write(byArray);
        ((FileOutputStream)object).close();
    }

    public static byte[] a(File object) {
        RandomAccessFile randomAccessFile = new RandomAccessFile((File)object, "r");
        object = new byte[(int)((File)object).length()];
        randomAccessFile.readFully((byte[])object);
        randomAccessFile.close();
        return object;
    }

    public static byte[] a(long l) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
        new DataOutputStream(byteArrayOutputStream).writeLong(l);
        return byteArrayOutputStream.toByteArray();
    }

    public static void a(Throwable throwable) {
        throw throwable;
    }

    public static String a(String string) {
        return string.replace("\\", "\\x5C").replace(" ", "\\x20");
    }

    public static String b(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n = 0;
        while (n < string.length()) {
            char c = string.charAt(n);
            if (c == '\\') {
                if (n + 3 >= string.length()) break;
                if (string.charAt(n + 1) == 'x' && hi.a(string.charAt(n + 2)) && hi.a(string.charAt(n + 3))) {
                    char c2 = string.charAt(n + 3);
                    c = string.charAt(n + 2);
                    char c3 = '\u0000';
                    char c4 = '\u0000';
                    if (c >= '0' && c <= '9') {
                        c3 = (char)(c - 48);
                    }
                    if (c >= 'A' && c <= 'F') {
                        c3 = (char)(c - 65 + 10);
                    }
                    if (c >= 'a' && c <= 'f') {
                        c3 = (char)(c - 97 + 10);
                    }
                    if (c2 >= '0' && c2 <= '9') {
                        c4 = (char)(c2 - 48);
                    }
                    if (c2 >= 'A' && c2 <= 'F') {
                        c4 = (char)(c2 - 65 + 10);
                    }
                    if (c2 >= 'a' && c2 <= 'f') {
                        c4 = (char)(c2 - 97 + 10);
                    }
                    stringBuilder.append((char)(c3 << 4 | c4));
                }
                n += 3;
            } else {
                stringBuilder.append(c);
            }
            ++n;
        }
        return stringBuilder.toString();
    }

    private static boolean a(char c) {
        if (c >= '0' && c <= '9') {
            return true;
        }
        if (c >= 'A' && c <= 'F') {
            return true;
        }
        return c >= 'a' && c <= 'f';
    }

    public static long a(byte[] byArray) {
        long l = -4953706369002393500L;
        long[] lArray = a;
        int n = byArray.length;
        int n2 = 0;
        while (n2 < n) {
            l = l * 7664345821815920749L ^ lArray[byArray[n2] & 0xFF];
            ++n2;
        }
        return l;
    }
}
