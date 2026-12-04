import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collection;

public final class dr
extends ArrayList
implements ds,
dv {
    public static void a(Collection object, Writer writer) {
        if (object == null) {
            writer.write("null");
            return;
        }
        boolean bl = true;
        object = object.iterator();
        writer.write(91);
        while (object.hasNext()) {
            if (bl) {
                bl = false;
            } else {
                writer.write(44);
            }
            Object e = object.next();
            if (e == null) {
                writer.write("null");
                continue;
            }
            b.a(e, writer);
        }
        writer.write(93);
    }

    public final void a(Writer writer) {
        dr.a(this, writer);
    }

    private static String a(Collection collection) {
        StringWriter stringWriter = new StringWriter();
        try {
            dr.a(collection, (Writer)stringWriter);
            return stringWriter.toString();
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
    }

    public static void a(byte[] byArray, Writer writer) {
        if (byArray == null) {
            writer.write("null");
            return;
        }
        if (byArray.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write("[");
        writer.write(String.valueOf(byArray[0]));
        int n = 1;
        while (n < byArray.length) {
            writer.write(",");
            writer.write(String.valueOf(byArray[n]));
            ++n;
        }
        writer.write("]");
    }

    public static void a(short[] sArray, Writer writer) {
        if (sArray == null) {
            writer.write("null");
            return;
        }
        if (sArray.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write("[");
        writer.write(String.valueOf(sArray[0]));
        int n = 1;
        while (n < sArray.length) {
            writer.write(",");
            writer.write(String.valueOf(sArray[n]));
            ++n;
        }
        writer.write("]");
    }

    public static void a(int[] nArray, Writer writer) {
        if (nArray == null) {
            writer.write("null");
            return;
        }
        if (nArray.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write("[");
        writer.write(String.valueOf(nArray[0]));
        int n = 1;
        while (n < nArray.length) {
            writer.write(",");
            writer.write(String.valueOf(nArray[n]));
            ++n;
        }
        writer.write("]");
    }

    public static void a(long[] lArray, Writer writer) {
        if (lArray == null) {
            writer.write("null");
            return;
        }
        if (lArray.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write("[");
        writer.write(String.valueOf(lArray[0]));
        int n = 1;
        while (n < lArray.length) {
            writer.write(",");
            writer.write(String.valueOf(lArray[n]));
            ++n;
        }
        writer.write("]");
    }

    public static void a(float[] fArray, Writer writer) {
        if (fArray == null) {
            writer.write("null");
            return;
        }
        if (fArray.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write("[");
        writer.write(String.valueOf(fArray[0]));
        int n = 1;
        while (n < fArray.length) {
            writer.write(",");
            writer.write(String.valueOf(fArray[n]));
            ++n;
        }
        writer.write("]");
    }

    public static void a(double[] dArray, Writer writer) {
        if (dArray == null) {
            writer.write("null");
            return;
        }
        if (dArray.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write("[");
        writer.write(String.valueOf(dArray[0]));
        int n = 1;
        while (n < dArray.length) {
            writer.write(",");
            writer.write(String.valueOf(dArray[n]));
            ++n;
        }
        writer.write("]");
    }

    public static void a(boolean[] blArray, Writer writer) {
        if (blArray == null) {
            writer.write("null");
            return;
        }
        if (blArray.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write("[");
        writer.write(String.valueOf(blArray[0]));
        int n = 1;
        while (n < blArray.length) {
            writer.write(",");
            writer.write(String.valueOf(blArray[n]));
            ++n;
        }
        writer.write("]");
    }

    public static void a(char[] cArray, Writer writer) {
        if (cArray == null) {
            writer.write("null");
            return;
        }
        if (cArray.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write("[\"");
        writer.write(String.valueOf(cArray[0]));
        int n = 1;
        while (n < cArray.length) {
            writer.write("\",\"");
            writer.write(String.valueOf(cArray[n]));
            ++n;
        }
        writer.write("\"]");
    }

    public static void a(Object[] objectArray, Writer writer) {
        if (objectArray == null) {
            writer.write("null");
            return;
        }
        if (objectArray.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write("[");
        b.a(objectArray[0], writer);
        int n = 1;
        while (n < objectArray.length) {
            writer.write(",");
            b.a(objectArray[n], writer);
            ++n;
        }
        writer.write("]");
    }

    public final String a() {
        return dr.a(this);
    }

    public final String toString() {
        return dr.a(this);
    }
}
