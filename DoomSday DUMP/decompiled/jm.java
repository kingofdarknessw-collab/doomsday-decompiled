final class jm
extends cb {
    jm() {
    }

    public final void b() {
    }

    public final void a() {
    }

    public final void a(long l) {
        if (l == 55555L) {
            System.out.println("Minecraft restarted successfully!");
            return;
        }
        if (l != 0L) {
            System.out.println(iq.a((int)l));
            return;
        }
        System.out.println("DoomsDay loaded successfully!");
    }

    public final void a(String string, Throwable throwable) {
        if (string != null && throwable != null) {
            System.out.println(String.valueOf(string) + " " + throwable.getMessage());
            return;
        }
        if (string != null) {
            System.out.println(string);
            return;
        }
        if (throwable != null) {
            System.out.println("Error: " + throwable.getMessage());
        }
    }
}
