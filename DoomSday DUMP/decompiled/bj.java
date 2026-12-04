/*
 * Duplicate member names detected
 */
public final class bj {
    CharSequence a;
    byte[] a;
    byte[] b;
    CharSequence b;
    int a;
    fh a;
    bk a;
    public byte[] c;
    public int b;
    Throwable a;
    public int c;

    public static bj a(CharSequence charSequence, byte[] byArray, byte[] byArray2, CharSequence charSequence2, bk bk2) {
        return bj.a(charSequence, byArray, byArray2, charSequence2, new fh(), bk2);
    }

    public static bj a(CharSequence charSequence, byte[] byArray, byte[] byArray2, CharSequence charSequence2) {
        return bj.a(charSequence, byArray, byArray2, charSequence2, new fh(), null);
    }

    private static bj a(CharSequence object, byte[] object2, byte[] byArray, CharSequence charSequence, fh fh2, bk bk2) {
        bj bj2 = null;
        try {
            bj2 = new bj();
            new bj().a = object;
            bj2.b = charSequence;
            bj2.a = 80;
            bj2.a = fh2;
            bj2.a = bk2;
            bj2.a = object2;
            bj2.b = byArray;
            object = new bl(bj2);
            object2 = new bm();
            ((bl)object).a = System.currentTimeMillis();
            ((bm)object2).a = object;
            ((Thread)object).start();
            ((Thread)object2).start();
            ((Thread)object).join();
            ((Thread)object2).interrupt();
            if (bj2.a != null) {
                if (bj2.a instanceof Exception) {
                    throw (Exception)bj2.a;
                }
                throw new RuntimeException(bj2.a);
            }
            object = bj2;
        }
        catch (Throwable throwable) {
            try {
                bj2.a.a();
            }
            catch (Throwable throwable2) {}
            throw throwable;
        }
        try {
            bj2.a.a();
        }
        catch (Throwable throwable) {}
        return object;
    }
}
