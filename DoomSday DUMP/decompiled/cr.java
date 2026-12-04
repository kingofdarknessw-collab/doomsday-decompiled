import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.font.TextAttribute;
import java.text.AttributedCharacterIterator;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

/*
 * Duplicate member names detected
 */
public final class cr
extends JPanel {
    final a a;
    private JPanel b;
    public final dy a;
    final JLabel a;
    final JPanel a;
    private JPanel c;

    public cr(a container) {
        Object object;
        this.a = container;
        this.setBackground(new Color(45, 45, 46));
        this.b = a.b();
        this.b.setLayout(new BoxLayout(this.b, 1));
        this.setLayout(new BorderLayout());
        this.a = new dy();
        this.a.setPreferredSize(new Dimension(300, 115));
        this.a.setText("Inject");
        this.a.setFont(new Font(container.a.getName(), 1, container.a.getSize() << 1));
        this.a.a = new Color(0, 100, 255);
        this.a.b = new Color(0, 100, 255);
        this.a.setBorder(BorderFactory.createEmptyBorder());
        this.a.d = new Color(66, 91, 129);
        this.a.e = new Color(66, 91, 129);
        this.a.f = new Color(71, 145, 255);
        this.a.g = new Color(71, 145, 255);
        this.a.h = Color.WHITE;
        this.a.j = new Color(91, 165, 255);
        this.a.a = 16;
        this.a.addActionListener(new bp(this));
        this.a.setEnabled(false);
        this.c = a.a(new BorderLayout());
        JComponent jComponent = a.b();
        this.a = container.a("Minecraft processes not found");
        jComponent.add(this.a);
        this.c.add((Component)jComponent, "North");
        this.a = a.a();
        jComponent = new fd(this.a);
        ((JScrollPane)jComponent).getVerticalScrollBar().setUnitIncrement(8);
        this.c.add((Component)jComponent, "Center");
        jComponent = a.b();
        jComponent.add(this.a);
        this.c.add((Component)jComponent, "South");
        this.c.setMaximumSize(new Dimension(320, 300));
        this.b.add(this.c);
        jComponent = a.b();
        jComponent.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        jComponent.setMinimumSize(new Dimension(Integer.MAX_VALUE, 30));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('O');
        stringBuilder.append('f');
        stringBuilder.append('f');
        stringBuilder.append('i');
        stringBuilder.append('c');
        stringBuilder.append('i');
        stringBuilder.append('a');
        stringBuilder.append('l');
        stringBuilder.append(' ');
        stringBuilder.append('s');
        stringBuilder.append('i');
        stringBuilder.append('t');
        stringBuilder.append('e');
        stringBuilder.append(':');
        jComponent.add(container.a(stringBuilder.toString()));
        stringBuilder.delete(0, stringBuilder.length());
        stringBuilder.append('d');
        stringBuilder.append('o');
        stringBuilder.append('o');
        stringBuilder.append('m');
        stringBuilder.append('s');
        stringBuilder.append('d');
        stringBuilder.append('a');
        stringBuilder.append('y');
        stringBuilder.append('c');
        stringBuilder.append('l');
        stringBuilder.append('i');
        stringBuilder.append('e');
        stringBuilder.append('n');
        stringBuilder.append('t');
        stringBuilder.append('.');
        stringBuilder.append('c');
        stringBuilder.append('o');
        stringBuilder.append('m');
        JLabel jLabel = container.a(stringBuilder.toString());
        jLabel.setForeground(new Color(124, 180, 255));
        Font font = jLabel.getFont();
        if (!gp.a) {
            object = jLabel.getFont().getAttributes();
            object.put((TextAttribute)TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
            object = new Font((Map<? extends AttributedCharacterIterator.Attribute, ?>)object);
        } else {
            object = font;
        }
        jLabel.addMouseListener(new cs(stringBuilder, font, (Font)object, jLabel));
        jComponent.add((Component)jLabel, "South");
        object = a.b();
        ((JComponent)object).setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        this.b.add((Component)object);
        this.b.add(jComponent);
        cr cr2 = this;
        cr2.add((Component)cr2.b, "Center");
        jComponent = a.b();
        jComponent.setLayout(new BorderLayout());
        jComponent.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 10));
        container = container.a("v2.11");
        jComponent.add((Component)container, "East");
        this.add((Component)jComponent, "South");
    }
}
