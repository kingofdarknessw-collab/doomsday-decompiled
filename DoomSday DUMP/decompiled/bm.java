/*
 * Duplicate member names detected
 */
public final class bm
extends Thread {
    bl a;
    private int a = 5000;
    private int b = 60000;

    public final void run() {
        long l = System.currentTimeMillis();
        try {
            while (true) {
                if (this.isInterrupted()) {
                    return;
                }
                long l2 = System.currentTimeMillis();
                if (l2 > l + (long)this.b) {
                    if (this.a.isAlive()) {
                        this.a.interrupt();
                    }
                    return;
                }
                if (l2 > this.a.a + (long)this.a) {
                    if (this.a.isAlive()) {
                        this.a.interrupt();
                    }
                    return;
                }
                Thread.sleep(100L);
            }
        }
        catch (Throwable throwable) {
            return;
        }
    }
}
