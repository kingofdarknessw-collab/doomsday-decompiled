import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;

public final class t
implements ActionListener {
    private ex a;

    public t(ex ex2) {
        this.a = ex2;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        this.a.c.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, new Color(0, 100, 255)));
        this.a.a.setBorder(BorderFactory.createEmptyBorder());
        this.a.d.setBorder(BorderFactory.createEmptyBorder());
        this.a.b.setBorder(BorderFactory.createEmptyBorder());
        this.a.remove(this.a.a);
        this.a.remove(this.a.a);
        this.a.remove(this.a.a);
        this.a.add((Component)this.a.a, "Center");
        this.a.repaint();
        this.a.a.a.d("advinject");
    }
}
