import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public abstract class ga
implements DocumentListener {
    public final void changedUpdate(DocumentEvent documentEvent) {
        this.a();
    }

    public final void removeUpdate(DocumentEvent documentEvent) {
        this.a();
    }

    public final void insertUpdate(DocumentEvent documentEvent) {
        this.a();
    }

    public abstract void a();
}
