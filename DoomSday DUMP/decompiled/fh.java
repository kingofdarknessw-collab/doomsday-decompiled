import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

/*
 * Duplicate member names detected
 */
public final class fh
extends ar {
    private SocketChannel a;

    public final void a(byte[] byArray, int n) {
        try {
            SocketChannel socketChannel = SocketChannel.open();
            socketChannel.connect(new InetSocketAddress(InetAddress.getByAddress(byArray), n));
            this.a = socketChannel;
            bd.a(socketChannel.getLocalAddress());
            return;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final int a(byte[] byArray, int n) {
        try {
            ByteBuffer byteBuffer = ByteBuffer.allocateDirect(n);
            byteBuffer.put(byArray, 0, n);
            byteBuffer.position(0);
            int n2 = this.a.write(byteBuffer);
            bd.a(this.a.getLocalAddress());
            byteBuffer.position(0);
            byteBuffer.put(new byte[n]);
            return n2;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final int a(b object) {
        try {
            ((b)object).a();
            ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16384);
            int n = this.a.read(byteBuffer);
            bd.a(this.a.getLocalAddress());
            byteBuffer.position(0);
            byteBuffer.get(((b)object).a(), ((b)object).c(), 16384);
            Object object2 = object;
            ((b)object2).c(((b)object2).c() + n);
            byteBuffer.position(0);
            byteBuffer.put(new byte[16384]);
            return n;
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            throw new RuntimeException((Throwable)object);
        }
    }

    public final void a() {
        try {
            this.a.close();
            return;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }
}
