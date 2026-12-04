import java.io.File;
import java.nio.charset.Charset;
import java.util.Arrays;

final class jw
extends Thread {
    jw() {
    }

    public final void run() {
        try {
            Thread.sleep(250L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        if (jv.a != null) {
            byte[] byArray = jv.a.getBytes(Charset.forName("UTF-8"));
            byte[] byArray2 = Arrays.copyOf(byArray, byArray.length + 1);
            if (fy.h()) {
                char[] cArray = jv.a.toCharArray();
                fj.a(fj.a(Arrays.copyOf(cArray, cArray.length + 1)));
            } else {
                long l = fj.a(byArray2);
                fj.a(l);
                fj.a(l);
            }
            new File(jv.a).delete();
        }
    }
}
