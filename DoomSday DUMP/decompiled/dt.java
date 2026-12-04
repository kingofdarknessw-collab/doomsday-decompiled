import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.LinkedHashMap;
import java.util.Map;

public final class dt
extends LinkedHashMap
implements ds,
dv {
    public dt() {
    }

    public dt(Map map) {
        super(map);
    }

    public static void a(Map object, Writer writer) {
        if (object == null) {
            writer.write("null");
            return;
        }
        boolean bl = true;
        object = object.entrySet().iterator();
        writer.write(123);
        while (object.hasNext()) {
            if (bl) {
                bl = false;
            } else {
                writer.write(44);
            }
            Map.Entry entry = (Map.Entry)object.next();
            writer.write(34);
            writer.write(b.a(String.valueOf(entry.getKey())));
            writer.write(34);
            writer.write(58);
            b.a(entry.getValue(), writer);
        }
        writer.write(125);
    }

    public final void a(Writer writer) {
        dt.a(this, writer);
    }

    public static String a(Map map) {
        StringWriter stringWriter = new StringWriter();
        try {
            dt.a(map, stringWriter);
            return stringWriter.toString();
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
    }

    public final String a() {
        return dt.a(this);
    }

    public final String toString() {
        return dt.a(this);
    }
}
