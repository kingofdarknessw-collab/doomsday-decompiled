public final class iq {
    private static String a;

    static {
        try {
            a = System.getProperty("user.language");
        }
        catch (Throwable throwable) {}
    }

    public static String a(int n) {
        String string = n == -17 ? "Failed to create DoomsDay instance" : (n < 0 ? "DoomsDay internal error: ".concat(String.valueOf(n)) : (n == 301 ? "Failed to find JNI_GetCreatedJavaVMs. Not java process?" : (n == 302 ? "Failed to get VM. Weird java process" : (n == 303 ? "Failed to get JNI. Protected java process?" : (n == 304 ? "Failed to detect version. Probably not minecraft process?" : (n == 305 ? ("ru".equalsIgnoreCase(a) ? "\u041d\u0435\u043f\u043e\u0434\u0434\u0435\u0440\u0436\u0438\u0432\u0430\u0435\u043c\u0430\u044f \u0432\u0435\u0440\u0441\u0438\u044f \u043c\u0430\u0439\u043d\u043a\u0440\u0430\u0444\u0442\u0430" : ("tr".equalsIgnoreCase(a) ? "Desteklenmeyen minecraft s\u00fcr\u00fcm\u00fc" : ("pl".equalsIgnoreCase(a) ? "Nieobs\u0142ugiwana wersja Minecrafta" : "Unsupported minecraft version"))) : (n == 306 ? ("ru".equalsIgnoreCase(a) ? "\u0423\u0441\u0442\u0430\u0440\u0435\u0432\u0448\u0438\u0439 \u043b\u043e\u0430\u0434\u0435\u0440. \u0421\u043a\u0430\u0447\u0430\u0439\u0442\u0435 \u043d\u043e\u0432\u044b\u0439" : ("tr".equalsIgnoreCase(a) ? "Eski y\u00fckleyici. Yenisini indir" : ("pl".equalsIgnoreCase(a) ? "Przestarza\u0142a wersja. Pobierz now\u0105" : "Outdated loader"))) : (n == 307 ? ("ru".equalsIgnoreCase(a) ? "DoomsDay \u0443\u0436\u0435 \u0431\u044b\u043b \u0437\u0430\u0438\u043d\u0436\u0435\u043a\u0447\u0435\u043d" : ("tr".equalsIgnoreCase(a) ? "DoomsDay zaten enjekte edildi" : ("pl".equalsIgnoreCase(a) ? "Doomsday jest ju\u017c zinjectowany" : "DoomsDay is already loaded"))) : (n == 311 || n == 312 ? "Failed install hook ".concat(String.valueOf(n)) : "DoomsDay load error: ".concat(String.valueOf(n)))))))))));
        return string;
    }

    public static String b(int n) {
        String string = n == 200 ? "Empty options" : (n == 201 ? "Failed to open pipe" : (n == 202 ? "Failed to read shellcode length from pipe" : (n == 203 ? "Failed to read data length from pipe" : (n == 204 ? "Failed to allocate temp memory for shellcode" : (n == 205 ? "Failed to allocate temp memory for data" : (n == 206 ? "Failed to calculate RX size in shellcode" : (n == 207 ? (fy.h() ? "Failed to reserve memory for shellcode and data" : "Failed to allocate memory for shellcode and data") : (n == 208 ? (fy.h() ? "Failed to commit memory for shellcode" : "Failed to allocate memory for shellcode") : (n == 209 ? (fy.h() ? "Failed to commit memory for data" : "Failed to allocate memory for data") : (n == 210 ? "[!] Failed to allocate correct addresses for shellcode and data" : (n == 211 ? "Failed to protect to RX shellcode" : (n == 212 ? "Failed to find main entry" : (n == 213 ? "Failed to find executable entry" : (n >= 215 && n <= 217 ? "[WINDOWS] Failed to load shellcode: ".concat(String.valueOf(n)) : (n == 219 || n == 220 || n >= -10 && n <= -8 ? "[LINUX] Failed to load shellcode: ".concat(String.valueOf(n)) : (n == 221 || n == 222 ? "[MACOS] Failed to load shellcode: ".concat(String.valueOf(n)) : "Load shellcode error: ".concat(String.valueOf(n))))))))))))))))));
        return string;
    }

    public static String c(int n) {
        if (n == -1000002) {
            return "Could not create pipe";
        }
        if (n == -1000002) {
            return "Not enough privileges";
        }
        if (n == -1000003) {
            return "Could not open process";
        }
        if (n == -1000004) {
            return "Could not allocate memory";
        }
        if (n == -1000005) {
            return "Could not create remote thread";
        }
        if (n == -1000006) {
            return "Cannot attach x64 to x32";
        }
        if (n == -1000007) {
            return "Cannot attach x32 to x64";
        }
        if (n == -1000008) {
            return "Attach is not supported by target process";
        }
        if (n == -1000009) {
            return "Error reading response";
        }
        if (n == -1000011) {
            return "Invalid pid provider";
        }
        if (n == -1000012) {
            return "Process not found";
        }
        if (n == -1000013) {
            return "Failed to change credentials";
        }
        if (n == -1000014) {
            return "Could not start attach mechanism";
        }
        if (n == -1000015) {
            return "Failed to connect socket";
        }
        if (n == -1000016) {
            return "Error write to socket";
        }
        if (n == -1000017) {
            return "Error create socket";
        }
        if (n == -1000018) {
            return "Failed to allocate memory";
        }
        if (n == -1000019) {
            return "Could not create attach trigger";
        }
        if (n != 0 && n != 100) {
            return "Code: ".concat(String.valueOf(n));
        }
        return "";
    }
}
