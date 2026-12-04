import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Duplicate member names detected
 */
public final class fw
implements ActionListener {
    private u a;
    private int a;

    public fw(u u2) {
        this.a = u2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        int n = this.a.a.getSelectedIndex();
        if (n != this.a) {
            Object object = u.a;
            synchronized (object) {
                u.a.notify();
            }
            if (n == 0) {
                this.a.a.a.b("java");
            } else if (n == 1) {
                this.a.a.a.b("all");
            }
        }
        this.a = n;
    }
}
