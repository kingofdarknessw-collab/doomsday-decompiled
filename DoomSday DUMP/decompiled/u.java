import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableRowSorter;

/*
 * Duplicate member names detected
 */
public final class u
extends JPanel {
    public volatile boolean a;
    static Object a = new Object();
    final JComboBox a;
    final JTable a;
    final TableRowSorter a;
    final DefaultTableModel a;
    final dy a;
    final dy b;
    final JScrollPane a;
    final JTextField a;
    final a a;
    final JComboBox b;
    final JComboBox c;
    JLabel a;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public u(a var1_1) {
        super();
        this.a = var1_1;
        this.setLayout(new BorderLayout());
        var2_2 = a.a(new BorderLayout());
        var3_3 = a.a(new FlowLayout(0));
        var3_3.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        this.a = var1_1.a(new Object[]{"java processes", "all processes"});
        this.a.addActionListener(new fw(this));
        var3_3.add(var1_1.a("Show"));
        var3_3.add(this.a);
        var3_3.add(var1_1.a("Filter"));
        var4_4 = var1_1.a();
        var4_4.setColumns(10);
        var4_4.getDocument().addDocumentListener(new v(this));
        var3_3.add(var4_4);
        var5_7 = a.a(new BorderLayout());
        var6_8 = a.b();
        if (ba.b()) {
            var7_11 /* !! */  = new JButton();
            var7_11 /* !! */ .setBackground(Color.black);
            var7_11 /* !! */ .setContentAreaFilled(false);
            var7_11 /* !! */ .setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 3));
            var7_11 /* !! */ .setToolTipText("Loader launcher from shared folder");
            var7_11 /* !! */ .setFocusable(false);
            var7_11 /* !! */ .setIcon(bo.h);
            var6_8.add((Component)var7_11 /* !! */ );
        }
        if (!a.b) {
            var7_11 /* !! */  = new JButton();
            var7_11 /* !! */ .setBackground(Color.black);
            var7_11 /* !! */ .setContentAreaFilled(false);
            var7_11 /* !! */ .setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 3));
            var7_11 /* !! */ .setToolTipText("Run as administrator");
            var7_11 /* !! */ .setFocusable(false);
            var7_11 /* !! */ .addActionListener(new c((JButton)var7_11 /* !! */ , var1_1.a));
            var7_11 /* !! */ .setIcon(bo.i);
            var6_8.add((Component)var7_11 /* !! */ );
        }
        var5_7.add((Component)var6_8, "East");
        var5_7.add((Component)new fd((Component)var3_3), "Center");
        var2_2.add((Component)var5_7, "North");
        if (fy.h() && (fy.e() || fy.f())) {
            v0 = new String[7];
            v0[1] = "";
            v0[2] = "pid";
            v0[3] = "bits";
            v0[4] = "process name";
            v0[5] = "user";
            v0[6] = "memory";
            var7_11 /* !! */  = v0;
        } else {
            v1 = new String[7];
            v1[1] = "";
            v1[2] = "pid";
            v1[3] = "arch";
            v1[4] = "process name";
            v1[5] = "user";
            v1[6] = "memory";
            var7_11 /* !! */  = v1;
        }
        this.a = new ag(var7_11 /* !! */ );
        this.a = new JLabel(bo.p());
        this.a.setOpaque(true);
        v2 = this;
        this.a = new ah(v2, v2.a, var1_1);
        this.a = new TableRowSorter<DefaultTableModel>(this.a);
        this.a.setRowFilter(new aj(var4_4));
        this.a.setRowSorter(this.a);
        this.a.setRowHeight(this.a.getRowHeight() + 8);
        this.a.setSelectionMode(0);
        var3_3 = new DefaultTableCellRenderer();
        var3_3.setHorizontalAlignment(0);
        this.a.setDefaultRenderer(Integer.class, (TableCellRenderer)var3_3);
        this.a.getSelectionModel().addListSelectionListener(new ak(this));
        this.a.setFont(new Font(var1_1.a.getName(), 0, var1_1.a.getSize()));
        this.a.setForeground(Color.WHITE);
        this.a.setRowSelectionAllowed(true);
        this.a.setShowGrid(false);
        this.a.getTableHeader().setBackground(new Color(45, 45, 46));
        this.a.getTableHeader().setFont(new Font(var1_1.a.getName(), 0, var1_1.a.getSize()));
        this.a.setBackground(new Color(45, 45, 46));
        this.a.getTableHeader().setForeground(Color.white);
        this.a.getColumnModel().getColumn(0).setMaxWidth(0);
        this.a.getColumnModel().getColumn(0).setMinWidth(0);
        this.a.getColumnModel().getColumn(0).setPreferredWidth(0);
        this.a.getColumnModel().getColumn(1).setMaxWidth(22);
        this.a.getColumnModel().getColumn(1).setMinWidth(22);
        this.a.getColumnModel().getColumn(1).setPreferredWidth(22);
        this.a.getColumnModel().getColumn(2).setPreferredWidth(100);
        this.a.getColumnModel().getColumn(2).setMaxWidth(100);
        this.a.getColumnModel().getColumn(3).setPreferredWidth(80);
        this.a.getColumnModel().getColumn(3).setMaxWidth(90);
        this.a.setSelectionBackground(new Color(0, 100, 255));
        this.a.setSelectionForeground(Color.white);
        this.a = new fd(this.a);
        var3_3 = new fz();
        var3_3.setBackground(new Color(45, 45, 46));
        var3_3.setHorizontalAlignment(0);
        var4_5 = 0;
        while (var4_5 < this.a.getColumnModel().getColumnCount()) {
            this.a.getColumnModel().getColumn(var4_5).setHeaderRenderer((TableCellRenderer)var3_3);
            ++var4_5;
        }
        this.a.setBackground(new Color(45, 45, 46));
        this.a.getViewport().setBackground(new Color(45, 45, 46));
        this.a.addAncestorListener(new al(this));
        var2_2.add(this.a);
        var4_6 = new JLabel("PID");
        var4_6.setFont(var1_1.a);
        var4_6.setForeground(Color.WHITE);
        var3_3 = new DecimalFormat("########");
        var3_3 = new am((NumberFormat)var3_3);
        var3_3.setValueClass(Integer.class);
        var3_3.setMinimum(Integer.valueOf(0));
        var3_3.setMaximum(Integer.valueOf(99999999));
        var3_3.setAllowsInvalid(false);
        var3_3.setCommitsOnValidEdit(true);
        this.a = new an((JFormattedTextField.AbstractFormatter)var3_3);
        this.a.setColumns(6);
        this.a.getDocument().addDocumentListener(new ao(this));
        var1_1.a(this.a);
        this.a = new dy();
        this.a.setPreferredSize(new Dimension(90, 35));
        this.a.setText("Inject");
        this.a.setFont(var1_1.a);
        this.a.a = new Color(0, 100, 255);
        this.a.b = new Color(0, 100, 255);
        this.a.setBorder(BorderFactory.createEmptyBorder());
        this.a.d = new Color(66, 91, 129);
        this.a.e = new Color(66, 91, 129);
        this.a.f = new Color(71, 145, 255);
        this.a.g = new Color(71, 145, 255);
        this.a.h = Color.WHITE;
        this.a.j = new Color(91, 165, 255);
        this.a.setFont(new Font(var1_1.a.getName(), 0, 24));
        this.a.a = 16;
        this.a.setEnabled(false);
        var3_3 = new i(this);
        this.a.addMouseListener(new w(this, (i)var3_3));
        this.b = new dy();
        this.b.setPreferredSize(new Dimension(90, 35));
        this.b.setText("Restart");
        this.b.setFont(var1_1.a);
        this.b.a = new Color(0, 100, 255);
        this.b.b = new Color(0, 100, 255);
        this.b.setBorder(BorderFactory.createEmptyBorder());
        this.b.d = new Color(66, 91, 129);
        this.b.e = new Color(66, 91, 129);
        this.b.f = new Color(71, 145, 255);
        this.b.g = new Color(71, 145, 255);
        this.b.h = Color.WHITE;
        this.b.j = new Color(91, 165, 255);
        this.b.setFont(new Font(var1_1.a.getName(), 0, 24));
        this.b.a = 16;
        this.b.setEnabled(false);
        this.b.addMouseListener(new x());
        var3_3 = a.a(new BorderLayout());
        var5_7 = a.b();
        var3_3.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 10));
        var5_7.add(var1_1.a("Version"));
        gi.c.add(new z(this));
        gi.a.add(new ab(this));
        gi.d.add(new ad(this));
        this.c = var1_1.a(gi.e.toArray());
        if (this.c.getItemCount() > 0) {
            var6_8 = new gh((gg)gi.e.get(0), "Latest (" + gi.e.get(0) + ")");
            this.c.insertItemAt(var6_8, 0);
        }
        if (this.c.getItemCount() > 0) {
            if (var1_1.a.g().equals("$latest$")) {
                this.c.setSelectedIndex(0);
            } else {
                var6_9 = 0;
                while (var6_9 < this.c.getItemCount()) {
                    if (this.c.getItemAt(var6_9).toString().equals(var1_1.a.g())) {
                        this.c.setSelectedIndex(var6_9);
                        break;
                    }
                    ++var6_9;
                }
            }
        }
        this.c.addActionListener(new ae(this, var1_1));
        this.c.setMinimumSize(new Dimension(120, 0));
        this.c.setPreferredSize(new Dimension(170, 35));
        var5_7.add(this.c);
        var5_7.add(Box.createHorizontalStrut(5));
        var5_7.add(var1_1.a("Mode"));
        var6_10 /* !! */  = fy.h() != false && var1_1.a.i() == false && a.f == false ? new Object[]{"jvmti", "shellcode"} : new Object[]{"jvmti", "shellcode", "restart", "restart 2"};
        this.b = var1_1.a(var6_10 /* !! */ );
        var6_10 /* !! */  = var1_1.a.a();
        if ("jvmti_agent".equals(var6_10 /* !! */ )) ** GOTO lbl-1000
        if ("shellcode".equals(var6_10 /* !! */ )) {
            v3 = 1;
        } else if ("restart".equals(var6_10 /* !! */ )) {
            v3 = 2;
        } else if ("restart 2".equals(var6_10 /* !! */ )) {
            v3 = 3;
        } else if (fy.h()) {
            v3 = 1;
        } else lbl-1000:
        // 2 sources

        {
            v3 = 0;
        }
        this.b.setSelectedIndex(v3);
        this.b.addActionListener(new af(this, var1_1));
        var5_7.add(this.b);
        var5_7.add(var4_6);
        var5_7.add(this.a);
        var5_7.add(this.a);
        fy.i();
        var7_11 /* !! */  = new fd(var5_7);
        var7_11 /* !! */ .getHorizontalScrollBar().setUnitIncrement(10);
        var3_3.add((Component)var7_11 /* !! */ , "Center");
        this.add((Component)var3_3, "South");
        this.add((Component)var2_2, "Center");
        if (var1_1.a.b().equals("all")) {
            this.a.setSelectedIndex(1);
        }
    }

    public final String a() {
        return u.a(this.b.getSelectedIndex());
    }

    public static String a(int n) {
        if (n == 0) {
            return "jvmti_agent";
        }
        if (n == 1) {
            return "shellcode";
        }
        if (n == 2) {
            return "restart";
        }
        if (n == 3) {
            return "restart 2";
        }
        if (fy.h()) {
            return "shellcode";
        }
        return "jvmti_agent";
    }
}
