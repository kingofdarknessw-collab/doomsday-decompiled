import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

/*
 * Duplicate member names detected
 */
public final class ex
extends JPanel {
    final dy a;
    final dy b;
    final dy c;
    public final cr a;
    public final u a;
    public final cw a;
    public final gp a;
    final dy d;
    final a a;
    JButton a;

    public ex(a a2) {
        this.a = a2;
        this.a = new u(a2);
        this.a = new cw(a2);
        this.a = new gp(a2);
        this.a = new cr(a2);
        this.setLayout(new BorderLayout());
        JPanel jPanel = new JPanel(new GridLayout(1, 3));
        jPanel.setBackground(new Color(29, 29, 31));
        this.b = new dy();
        this.b.b = new Color(29, 29, 31);
        this.b.a = new Color(29, 29, 31);
        this.b.setBorder(BorderFactory.createEmptyBorder());
        this.b.f = new Color(90, 90, 90);
        this.b.g = new Color(100, 100, 100);
        this.b.h = Color.WHITE;
        this.b.j = new Color(130, 130, 130);
        this.b.setText("Inject");
        this.b.setFont(new Font(a2.a.getName(), 0, (int)((double)a2.a.getSize() * 1.3)));
        this.b.a = 0;
        this.b.addActionListener(new ct(this));
        jPanel.add(this.b);
        this.c = new dy();
        this.c.b = new Color(29, 29, 31);
        this.c.a = new Color(29, 29, 31);
        this.c.setBorder(BorderFactory.createEmptyBorder());
        this.c.f = new Color(90, 90, 90);
        this.c.g = new Color(100, 100, 100);
        this.c.h = Color.WHITE;
        this.c.j = new Color(130, 130, 130);
        this.c.setText("Advanced inject");
        this.c.setFont(new Font(a2.a.getName(), 0, (int)((double)a2.a.getSize() * (fy.k() ? 1.0 : 1.3))));
        this.c.a = 0;
        this.c.addActionListener(new t(this));
        jPanel.add(this.c);
        this.a = new dy();
        this.a.b = new Color(29, 29, 31);
        this.a.a = new Color(29, 29, 31);
        this.a.setBorder(BorderFactory.createEmptyBorder());
        this.a.f = new Color(90, 90, 90);
        this.a.g = new Color(100, 100, 100);
        this.a.h = Color.WHITE;
        this.a.j = new Color(130, 130, 130);
        this.a.setFont(new Font(a2.a.getName(), 0, (int)((double)a2.a.getSize() * 1.3)));
        this.a.a = 0;
        this.a.setText("Install");
        this.a.addActionListener(new do(this));
        jPanel.add(this.a);
        this.d = new dy();
        this.d.b = new Color(29, 29, 31);
        this.d.a = new Color(29, 29, 31);
        this.d.setBorder(BorderFactory.createEmptyBorder());
        this.d.f = new Color(90, 90, 90);
        this.d.g = new Color(100, 100, 100);
        this.d.h = Color.WHITE;
        this.d.j = new Color(130, 130, 130);
        this.d.setFont(new Font(a2.a.getName(), 0, (int)((double)a2.a.getSize() * 1.3)));
        this.d.a = 0;
        this.d.setText("Updates");
        this.d.addActionListener(new hh(this));
        jPanel.add(this.d);
        JPanel jPanel2 = new JPanel(new BorderLayout());
        this.a = new JButton();
        this.a.setIcon(bo.a);
        this.a.setContentAreaFilled(false);
        this.a.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        this.a.addActionListener(new ey(a2));
        this.a.addMouseListener(new ez(this));
        this.a.setToolTipText("Settings");
        this.a.setFocusable(false);
        jPanel2.add((Component)this.a, "East");
        jPanel2.setBackground(new Color(29, 29, 31));
        jPanel2.add(jPanel);
        this.add((Component)jPanel2, "North");
        if (a2.a.d().equals("install")) {
            this.a.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, new Color(0, 100, 255)));
            this.c.setBorder(BorderFactory.createEmptyBorder());
            this.d.setBorder(BorderFactory.createEmptyBorder());
            this.b.setBorder(BorderFactory.createEmptyBorder());
            ex ex2 = this;
            ex2.add((Component)ex2.a, "Center");
            this.a.a();
        } else if (a2.a.d().equals("updates")) {
            this.d.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, new Color(0, 100, 255)));
            this.a.setBorder(BorderFactory.createEmptyBorder());
            this.c.setBorder(BorderFactory.createEmptyBorder());
            this.b.setBorder(BorderFactory.createEmptyBorder());
            ex ex3 = this;
            ex3.add((Component)ex3.a, "Center");
        } else if (a2.a.d().equals("advinject")) {
            this.c.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, new Color(0, 100, 255)));
            this.a.setBorder(BorderFactory.createEmptyBorder());
            this.d.setBorder(BorderFactory.createEmptyBorder());
            this.b.setBorder(BorderFactory.createEmptyBorder());
            ex ex4 = this;
            ex4.add((Component)ex4.a, "Center");
        } else {
            this.b.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, new Color(0, 100, 255)));
            this.c.setBorder(BorderFactory.createEmptyBorder());
            this.a.setBorder(BorderFactory.createEmptyBorder());
            this.d.setBorder(BorderFactory.createEmptyBorder());
            ex ex5 = this;
            ex5.add((Component)ex5.a, "Center");
        }
        this.setBackground(new Color(45, 45, 46));
    }
}
