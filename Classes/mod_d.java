import net.java.l;
import net.java.n;

public class mod_d
extends BaseMod {
    public mod_d() {
        n.a();
        Object[] objectArray = new Object[6];
        objectArray[2] = 5;
        objectArray[5] = n.a.trim();
        l.a(objectArray);
    }

    public String getVersion() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('1');
        stringBuilder.append('.');
        stringBuilder.append('0');
        return stringBuilder.toString();
    }

    public void load() {
    }
}
