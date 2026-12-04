import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.font.TextAttribute;
import java.text.AttributedCharacterIterator;
import java.util.HashMap;
import java.util.Map;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/*
 * Duplicate member names detected
 */
public final class gp
extends JPanel {
    protected a a;
    JPanel a;
    gb a;
    fd a;
    public static boolean a;
    private HashMap a = new HashMap();
    private boolean b;

    static {
        try {
            a = Double.parseDouble(System.getProperty("java.class.version")) <= 50.0;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            a = System.getProperty("java.version").startsWith("1.6");
        }
    }

    public gp(a a2) {
        this.a = a2;
        this.setLayout(new BorderLayout());
        a.a(this);
        this.a = new gb();
        this.a.start();
        JPanel jPanel = a.a(new BorderLayout());
        JComponent jComponent = a.b();
        jPanel.add((Component)jComponent, "West");
        jComponent = new dy();
        jComponent.setPreferredSize(new Dimension(180, 35));
        ((AbstractButton)jComponent).setText("Check updates");
        jComponent.setFont(a2.a);
        ((dy)jComponent).a = a.a;
        ((dy)jComponent).b = a.a;
        jComponent.setBorder(BorderFactory.createEmptyBorder());
        ((dy)jComponent).d = a.a;
        ((dy)jComponent).e = a.a;
        ((dy)jComponent).f = a.c;
        ((dy)jComponent).g = a.c;
        ((dy)jComponent).h = Color.WHITE;
        ((dy)jComponent).j = a.b;
        jComponent.setFont(new Font(a2.a.getName(), 0, 24));
        jComponent.setBorder(new fq(4, Color.orange));
        ((AbstractButton)jComponent).addActionListener(new gq((dy)jComponent));
        jPanel.setBorder(new EmptyBorder(8, 8, 8, 8));
        jPanel.add((Component)jComponent, "East");
        jComponent = a.a();
        ((AbstractButton)jComponent).setText("Automatically check for updates");
        jComponent.setFont(a2.a);
        jComponent.setFocusable(false);
        jComponent.setForeground(a2.g);
        ((AbstractButton)jComponent).setSelected(a2.a.b());
        ((AbstractButton)jComponent).addActionListener(new gs(a2, (JCheckBox)jComponent));
        jPanel.add((Component)jComponent, "West");
        this.add((Component)jPanel, "North");
        this.a = a.b();
        this.a.setLayout(new BoxLayout(this.a, 1));
        this.a = new fd(this.a);
        this.a.getVerticalScrollBar().setUnitIncrement(8);
        this.a.setBackground(new Color(45, 45, 46));
        new gt(this).start();
        this.a.getViewport().setBackground(new Color(45, 45, 46));
        gp gp2 = this;
        gp2.add((Component)gp2.a, "Center");
        gi.d.add(new gv(this));
        gi.c.add(new gy(this));
        gi.b.add(new ha(this));
        gi.a.add(new hc(this));
    }

    public final void a(gg gg2, int n) {
        Font font;
        Object object;
        JLabel jLabel;
        JLabel jLabel2 = this.a.a(gg2.b);
        jLabel2.setHorizontalAlignment(0);
        Object object2 = Integer.toString(gg2.a() / 1024);
        object2 = this.a.a(String.valueOf(object2) + " KB");
        ((JLabel)object2).setHorizontalAlignment(0);
        if (gg2.a != null) {
            jLabel = this.a.a("Delete");
            jLabel.setForeground(new Color(255, 120, 104));
        } else if (gg2.a != null) {
            jLabel = this.a.a("Delete");
            jLabel.setForeground(new Color(255, 120, 104));
        } else {
            jLabel = this.a.a("Download");
            jLabel.setForeground(new Color(124, 180, 255));
        }
        Font font2 = jLabel.getFont();
        if (!a) {
            object = jLabel.getFont().getAttributes();
            object.put((TextAttribute)TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
            font = new Font((Map<? extends AttributedCharacterIterator.Attribute, ?>)object);
        } else {
            font = font2;
        }
        jLabel.setHorizontalAlignment(0);
        object = this;
        JPanel jPanel = a.a(new GridLayout(1, 3, 2, 0));
        boolean bl = ((gp)object).b = !((gp)object).b;
        if (((gp)object).b) {
            jPanel.setBackground(new Color(55, 55, 57));
        } else {
            jPanel.setBackground(new Color(49, 49, 51));
        }
        jPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        jPanel.setMinimumSize(new Dimension(Integer.MAX_VALUE, 35));
        jPanel.setPreferredSize(new Dimension(119, 35));
        object = jPanel;
        jPanel = a.a(new BorderLayout());
        jPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        jPanel.setBorder(null);
        Object object3 = new JPanel();
        ((JComponent)object3).setPreferredSize(new Dimension(0, 0));
        ((JComponent)object3).setBackground(Color.green);
        jPanel.add((Component)object3, "West");
        object3 = new hg(gg2, (JPanel)object, (JLabel)object2, jLabel, jPanel, (JPanel)object3);
        ((Container)object).add(jLabel2);
        ((Container)object).add((Component)object2);
        ((Container)object).add(jLabel);
        this.a.add((Component)object, n << 1);
        this.a.add((Component)jPanel, (n << 1) + 1);
        this.a.put(gg2.b, object3);
        jLabel.addMouseListener(new he(this, jLabel, gg2, (hg)object3, font2, font));
    }

    static /* synthetic */ HashMap a(gp gp2) {
        return gp2.a;
    }
}
