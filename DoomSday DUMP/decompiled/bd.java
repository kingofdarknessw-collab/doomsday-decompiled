import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/*
 * Duplicate member names detected
 */
public final class bd {
    private static byte[] a = new byte[]{8, 8, 8, 8};
    private static byte[] b;
    private static HashMap a;
    private static HashMap b;
    private static ArrayList a;
    private static HashSet a;

    static {
        byte[] byArray = new byte[16];
        byArray[0] = 32;
        byArray[1] = 1;
        byArray[2] = 72;
        byArray[3] = 96;
        byArray[4] = 72;
        byArray[5] = 96;
        byArray[14] = -120;
        byArray[15] = -120;
        b = byArray;
        a = new HashMap();
        b = new HashMap();
        a = new ArrayList();
        String string = "doomsdayclient.com";
        byte[] byArray2 = new byte[4];
        byArray2[0] = -91;
        byArray2[1] = 22;
        byArray2[2] = -60;
        a.put(string, bd.a(fp.c, byArray2));
        byte[] byArray3 = new byte[16];
        byArray3[0] = 42;
        byArray3[1] = 3;
        byArray3[2] = -80;
        byArray3[3] = -64;
        byArray3[5] = 2;
        byArray3[7] = -48;
        byArray3[12] = 20;
        byArray3[13] = 44;
        byArray3[14] = -32;
        byArray3[15] = 1;
        b.put(string, bd.a(fp.d, byArray3));
        string = "dd-img.ucoz.net";
        a.put(string, bd.a(fp.c, new byte[]{-63, 109, -9, 7}));
        a = new HashSet();
    }

    private static ij a(fp object, byte[] byArray) {
        ij ij2 = new ij();
        object = new aw((fp)((Object)object), byArray);
        ij2.a.add(object);
        return ij2;
    }

    public static ij a(CharSequence charSequence) {
        ij ij2 = bd.a(a, charSequence, fp.c);
        if (a.size() > 0 && ij2.a()) {
            int n = 0;
            while (n < a.size()) {
                ij2 = bd.a((byte[])a.get(n), charSequence, fp.c);
                if (!ij2.a()) {
                    return ij2;
                }
                ++n;
            }
        }
        return ij2;
    }

    public static ij b(CharSequence charSequence) {
        ij ij2 = bd.a(b, charSequence, fp.c);
        if (a.size() > 0 && ij2.a()) {
            int n = 0;
            while (n < a.size()) {
                ij2 = bd.a(b, charSequence, fp.c);
                if (!ij2.a()) {
                    return ij2;
                }
                ++n;
            }
        }
        return ij2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static ij a(byte[] var0, CharSequence var1_1, fp var2_4) {
        block37: {
            block36: {
                var3_8 = null;
                if (var2_4 == fp.c) {
                    var3_8 = (ij)bd.a.get(var1_1);
                } else if (var2_4 == fp.d) {
                    var3_8 = (ij)bd.b.get(var1_1);
                }
                if (var3_8 != null) {
                    return var3_8;
                }
                var4_12 = new byte[1024];
                try {
                    var5_13 = new ay();
                    var6_15 = 0;
                    if (true) ** GOTO lbl99
                }
                catch (Exception var5_14) {
                    try {
                        throw new RuntimeException(var5_14);
                    }
                    catch (Throwable var1_3) {
                        var2_7 = 0;
                        if (true) ** GOTO lbl137
                    }
                }
                do {
                    block35: {
                        block34: {
                            block31: {
                                block32: {
                                    var7_16 = null;
                                    var8_17 = null;
                                    try {
                                        block33: {
                                            try {
                                                var9_22 = 0;
lbl26:
                                                // 2 sources

                                                while (true) {
                                                    block38: {
                                                        if (var9_22 >= 4) break block38;
                                                        try {
                                                            var3_9 = var5_13;
                                                            try {
                                                                var3_9.a = new DatagramSocket();
                                                                var3_9.a.setSoTimeout(700);
                                                            }
                                                            catch (SocketException var10_25) {
                                                                throw new RuntimeException(var10_25);
                                                            }
                                                            var3_9 = new ax((CharSequence)var1_1, var2_4);
                                                            var7_16 = var3_9.a();
                                                            var8_17 = var3_9.a;
                                                        }
                                                        catch (Exception v0) {
                                                            Thread.sleep(var9_22 * 20);
                                                            if (var7_16 == null) break block31;
                                                            var3_10 = 0;
                                                            if (true) ** GOTO lbl81
                                                        }
                                                    }
                                                    var10_26 = var0;
                                                    var9_23 = var7_16;
                                                    var3_11 = var5_13;
                                                    try {
                                                        var9_23 = new DatagramPacket((byte[])var9_23, 0, (var9_23).length, InetAddress.getByAddress(var10_26), 53);
                                                        var3_11.a.send(var9_23);
                                                    }
                                                    catch (IOException var9_24) {
                                                        throw new RuntimeException(var9_24);
                                                    }
                                                    var5_13.a(var4_12);
                                                    var3_11 = new ij(var4_12, ((Object)var7_16).length, var8_17);
                                                    var5_13.a();
                                                    break block32;
                                                    break;
                                                }
                                            }
                                            catch (Exception v1) {
                                                Thread.sleep(20L);
                                                if (var6_15 != 3) break block33;
                                                if (var7_16 == null) break block34;
                                                var8_18 = 0;
                                                if (true) ** GOTO lbl88
                                            }
                                        }
                                        if (var7_16 == null) break block35;
                                        var8_19 = 0;
                                        if (true) ** GOTO lbl95
                                    }
                                    catch (Throwable var1_2) {
                                        if (var7_16 == null) break block36;
                                        var8_20 = 0;
                                        if (true) ** GOTO lbl105
                                    }
                                }
                                if (var7_16 == null) break block37;
                                var8_21 = 0;
                                if (true) ** GOTO lbl112
                                do {
                                    var7_16[var3_10] = (DatagramPacket)false;
                                    ++var3_10;
lbl81:
                                    // 2 sources

                                } while (var3_10 < (var7_16).length);
                            }
                            ++var9_22;
                            ** continue;
                            do {
                                var7_16[var8_18] = false;
                                ++var8_18;
lbl88:
                                // 2 sources

                            } while (var8_18 < (var7_16).length);
                        }
                        var5_13.a();
                        break;
                        do {
                            var7_16[var8_19] = false;
                            ++var8_19;
lbl95:
                            // 2 sources

                        } while (var8_19 < (var7_16).length);
                    }
                    var5_13.a();
                    ++var6_15;
lbl99:
                    // 2 sources

                } while (var6_15 < 4);
                var2_6 = 0;
                if (true) ** GOTO lbl132
                do {
                    var7_16[var8_20] = false;
                    ++var8_20;
lbl105:
                    // 2 sources

                } while (var8_20 < (var7_16).length);
            }
            var5_13.a();
            throw var1_2;
            do {
                var7_16[var8_21] = false;
                ++var8_21;
lbl112:
                // 2 sources

            } while (var8_21 < ((Object)var7_16).length);
        }
        var5_13.a();
        if (var2_4 == fp.c) {
            bd.a.put(var1_1, var3_11);
        } else if (var2_4 == fp.d) {
            bd.b.put(var1_1, var3_11);
        }
        var1_1 = var3_11;
        var2_5 = 0;
        while (var2_5 < var0.length) {
            var4_12[var2_5] = 0;
            ++var2_5;
        }
        return var1_1;
        do {
            var4_12[var2_6] = 0;
            ++var2_6;
lbl132:
            // 2 sources

        } while (var2_6 < var0.length);
        return null;
        do {
            var4_12[var2_7] = 0;
            ++var2_7;
lbl137:
            // 2 sources

        } while (var2_7 < var0.length);
        throw var1_3;
    }

    public static void a(SocketAddress object) {
        block7: {
            try {
                if (!fy.h()) break block7;
                ArrayList arrayList = new ArrayList();
                if (!(object instanceof InetSocketAddress) || a.contains(object = ((InetSocketAddress)object).getAddress().getHostAddress()) || ((String)object).equals("0.0.0.0")) break block7;
                a.add(object);
                fj.a((String)object, arrayList);
                int n = 0;
                while (n < arrayList.size()) {
                    try {
                        byte[] byArray = InetAddress.getByName(new String((byte[])arrayList.get(n))).getAddress();
                        if (!bd.a(a, byArray)) {
                            a.add(byArray);
                            if (a.c) {
                                System.out.println("dns " + Arrays.toString(byArray));
                            }
                        }
                    }
                    catch (Throwable throwable) {
                        throwable.printStackTrace();
                    }
                    ++n;
                }
                return;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    private static boolean a(ArrayList arrayList, byte[] byArray) {
        int n = 0;
        while (n < arrayList.size()) {
            if (Arrays.equals((byte[])arrayList.get(n), byArray)) {
                return true;
            }
            ++n;
        }
        return false;
    }
}
