import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

public final class ap {
    static {
        Charset.forName("UTF-8");
    }

    public static final String a(String string) {
        try {
            return new String(ap.a(string.getBytes("UTF-8")), "UTF-8");
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            throw new RuntimeException(unsupportedEncodingException);
        }
    }

    public static final byte[] a(byte[] byArray) {
        byte[] byArray2 = new byte[(byArray.length + 2) / 3 << 2];
        int n = 0;
        int n2 = 0;
        while (n < byArray.length - 2) {
            byArray2[n2++] = (byte)(byArray[n] >>> 2 & 0x3F);
            byArray2[n2++] = (byte)(byArray[n + 1] >>> 4 & 0xF | byArray[n] << 4 & 0x3F);
            byArray2[n2++] = (byte)(byArray[n + 2] >>> 6 & 3 | byArray[n + 1] << 2 & 0x3F);
            byArray2[n2++] = (byte)(byArray[n + 2] & 0x3F);
            n += 3;
        }
        if (n < byArray.length) {
            byArray2[n2++] = (byte)(byArray[n] >>> 2 & 0x3F);
            if (n < byArray.length - 1) {
                byArray2[n2++] = (byte)(byArray[n + 1] >>> 4 & 0xF | byArray[n] << 4 & 0x3F);
                byArray2[n2++] = (byte)(byArray[n + 1] << 2 & 0x3F);
            } else {
                byArray2[n2++] = (byte)(byArray[n] << 4 & 0x3F);
            }
        }
        n = 0;
        while (n < n2) {
            byArray2[n] = byArray2[n] < 26 ? (int)(byArray2[n] + 65) : (byArray2[n] < 52 ? (int)(byArray2[n] + 97 - 26) : (byArray2[n] < 62 ? (int)(byArray2[n] + 48 - 52) : (byArray2[n] < 63 ? 43 : 47)));
            ++n;
        }
        while (n < byArray2.length) {
            byArray2[n] = 61;
            ++n;
        }
        return byArray2;
    }
}
