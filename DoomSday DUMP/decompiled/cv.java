import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import javax.swing.DefaultComboBoxModel;

/*
 * Duplicate member names detected
 */
public final class cv
implements ActionListener {
    private static Charset a = Charset.forName("UTF-8");
    private cw a;
    private static byte[] a;
    private static byte[] b;
    private static byte[] c;
    private static byte[] d;

    static {
        byte[] byArray = new byte[4];
        byArray[0] = -91;
        byArray[1] = 22;
        byArray[2] = -60;
        b = byArray;
        byte[] byArray2 = new byte[16];
        byArray2[0] = 42;
        byArray2[1] = 3;
        byArray2[2] = -80;
        byArray2[3] = -64;
        byArray2[5] = 2;
        byArray2[7] = -48;
        byArray2[12] = 20;
        byArray2[13] = 44;
        byArray2[14] = -32;
        byArray2[15] = 1;
        c = byArray2;
    }

    public cv(cw cw2) {
        this.a = cw2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void actionPerformed(ActionEvent object) {
        try {
            Object object2;
            block91: {
                Object object3;
                Object object4;
                Object object5;
                Object object6;
                Object object7;
                Object object8;
                Object object9;
                Object object10;
                Object object11;
                block92: {
                    block90: {
                        if (this.a.a.isSelected()) {
                            object = this;
                            object2 = new File(((cv)object).a.a.a.getText());
                            if (!((File)object2).exists()) {
                                throw new RuntimeException("Launcher not found: ".concat(String.valueOf(object2)));
                            }
                            object11 = new File((File)object2, "mods");
                            if (!((File)object11).exists() && !((File)object11).mkdirs()) {
                                throw new RuntimeException("Error create mods directory");
                            }
                            object2 = ba.a();
                            try {
                                object10 = ((File)object2).getName();
                                if (!((String)object10).endsWith(".jar")) {
                                    object10 = "dd.jar";
                                }
                                hi.a((File)object2, new File((File)object11, (String)object10));
                            }
                            catch (Exception exception) {
                                throw new RuntimeException(exception);
                            }
                        }
                        this.a.a.getSelectedItem();
                        if (this.a.c.getSelectedIndex() != 2) break block90;
                        object = this;
                        object2 = new File(((cv)object).a.a.a.getText());
                        if (!((File)object2).exists()) {
                            throw new RuntimeException("Launcher not found: ".concat(String.valueOf(object2)));
                        }
                        if (((cv)object).a.a.getItemCount() == 0) {
                            throw new RuntimeException("Please download version of minecraft on which you want to install DoomsDay");
                        }
                        if (((cv)object).a.a.getSelectedItem() == null) {
                            throw new RuntimeException("Please select minecraft version");
                        }
                        if (((cv)object).a.d.getSelectedItem() == null) {
                            throw new RuntimeException("Please select doomsday version");
                        }
                        super.a();
                        object11 = ((dn)((cv)object).a.a.getSelectedItem()).a;
                        object11 = new dt((Map)object11);
                        object2 = (dt)((LinkedHashMap)object11).get("arguments");
                        if (object2 == null) break block91;
                        object10 = (dr)((LinkedHashMap)object2).get("jvm");
                        object9 = (dr)((LinkedHashMap)object2).get("game");
                        if (object10 != null) {
                            cv.b((dr)object10);
                        }
                        if (object9 != null) {
                            cv.c((dr)object9);
                        }
                        if (((String)(object8 = super.a())).equals("$default$") || !hi.a((String)object8)) {
                            object8 = ba.d();
                        }
                        if (!((File)(object7 = new File((String)object8))).exists() && !((File)object7).mkdirs()) {
                            throw new RuntimeException("Error create directory: ".concat(String.valueOf(object8)));
                        }
                        object6 = new File((File)object7, "Agent.jar");
                        try {
                            is.a((File)object6);
                        }
                        catch (IOException iOException) {
                            throw new RuntimeException("Error create agent file: " + iOException.getMessage());
                        }
                        object8 = new String(ap.a(((cv)object).a.a.a.a(super.a()).getBytes(a)), a);
                        if (object10 == null) {
                            object10 = new dr();
                            ((HashMap)object11).put("jvm", object10);
                        }
                        object5 = new dt();
                        ((HashMap)object5).put("value", "-javaagent:" + ((File)object6).getAbsolutePath() + "=" + (String)object8);
                        ((ArrayList)object10).add(object5);
                        object6 = new File(((cv)object).a.a.a.getText(), "versions");
                        object8 = new File((File)object6, ((dn)((cv)object).a.a.getSelectedItem()).a);
                        if (((cv)object).a.b.isSelected()) {
                            object4 = cv.a((dt)object11);
                            ((HashMap)object11).put("type", "modified");
                            ((HashMap)object11).put("jar", object4);
                            ((HashMap)object11).put("id", ((cv)object).a.a.getText());
                            object3 = new File((File)object8, String.valueOf(((dn)((cv)object).a.a.getSelectedItem()).a) + ".jar");
                            object6 = new File((File)object6, ((cv)object).a.a.getText());
                            object8 = new File((File)object6, String.valueOf(((cv)object).a.a.getText()) + ".jar");
                            object2 = new File((File)object6, String.valueOf(((cv)object).a.a.getText()) + ".json");
                            if (((File)object2).exists()) {
                                throw new RuntimeException("Instance already exists");
                            }
                            ((File)object6).mkdir();
                            if (((File)object3).exists()) {
                                try {
                                    hi.a((File)object3, (File)object8);
                                }
                                catch (IOException iOException) {
                                    throw new RuntimeException("Error copy minecraft from " + object3 + " to " + object8 + ": " + iOException.getMessage());
                                }
                            }
                            try {
                                object2 = new FileOutputStream((File)object2);
                                ((FileOutputStream)object2).write(dt.a((Map)object11).getBytes(a));
                                ((FileOutputStream)object2).close();
                            }
                            catch (Exception exception) {
                                throw new RuntimeException("Error create json file: " + exception.getMessage());
                            }
                            if (fy.k()) {
                                super.b();
                            }
                            break block91;
                        } else {
                            try {
                                object4 = new File((File)object8, String.valueOf(((dn)((cv)object).a.a.getSelectedItem()).a) + ".json");
                                object3 = new FileOutputStream((File)object4);
                                ((FileOutputStream)object3).write(dt.a((Map)object11).getBytes(a));
                                ((FileOutputStream)object3).close();
                            }
                            catch (Exception exception) {
                                throw new RuntimeException("Error rewrite existing json file: " + exception.getMessage());
                            }
                        }
                        break block91;
                    }
                    if (this.a.c.getSelectedIndex() != 1) break block92;
                    object = this;
                    object2 = new File(((cv)object).a.a.a.getText());
                    if (!((File)object2).exists()) {
                        throw new RuntimeException("Launcher not found: ".concat(String.valueOf(object2)));
                    }
                    if (((cv)object).a.a.getItemCount() == 0) {
                        throw new RuntimeException("Please download version of minecraft on which you want to install DoomsDay");
                    }
                    if (((cv)object).a.a.getSelectedItem() == null) {
                        throw new RuntimeException("Please select minecraft version");
                    }
                    if (((cv)object).a.d.getSelectedItem() == null) {
                        throw new RuntimeException("Please select doomsday version");
                    }
                    super.a();
                    object11 = (dn)((cv)object).a.a.getSelectedItem();
                    object2 = cv.a(((dn)object11).a);
                    object10 = ((dn)((cv)object).a.a.getSelectedItem()).a;
                    object10 = new dt((Map)object10);
                    object9 = (String)((LinkedHashMap)object10).get("mainClass");
                    object6 = (String)((LinkedHashMap)object10).get("minecraftArguments");
                    object8 = ((cv)object).a.a.a.a(super.a());
                    if (!((String)object9).equals("net.minecraft.launchwrapper.Launch")) {
                        object8 = String.valueOf(object8) + " --mainClass=" + (String)object9;
                    }
                    object7 = new String(ap.a(((String)object8).getBytes(a)), a);
                    if (object6 != null) {
                        object6 = cv.a((String)object6);
                        object6 = String.valueOf(object6) + " --tweakClass " + a.c;
                        object6 = String.valueOf(object6) + " --doomsdayargs=" + (String)object7;
                        if (!(((String)object9).equals("net.minecraft.client.Minecraft") || ((String)object9).equals("net.minecraft.client.main.Main") || ((String)object9).equals("net.minecraft.launchwrapper.Launch"))) {
                            object6 = String.valueOf(object6) + "--mainClass " + (String)object9;
                        }
                        ((HashMap)object10).put("minecraftArguments", object6);
                    } else {
                        object8 = (dt)((LinkedHashMap)object10).get("arguments");
                        object5 = (dr)((LinkedHashMap)object8).get("game");
                        if (object5 == null) {
                            object5 = new dr();
                            ((HashMap)object10).put("game", object5);
                        }
                        if ((object6 = (dr)((LinkedHashMap)object8).get("jvm")) != null) {
                            cv.b((dr)object6);
                        }
                        cv.c((dr)object5);
                        if (((ArrayList)object5).size() > 0 && ((ArrayList)object5).get(0) instanceof dt) {
                            object8 = new dt();
                            ((HashMap)object8).put("value", "--tweakClass");
                            ((ArrayList)object5).add(object8);
                            object4 = new dt();
                            ((HashMap)object4).put("value", a.c);
                            ((ArrayList)object5).add(object4);
                            object3 = new dt();
                            ((HashMap)object3).put("value", "--doomsdayargs=".concat(String.valueOf(object7)));
                            ((ArrayList)object5).add(object3);
                            if (!(((String)object9).equals("net.minecraft.client.Minecraft") || ((String)object9).equals("net.minecraft.client.main.Main") || ((String)object9).equals("net.minecraft.launchwrapper.Launch"))) {
                                object6 = new dt();
                                ((HashMap)object6).put("value", "--mainClass");
                                ((ArrayList)object5).add(object6);
                                object8 = new dt();
                                ((HashMap)object8).put("value", object9);
                                ((ArrayList)object5).add(object8);
                            }
                        } else {
                            ((ArrayList)object5).add("--tweakClass");
                            ((ArrayList)object5).add(a.c);
                            ((ArrayList)object5).add("--doomsdayargs=".concat(String.valueOf(object7)));
                            if (!(((String)object9).equals("net.minecraft.client.Minecraft") || ((String)object9).equals("net.minecraft.client.main.Main") || ((String)object9).equals("net.minecraft.launchwrapper.Launch"))) {
                                ((ArrayList)object5).add("--mainClass");
                                ((ArrayList)object5).add(object9);
                            }
                        }
                    }
                    object8 = (dr)((LinkedHashMap)object10).get("libraries");
                    cv.a((dr)object8);
                    if (!((String)object9).equals("net.minecraft.launchwrapper.Launch")) {
                        ((HashMap)object10).put("mainClass", "net.minecraft.launchwrapper.Launch");
                    }
                    object9 = new dt();
                    object6 = new dt();
                    object7 = new dt();
                    ((HashMap)object7).put("path", "net/minecraft/launchwrapper/1.12/launchwrapper-1.12.jar");
                    ((HashMap)object7).put("sha1", "111e7bea9c968cdb3d06ef4632bf7ff0824d0f36");
                    ((HashMap)object7).put("size", 32999);
                    ((HashMap)object7).put("url", "https://libraries.minecraft.net/net/minecraft/launchwrapper/1.12/launchwrapper-1.12.jar");
                    ((HashMap)object6).put("artifact", object7);
                    ((HashMap)object9).put("downloads", object6);
                    ((HashMap)object9).put("name", "net.minecraft:launchwrapper:1.12");
                    ((ArrayList)object8).add(object9);
                    if (!cv.d((dr)object8)) {
                        object9 = new dt();
                        object6 = new dt();
                        object7 = new dt();
                        ((HashMap)object7).put("path", "org/apache/logging/log4j/log4j-api/2.8.1/log4j-api-2.8.1.jar");
                        ((HashMap)object7).put("sha1", "e801d13612e22cad62a3f4f3fe7fdbe6334a8e72");
                        ((HashMap)object7).put("size", 228859);
                        ((HashMap)object7).put("url", "https://libraries.minecraft.net/org/apache/logging/log4j/log4j-api/2.8.1/log4j-api-2.8.1.jar");
                        ((HashMap)object6).put("artifact", object7);
                        ((HashMap)object9).put("downloads", object6);
                        ((HashMap)object9).put("name", "org.apache.logging.log4j:log4j-api:2.8.1");
                        ((ArrayList)object8).add(object9);
                    }
                    if (!cv.a((dr)object8)) {
                        object9 = new dt();
                        object6 = new dt();
                        object7 = new dt();
                        ((HashMap)object7).put("path", "org/apache/logging/log4j/log4j-core/2.8.1/log4j-core-2.8.1.jar");
                        ((HashMap)object7).put("sha1", "4ac28ff2f1ddf05dae3043a190451e8c46b73c31");
                        ((HashMap)object7).put("size", 1402925);
                        ((HashMap)object7).put("url", "https://libraries.minecraft.net/org/apache/logging/log4j/log4j-core/2.8.1/log4j-core-2.8.1.jar");
                        ((HashMap)object6).put("artifact", object7);
                        ((HashMap)object9).put("downloads", object6);
                        ((HashMap)object9).put("name", "org.apache.logging.log4j:log4j-core:2.8.1");
                        ((ArrayList)object8).add(object9);
                    }
                    if (!cv.c((dr)object8)) {
                        object9 = new dt();
                        object6 = new dt();
                        object7 = new dt();
                        ((HashMap)object7).put("path", "net/sf/jopt-simple/jopt-simple/5.0.3/jopt-simple-5.0.3.jar");
                        ((HashMap)object7).put("sha1", "cdd846cfc4e0f7eefafc02c0f5dce32b9303aa2a");
                        ((HashMap)object7).put("size", 78175);
                        ((HashMap)object7).put("url", "https://libraries.minecraft.net/net/sf/jopt-simple/jopt-simple/5.0.3/jopt-simple-5.0.3.jar");
                        ((HashMap)object6).put("artifact", object7);
                        ((HashMap)object9).put("downloads", object6);
                        ((HashMap)object9).put("name", "net.sf.jopt-simple:jopt-simple:5.0.3");
                        ((ArrayList)object8).add(object9);
                    }
                    if ("pre-1.6".equals(((LinkedHashMap)object10).get("assets")) && !cv.b((dr)object8)) {
                        object9 = new dt();
                        object6 = new dt();
                        object7 = new dt();
                        ((HashMap)object7).put("path", "org/ow2/asm/asm-all/4.1/asm-all-4.1.jar");
                        ((HashMap)object7).put("sha1", "054986e962b88d8660ae4566475658469595ef58");
                        ((HashMap)object7).put("size", 214592);
                        ((HashMap)object7).put("url", "https://libraries.minecraft.net/org/ow2/asm/asm-all/4.1/asm-all-4.1.jar");
                        ((HashMap)object6).put("artifact", object7);
                        ((HashMap)object9).put("downloads", object6);
                        ((HashMap)object9).put("name", "org.ow2.asm:asm-all:4.1");
                        ((ArrayList)object8).add(object9);
                    }
                    try {
                        object5 = cv.b();
                        ((cv)object).a((byte[])object5);
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                    ((ArrayList)object8).add(cv.a(a.a, a.a));
                    ((HashMap)object10).put("type", "modified");
                    ((HashMap)object10).put("jar", object2);
                    object5 = new File(((cv)object).a.a.a.getText(), "versions");
                    object6 = new File((File)object5, ((dn)object11).a);
                    if (((cv)object).a.b.isSelected()) {
                        object8 = ((cv)object).a.a.getText();
                        ((HashMap)object10).put("id", object8);
                        object4 = new File((File)object6, String.valueOf(((dn)object11).a) + ".jar");
                        object3 = new File((File)object5, (String)object8);
                        object6 = new File((File)object3, String.valueOf(object8) + ".jar");
                        object8 = new File((File)object3, String.valueOf(((cv)object).a.a.getText()) + ".json");
                        if (((File)object8).exists()) {
                            throw new RuntimeException("Instance already exists");
                        }
                        ((File)object3).mkdir();
                        if (((File)object4).exists()) {
                            try {
                                hi.a((File)object4, (File)object6);
                            }
                            catch (IOException iOException) {
                                throw new RuntimeException("Error copy minecraft from " + object4 + " to " + object6 + ": " + iOException.getMessage());
                            }
                        }
                        try {
                            object2 = new FileOutputStream((File)object8);
                            ((FileOutputStream)object2).write(dt.a((Map)object10).getBytes(a));
                            ((FileOutputStream)object2).close();
                        }
                        catch (Exception exception) {
                            throw new RuntimeException("Error create json file: " + exception.getMessage());
                        }
                        if (fy.k()) {
                            super.b();
                        }
                        break block91;
                    } else {
                        try {
                            object8 = new File((File)object6, String.valueOf(((dn)((cv)object).a.a.getSelectedItem()).a) + ".json");
                            object4 = new FileOutputStream((File)object8);
                            ((FileOutputStream)object4).write(dt.a((Map)object10).getBytes(a));
                            ((FileOutputStream)object4).close();
                        }
                        catch (Exception exception) {
                            throw new RuntimeException("Error rewrite existing json file: " + exception.getMessage());
                        }
                    }
                }
                object = this;
                object2 = new File(((cv)object).a.a.a.getText());
                if (!((File)object2).exists()) {
                    throw new RuntimeException("Launcher not found: ".concat(String.valueOf(object2)));
                }
                if (((cv)object).a.a.getItemCount() == 0) {
                    throw new RuntimeException("Please download version of minecraft on which you want to install DoomsDay");
                }
                if (((cv)object).a.a.getSelectedItem() == null) {
                    throw new RuntimeException("Please select minecraft version");
                }
                if (((cv)object).a.d.getSelectedItem() == null) {
                    throw new RuntimeException("Please select doomsday version");
                }
                super.a();
                object11 = (dn)((cv)object).a.a.getSelectedItem();
                object2 = cv.a(((dn)object11).a);
                object10 = ((dn)((cv)object).a.a.getSelectedItem()).a;
                object10 = new dt((Map)object10);
                object9 = (String)((LinkedHashMap)object10).get("mainClass");
                object6 = (String)((LinkedHashMap)object10).get("minecraftArguments");
                object8 = ((cv)object).a.a.a.a(super.a());
                object7 = new String(ap.a(((String)object8).getBytes(a)), a);
                if (object6 != null) {
                    if (((String)(object6 = cv.a((String)object6))).length() > 0) {
                        object6 = String.valueOf(object6) + ' ';
                    }
                    object6 = String.valueOf(object6) + "--mainClass " + (String)object9;
                    object6 = String.valueOf(object6) + " --doomsdayargs=" + (String)object7 + " ";
                    ((HashMap)object10).put("minecraftArguments", object6);
                } else {
                    object8 = (dt)((LinkedHashMap)object10).get("arguments");
                    object5 = (dr)((LinkedHashMap)object8).get("game");
                    if (object5 == null) {
                        object5 = new dr();
                        ((HashMap)object10).put("game", object5);
                    }
                    if ((object6 = (dr)((LinkedHashMap)object8).get("jvm")) != null) {
                        cv.b((dr)object6);
                    }
                    cv.c((dr)object5);
                    if (((ArrayList)object5).size() > 0 && ((ArrayList)object5).get(0) instanceof dt) {
                        object8 = new dt();
                        ((HashMap)object8).put("value", "--doomsdayargs=".concat(String.valueOf(object7)));
                        ((ArrayList)object5).add(object8);
                        object4 = new dt();
                        ((HashMap)object4).put("value", "--mainClass");
                        ((ArrayList)object5).add(object4);
                        object3 = new dt();
                        ((HashMap)object3).put("value", object9);
                        ((ArrayList)object5).add(object3);
                    } else {
                        ((ArrayList)object5).add("--doomsdayargs=".concat(String.valueOf(object7)));
                        ((ArrayList)object5).add("--mainClass");
                        ((ArrayList)object5).add(object9);
                    }
                }
                object8 = (dr)((LinkedHashMap)object10).get("libraries");
                ((HashMap)object10).put("mainClass", a.b);
                try {
                    object5 = cv.b();
                    ((cv)object).a((byte[])object5);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                ((ArrayList)object8).add(cv.a(a.a, a.a));
                ((HashMap)object10).put("type", "modified");
                ((HashMap)object10).put("jar", object2);
                object5 = new File(((cv)object).a.a.a.getText(), "versions");
                object6 = new File((File)object5, ((dn)object11).a);
                if (((cv)object).a.b.isSelected()) {
                    object8 = ((cv)object).a.a.getText();
                    ((HashMap)object10).put("id", object8);
                    object4 = new File((File)object6, String.valueOf(((dn)object11).a) + ".jar");
                    object3 = new File((File)object5, (String)object8);
                    object6 = new File((File)object3, String.valueOf(object8) + ".jar");
                    object8 = new File((File)object3, String.valueOf(((cv)object).a.a.getText()) + ".json");
                    if (((File)object8).exists()) {
                        throw new RuntimeException("Instance already exists");
                    }
                    ((File)object3).mkdir();
                    if (((File)object4).exists()) {
                        try {
                            hi.a((File)object4, (File)object6);
                        }
                        catch (IOException iOException) {
                            throw new RuntimeException("Error copy minecraft from " + object4 + " to " + object6 + ": " + iOException.getMessage());
                        }
                    }
                    try {
                        object2 = new FileOutputStream((File)object8);
                        ((FileOutputStream)object2).write(dt.a((Map)object10).getBytes(a));
                        ((FileOutputStream)object2).close();
                    }
                    catch (Exception exception) {
                        throw new RuntimeException("Error create json file: " + exception.getMessage());
                    }
                    if (fy.k()) {
                        super.b();
                    }
                } else {
                    try {
                        object8 = new File((File)object6, String.valueOf(((dn)((cv)object).a.a.getSelectedItem()).a) + ".json");
                        object4 = new FileOutputStream((File)object8);
                        ((FileOutputStream)object4).write(dt.a((Map)object10).getBytes(a));
                        ((FileOutputStream)object4).close();
                    }
                    catch (Exception exception) {
                        throw new RuntimeException("Error rewrite existing json file: " + exception.getMessage());
                    }
                }
            }
            this.a.a.a("Successfully installed", "Install", 4, false);
            object = (dn)this.a.a.getSelectedItem();
            object2 = this.a.a();
            if (object2 == null) {
                this.a.a.setModel(new DefaultComboBoxModel<Object>(hi.a(new dn[0])));
            } else {
                this.a.a.setModel(new DefaultComboBoxModel<Object>(hi.a((Object[])object2)));
                int n = 0;
                while (n < this.a.a.getItemCount()) {
                    if (((dn)this.a.a.getItemAt((int)n)).a.equals(((dn)object).a)) {
                        this.a.a.setSelectedIndex(n);
                        break;
                    }
                    ++n;
                }
            }
            this.a.a();
            return;
        }
        catch (Exception exception) {
            this.a.a.b("Error install: " + exception.getMessage(), "Error");
            exception.printStackTrace();
            return;
        }
    }

    private String a() {
        if (this.a.b.getSelectedIndex() == 0) {
            return "$default$";
        }
        return this.a.b.a.getText();
    }

    private static String a(dt object) {
        Object object2 = (String)((LinkedHashMap)object).get("id");
        String string = (String)((LinkedHashMap)object).get("jar");
        if (string != null) {
            object2 = string;
        }
        if ((object = (String)((LinkedHashMap)object).get("inheritsFrom")) != null) {
            object2 = object;
        }
        return object2;
    }

    private void a() {
        Object object = new File(this.a.b.a.getText());
        if (!((File)object).exists() && !((File)object).mkdirs()) {
            throw new RuntimeException("Error create update folder: ".concat(String.valueOf(object)));
        }
        if (((File)object).isFile()) {
            throw new RuntimeException("Update folder is file: " + object + ", please remove");
        }
        gg gg2 = null;
        Object object2 = this.a.d.getSelectedItem();
        if (object2 instanceof gg) {
            gg2 = (gg)object2;
        } else if (object2 instanceof gh) {
            gg2 = ((gh)object2).a;
        }
        if (!gg2.d()) {
            try {
                gi.a(gg2, (File)object);
            }
            catch (Exception exception) {
                gg2.a = -1.0;
                throw new RuntimeException(exception);
            }
        }
        try {
            object2 = gi.c(gg2);
        }
        catch (Exception exception) {
            throw new RuntimeException("Error read update " + gg2 + " " + exception.getClass() + " " + exception.getMessage());
        }
        try {
            object = new FileOutputStream(new File((File)object, gg2.a));
            ((FileOutputStream)object).write((byte[])object2);
            ((FileOutputStream)object).close();
            return;
        }
        catch (Exception exception) {
            throw new RuntimeException("Error write update " + gg2 + " " + exception.getClass() + " " + exception.getMessage());
        }
    }

    private void b() {
        File file = new File(ba.b(), "launcher_profiles.json");
        try {
            dt dt2 = (dt)new du().a(new String(hi.a(file), hi.a), null);
            dt dt3 = (dt)dt2.get("profiles");
            if (dt3 == null) {
                dt3 = new dt();
                dt2.put("profiles", dt3);
            }
            dt dt4 = new dt();
            dt4.put("lastVersionId", this.a.a.getText());
            dt4.put("logConfigIsXML", Boolean.FALSE);
            dt4.put("name", "dd");
            dt3.put(UUID.randomUUID().toString(), dt4);
            hi.a(file, dt.a(dt2).getBytes(hi.a));
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    private void a(byte[] byArray) {
        Object object = new File(this.a.a.a.getText(), "libraries");
        object = new File((File)object, "com");
        object = new File((File)object, "doomsday");
        object = new File((File)object, "tweaker");
        object = new File((File)object, "2.11");
        ((File)object).mkdirs();
        object = new File((File)object, "tweaker-2.11.jar");
        try {
            object = new FileOutputStream((File)object);
            ((FileOutputStream)object).write(byArray);
            ((FileOutputStream)object).close();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    private static boolean a(dr dr2) {
        int n = 0;
        while (n < dr2.size()) {
            Object object;
            if (dr2.get(n) instanceof dt && (object = ((dt)dr2.get(n)).get("name")) != null && object instanceof String && ((String)(object = (String)object)).contains("org.apache") && ((String)object).contains("log4j-core")) {
                return true;
            }
            ++n;
        }
        return false;
    }

    private static void a(dr dr2) {
        int n = dr2.size() - 1;
        while (n >= 0) {
            Object v;
            if (dr2.get(n) instanceof dt && (v = ((dt)dr2.get(n)).get("name")) != null && v instanceof String && ((String)v).startsWith("net.minecraft:launchwrapper")) {
                dr2.remove(n);
            }
            --n;
        }
    }

    private static boolean b(dr dr2) {
        int n = 0;
        while (n < dr2.size()) {
            Object v;
            if (dr2.get(n) instanceof dt && (v = ((dt)dr2.get(n)).get("name")) != null && v instanceof String && ((String)v).contains("org.ow2")) {
                return true;
            }
            ++n;
        }
        return false;
    }

    private static boolean c(dr dr2) {
        int n = 0;
        while (n < dr2.size()) {
            Object v;
            if (dr2.get(n) instanceof dt && (v = ((dt)dr2.get(n)).get("name")) != null && v instanceof String && ((String)v).contains("jopt-simple")) {
                return true;
            }
            ++n;
        }
        return false;
    }

    private static boolean d(dr dr2) {
        int n = 0;
        while (n < dr2.size()) {
            Object object;
            if (dr2.get(n) instanceof dt && (object = ((dt)dr2.get(n)).get("name")) != null && object instanceof String && ((String)(object = (String)object)).contains("org.apache") && ((String)object).contains("log4j-api")) {
                return true;
            }
            ++n;
        }
        return false;
    }

    private static boolean a(dr cloneable, int n, String ... stringArray) {
        if ((cloneable = ((ArrayList)cloneable).get(n)) instanceof String) {
            if (stringArray.length == 1) {
                if (stringArray[0] == null) {
                    return true;
                }
                return stringArray[0].equals(cloneable);
            }
        } else if (cloneable instanceof dt) {
            Object object = ((LinkedHashMap)(cloneable = (dt)cloneable)).get("values");
            if (object != null) {
                if (object instanceof String) {
                    if (stringArray.length == 1) {
                        if (stringArray[0] == null) {
                            return true;
                        }
                        return stringArray[0].equals(object);
                    }
                } else if (object instanceof dr && ((ArrayList)(object = (dr)object)).size() == stringArray.length) {
                    int n2 = 0;
                    while (n2 < stringArray.length) {
                        if (stringArray[n2] != null && !stringArray[n2].equals(((ArrayList)object).get(n2))) {
                            return false;
                        }
                        ++n2;
                    }
                    return true;
                }
            }
            if ((object = ((LinkedHashMap)cloneable).get("value")) != null) {
                if (object instanceof String) {
                    if (stringArray.length == 1) {
                        if (stringArray[0] == null) {
                            return true;
                        }
                        return stringArray[0].equals(object);
                    }
                } else if (object instanceof dr && ((ArrayList)(object = (dr)object)).size() == stringArray.length) {
                    int n3 = 0;
                    while (n3 < stringArray.length) {
                        if (stringArray[n3] != null && !stringArray[n3].equals(((ArrayList)object).get(n3))) {
                            return false;
                        }
                        ++n3;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean a(dr cloneable, int n, String string) {
        if ((cloneable = ((ArrayList)cloneable).get(n)) instanceof String) {
            return cloneable.toString().startsWith(string);
        }
        if (cloneable instanceof dt) {
            Object object = ((LinkedHashMap)(cloneable = (dt)cloneable)).get("values");
            if (object != null && object instanceof dr && ((ArrayList)(object = (dr)object)).size() > 0 && (object = ((ArrayList)object).get(0)) instanceof String && object.toString().startsWith(string)) {
                return true;
            }
            object = ((LinkedHashMap)cloneable).get("value");
            if (object != null && object instanceof String) {
                return object.toString().startsWith(string);
            }
        }
        return false;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static void b(dr var0) {
        var1_1 = var0.size() - 1;
        while (var1_1 >= 0) {
            block8: {
                block10: {
                    block9: {
                        if (!cv.a(var0, var1_1, "-javaagent:")) break block8;
                        var2_2 /* !! */  = var0.get(var1_1);
                        if (!(var2_2 /* !! */  instanceof String)) break block9;
                        v0 = var2_2 /* !! */ .toString();
                        break block10;
                    }
                    if (!(var2_2 /* !! */  instanceof dt)) ** GOTO lbl-1000
                    var3_3 /* !! */  = (var2_2 /* !! */  = (dt)var2_2 /* !! */ ).get("values");
                    if (var3_3 /* !! */  != null && var3_3 /* !! */  instanceof dr && (var3_3 /* !! */  = (dr)var3_3 /* !! */ ).size() > 0 && (var3_3 /* !! */  = var3_3 /* !! */ .get(0)) instanceof String) {
                        v0 = var3_3 /* !! */ .toString();
                    } else {
                        var3_3 /* !! */  = var2_2 /* !! */ .get("value");
                        if (var3_3 /* !! */  != null && var3_3 /* !! */  instanceof String) {
                            v0 = var3_3 /* !! */ .toString();
                        } else lbl-1000:
                        // 2 sources

                        {
                            v0 = null;
                        }
                    }
                }
                var2_2 /* !! */  = v0;
                try {
                    v1 = var2_2 /* !! */ ;
                    var2_2 /* !! */  = (E)b.a(v1.substring(v1.indexOf(61) + 1));
                    if (new String((byte[])var2_2 /* !! */ , cv.a).toLowerCase().contains("doomsday")) {
                        var0.remove(var1_1);
                    }
                }
                catch (Exception v2) {
                    v2.printStackTrace();
                }
            }
            --var1_1;
        }
    }

    private static void c(dr dr2) {
        int n = dr2.size() - 1;
        while (n >= 0) {
            if (cv.a(dr2, n, "--tweakClass", a.c)) {
                dr2.remove(n);
            } else if (cv.a(dr2, n, new String[]{"--tweakClass"})) {
                if (n + 1 < dr2.size() && cv.a(dr2, n + 1, new String[]{a.c})) {
                    dr2.remove(n + 1);
                    dr2.remove(n);
                }
            } else if (cv.a(dr2, n, new String[]{"--mainClass"})) {
                if (n + 1 < dr2.size() && !cv.a(dr2, n + 1, "--")) {
                    dr2.remove(n + 1);
                }
                dr2.remove(n);
            } else if (cv.a(dr2, n, "--doomsdayargs=")) {
                dr2.remove(n);
            }
            --n;
        }
    }

    private static String a(String charSequence) {
        int n;
        charSequence = new StringBuilder((String)charSequence);
        int n2 = ((StringBuilder)charSequence).indexOf("--tweakClass " + a.c);
        int n3 = ("--tweakClass " + a.c).length();
        if (n2 > 0) {
            if (((StringBuilder)charSequence).charAt(n2 - 1) == ' ') {
                --n2;
                ++n3;
            } else {
                n2 = -1;
            }
        }
        if (n2 >= 0) {
            int n4 = n2;
            ((StringBuilder)charSequence).delete(n4, n4 + n3);
        }
        if ((n2 = ((StringBuilder)charSequence).indexOf("--mainClass")) > 0) {
            n2 = ((StringBuilder)charSequence).charAt(n2 - 1) == ' ' ? --n2 : -1;
        }
        if (n2 >= 0) {
            n3 = n2 + 11;
            n = ((StringBuilder)charSequence).indexOf(" ", n2 + 1);
            if (n >= 0 && n + 1 < ((StringBuilder)charSequence).length() && ((StringBuilder)charSequence).charAt(n + 1) != '-' && (n3 = ((StringBuilder)charSequence).indexOf(" ", n + 1)) == -1) {
                n3 = ((StringBuilder)charSequence).length();
            }
            ((StringBuilder)charSequence).delete(n2, n3);
        }
        if ((n3 = ((StringBuilder)charSequence).indexOf("--doomsdayargs=")) > 0) {
            n3 = ((StringBuilder)charSequence).charAt(n3 - 1) == ' ' ? --n3 : -1;
        }
        if (n3 != -1) {
            n = ((StringBuilder)charSequence).indexOf(" ", n3 + 1);
            if (n == -1) {
                n = ((StringBuilder)charSequence).length();
            }
            ((StringBuilder)charSequence).delete(n3, n);
        }
        return ((StringBuilder)charSequence).toString().trim();
    }

    private static dt a(int n, String string) {
        dt dt2 = new dt();
        dt dt3 = new dt();
        dt dt4 = new dt();
        dt4.put("path", "com/doomsday/tweaker/2.11/tweaker-2.11.jar");
        dt4.put("sha1", string);
        dt4.put("size", n);
        dt4.put("url", "https://doomsdayclient.com/download/tweaker-2.11.jar");
        dt3.put("artifact", dt4);
        dt2.put("downloads", dt3);
        dt2.put("name", "com.doomsday:tweaker:2.11");
        return dt2;
    }

    public static synchronized byte[] a() {
        if (d == null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(670000);
            try {
                Object object;
                ii ii2 = new ii(byteArrayOutputStream);
                ii2.b();
                InputStream inputStream = new ByteArrayInputStream(az.a(a.d));
                inputStream = new DataInputStream(inputStream);
                int n = 0;
                while (n < 11) {
                    object = new byte[((FilterInputStream)inputStream).read()];
                    ((DataInputStream)inputStream).readFully((byte[])object);
                    object = new String((byte[])object, hi.a);
                    byte[] byArray = new byte[((DataInputStream)inputStream).readInt()];
                    ((DataInputStream)inputStream).readFully(byArray);
                    object = new if(object.substring(1));
                    object.a();
                    ii2.a((if)object);
                    ii2.write(byArray);
                    ii2.c();
                    ++n;
                }
                if if_ = new if(a.d.substring(1));
                if_.a();
                ii2.a(if_);
                object = (byte[])a.b.clone();
                a.a(object, a.d);
                ii2.write((byte[])object);
                ii2.c();
                if_ = new if(a.e.substring(1));
                if_.a();
                ii2.a(if_);
                byte[] byArray = (byte[])a.a.clone();
                object = byArray;
                a.a(byArray, a.e);
                ii2.write((byte[])object);
                ii2.c();
                ii2.close();
                d = byteArrayOutputStream.toByteArray();
            }
            catch (Exception exception) {
                throw new RuntimeException(exception);
            }
        }
        return d;
    }

    private static byte[] b() {
        if (a != null) {
            return a;
        }
        a = cv.a();
        Object object = hi.a(a);
        if (!((String)object).equalsIgnoreCase(a.a)) {
            System.out.println("Tweaker sha doesn't match! " + (String)object + " " + a.a + ". Sizes " + a.length + " " + a.a);
            try {
                object = bj.a("doomsdayclient.com", b, c, "/download/tweaker-2.11.jar");
                if (((bj)object).b != 200) {
                    throw new RuntimeException("Http error: " + ((bj)object).b);
                }
                object = ((bj)object).c;
                a = ((bj)object).c;
                return object;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return a;
    }
}
