package net.java;

import java.util.List;
import net.java.l;
import net.java.n;
import net.labymod.api.LabyModAddon;

public class r
extends LabyModAddon {
    private static boolean a;

    public void onEnable() {
        if (a) {
            return;
        }
        n.a();
        Object[] objectArray = new Object[6];
        objectArray[2] = 5;
        objectArray[5] = n.a.trim();
        l.a(objectArray);
        a = true;
    }

    public void loadConfig() {
    }

    protected void fillSettings(List list) {
    }
}
