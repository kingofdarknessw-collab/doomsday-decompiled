import java.io.DataInputStream;
import java.net.ServerSocket;
import java.net.Socket;

/*
 * Duplicate member names detected
 */
final class iw
extends Thread {
    private final /* synthetic */ long a;
    private final /* synthetic */ cb a;
    private final /* synthetic */ ServerSocket a;

    iw(long l, cb cb2, ServerSocket serverSocket) {
        this.a = l;
        this.a = cb2;
        this.a = serverSocket;
    }

    public final void run() {
        try {
            byte[] byArray = new byte[8];
            if (fy.h()) {
                if (!fj.a(this.a)) {
                    fj.b(this.a);
                    this.a.b(null, new RuntimeException("Failed to connect return pipe " + this.a));
                    return;
                }
                if (!fj.a(this.a, byArray)) {
                    fj.b(this.a);
                    this.a.b(null, new RuntimeException("Failed to read from return pipe"));
                    return;
                }
                fj.b(this.a);
            } else {
                Socket socket;
                this.a.a = socket = this.a.accept();
                new DataInputStream(socket.getInputStream()).readFully(byArray);
                socket.close();
                this.a.close();
            }
            long l = 0L | (long)byArray[7] << 56 | (long)byArray[6] << 48 | (long)byArray[5] << 40 | (long)byArray[4] << 32 | (long)byArray[3] << 24 | (long)byArray[2] << 16 | (long)byArray[1] << 8 | (long)byArray[0];
            this.a.b(l);
            return;
        }
        catch (Exception exception) {
            if (!this.a.a && exception.getMessage() != null && !exception.getMessage().contains("Socket closed")) {
                exception.printStackTrace();
            }
            if (!this.isInterrupted()) {
                this.a.b("Error getting injection result", exception);
            }
            return;
        }
    }
}
