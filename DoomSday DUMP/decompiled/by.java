import java.util.ArrayList;
import javax.swing.SwingUtilities;

final class by
extends Thread {
    private /* synthetic */ bp a;

    by(bp bp2) {
        this.a = bp2;
    }

    public final void run() {
        SwingUtilities.invokeLater(new bz(this));
        a.a.a.a(50);
        a.a.a.a();
        ArrayList<fb> arrayList = new ArrayList<fb>(3);
        for (fb fb2 : a.a.a.a) {
            arrayList.add(fb2);
        }
        try {
            Thread.sleep(Integer.parseInt(a.a.a.a.b.getText()));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        bp.a(this.a, arrayList);
        a.a.a.a(2000);
        SwingUtilities.invokeLater(new ca(this));
    }

    static /* synthetic */ bp a(by by2) {
        return by2.a;
    }
}
