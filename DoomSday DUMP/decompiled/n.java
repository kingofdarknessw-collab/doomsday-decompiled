import java.awt.Dimension;

/*
 * Duplicate member names detected
 */
final class n
extends cb {
    private /* synthetic */ i a;
    private final /* synthetic */ bb a;
    private final /* synthetic */ cc a;

    n(i i2, bb bb2, cc cc2) {
        this.a = i2;
        this.a = bb2;
        this.a = cc2;
    }

    public final synchronized void a(long l) {
        if (l == 55555L) {
            System.out.println("Minecraft restarted successfully!");
            this.a.a().setText("Restarted successfully!");
            this.a.a(4);
            if (this.a != null) {
                ++this.a.a;
            }
            this.a.a();
        } else if (l != 0L) {
            System.out.println(iq.a((int)l));
            this.a.a().setText(iq.a((int)l));
            this.a.a(1);
            if (this.a != null) {
                ++this.a.b;
            }
        } else {
            System.out.println("DoomsDay loaded successfully!");
            this.a.a().setText("DoomsDay loaded successfully!");
            this.a.a(4);
            if (this.a != null) {
                ++this.a.a;
            }
            this.a.a();
        }
        this.a.a().setDefaultCloseOperation(2);
        this.a.a.interrupt();
        this.a.a().setVisible(true);
    }

    public final synchronized void a(String string, Throwable throwable) {
        if (throwable instanceof iy) {
            this.a.a(1);
            this.a.a().setDefaultCloseOperation(2);
            if (this.a != null) {
                ++this.a.b;
            }
            this.a.a().setVisible(true);
            if (!eu.a(ba.a()) && !ba.a()) {
                this.a.a().setText("Shellcode injection on MacOS requires a java patch for debug permissions or SIP disabling.");
                this.a.a().setText("Patch java");
                this.a.a().setPreferredSize(new Dimension(145, 35));
                hi.a(this.a.a());
                this.a.a().addActionListener(new o());
            } else if (a.a) {
                this.a.a().setText("The patch was successful, but you need to restart your computer");
            } else {
                this.a.a().setText(throwable.getMessage().substring(5));
                throwable.printStackTrace();
            }
            this.a.a.interrupt();
            return;
        }
        if (throwable != null) {
            this.a.a(1);
            this.a.a().setDefaultCloseOperation(2);
            this.a.a.interrupt();
            if (this.a != null) {
                ++this.a.b;
            }
            this.a.a().setVisible(true);
        }
        if (string != null && throwable != null) {
            System.out.println(String.valueOf(string) + " " + throwable.getMessage());
            this.a.a().setText(String.valueOf(string) + " " + throwable.getMessage());
            return;
        }
        if (string != null) {
            System.out.println(string);
            this.a.a().setText(string);
            return;
        }
        if (throwable != null) {
            System.out.println("Error: " + throwable.getMessage());
            this.a.a().setText("Error: " + throwable.getMessage());
        }
    }

    public final void a() {
        this.a.a.a = true;
    }

    public final void b() {
        this.a.a.a = false;
    }
}
