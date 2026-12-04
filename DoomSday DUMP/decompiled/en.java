import java.text.NumberFormat;
import javax.swing.text.NumberFormatter;

final class en
extends NumberFormatter {
    en(NumberFormat numberFormat) {
        super(numberFormat);
    }

    public final Object stringToValue(String string) {
        if (string.isEmpty()) {
            return null;
        }
        return super.stringToValue(string);
    }
}
