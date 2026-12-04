import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import java.io.Serializable;
import java.util.ArrayList;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

/*
 * Duplicate member names detected
 */
public final class cw
extends JPanel {
    protected a a;
    protected aq a;
    protected JTextField a;
    protected JComboBox a;
    JLabel a;
    JComboBox b;
    protected JPanel a;
    JComboBox c;
    JComboBox d;
    JCheckBox a;
    JCheckBox b;
    private dy a;
    aq b;
    private JPanel b;
    private JPanel c;
    private int a;
    private int b;
    private int c;
    private int d;
    private String a;
    private int e = -1;
    private boolean a;
    private ArrayList a = new ArrayList();

    public cw(a container) {
        this.a = container;
        this.setLayout(new BorderLayout());
        this.c = a.a();
        this.c.setBorder(new EmptyBorder(9, 9, 9, 14));
        a.a(new GridLayout(1, 1, 10, 6));
        this.a = container.a();
        if (container.a.i().equals("$default$")) {
            this.a.a(ba.b());
        } else {
            this.a.a(container.a.i());
        }
        this.a.a.getDocument().addDocumentListener(new cx(this, (a)container));
        this.b(container.a("Launcher location"), this.a);
        this.a = a.a();
        this.a.setSelected(container.a.e());
        this.a.addActionListener(new de(this, (a)container));
        this.b(container.a("Install as Forge/Farbic mod"), this.a);
        this.a = container.a(hi.a(new dn[0]));
        this.a.addActionListener(new df(this));
        Object object = new JButton();
        ((JComponent)object).setBackground(Color.black);
        ((AbstractButton)object).setContentAreaFilled(false);
        ((JComponent)object).setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 0));
        ((JComponent)object).setToolTipText("Update");
        ((Component)object).setFocusable(false);
        ((AbstractButton)object).addActionListener(new dg(this));
        ((AbstractButton)object).setIcon(bo.l());
        ((Component)object).addMouseListener(new dh((JButton)object));
        Object object2 = a.a(new BorderLayout());
        ((Container)object2).add(this.a);
        ((Container)object2).add((Component)object, "East");
        this.a = this.b(container.a("Minecraft version"), (JComponent)object2);
        this.b = a.b();
        object = container.a("Advanced settings");
        object2 = new di(this, (a)container, (JLabel)object);
        ((Component)object).addMouseListener((MouseListener)object2);
        this.a = container.a("");
        this.a.addMouseListener((MouseListener)object2);
        if (container.a.f()) {
            this.a.setIcon(bo.e);
        } else {
            this.a.setIcon(bo.d);
        }
        this.b.add((Component)object);
        this.b.add(this.a);
        cw cw2 = this;
        object2 = cw2.b;
        object = cw2;
        JPanel jPanel = cw.a();
        jPanel.add((Component)object2);
        object2 = new dm(jPanel, Box.createVerticalStrut(2));
        ((cw)object).c.add(((dm)object2).a);
        ((cw)object).c.add(((dm)object2).a);
        ((cw)object).a.size();
        ((cw)object).a.add(object2);
        this.a = a.a();
        this.a.setVisible(container.a.f() && !container.a.e());
        this.b = a.a();
        this.b.setSelected(container.a.g());
        this.b.addActionListener(new dj(this, (a)container));
        this.b = this.a(container.a("Create a new instance"), this.b);
        this.a = container.a();
        this.c = this.a(container.a("Instance name"), this.a);
        this.c = container.a("Main", "Tweaker", "Java Agent");
        this.c.addActionListener(new dk(this));
        this.d = this.a(container.a("Install type"), this.c);
        a.a(new GridLayout(1, 1, 10, 6));
        object2 = a.a(new BorderLayout());
        ((Container)object2).add(container.a("Config directory"));
        this.b = container.a("Default", "Manual ");
        this.b.addActionListener(new dl(this));
        ((Container)object2).add((Component)this.b, "East");
        this.b = container.a();
        if (this.b.getSelectedIndex() == 0) {
            this.b.a(ba.d());
            this.b.setEnabled(false);
        } else {
            this.b.setEnabled(true);
        }
        this.a((JComponent)object2, this.b);
        cw cw3 = this;
        cw3.a(cw3.d, false);
        this.d = container.a(gi.e.toArray());
        if (this.d.getItemCount() > 0) {
            object = new gh((gg)gi.e.get(0), "Latest (" + gi.e.get(0) + ")");
            this.d.insertItemAt(object, 0);
        }
        gi.c.add(new cy(this));
        gi.a.add(new da(this));
        if (this.d.getItemCount() > 0) {
            if (container.a.h().equals("$latest$")) {
                this.d.setSelectedIndex(0);
            } else {
                int n = 0;
                while (n < this.d.getItemCount()) {
                    if (this.d.getItemAt(n).toString().equals(container.a.h())) {
                        this.d.setSelectedIndex(n);
                        break;
                    }
                    ++n;
                }
            }
        }
        this.d.addActionListener(new dc(this, (a)container));
        JPanel jPanel2 = a.a(new BorderLayout());
        jPanel2.add(container.a("DoomsDay version"));
        this.a(jPanel2, this.d);
        this.a = new dy();
        this.a.setText("Install");
        this.a.setFont(container.a);
        this.a.a = new Color(0, 100, 255);
        this.a.b = new Color(0, 100, 255);
        this.a.setBorder(BorderFactory.createEmptyBorder());
        this.a.d = new Color(66, 91, 129);
        this.a.e = new Color(66, 91, 129);
        this.a.f = new Color(71, 145, 255);
        this.a.g = new Color(71, 145, 255);
        this.a.h = Color.WHITE;
        this.a.j = new Color(91, 165, 255);
        this.a.setFont(new Font(container.a.getName(), 0, 24));
        this.a.a = 16;
        this.a.addActionListener(new cv(this));
        object2 = a.b();
        ((Container)object2).add(this.a);
        this.c.add(this.a);
        this.c.add(Box.createVerticalStrut(24));
        this.c.add((Component)object2, "South");
        container = new fd(this.c);
        ((JScrollPane)container).getVerticalScrollBar().setUnitIncrement(10);
        this.add((Component)container, "Center");
        this.setBackground(new Color(45, 45, 46));
    }

    public final void a() {
        if (this.a) {
            return;
        }
        this.a = true;
        SwingUtilities.invokeLater(new dd(this));
        Serializable serializable = this;
        dn dn2 = (dn)serializable.a.getSelectedItem();
        if (!serializable.a.a.getText().equals(serializable.a)) {
            Object[] objectArray = serializable.a();
            if (objectArray == null) {
                serializable.a.setModel(new DefaultComboBoxModel<Object>(hi.a(new dn[0])));
            } else {
                serializable.a.setModel(new DefaultComboBoxModel<Object>(hi.a(objectArray)));
                int n = 0;
                while (n < serializable.a.getItemCount()) {
                    dn dn3 = (dn)serializable.a.getItemAt(n);
                    if (dn2 != null && dn3.a.equals(dn2.a)) {
                        serializable.a.setSelectedIndex(n);
                        break;
                    }
                    ++n;
                }
            }
            serializable.e = -1;
            serializable.a = serializable.a.a.getText();
        }
        if (this.a.isSelected()) {
            cw cw2 = this;
            cw2.a(cw2.a, false);
            cw cw3 = this;
            cw3.a(cw3.b, false);
            cw cw4 = this;
            cw4.a(cw4.c, false);
            this.b.setVisible(false);
            this.a.setVisible(false);
        } else {
            this.b.setVisible(true);
            this.a.setVisible(this.a.a.f() && !this.a.a.e());
            cw cw5 = this;
            cw5.a(cw5.a, true);
            cw cw6 = this;
            cw6.a(cw6.b, true);
            if (this.b.isSelected()) {
                cw cw7 = this;
                cw7.a(cw7.c, true);
            } else {
                cw cw8 = this;
                cw8.a(cw8.c, false);
            }
        }
        if (this.a.getSelectedIndex() >= 0 && !this.a.isSelected()) {
            if (((dn)this.a.getSelectedItem()).a.containsKey("arguments")) {
                serializable = new DefaultComboBoxModel<Object>(new Object[]{"Main", "Tweaker", "Java agent"});
                int n = this.c.getSelectedIndex();
                this.c.setModel(serializable);
                if (n < this.c.getItemCount()) {
                    this.c.setSelectedIndex(n);
                }
            } else {
                serializable = new DefaultComboBoxModel<Object>(new Object[]{"Main", "Tweaker"});
                int n = this.c.getSelectedIndex();
                this.c.setModel(serializable);
                if (n < this.c.getItemCount()) {
                    this.c.setSelectedIndex(n);
                }
            }
            cw cw9 = this;
            cw9.a(cw9.d, true);
        } else {
            this.c.setSelectedIndex(0);
            cw cw10 = this;
            cw10.a(cw10.d, false);
        }
        if (this.a.getSelectedIndex() != this.e) {
            cw cw11 = this;
            this.a.setText(cw11.a(cw11.a.getSelectedItem().toString()));
        }
        this.a = false;
    }

    private String a(String string) {
        Object object = this.a.a.getText();
        object = new File((String)object, "versions");
        int n = 0;
        while (n <= 100) {
            String string2 = n == 0 ? String.valueOf(string) + "_DoomsDay" : String.valueOf(string) + "_DoomsDay(" + n + ")";
            if (!new File((File)object, string2).exists()) {
                return string2;
            }
            ++n;
        }
        return null;
    }

    public final dn[] a() {
        File[] fileArray = new File(this.a.a.getText(), "versions");
        if (!fileArray.exists()) {
            return null;
        }
        fileArray = fileArray.listFiles();
        ArrayList<Object> arrayList = new ArrayList<Object>();
        int n = 0;
        while (n < fileArray.length) {
            String string;
            Object object;
            if (fileArray[n].isDirectory() && ((File)(object = new File(fileArray[n], String.valueOf(string = fileArray[n].getName()) + ".json"))).exists()) {
                try {
                    object = new BufferedReader(new FileReader((File)object));
                    dt dt2 = (dt)new du().a((Reader)object, null);
                    ((BufferedReader)object).close();
                    object = new dn(dt2);
                    if (((dn)object).a.equals(string)) {
                        arrayList.add(object);
                    }
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            ++n;
        }
        ArrayList<Object> arrayList2 = arrayList;
        return arrayList2.toArray(new dn[arrayList2.size()]);
    }

    private void a(int n, boolean bl) {
        ((dm)this.a.get((int)n)).a.setVisible(bl);
        ((dm)this.a.get((int)n)).a.setVisible(bl);
    }

    private int a(JComponent object, JComponent jComponent) {
        JPanel jPanel = cw.a();
        jPanel.add((Component)object);
        jPanel.add(jComponent);
        object = new dm(jPanel, Box.createVerticalStrut(2));
        this.a.add(((dm)object).a);
        this.a.add(((dm)object).a);
        int n = this.a.size();
        this.a.add(object);
        return n;
    }

    private int b(JComponent object, JComponent jComponent) {
        JPanel jPanel = cw.a();
        jPanel.add((Component)object);
        jPanel.add(jComponent);
        object = new dm(jPanel, Box.createVerticalStrut(2));
        this.c.add(((dm)object).a);
        this.c.add(((dm)object).a);
        int n = this.a.size();
        this.a.add(object);
        return n;
    }

    private static JPanel a() {
        JPanel jPanel = a.a(new GridLayout(1, 2, 2, 0));
        jPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        jPanel.setMinimumSize(new Dimension(Integer.MAX_VALUE, 35));
        jPanel.setPreferredSize(new Dimension(119, 35));
        return jPanel;
    }
}
