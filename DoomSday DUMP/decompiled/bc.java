final class bc
extends Thread {
    private /* synthetic */ bb a;

    bc(bb bb2) {
        this.a = bb2;
    }

    public final void run() {
        try {
            int n = 7;
            while (n >= 0) {
                Thread.sleep(1000L);
                --n;
            }
            this.a.a().dispose();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }
}
