import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;

final class iu
extends ef {
    private final /* synthetic */ Process a;

    iu(Process process) {
        this.a = process;
    }

    public final void run() {
        try {
            Object object;
            Closeable closeable = this.a.getErrorStream();
            closeable = new BufferedReader(new InputStreamReader((InputStream)closeable));
            while ((object = ((BufferedReader)closeable).readLine()) != null) {
                System.out.println((String)object);
                if (!((String)object).contains("LWJGL") && !((String)object).contains("LUNARCLIENT_STATUS_INIT")) continue;
                object = is.a;
                synchronized (object) {
                    is.a.notifyAll();
                }
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }
}
