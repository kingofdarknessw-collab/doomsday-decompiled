package net.java;

import net.java.l;
import net.java.n;
import net.java.t;
import net.labymod.api.addon.LabyAddon;
import net.labymod.api.models.addon.annotation.AddonMain;

@AddonMain
public class s
extends LabyAddon {
    private static boolean a;

    protected void enable() {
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

    protected Class configurationClass() {
        return t.class;
    }
}
