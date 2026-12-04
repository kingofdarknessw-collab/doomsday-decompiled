import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;

/*
 * Duplicate member names detected
 */
public final class gb
extends Thread {
    public List a;
    public Object a = new Object();

    /*
     * Unable to fully structure code
     */
    public final void run() {
        try {
            while (true) lbl-1000:
            // 3 sources

            {
                var1_1 = null;
                var2_2 = this.a;
                synchronized (var2_2) {
                    for (hg var4_6 : this.a) {
                        if (var4_6.a.a == -1.0) {
                            if (var1_1 == null) {
                                var1_1 = new ArrayList<hg>(2);
                            }
                            var1_1.add(var4_6);
                        }
                        SwingUtilities.invokeLater(new gc(var4_6));
                    }
                }
                if (var1_1 != null) {
                    var2_3 = 0;
                    while (var2_3 < var1_1.size()) {
                        this.a.remove(var1_1.get(var2_3));
                        ++var2_3;
                    }
                }
                Thread.sleep(10L);
                if (this.a.size() != 0) continue;
                var2_4 = this.a;
                synchronized (var2_4) {
                    this.a.wait();
                    continue;
                }
                break;
            }
        }
        catch (Exception v2) {
            v2.printStackTrace();
            return;
        }
        {
            ** while (true)
        }
    }
}
