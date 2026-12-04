import javax.swing.JTextField;
import javax.swing.RowFilter;

final class aj
extends RowFilter {
    private final /* synthetic */ JTextField a;

    aj(JTextField jTextField) {
        this.a = jTextField;
    }

    public final boolean include(RowFilter.Entry object) {
        if (this.a.getText().isEmpty()) {
            return true;
        }
        String string = ((RowFilter.Entry)object).getValue(2).toString();
        String string2 = ((String)((RowFilter.Entry)object).getValue(3)).toLowerCase();
        object = ((String)((RowFilter.Entry)object).getValue(4)).toLowerCase();
        String[] stringArray = this.a.getText().toLowerCase().split(" ");
        int n = 0;
        while (n < stringArray.length) {
            String string3 = stringArray[n];
            if (!(string.contains(string3) || string2.contains(string3) || ((String)object).contains(string3))) {
                return false;
            }
            ++n;
        }
        return true;
    }
}
