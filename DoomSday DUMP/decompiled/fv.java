import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;

final class fv
implements ActionListener {
    private /* synthetic */ fr a;

    fv(fr fr2) {
        this.a = fr2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.b.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, new Color(0, 100, 255)));
        this.a.a.setBorder(BorderFactory.createEmptyBorder());
        this.a.remove(this.a.a);
        this.a.add((Component)this.a.a, "Center");
        this.a.repaint();
    }
}
