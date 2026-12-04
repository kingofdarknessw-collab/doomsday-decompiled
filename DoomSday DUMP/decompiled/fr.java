import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/*
 * Duplicate member names detected
 */
public final class fr
extends JPanel {
    final dy a;
    final dy b;
    final cd a;
    public final eg a;

    public fr(a a2) {
        this.setBackground(new Color(45, 45, 46));
        this.setLayout(new BorderLayout());
        JComponent jComponent = new JButton();
        Object object = b.a("iVBORw0KGgoAAAANSUhEUgAAACAAAAAgEAQAAACJ4248AAAABGdBTUEAALGPC/xhBQAAACBjSFJNAAB6JgAAgIQAAPoAAACA6AAAdTAAAOpgAAA6mAAAF3CculE8AAAAAmJLR0QAAKqNIzIAAAAJcEhZcwAAAGAAAABgAPBrQs8AAAAHdElNRQflChAKLiczblY+AAAAu0lEQVRYw+2WOQ6DMBBFx+nhBO5oEMsd6IGLwA2h4QZItFD6DCzN/BRREmUpUkSeKJrXuHxvxi5MpCgfAg5DIEmE5NYC8wwwA0XhX87LAgDAugJpKjA5AOw7UJYqV7nKv40BW0s0DGSiiIiZ0DRk+t7P5M4ZYJqI8tzXxI8B43gSEV8xzK9XQG1L1HV+NuDc5Xx+hFxV3rehEe8jjuNHIupaI2Qjbl+ybQNnmeAmBD6l94ggAOJYRK78NWd0F0dRBt8ouwAAACV0RVh0ZGF0ZTpjcmVhdGUAMjAyMS0xMC0xNlQxMDo0NjozOSswMDowMJE7O1AAAAAldEVYdGRhdGU6bW9kaWZ5ADIwMjEtMTAtMTZUMTA6NDY6MzkrMDA6MDDgZoPsAAAAAElFTkSuQmCC");
        Object object2 = b.a("iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAAJcEhZcwAADsMAAA7DAcdvqGQAAAEaSURBVFhH7ZYxDoIwFIZbFhISBi5hTGDgIDqq8QYODp5EBxPPYNRNb8CqA4GglyCQsIN95MVErODQPhe+pf1Z/o+0vMB6en4lSZJhFEVLjMowcG0ljuNRmqb3PM+3YRju8LESOgWgPMuyM0ZmGMYDt0rguEppltu2vfd9f45RCV8FKMoBqQBVOfAhQFkOvAlQlwMvgX+UA7XAv8oB3iy3LOtqmuYGo1Zc1z3xIAgqzORwzqufRrFOZEdwE0ewxqiV+ghgI7mEB3EJZxi10vYZkkh0DSLtEm8CALXEhwAgkTgKiSlGpUgFACqJrwIAhUTrIPI87+I4zhgjK4piIn5MVxiV0DkJmxJlWQ5wS4v4LR+It19g7OlRBGNPjs+yI8530YMAAAAASUVORK5CYII=");
        Object object3 = b.a("iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAAJcEhZcwAADsMAAA7DAcdvqGQAAAEdSURBVFhH7ZY/boMwFIftCAHiBiBYUQ+Tjm2UG3To0JO0Q6ScIWqypcdo53Zg5M8JADG5fugpEmAgg/1Y+Bb7x/L7kM0TbGXlXoqieMiy7BWjNja4TpLn+bYsy9+6rg9pmh7xsRZmBaC8qqorRsY5/8OtFjiuSvrlruuewjDcY9TCqABFOaAUoCoHBgKU5UBHgLocuAksUQ60AkuVA7xfbtv2t2VZHxiN4vv+hSdJIjAvgbhrFJtEdQQ/8gjeMRqlPQLYKC7hp7yEO4xGmfoMSSTmBpFxiY4AQC0xEAD6Eo7jnKMoesaoFaUAQCUxKgBQSEwOoiAIvjzPe8TImqZ5kj+mbxi1MDsJ+xJCiBi3tMjf8li+/QvGlRVNMPYPHiiz1iipuGUAAAAASUVORK5CYII=");
        object = new ImageIcon((byte[])object);
        object2 = new ImageIcon((byte[])object2);
        object3 = new ImageIcon((byte[])object3);
        ((AbstractButton)jComponent).setIcon((Icon)object);
        jComponent.addMouseListener(new fs((JButton)jComponent, (ImageIcon)object3, (ImageIcon)object2, (ImageIcon)object));
        jComponent.setBorder(new EmptyBorder(5, 5, 5, 5));
        ((AbstractButton)jComponent).setContentAreaFilled(false);
        jComponent.setFocusable(false);
        ((AbstractButton)jComponent).addActionListener(new ft(a2));
        JPanel jPanel = new JPanel(new BorderLayout());
        object = jPanel;
        jPanel.add((Component)jComponent, "West");
        ((JComponent)object).setBackground(new Color(29, 29, 31));
        jComponent = new JPanel(new GridLayout(1, 2));
        jComponent.setBackground(new Color(29, 29, 31));
        ((Container)object).add(jComponent);
        this.a = new dy();
        this.a.b = new Color(29, 29, 31);
        this.a.a = new Color(29, 29, 31);
        this.a.setBorder(BorderFactory.createEmptyBorder());
        this.a.f = new Color(90, 90, 90);
        this.a.g = new Color(100, 100, 100);
        this.a.h = Color.WHITE;
        this.a.j = new Color(130, 130, 130);
        this.a.setText("Inject settings");
        this.a.setFont(new Font(a2.a.getName(), 0, (int)((double)a2.a.getSize() * 1.4)));
        this.a.a = 0;
        this.a.addActionListener(new fu(this));
        jComponent.add(this.a);
        this.b = new dy();
        this.b.b = new Color(29, 29, 31);
        this.b.a = new Color(29, 29, 31);
        this.b.setBorder(BorderFactory.createEmptyBorder());
        this.b.f = new Color(90, 90, 90);
        this.b.g = new Color(100, 100, 100);
        this.b.h = Color.WHITE;
        this.b.j = new Color(130, 130, 130);
        this.b.setFont(new Font(a2.a.getName(), 0, (int)((double)a2.a.getSize() * 1.4)));
        this.b.a = 0;
        this.b.setText("Loader settings");
        this.b.setBackground(Color.white);
        this.b.addActionListener(new fv(this));
        jComponent.add(this.b);
        this.a.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, new Color(0, 100, 255)));
        this.b.setBorder(BorderFactory.createEmptyBorder());
        this.add((Component)object, "North");
        this.a = new cd(a2);
        a.a(this.a);
        fr fr2 = this;
        fr2.add((Component)fr2.a, "Center");
        this.a = new eg(a2);
        a.a(this.a);
    }
}
