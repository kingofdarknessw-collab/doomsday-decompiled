import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.util.List;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

final class ge
implements Runnable {
    private /* synthetic */ gd a;

    ge(gd gd2) {
        this.a = gd2;
    }

    public final void run() {
        JPanel jPanel = a.a.a.a.a;
        if (this.a.a.size() == 0) {
            a.a.a.a.a.setText("Minecraft processes not found");
            if (!this.a.a.a) {
                a.a.a.a.a.setEnabled(a.a());
            }
        } else {
            a.a.a.a.a.setText("Found minecraft processes");
            if (!this.a.a.a) {
                a.a.a.a.a.setEnabled(true);
            }
        }
        int n = 0;
        while (n < jPanel.getComponentCount()) {
            jPanel.getComponent(n).setVisible(false);
            ++n;
        }
        List list = this.a.a;
        synchronized (list) {
            int n2 = 0;
            while (n2 < this.a.a.size()) {
                Object object;
                fb fb2 = (fb)this.a.a.get(n2);
                if (n2 == jPanel.getComponentCount()) {
                    Object object2 = "";
                    object = a.a;
                    object2 = new JLabel((String)object2);
                    ((JComponent)object2).setFont(new Font(((a)object).a.getName(), 0, (int)((float)((a)object).a.getSize())));
                    ((JComponent)object2).setForeground(Color.white);
                    object = object2;
                    jPanel.add((Component)object);
                } else {
                    object = (JLabel)jPanel.getComponent(n2);
                }
                ((JLabel)object).setText(fb2.toString());
                ((JComponent)object).setVisible(true);
                ++n2;
            }
        }
        jPanel.revalidate();
        jPanel.repaint();
    }
}
