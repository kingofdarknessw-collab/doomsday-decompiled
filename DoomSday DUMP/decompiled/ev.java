import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

/*
 * Duplicate member names detected
 */
final class ev
extends Thread {
    private final /* synthetic */ ServerSocket a;
    private final /* synthetic */ int a;
    private final /* synthetic */ au a;

    ev(ServerSocket serverSocket, int n, au au2) {
        this.a = serverSocket;
        this.a = n;
        this.a = au2;
    }

    public final void run() {
        try {
            Socket socket = this.a.accept();
            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
            dataOutputStream.writeInt(this.a);
            if (this.a != null) {
                byte[] byArray = this.a.a();
                dataOutputStream.writeInt(byArray.length);
                dataOutputStream.write(byArray);
            } else {
                dataOutputStream.writeInt(0);
            }
            dataOutputStream.writeUTF("");
            dataOutputStream.close();
            socket.close();
            this.a.close();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }
}
