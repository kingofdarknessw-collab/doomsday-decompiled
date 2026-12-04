import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.Iterator;
import javax.swing.Box;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/*
 * Duplicate member names detected
 */
public final class cd
extends JPanel {
    private a a;
    JComboBox a;
    JTextField a;
    JTextField b;
    private JTextField d;
    JCheckBox a;
    JCheckBox b;
    JCheckBox c;
    JCheckBox d;
    JComboBox b;
    JTextField c;
    private fd a;
    private JPanel a;
    JComboBox c;
    private boolean a;
    private boolean b;

    public cd(a a2) {
        this.a = a2;
        this.setLayout(new BorderLayout());
        this.a = a.a();
        this.a.setBorder(new EmptyBorder(9, 9, 9, 14));
        Object object = a2.a("Thread", "Hook DoPrivileged", "Hook GetSystemPackage", "Hook IsInterrupted", "Hook IsThreadAlive", "Hook MonitorWait", "Hook MonitorNotify", "Hook Sleep", "Hook StartThread");
        ((JComboBox)object).setSelectedIndex(au.a(a2.a.e()));
        ((JComboBox)object).addActionListener(new ce((JComboBox)object, a2));
        this.a(a2.a("Attach mode"), (JComponent)object, 1);
        this.a = a2.a("Illegal", "Normal", "Vanilla");
        this.a.addActionListener(new ci(this));
        this.a(a2.a("Naming"), this.a, 1);
        if (a2.a.i()) {
            this.a = a2.a();
            this.a.getDocument().addDocumentListener(new cj(this));
            this.a(a2.a("Class name prefix"), this.a, 1);
            this.b = a2.a();
            this.b.getDocument().addDocumentListener(new ck(this));
            this.a(a2.a("Class name postfix"), this.b, 1);
            this.a = a.a();
            this.a.addActionListener(new cl(this));
            this.a(a2.a("JVMTI getMethod"), this.a, 0);
            this.b = a.a();
            this.b.addActionListener(new cm(this));
            this.a(a2.a("JVMTI getField"), this.b, 0);
            this.c = a.a();
            this.c.addActionListener(new cn(this));
            this.a(a2.a("Find class from bootstrap"), this.c, 0);
            this.d = a.a();
            this.d.addActionListener(new co(this));
            this.a(a2.a("Silent natives (unstable)"), this.d, 0);
            this.b = a2.a("JNI", "JVM_DefineClass", "JVM_DefineClassWithSource", "JVM_DefineClassWithSourceCond");
            this.b.addActionListener(new cp(this));
            this.a(a2.a("Define class function"), this.b, 1);
        }
        this.c = a2.a();
        this.c.getDocument().addDocumentListener(new cf(this));
        this.a(a2.a("Class loader"), this.c, 1);
        object = ed.a.keySet();
        Object[] objectArray = new Object[object.size() + 1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = " ";
        int n = 1;
        Iterator iterator = object.iterator();
        while (iterator.hasNext()) {
            object = (String)iterator.next();
            objectArray2[n++] = object;
        }
        this.c = a2.a(objectArray2);
        this.c.addActionListener(new cg(this));
        this.a(a2.a("GUI keybind"), this.c, 1);
        this.a = new fd(this.a);
        this.a.getVerticalScrollBar().setUnitIncrement(8);
        this.a.getHorizontalScrollBar().setUnitIncrement(8);
        cd cd2 = this;
        cd2.add((Component)cd2.a, "Center");
        this.d = a2.a();
        this.d.getDocument().addDocumentListener(new ch(this));
        this.d.setText(a2.a.f());
        cd cd3 = this;
        cd3.add((Component)cd3.d, "South");
    }

    /*
     * Unable to fully structure code
     */
    public final void a() {
        block50: {
            var1_1 = this.d.getText();
            if (!var1_1.equals(this.a.a.f())) {
                this.a.a.f(var1_1);
            }
            if (this.a) {
                return;
            }
            this.b = true;
            if (this.a != null) {
                var2_2 = var1_1.indexOf("--classprefix=");
                if (var2_2 >= 0) {
                    var3_18 = var1_1.indexOf(" ", var2_2);
                    if (var3_18 < 0) {
                        var3_18 = var1_1.length();
                    }
                    var2_3 = hi.b(var1_1.substring(var2_2 + 14, var3_18));
                    this.a.setText(var2_3);
                } else {
                    this.a.setText("");
                }
            }
            if ((var2_4 = var1_1.indexOf("--naming=")) >= 0) {
                var3_18 = var1_1.indexOf(" ", var2_4);
                if (var3_18 < 0) {
                    var3_18 = var1_1.length();
                }
                if ((var2_5 = hi.b(var1_1.substring(var2_4 + 9, var3_18))).equals("1")) {
                    this.a.setSelectedIndex(1);
                } else if (var2_5.equals("2")) {
                    this.a.setSelectedIndex(2);
                } else {
                    this.a.setSelectedIndex(0);
                }
            }
            if (this.b != null) {
                var2_6 = var1_1.indexOf("--classpostfix=");
                if (var2_6 >= 0) {
                    var3_18 = var1_1.indexOf(" ", var2_6);
                    if (var3_18 < 0) {
                        var3_18 = var1_1.length();
                    }
                    var2_7 = hi.b(var1_1.substring(var2_6 + 15, var3_18));
                    this.b.setText(var2_7);
                } else {
                    this.b.setText("");
                }
            }
            if (this.a != null) {
                var2_8 = var1_1.indexOf("--jvmtigetmethod=");
                if (var2_8 >= 0) {
                    var3_18 = var1_1.indexOf(" ", var2_8);
                    if (var3_18 < 0) {
                        var3_18 = var1_1.length();
                    }
                    this.a.setSelected(var1_1.substring(var2_8 + 17, var3_18).equals("true"));
                } else {
                    this.a.setSelected(false);
                }
            }
            if (this.b != null) {
                var2_9 = var1_1.indexOf("--jvmtigetfield=");
                if (var2_9 >= 0) {
                    var3_18 = var1_1.indexOf(" ", var2_9);
                    if (var3_18 < 0) {
                        var3_18 = var1_1.length();
                    }
                    this.b.setSelected(var1_1.substring(var2_9 + 16, var3_18).equals("true"));
                } else {
                    this.b.setSelected(false);
                }
            }
            if (this.c != null) {
                var2_10 = var1_1.indexOf("--findfrombootstrap=");
                if (var2_10 >= 0) {
                    var3_18 = var1_1.indexOf(" ", var2_10);
                    if (var3_18 < 0) {
                        var3_18 = var1_1.length();
                    }
                    this.c.setSelected(var1_1.substring(var2_10 + 20, var3_18).equals("true"));
                } else {
                    this.c.setSelected(false);
                }
            }
            if (this.d != null) {
                var2_11 = var1_1.indexOf("--silentnatives=");
                if (var2_11 >= 0) {
                    var3_18 = var1_1.indexOf(" ", var2_11);
                    if (var3_18 < 0) {
                        var3_18 = var1_1.length();
                    }
                    this.d.setSelected(var1_1.substring(var2_11 + 16, var3_18).equals("true"));
                } else {
                    this.d.setSelected(false);
                }
            }
            if (this.b != null) {
                var2_12 = var1_1.indexOf("--defineclassfunction=");
                if (var2_12 >= 0) {
                    var3_18 = var1_1.indexOf(" ", var2_12);
                    if (var3_18 < 0) {
                        var3_18 = var1_1.length();
                    }
                    if ((var2_13 = var1_1.substring(var2_12 + 22, var3_18)).equals("JVM_DefineClass")) {
                        this.b.setSelectedIndex(1);
                    } else if (var2_13.equals("JVM_DefineClassWithSource")) {
                        this.b.setSelectedIndex(2);
                    } else if (var2_13.equals("JVM_DefineClassWithSourceCond")) {
                        this.b.setSelectedIndex(3);
                    } else {
                        this.b.setSelectedIndex(0);
                    }
                } else {
                    this.b.setSelectedIndex(0);
                }
            }
            if (this.c == null) break block50;
            var2_14 = var1_1.indexOf("--clickguikey=");
            if (var2_14 < 0) ** GOTO lbl-1000
            var3_18 = var1_1.indexOf(" ", var2_14);
            if (var3_18 < 0) {
                var3_18 = var1_1.length();
            }
            if (ed.a(var2_15 = var1_1.substring(var2_14 + 14, var3_18)) != null) {
                var3_18 = 0;
                while (var3_18 < this.c.getItemCount()) {
                    if (this.c.getItemAt(var3_18).hashCode() == var2_15.hashCode() && this.c.getItemAt(var3_18).equals(var2_15)) {
                        this.c.setSelectedIndex(var3_18);
                        break;
                    }
                    ++var3_18;
                }
            } else lbl-1000:
            // 2 sources

            {
                this.c.setSelectedIndex(0);
            }
        }
        if ((var2_16 = var1_1.indexOf("--classloader=")) >= 0) {
            var3_18 = var1_1.indexOf(" ", var2_16);
            if (var3_18 < 0) {
                var3_18 = var1_1.length();
            }
            var2_17 = hi.b(var1_1.substring(var2_16 + 14, var3_18));
            this.c.setText(var2_17);
        } else {
            this.c.setText("");
        }
        this.b = false;
    }

    public final void a(String string, String string2) {
        if (this.b) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.d.getText());
        int n = stringBuilder.indexOf(string);
        if (n < 0) {
            if (string2.length() > 0) {
                stringBuilder.append(' ');
                stringBuilder.append(string);
                stringBuilder.append(string2);
            }
        } else {
            int n2 = stringBuilder.indexOf(" ", n);
            if (n2 < 0) {
                n2 = stringBuilder.length();
            }
            if (string2.length() > 0) {
                stringBuilder.delete(n + string.length(), n2);
                stringBuilder.insert(n + string.length(), string2);
            } else {
                if (n > 0) {
                    --n;
                }
                stringBuilder.delete(n, n2);
            }
        }
        this.a = true;
        if (stringBuilder.length() == 0) {
            this.d.setText("");
        } else {
            this.d.setText(stringBuilder.substring(0, stringBuilder.length()).trim());
        }
        this.a = false;
    }

    private void a(JComponent jComponent, JComponent jComponent2, int n) {
        JPanel jPanel = cd.a();
        jPanel.add(jComponent);
        jPanel.add(jComponent2);
        this.a.add(jPanel);
        this.a.add(Box.createVerticalStrut(n));
    }

    private static JPanel a() {
        JPanel jPanel = a.a(new GridLayout(1, 2, 2, 0));
        jPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        jPanel.setMinimumSize(new Dimension(Integer.MAX_VALUE, 35));
        jPanel.setPreferredSize(new Dimension(119, 35));
        return jPanel;
    }
}
