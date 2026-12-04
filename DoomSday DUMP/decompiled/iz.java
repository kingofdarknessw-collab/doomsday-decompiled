import java.io.File;

final class iz
extends Thread {
    private final /* synthetic */ String a;

    iz(String string) {
        this.a = string;
    }

    public final void run() {
        try {
            Thread.sleep(500L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        new File(this.a).delete();
    }
}
