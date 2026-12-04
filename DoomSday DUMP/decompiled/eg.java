import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JFormattedTextField;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.text.DefaultFormatter;
import javax.swing.text.InternationalFormatter;

/*
 * Duplicate member names detected
 */
public final class eg
extends JPanel {
    final JTextField a;
    final JCheckBox a;
    final JCheckBox b;
    final JCheckBox c;
    final JCheckBox d;
    public final JCheckBox e;
    private fd a;
    private JPanel a;
    final dy a;
    public final JTextField b;

    public eg(a a2) {
        this.setLayout(new BorderLayout());
        this.a = a.a();
        this.a.setBorder(new EmptyBorder(9, 9, 9, 14));
        this.a = a2.a();
        this.a.setColumns(2);
        this.a.setText(a2.a.c());
        this.a.getDocument().addDocumentListener(new eh(this, a2));
        this.a(a2.a("Window title"), this.a);
        this.a = a.a();
        this.a.setSelected(a2.a.c());
        this.a.addActionListener(new ei(this, a2));
        this.a(a2.a("Run as administrator"), this.a);
        a.a(new BorderLayout());
        this.b = a.a();
        this.b.setSelected(a2.a.h());
        this.b.addActionListener(new ej(this, a2));
        this.a(a2.a("Show successful injection messages"), this.b);
        this.c = a.a();
        if (a2.a.a() != null) {
            this.c.setSelected(a2.a.a());
        }
        this.c.addActionListener(new ek(this, a2));
        this.a(a2.a("Automatically save loader configuration"), this.c);
        this.d = a.a();
        this.d.setSelected(a2.a.d());
        this.d.addActionListener(new el(this, a2));
        this.a(a2.a("Save updates in loader"), this.d);
        this.e = a.a();
        this.e.setSelected(a2.a.d());
        this.e.addActionListener(new em(this));
        JPanel jPanel = a.a(new BorderLayout());
        jPanel.add((Component)this.e, "West");
        Cloneable cloneable = new DecimalFormat("########");
        cloneable = new en((NumberFormat)cloneable);
        ((DefaultFormatter)cloneable).setValueClass(Integer.class);
        ((InternationalFormatter)cloneable).setMinimum(Integer.valueOf(0));
        ((InternationalFormatter)cloneable).setMaximum(Integer.valueOf(60000));
        ((DefaultFormatter)cloneable).setAllowsInvalid(false);
        ((DefaultFormatter)cloneable).setCommitsOnValidEdit(true);
        this.b = new eo((JFormattedTextField.AbstractFormatter)((Object)cloneable));
        this.b.setColumns(6);
        a2.a(this.b);
        this.b.setText("500");
        this.b.setEditable(this.e.isSelected());
        jPanel.add((Component)this.b, "Center");
        this.a(a2.a("Wait inject mode"), jPanel);
        this.a = new fd(this.a);
        this.a.getVerticalScrollBar().setUnitIncrement(8);
        this.a.getHorizontalScrollBar().setUnitIncrement(8);
        this.a = new dy();
        this.a.setPreferredSize(new Dimension(180, 35));
        this.a.setText("Remove patch");
        this.a.setFont(a2.a);
        this.a.a = new Color(0, 100, 255);
        this.a.b = new Color(0, 100, 255);
        this.a.setBorder(BorderFactory.createEmptyBorder());
        this.a.d = new Color(66, 91, 129);
        this.a.e = new Color(66, 91, 129);
        this.a.f = new Color(71, 145, 255);
        this.a.g = new Color(71, 145, 255);
        this.a.h = Color.WHITE;
        this.a.j = new Color(91, 165, 255);
        this.a.setFont(new Font(a2.a.getName(), 0, 24));
        this.a.a = 16;
        this.a.setVisible(false);
        jPanel = a.b();
        jPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        jPanel.setMinimumSize(new Dimension(Integer.MAX_VALUE, 40));
        jPanel.setPreferredSize(new Dimension(119, 40));
        jPanel.add(this.a);
        this.a.add(jPanel);
        eg eg2 = this;
        eg2.add((Component)eg2.a, "Center");
        if (fy.i()) {
            this.a.addActionListener(new ep(this));
            if (eu.a() || eu.a("ddkfi") != null) {
                this.a.setVisible(true);
            }
        }
    }

    private void a(JComponent jComponent, JComponent jComponent2) {
        JPanel jPanel = eg.a();
        jPanel.add(jComponent);
        jPanel.add(jComponent2);
        this.a.add(jPanel);
        this.a.add(Box.createVerticalStrut(2));
    }

    private static JPanel a() {
        JPanel jPanel = a.a(new GridLayout(1, 2, 2, 0));
        jPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        jPanel.setMinimumSize(new Dimension(Integer.MAX_VALUE, 35));
        jPanel.setPreferredSize(new Dimension(119, 35));
        return jPanel;
    }
}
