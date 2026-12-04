import java.net.ServerSocket;
import java.net.Socket;

/*
 * Duplicate member names detected
 */
final class ip
extends Thread {
    private final /* synthetic */ Process a;
    private final /* synthetic */ ServerSocket a;
    private final /* synthetic */ Socket[] a;
    private final /* synthetic */ cb a;

    ip(Process process, ServerSocket serverSocket, Socket[] socketArray, cb cb2) {
        this.a = process;
        this.a = serverSocket;
        this.a = socketArray;
        this.a = cb2;
    }

    public final void run() {
        try {
            while (!this.isInterrupted()) {
                try {
                    int n = this.a.exitValue();
                    System.out.println("Exit code received! ".concat(String.valueOf(n)));
                    if (n == 126) {
                        this.a.close();
                        try {
                            this.a[0].close();
                        }
                        catch (Throwable throwable) {}
                        ij.a();
                        this.a.b(null, new RuntimeException("Failed injection: canceled by user"));
                    }
                    return;
                }
                catch (IllegalThreadStateException illegalThreadStateException) {
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
                Thread.sleep(50L);
            }
            return;
        }
        catch (InterruptedException interruptedException) {
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }
}
