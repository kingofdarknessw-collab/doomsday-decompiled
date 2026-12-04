import java.io.DataInputStream;
import java.io.File;

/*
 * Duplicate member names detected
 */
public final class kf {
    public int a;
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;

    private kf(DataInputStream object) {
        DataInputStream dataInputStream = object;
        object = this;
        this.a = (int)dataInputStream.readLong();
        ((kf)object).a = dataInputStream.readLong();
        ((kf)object).b = dataInputStream.readLong();
        ((kf)object).c = dataInputStream.readLong();
        ((kf)object).d = dataInputStream.readLong();
        ((kf)object).e = dataInputStream.readLong();
        ((kf)object).f = dataInputStream.readLong();
        ((kf)object).g = dataInputStream.readLong();
        ((kf)object).h = dataInputStream.readLong();
        ((kf)object).i = dataInputStream.readLong();
        ((kf)object).j = dataInputStream.readLong();
        ((kf)object).k = dataInputStream.readLong();
        ((kf)object).l = dataInputStream.readLong();
        ((kf)object).m = dataInputStream.readLong();
        ((kf)object).n = dataInputStream.readLong();
        ((kf)object).o = dataInputStream.readLong();
        ((kf)object).p = dataInputStream.readLong();
        ((kf)object).q = dataInputStream.readLong();
        ((kf)object).r = dataInputStream.readLong();
    }

    private kf(int n, long l, long l2, long l3, long l4, long l5, long l6, long l7, long l8, long l9, long l10, long l11, long l12, long l13, long l14, long l15, long l16, long l17, long l18) {
        this.a = n;
        this.a = l;
        this.b = l2;
        this.c = l3;
        this.d = l4;
        this.e = l5;
        this.f = l6;
        this.g = l7;
        this.h = l8;
        this.i = l9;
        this.j = l10;
        this.k = l11;
        this.l = l12;
        this.m = l13;
        this.n = l14;
        this.o = l15;
        this.p = l16;
        this.q = l17;
        this.r = l18;
    }

    private static boolean a() {
        try {
            return Class.forName("java.lang.J9VMInternals") != null;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static kf a() {
        try {
            long l;
            kd kd2 = new kd();
            if (!kd.a()) {
                throw new RuntimeException("Not supported");
            }
            int n = kd2.a("oopSize");
            kc kc2 = kd2.a("java_lang_Class").a("_klass_offset");
            if (!kc2.a) {
                throw new IllegalArgumentException("Static field expected");
            }
            long l2 = kd.a(kc2.a);
            long l3 = kd2.a("InstanceKlass").a("_methods");
            long l4 = kd2.a("Array<Method*>").a("_data");
            long l5 = kd2.a("Method").a("_i2i_entry");
            long l6 = kd2.a("Method").a("_from_compiled_entry");
            long l7 = kd2.a("Method").a("_from_interpreted_entry");
            long l8 = kd2.a((String)"Method").a;
            long l9 = kd2.a("Method").a("_code");
            long l10 = kd2.a("nmethod").a("_verified_entry_point");
            long l11 = kd2.a("InstanceKlass").a("_methods");
            long l12 = kd2.a("Array<Method*>").a("_data");
            long l13 = kd2.a("Method").a("_constMethod");
            long l14 = kd2.a("ConstMethod").a("_constants");
            long l15 = kd2.a("ConstMethod").a("_name_index");
            long l16 = kd2.a("ConstMethod").a("_signature_index");
            kh kh2 = kd2.a("Symbol");
            long l17 = kh2.a("_body");
            try {
                l = kh2.a("_length");
            }
            catch (Exception exception) {
                exception.printStackTrace();
                l = 2L;
            }
            long l18 = kd2.a((String)"ConstantPool").a;
            return new kf(n, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12, l13, l14, l15, l16, l18, l17, l);
        }
        catch (Throwable throwable) {
            if (a.d) {
                throw new RuntimeException(throwable);
            }
            if (!kg.a()) {
                throw new RuntimeException("Offsets not supported");
            }
            try {
                String string = String.valueOf(System.getProperty("java.home")) + File.separatorChar + "bin" + File.separatorChar + "javaw";
                ProcessBuilder processBuilder = kf.a() ? new ProcessBuilder(string, "--add-opens=java.base/java.lang=ALL-UNNAMED", "-Dcom.ibm.tools.attach.enable=no", "-jar", ba.e(), "--offsets") : new ProcessBuilder(string, "--add-opens=java.base/java.lang=ALL-UNNAMED", "-XX:-UsePerfData", "-XX:+DisableAttachMechanism", "-splash:", "-jar", ba.e(), "--offsets");
                Process process = processBuilder.start();
                DataInputStream dataInputStream = new DataInputStream(process.getInputStream());
                return new kf(dataInputStream);
            }
            catch (Throwable throwable2) {
                throw new RuntimeException(throwable2);
            }
        }
    }
}
