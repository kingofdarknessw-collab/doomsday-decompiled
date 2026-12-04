import java.net.Socket;

final class ik
extends Thread {
    private final /* synthetic */ Socket[] a;

    ik(Socket[] socketArray) {
        this.a = socketArray;
    }

    public final void run() {
        try {
            Thread.sleep(20000L);
            try {
                this.a[0].close();
            }
            catch (Throwable throwable) {}
            System.exit(0);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }
}
