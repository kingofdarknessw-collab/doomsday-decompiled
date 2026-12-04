import javax.swing.JFormattedTextField;

final class eo
extends JFormattedTextField {
    eo(JFormattedTextField.AbstractFormatter abstractFormatter) {
        super(abstractFormatter);
    }

    public final void setCaretPosition(int n) {
        eo eo2 = this;
        super.setCaretPosition(eo2.getText().length());
    }
}
