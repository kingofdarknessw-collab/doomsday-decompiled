import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Iterator;

/*
 * Duplicate member names detected
 */
final class br
implements ActionListener {
    private /* synthetic */ bp a;
    private final /* synthetic */ Iterator a;
    private final /* synthetic */ boolean a;

    br(bp bp2, Iterator iterator, boolean bl) {
        this.a = bp2;
        this.a = iterator;
        this.a = bl;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.a.a().setDefaultCloseOperation(0);
        if (this.a.a.a().getText().equals("Continue")) {
            bp.a(this.a, this.a, this.a);
            return;
        }
        this.a.a.a().dispose();
    }
}
