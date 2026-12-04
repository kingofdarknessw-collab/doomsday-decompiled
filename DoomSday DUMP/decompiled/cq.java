import java.io.DataOutputStream;
import java.io.IOException;

public final class cq
extends cb {
    private DataOutputStream a;

    public cq(DataOutputStream dataOutputStream) {
        this.a = dataOutputStream;
    }

    public final void a(String string, Throwable throwable) {
        try {
            this.a.writeByte(2);
            if (string != null) {
                this.a.writeUTF(string);
            } else {
                this.a.writeUTF("");
            }
            if (throwable != null) {
                this.a.writeUTF(throwable.getMessage());
            } else {
                this.a.writeUTF("");
            }
            this.a.flush();
            return;
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
    }

    public final void a(long l) {
        try {
            this.a.writeByte(3);
            this.a.writeLong(l);
            this.a.flush();
            return;
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
    }

    public final void a() {
    }

    public final void b() {
    }
}
