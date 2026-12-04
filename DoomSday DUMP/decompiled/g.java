import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

/*
 * Duplicate member names detected
 */
final class g
extends Thread {
    private final /* synthetic */ ServerSocket a;
    private final /* synthetic */ au a;

    g(ServerSocket serverSocket, au au2) {
        this.a = serverSocket;
        this.a = au2;
    }

    public final void run() {
        try {
            Socket socket = this.a.accept();
            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
            byte[] byArray = this.a.a();
            dataOutputStream.writeInt(byArray.length);
            dataOutputStream.write(byArray);
            dataOutputStream.writeUTF("");
            dataOutputStream.flush();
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
