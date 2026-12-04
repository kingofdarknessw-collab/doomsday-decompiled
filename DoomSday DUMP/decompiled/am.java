import java.text.NumberFormat;
import javax.swing.text.NumberFormatter;

final class am
extends NumberFormatter {
    am(NumberFormat numberFormat) {
        super(numberFormat);
    }

    public final Object stringToValue(String string) {
        if (string.isEmpty()) {
            return null;
        }
        return super.stringToValue(string);
    }
}
