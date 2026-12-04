import java.awt.Dimension;
import java.util.Iterator;

/*
 * Duplicate member names detected
 */
final class bs
extends cb {
    private /* synthetic */ bp a;
    private final /* synthetic */ cc a;
    private final /* synthetic */ Iterator a;
    private final /* synthetic */ boolean b;

    bs(bp bp2, cc cc2, Iterator iterator, boolean bl) {
        this.a = bp2;
        this.a = cc2;
        this.a = iterator;
        this.b = bl;
    }

    public final void a(long l) {
        this.a.a.interrupt();
        if (l == 55555L) {
            System.out.println("Minecraft restarted successfully!");
            this.a.a.a().setText("Restarted successfully!");
            this.a.a.a(4);
            if (this.a != null) {
                ++this.a.a;
            }
            this.a.a.a();
            return;
        }
        if (l != 0L) {
            System.out.println(iq.a((int)l));
            this.a.a.a().setDefaultCloseOperation(2);
            this.a.a.a().setText(iq.a((int)l));
            this.a.a.a(1);
            if (this.a != null) {
                ++this.a.b;
            }
            this.a.a.a().setVisible(true);
            if (this.a.hasNext()) {
                this.a.a.a().setText("Continue");
                this.a.a.a().setPreferredSize(new Dimension(90, 30));
                return;
            }
            this.a.a.a().setText("OK");
            this.a.a.a().setPreferredSize(new Dimension(70, 30));
            return;
        }
        System.out.println("DoomsDay loaded successfully!");
        this.a.a.a().setText("DoomsDay loaded successfully!");
        this.a.a.a(4);
        if (this.a != null) {
            ++this.a.a;
        }
        if (this.a.hasNext()) {
            bp.a(this.a, this.a, this.b);
            return;
        }
        this.a.a.a().setDefaultCloseOperation(2);
        this.a.a.a().setVisible(true);
        this.a.a.a().setText("OK");
        this.a.a.a().setPreferredSize(new Dimension(70, 30));
        this.a.a.a();
    }

    public final void a(String string, Throwable throwable) {
        if (throwable instanceof iy) {
            this.a.a.a(1);
            this.a.a.a().setDefaultCloseOperation(2);
            if (this.a != null) {
                ++this.a.b;
            }
            this.a.a.a().setVisible(true);
            if (!eu.a(ba.a()) && !ba.a()) {
                this.a.a.a().setText("Shellcode injection on MacOS requires a java patch for debug permissions or SIP disabling.");
                this.a.a.a().setText("Patch java");
                this.a.a.a().setPreferredSize(new Dimension(145, 35));
                hi.a(this.a.a.a());
                this.a.a.a().addActionListener(new bt());
            } else if (a.a) {
                this.a.a.a().setText("The patch was successful, but you need to restart your computer");
            } else {
                System.out.println("EVERYTHING NORMAL?");
                this.a.a.a().setText(throwable.getMessage().substring(5));
                throwable.printStackTrace();
            }
            this.a.a.interrupt();
            return;
        }
        if (throwable != null) {
            this.a.a.a(1);
            this.a.a.a().setDefaultCloseOperation(2);
            this.a.a.interrupt();
            if (this.a != null) {
                ++this.a.b;
            }
            this.a.a.a().setVisible(true);
            if (this.a.hasNext()) {
                this.a.a.a().setText("Continue");
                this.a.a.a().setPreferredSize(new Dimension(90, 30));
            } else {
                this.a.a.a().setText("OK");
                this.a.a.a().setPreferredSize(new Dimension(70, 30));
            }
        }
        if (string != null && throwable != null) {
            System.out.println(String.valueOf(string) + " " + throwable.getMessage());
            this.a.a.a().setText(String.valueOf(string) + " " + throwable.getMessage());
            return;
        }
        if (string != null) {
            System.out.println(string);
            this.a.a.a().setText(string);
            return;
        }
        if (throwable != null) {
            System.out.println("Error: " + throwable.getMessage());
            this.a.a.a().setText("Error: " + throwable.getMessage());
        }
    }

    public final void a() {
        this.a.a.a = true;
    }

    public final void b() {
        this.a.a.a = false;
    }
}
