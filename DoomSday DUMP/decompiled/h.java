import java.io.DataOutputStream;
import java.io.File;
import java.net.ServerSocket;
import java.net.Socket;

/*
 * Duplicate member names detected
 */
final class h
extends Thread {
    private final /* synthetic */ ServerSocket a;
    private final /* synthetic */ int a;
    private final /* synthetic */ au a;
    private final /* synthetic */ File a;

    h(ServerSocket serverSocket, int n, au au2, File file) {
        this.a = serverSocket;
        this.a = n;
        this.a = au2;
        this.a = file;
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
            if (this.a != null) {
                dataOutputStream.writeUTF(this.a.getAbsolutePath());
            } else {
                dataOutputStream.writeUTF("");
            }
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
