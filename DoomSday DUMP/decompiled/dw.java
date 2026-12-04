import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/*
 * Duplicate member names detected
 */
public final class dw
extends Thread {
    private ArrayList a;
    private HashMap a = new HashMap();

    public dw() {
        new HashMap();
    }

    public final void run() {
        try {
            while (!this.isInterrupted()) {
                while (true) {
                    dw dw2 = this;
                    synchronized (dw2) {
                        if (this.a.size() != 0 || this.a.size() != 0) {
                            break;
                        }
                    }
                    Thread.sleep(40L);
                }
                this.a();
                Thread.sleep(5000L);
            }
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    public final void a() {
        dw dw2 = this;
        synchronized (dw2) {
            if (this.a.size() != 0 || this.a.size() != 0) {
                ZipEntry zipEntry;
                ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(hi.a(ba.a())));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1000000);
                ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
                zipOutputStream.setLevel(9);
                byte[] byArray = new byte[16384];
                boolean bl = false;
                while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                    int n;
                    if (this.a.contains(zipEntry.getName())) {
                        bl = true;
                        continue;
                    }
                    byte[] object = (byte[])this.a.get(zipEntry.getName());
                    if (object != null) {
                        int n2 = 0;
                        boolean bl2 = true;
                        while ((n = zipInputStream.read(byArray)) != -1) {
                            int n3 = 0;
                            while (n3 < n) {
                                if (object[n2 + n3] != byArray[n3]) {
                                    bl2 = false;
                                    break;
                                }
                                ++n3;
                            }
                            n2 += n;
                        }
                        if (bl2) continue;
                        bl = true;
                        continue;
                    }
                    bl = true;
                    zipEntry = new ZipEntry(zipEntry.getName());
                    zipOutputStream.putNextEntry(zipEntry);
                    hi.a(zipEntry);
                    while ((n = zipInputStream.read(byArray)) != -1) {
                        zipOutputStream.write(byArray, 0, n);
                    }
                    zipOutputStream.closeEntry();
                }
                zipInputStream.close();
                if (bl) {
                    for (Map.Entry entry : this.a.entrySet()) {
                        zipEntry = new ZipEntry((String)entry.getKey());
                        hi.a(zipEntry);
                        zipOutputStream.putNextEntry(zipEntry);
                        zipOutputStream.write((byte[])entry.getValue());
                        zipOutputStream.closeEntry();
                    }
                    zipOutputStream.close();
                    hi.a(ba.a(), byteArrayOutputStream.toByteArray());
                }
                this.a.clear();
                this.a.clear();
            }
            return;
        }
    }

    public final synchronized void a(String string) {
        this.a.add(string);
        this.a.remove(string);
    }

    public final synchronized void a(String string, byte[] byArray) {
        this.a.put(string, byArray);
        this.a.remove(string);
    }
}
