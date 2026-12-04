import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeSet;
import sun.misc.Unsafe;

/*
 * Duplicate member names detected
 */
public final class kd {
    public static final Unsafe a = kd.a();
    private final Map a = new LinkedHashMap();
    private final Map b = new LinkedHashMap();

    public kd() {
        this.a(kd.a());
        this.a();
        this.b();
    }

    public static boolean a() {
        return kg.a();
    }

    private static Map a() {
        long l = kd.a("gHotSpotVMStructs");
        long l2 = kd.a("gHotSpotVMStructEntryTypeNameOffset");
        long l3 = kd.a("gHotSpotVMStructEntryFieldNameOffset");
        long l4 = kd.a("gHotSpotVMStructEntryTypeStringOffset");
        long l5 = kd.a("gHotSpotVMStructEntryIsStaticOffset");
        long l6 = kd.a("gHotSpotVMStructEntryOffsetOffset");
        long l7 = kd.a("gHotSpotVMStructEntryAddressOffset");
        long l8 = kd.a("gHotSpotVMStructEntryArrayStride");
        HashMap<String, TreeSet<kc>> hashMap = new HashMap<String, TreeSet<kc>>();
        while (true) {
            String string = kd.b(l + l2);
            String string2 = kd.b(l + l3);
            if (string2 == null) break;
            String string3 = kd.b(l + l4);
            long l9 = l + l5;
            boolean bl = a.getInt(l9) != 0;
            l9 = l + (bl ? l7 : l6);
            long l10 = a.getLong(l9);
            TreeSet<kc> treeSet = (TreeSet<kc>)hashMap.get(string);
            if (treeSet == null) {
                treeSet = new TreeSet<kc>();
                hashMap.put(string, treeSet);
            }
            treeSet.add(new kc(string2, string3, l10, bl));
            l += l8;
        }
        return hashMap;
    }

    private void a(Map map) {
        String string;
        long l = kd.a("gHotSpotVMTypes");
        long l2 = kd.a("gHotSpotVMTypeEntryTypeNameOffset");
        long l3 = kd.a("gHotSpotVMTypeEntrySuperclassNameOffset");
        long l4 = kd.a("gHotSpotVMTypeEntryIsOopTypeOffset");
        long l5 = kd.a("gHotSpotVMTypeEntryIsIntegerTypeOffset");
        long l6 = kd.a("gHotSpotVMTypeEntryIsUnsignedOffset");
        long l7 = kd.a("gHotSpotVMTypeEntrySizeOffset");
        long l8 = kd.a("gHotSpotVMTypeEntryArrayStride");
        while ((string = kd.b(l + l2)) != null) {
            String string2 = kd.b(l + l3);
            long l9 = l + l4;
            a.getInt(l9);
            l9 = l + l5;
            a.getInt(l9);
            l9 = l + l6;
            a.getInt(l9);
            l9 = l + l7;
            int n = a.getInt(l9);
            Set set = (Set)map.get(string);
            this.a.put(string, new kh(string, string2, n, set));
            l += l8;
        }
    }

    private void a() {
        String string;
        long l = kd.a("gHotSpotVMIntConstants");
        long l2 = kd.a("gHotSpotVMIntConstantEntryNameOffset");
        long l3 = kd.a("gHotSpotVMIntConstantEntryValueOffset");
        long l4 = kd.a("gHotSpotVMIntConstantEntryArrayStride");
        while ((string = kd.b(l + l2)) != null) {
            long l5 = l + l3;
            int n = a.getInt(l5);
            this.b.put(string, n);
            l += l4;
        }
    }

    private void b() {
        String string;
        long l = kd.a("gHotSpotVMLongConstants");
        long l2 = kd.a("gHotSpotVMLongConstantEntryNameOffset");
        long l3 = kd.a("gHotSpotVMLongConstantEntryValueOffset");
        long l4 = kd.a("gHotSpotVMLongConstantEntryArrayStride");
        while ((string = kd.b(l + l2)) != null) {
            long l5 = l + l3;
            long l6 = a.getLong(l5);
            this.b.put(string, l6);
            l += l4;
        }
    }

    public static int a(long l) {
        return a.getInt(l);
    }

    private static String a(long l) {
        long l2;
        byte by;
        if (l == 0L) {
            return null;
        }
        char[] cArray = new char[40];
        int n = 0;
        while ((by = a.getByte(l2 = l + (long)n)) != 0) {
            if (n >= cArray.length) {
                cArray = Arrays.copyOf(cArray, n << 1);
            }
            cArray[n++] = (char)by;
        }
        return new String(cArray, 0, n);
    }

    private static String b(long l) {
        long l2 = l;
        return kd.a(a.getAddress(l2));
    }

    private static long a(String string) {
        long l = kg.a(string);
        if (l == 0L) {
            throw new NoSuchElementException(string);
        }
        long l2 = l;
        return a.getLong(l2);
    }

    public final kh a(String string) {
        kh kh2 = (kh)this.a.get(string);
        if (kh2 == null) {
            throw new NoSuchElementException(string);
        }
        return kh2;
    }

    public final int a(String object) {
        Object object2 = object;
        if ((object = (Number)this.b.get(object2)) == null) {
            throw new NoSuchElementException((String)object2);
        }
        return ((Number)object).intValue();
    }

    private static Unsafe a() {
        try {
            Field field = Unsafe.class.getDeclaredField("theUnsafe");
            field.setAccessible(true);
            return (Unsafe)field.get(null);
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }
}
