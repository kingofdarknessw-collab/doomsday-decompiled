import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/*
 * Duplicate member names detected
 */
final class bq
implements ActionListener {
    private final /* synthetic */ ArrayList a;
    private final /* synthetic */ fb a;

    bq(ArrayList arrayList, fb fb2) {
        this.a = arrayList;
        this.a = fb2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.add(this.a);
    }
}
