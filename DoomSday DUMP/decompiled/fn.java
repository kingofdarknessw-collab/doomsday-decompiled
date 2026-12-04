public final class fn
extends Thread {
    public final void run() {
        int n = 0;
        while (n < a.a.size()) {
            Object object = (Integer)a.a.get(n);
            if (object != null) {
                try {
                    object = fy.h() ? new ProcessBuilder("taskkill", "/PID", Integer.toString((Integer)object), "/F") : new ProcessBuilder("kill", Integer.toString((Integer)object));
                    ((ProcessBuilder)object).start();
                }
                catch (Exception exception) {}
            }
            ++n;
        }
        a.a.clear();
    }
}
