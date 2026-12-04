import java.util.concurrent.TimeUnit;

/*
 * Duplicate member names detected
 */
final class iv
extends ef {
    private final /* synthetic */ Process a;
    private final /* synthetic */ Integer[] a;

    iv(Process process, Integer[] integerArray) {
        this.a = process;
        this.a = integerArray;
    }

    public final void run() {
        try {
            if (this.a.waitFor(120000L, TimeUnit.MILLISECONDS)) {
                this.a[0] = this.a.exitValue();
                Object object = is.a;
                synchronized (object) {
                    is.a.notifyAll();
                    return;
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}
