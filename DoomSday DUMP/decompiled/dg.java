import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultComboBoxModel;

final class dg
implements ActionListener {
    private /* synthetic */ cw a;

    dg(cw cw2) {
        this.a = cw2;
    }

    public final void actionPerformed(ActionEvent object) {
        object = (dn)this.a.a.getSelectedItem();
        Object[] objectArray = this.a.a();
        if (objectArray == null) {
            this.a.a.setModel(new DefaultComboBoxModel<Object>(hi.a(new dn[0])));
        } else {
            this.a.a.setModel(new DefaultComboBoxModel<Object>(hi.a(objectArray)));
            int n = 0;
            while (n < this.a.a.getItemCount()) {
                dn dn2 = (dn)this.a.a.getItemAt(n);
                if (object != null && dn2.a.equals(((dn)object).a)) {
                    this.a.a.setSelectedIndex(n);
                    break;
                }
                ++n;
            }
        }
        this.a.a();
    }
}
