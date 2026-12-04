import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/*
 * Duplicate member names detected
 */
public final class be {
    private static Charset a = Charset.forName("UTF-8");
    public final String a;
    public final String b;
    public final int a;
    private int b;
    public final File a;
    public final byte[] a;
    private String c;

    private be(String string, String string2, int n, int n2, File file) {
        this.a = string;
        this.b = string2;
        this.a = n;
        this.b = n2;
        this.a = file;
        this.c = string2;
        this.a = null;
    }

    private be(String string, String string2, int n, int n2, byte[] byArray) {
        this.a = string;
        this.b = string2;
        this.a = n;
        this.b = n2;
        this.a = null;
        this.c = string2;
        this.a = byArray;
    }

    public final String toString() {
        return this.c;
    }

    public final boolean a() {
        return this.b != 0;
    }

    public static be[] a(ZipInputStream zipInputStream) {
        ArrayList<be> arrayList = new ArrayList<be>(5);
        try {
            ZipEntry zipEntry;
            DataInputStream dataInputStream = new DataInputStream(zipInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1000000);
            byte[] byArray = new byte[65536];
            while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                if (zipEntry.getName().length() >= 20) continue;
                int[] nArray = new int[1];
                byte[] byArray2 = new byte[1];
                Object object = new byte[1];
                if (!be.a(zipEntry.getName(), nArray, byArray2, object)) continue;
                byte[] byArray3 = new byte[64];
                try {
                    int n;
                    dataInputStream.readFully(byArray3);
                    String string = be.a((byte[])byArray3.clone(), nArray[0], byArray2[0], object[0]);
                    object = string;
                    if (string == null) continue;
                    byteArrayOutputStream.reset();
                    byteArrayOutputStream.write(byArray3);
                    while ((n = zipInputStream.read(byArray)) >= 0) {
                        byteArrayOutputStream.write(byArray, 0, n);
                    }
                    arrayList.add(new be(zipEntry.getName(), (String)object, nArray[0], (int)byArray2[0], byteArrayOutputStream.toByteArray()));
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return arrayList.toArray(new be[0]);
    }

    public static int a(String string) {
        int[] nArray = new int[1];
        if (be.a(string, nArray, null, null)) {
            return nArray[0];
        }
        return 0;
    }

    private static String a(byte[] byArray, int n, byte by, byte by2) {
        if (0 + ((byArray[0] & 0xFF) << 24) + ((byArray[1] & 0xFF) << 16) + ((byArray[2] & 0xFF) << 8) + (byArray[3] & 0xFF) != n) {
            return null;
        }
        if (by2 != byArray[4]) {
            return null;
        }
        if (by != byArray[5]) {
            return null;
        }
        n = 0;
        by = (byte)6;
        while (by < 64) {
            byte by3 = by;
            byArray[by3] = (byte)(byArray[by3] ^ 0x47);
            if (byArray[by] == 0 && n == 0) {
                n = by;
            }
            by = (byte)(by + 1);
        }
        if (n == 0) {
            n = 64;
        }
        int n2 = n - 6;
        byte[] byArray2 = byArray;
        byte by4 = 0;
        byte by5 = 0;
        n2 += 6;
        int n3 = 6;
        while (n3 < n2) {
            by4 = (byte)(by4 + byArray2[n3]);
            by5 = (byte)(by5 + by4);
            ++n3;
        }
        if ((byte)(by4 ^ by5) != by2) {
            return null;
        }
        return new String(byArray, 6, n - 6, a);
    }

    public static be[] a(File fileArray) {
        if (!fileArray.exists()) {
            return null;
        }
        if (!fileArray.isDirectory()) {
            return null;
        }
        if ((fileArray = fileArray.listFiles()) == null) {
            return null;
        }
        ArrayList<be> arrayList = new ArrayList<be>(fileArray.length);
        int[] nArray = new int[1];
        byte[] byArray = new byte[1];
        byte[] byArray2 = new byte[1];
        int n = 0;
        while (n < fileArray.length) {
            String string = fileArray[n].getName();
            if (be.a(string, nArray, byArray, byArray2) && fileArray[n].length() > 64L) {
                try {
                    Object object = new RandomAccessFile(fileArray[n], "r");
                    byte[] byArray3 = new byte[64];
                    ((RandomAccessFile)object).readFully(byArray3);
                    ((RandomAccessFile)object).close();
                    object = be.a(byArray3, nArray[0], byArray[0], byArray2[0]);
                    if (object != null) {
                        arrayList.add(new be(string, (String)object, nArray[0], (int)byArray[0], fileArray[n]));
                    }
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            ++n;
        }
        return arrayList.toArray(new be[0]);
    }

    private static boolean a(String object, int[] nArray, byte[] byArray, byte[] byArray2) {
        int n;
        block14: {
            long l;
            if (object == null) {
                throw new NumberFormatException("null");
            }
            int n2 = ((String)object).length();
            if (n2 > 0) {
                if (((String)object).charAt(0) == '-') {
                    throw new NumberFormatException(String.format("Illegal leading minus sign on unsigned string %s.", object));
                }
                if (n2 <= 12) {
                    l = Long.parseLong((String)object, 32);
                } else {
                    long l2 = Long.parseLong(((String)object).substring(0, n2 - 1), 32);
                    if ((n2 = Character.digit(((String)object).charAt(n2 - 1), 32)) < 0) {
                        throw new NumberFormatException("Bad digit at end of ".concat(String.valueOf(object)));
                    }
                    long l3 = (l2 << 5) + (long)n2;
                    long l4 = l3 + Long.MIN_VALUE;
                    long l5 = l2 + Long.MIN_VALUE;
                    if ((l4 < l5 ? -1 : (l4 == l5 ? 0 : 1)) < 0) {
                        throw new NumberFormatException(String.format("String value %s exceeds range of unsigned long.", object));
                    }
                    l = l3;
                }
            } else {
                throw new IllegalArgumentException();
            }
            long l6 = l ^ 0x423FE7DE882BA5F9L;
            byte[] byArray3 = new byte[8];
            object = byArray3;
            byArray3[0] = (byte)(l6 >>> 56 & 0xFFL);
            object[1] = (byte)(l6 >>> 48 & 0xFFL);
            object[2] = (byte)(l6 >>> 40 & 0xFFL);
            object[3] = (byte)(l6 >>> 32 & 0xFFL);
            object[4] = (byte)(l6 >>> 24 & 0xFFL);
            object[5] = (byte)(l6 >>> 16 & 0xFFL);
            object[6] = (byte)(l6 >>> 8 & 0xFFL);
            object[7] = (byte)(l6 & 0xFFL);
            n = (short)(0 + ((object[6] & 0xFF) << 8)) + (object[7] & 0xFF);
            CRC32 cRC32 = new CRC32();
            cRC32.update((byte[])object, 0, 6);
            if ((short)cRC32.getValue() == n) break block14;
            return false;
        }
        try {
            n = 0 + ((object[1] & 0xFF) << 24) + ((object[2] & 0xFF) << 16) + ((object[3] & 0xFF) << 8) + (object[4] & 0xFF);
            if (byArray2 != null) {
                byArray2[0] = (byte)object[0];
            }
            nArray[0] = n;
            if (byArray != null) {
                byArray[0] = (byte)object[5];
            }
            return true;
        }
        catch (NumberFormatException numberFormatException) {
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return false;
    }
}
