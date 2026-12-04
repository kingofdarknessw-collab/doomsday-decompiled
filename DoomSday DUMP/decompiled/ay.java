import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public final class ay {
    DatagramSocket a;

    public final int a(byte[] object) {
        try {
            object = new DatagramPacket((byte[])object, 1024);
            this.a.receive((DatagramPacket)object);
            return ((DatagramPacket)object).getLength();
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
    }

    public final void a() {
        if (this.a != null) {
            this.a.close();
        }
    }
}
