import java.io.BufferedReader;
import java.io.FileReader;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.Arrays;

/*
 * Duplicate member names detected
 */
public abstract class ko {
    private long a;
    private RandomAccessFile a;

    public ko() {
        this.a();
    }

    private void a() {
        try {
            String string;
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
            long l = 0L;
            String string2 = null;
            while ((string = bufferedReader.readLine()) != null) {
                int n = string.indexOf("libjava.so");
                if (n == -1) continue;
                int n2 = string.indexOf(45);
                l = Long.parseLong(string.substring(0, n2), 16);
                int n3 = string.indexOf(47);
                if (n3 < 0) {
                    n3 = string.lastIndexOf(32, n) + 1;
                }
                string2 = string.substring(n3);
                break;
            }
            bufferedReader.close();
            long l2 = ko.a(string2, "Java_java_io_RandomAccessFile_length");
            if (l2 == 0L) {
                l2 = ko.a(string2, "Java_java_io_RandomAccessFile_length0");
            }
            if (l2 == 0L) {
                throw new RuntimeException("RandomAccessFile_length not found");
            }
            this.a = l + l2;
            this.a = new RandomAccessFile("/proc/self/mem", "rw");
            return;
        }
        catch (Exception exception) {
            hi.a(exception);
            return;
        }
    }

    private static long a(String object, String string) {
        long l;
        long l2;
        long l3;
        int n;
        int n2;
        short s;
        long l4;
        object = new RandomAccessFile((String)object, "r");
        byte[] byArray = new byte[16];
        ((RandomAccessFile)object).read(byArray);
        if (byArray[4] == 1) {
            Short.reverseBytes(((RandomAccessFile)object).readShort());
            Short.reverseBytes(((RandomAccessFile)object).readShort());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            l4 = Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Short.reverseBytes(((RandomAccessFile)object).readShort());
            Short.reverseBytes(((RandomAccessFile)object).readShort());
            Short.reverseBytes(((RandomAccessFile)object).readShort());
            s = Short.reverseBytes(((RandomAccessFile)object).readShort());
            n2 = Short.reverseBytes(((RandomAccessFile)object).readShort());
            n = Short.reverseBytes(((RandomAccessFile)object).readShort());
        } else if (byArray[4] == 2) {
            Short.reverseBytes(((RandomAccessFile)object).readShort());
            Short.reverseBytes(((RandomAccessFile)object).readShort());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Long.reverseBytes(((RandomAccessFile)object).readLong());
            Long.reverseBytes(((RandomAccessFile)object).readLong());
            l4 = Long.reverseBytes(((RandomAccessFile)object).readLong());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Short.reverseBytes(((RandomAccessFile)object).readShort());
            Short.reverseBytes(((RandomAccessFile)object).readShort());
            Short.reverseBytes(((RandomAccessFile)object).readShort());
            s = Short.reverseBytes(((RandomAccessFile)object).readShort());
            n2 = Short.reverseBytes(((RandomAccessFile)object).readShort());
            n = Short.reverseBytes(((RandomAccessFile)object).readShort());
        } else {
            ((RandomAccessFile)object).close();
            throw new RuntimeException("Unsupported");
        }
        ((RandomAccessFile)object).seek(l4 + (long)(n * s));
        if (byArray[4] == 1) {
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            int n3 = Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            l3 = n3;
        } else {
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Long.reverseBytes(((RandomAccessFile)object).readLong());
            Long.reverseBytes(((RandomAccessFile)object).readLong());
            long l5 = Long.reverseBytes(((RandomAccessFile)object).readLong());
            Long.reverseBytes(((RandomAccessFile)object).readLong());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Integer.reverseBytes(((RandomAccessFile)object).readInt());
            Long.reverseBytes(((RandomAccessFile)object).readLong());
            Long.reverseBytes(((RandomAccessFile)object).readLong());
            l3 = l5;
        }
        ((RandomAccessFile)object).seek(l4);
        byte[] byArray2 = new byte[7];
        byte[] byArray3 = ".dynstr".getBytes(Charset.forName("UTF-8"));
        byte[] byArray4 = ".dynsym".getBytes(Charset.forName("UTF-8"));
        long l6 = 0L;
        long l7 = 0L;
        long l8 = 0L;
        long l9 = 0L;
        int n4 = 0;
        while (n4 < n2) {
            long l10;
            long l11;
            long l12;
            int n5;
            if (byArray[4] == 1) {
                n = Integer.reverseBytes(((RandomAccessFile)object).readInt());
                n5 = Integer.reverseBytes(((RandomAccessFile)object).readInt());
                Integer.reverseBytes(((RandomAccessFile)object).readInt());
                Integer.reverseBytes(((RandomAccessFile)object).readInt());
                l12 = Integer.reverseBytes(((RandomAccessFile)object).readInt());
                l2 = Integer.reverseBytes(((RandomAccessFile)object).readInt());
                Integer.reverseBytes(((RandomAccessFile)object).readInt());
                Integer.reverseBytes(((RandomAccessFile)object).readInt());
                Integer.reverseBytes(((RandomAccessFile)object).readInt());
                l11 = Integer.reverseBytes(((RandomAccessFile)object).readInt());
            } else {
                n = Integer.reverseBytes(((RandomAccessFile)object).readInt());
                n5 = Integer.reverseBytes(((RandomAccessFile)object).readInt());
                Long.reverseBytes(((RandomAccessFile)object).readLong());
                Long.reverseBytes(((RandomAccessFile)object).readLong());
                l12 = Long.reverseBytes(((RandomAccessFile)object).readLong());
                l2 = Long.reverseBytes(((RandomAccessFile)object).readLong());
                Integer.reverseBytes(((RandomAccessFile)object).readInt());
                Integer.reverseBytes(((RandomAccessFile)object).readInt());
                Long.reverseBytes(((RandomAccessFile)object).readLong());
                l11 = Long.reverseBytes(((RandomAccessFile)object).readLong());
            }
            if (n5 == 3) {
                l10 = ((RandomAccessFile)object).getFilePointer();
                ((RandomAccessFile)object).seek(l3 + (long)n);
                ((RandomAccessFile)object).readFully(byArray2);
                ((RandomAccessFile)object).seek(l10);
                if (Arrays.equals(byArray2, byArray3)) {
                    l6 = l12;
                    l7 = l2;
                }
            } else if (n5 == 11) {
                l10 = ((RandomAccessFile)object).getFilePointer();
                ((RandomAccessFile)object).seek(l3 + (long)n);
                ((RandomAccessFile)object).readFully(byArray2);
                ((RandomAccessFile)object).seek(l10);
                if (Arrays.equals(byArray2, byArray4)) {
                    l8 = l12;
                    l9 = l2 / l11;
                }
            }
            if (l8 != 0L && l6 != 0L) break;
            ++n4;
        }
        if ((l = ko.a((RandomAccessFile)object, l6, l7, string)) != 0L) {
            ((RandomAccessFile)object).seek(l8);
            n = 0;
            while ((long)n < l9) {
                int n6;
                if (byArray[4] == 1) {
                    n6 = Integer.reverseBytes(((RandomAccessFile)object).readInt());
                    l2 = Integer.reverseBytes(((RandomAccessFile)object).readInt());
                    Integer.reverseBytes(((RandomAccessFile)object).readInt());
                    ((RandomAccessFile)object).read();
                    ((RandomAccessFile)object).read();
                    Short.reverseBytes(((RandomAccessFile)object).readShort());
                } else {
                    n6 = Integer.reverseBytes(((RandomAccessFile)object).readInt());
                    ((RandomAccessFile)object).readByte();
                    ((RandomAccessFile)object).readByte();
                    Short.reverseBytes(((RandomAccessFile)object).readShort());
                    l2 = Long.reverseBytes(((RandomAccessFile)object).readLong());
                    Long.reverseBytes(((RandomAccessFile)object).readLong());
                }
                if (l == (long)n6) {
                    return l2;
                }
                ++n;
            }
        }
        return 0L;
    }

    private static long a(RandomAccessFile randomAccessFile, long l, long l2, String string) {
        int n = 0;
        int n2 = 0;
        randomAccessFile.seek(l);
        long l3 = 0L;
        while (l3 < l2) {
            int n3 = randomAccessFile.read();
            if (n3 == -1) {
                return 0L;
            }
            if (n3 != 0) {
                ++n2;
            }
            if (n3 == 0 && n == string.length() || n < string.length() && n3 == string.charAt(n)) {
                if (n3 == 0) {
                    if (n2 == string.length()) {
                        return l3 - (long)n;
                    }
                    n = 0;
                } else {
                    ++n;
                }
            } else {
                n = 0;
            }
            if (n3 == 0) {
                n2 = 0;
            }
            ++l3;
        }
        return 0L;
    }

    private long a(byte[] byArray) {
        try {
            byte[] byArray2 = new byte[byArray.length];
            this.a.seek(this.a);
            this.a.readFully(byArray2);
            this.a.seek(this.a);
            this.a.write(byArray);
            long l = this.a.length();
            this.a.seek(this.a);
            this.a.write(byArray2);
            return l;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final long a(long l, long l2, long l3) {
        byte[] byArray = this.a(l, l2, l3);
        return this.a(byArray);
    }

    public final long a(long l, long l2, long l3, long l4) {
        byte[] byArray = this.a(l, l2, l3, l4);
        return this.a(byArray);
    }

    public final long b(long l, long l2, long l3, long l4) {
        byte[] byArray = this.b(l, l2, l3, l4);
        return this.a(byArray);
    }

    public final long b(long l, long l2, long l3) {
        byte[] byArray = this.b(l, l2, l3);
        return this.a(byArray);
    }

    public abstract byte[] a(long var1, long var3, long var5);

    public abstract byte[] a(long var1, long var3, long var5, long var7);

    public abstract byte[] b(long var1, long var3, long var5, long var7);

    public abstract byte[] b(long var1, long var3, long var5);
}
