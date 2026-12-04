import javax.swing.JFormattedTextField;

final class an
extends JFormattedTextField {
    an(JFormattedTextField.AbstractFormatter abstractFormatter) {
        super(abstractFormatter);
    }

    public final void setCaretPosition(int n) {
        an an2 = this;
        super.setCaretPosition(an2.getText().length());
    }
}
