import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class gq
implements ActionListener {
    private final /* synthetic */ dy a;

    gq(dy dy2) {
        this.a = dy2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        new gr(this.a).start();
    }
}
