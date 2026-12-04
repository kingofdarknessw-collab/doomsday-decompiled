final class gr
extends Thread {
    private final /* synthetic */ dy a;

    gr(dy dy2) {
        this.a = dy2;
    }

    public final void run() {
        this.a.setEnabled(false);
        long l = System.currentTimeMillis();
        gi.c();
        gi.b();
        long l2 = System.currentTimeMillis();
        if (l2 - l < 1000L) {
            try {
                Thread.sleep(1000L - (l2 - l));
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
        this.a.setEnabled(true);
    }
}
