import java.io.DataInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public final class ee
extends Thread {
    public int a;

    public final void run() {
        ServerSocket serverSocket = null;
        try {
            try {
                serverSocket = new ServerSocket(0);
                serverSocket.setSoTimeout(86400000);
                this.a = serverSocket.getLocalPort();
                while (true) {
                    Socket socket = serverSocket.accept();
                    socket.setSoTimeout(750);
                    if (new DataInputStream(socket.getInputStream()).readInt() == a.b) {
                        serverSocket.close();
                        socket.close();
                        System.exit(0);
                        break;
                    }
                    socket.close();
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
                try {
                    serverSocket.close();
                    return;
                }
                catch (Throwable throwable) {
                    return;
                }
            }
        }
        catch (Throwable throwable) {
            try {
                serverSocket.close();
            }
            catch (Throwable throwable2) {}
            throw throwable;
        }
        try {
            serverSocket.close();
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }
}
