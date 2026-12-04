import java.io.IOException;

final class jo
extends Thread {
    private final /* synthetic */ au a;

    jo(au au2) {
        this.a = au2;
    }

    public final void run() {
        if (!this.a.j()) {
            System.out.println("Not saved :(");
        }
        try {
            System.out.println("Jar writer save..");
            this.a.a.a();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        System.exit(0);
    }
}
