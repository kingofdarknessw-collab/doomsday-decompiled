import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/*
 * Duplicate member names detected
 */
public class kg {
    private static Method a;
    private static final ClassLoader a;
    private static boolean a;

    static {
        if (System.getProperty("os.name").toLowerCase().contains("windows")) {
            String string = System.getProperty("java.vm.name").contains("Client VM") ? "/bin/client/jvm.dll" : "/bin/server/jvm.dll";
            try {
                System.load(String.valueOf(System.getProperty("java.home")) + string);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                throw new RuntimeException("Cannot find jvm.dll. Unsupported JVM?");
            }
            a = kg.class.getClassLoader();
        } else {
            a = null;
        }
        try {
            a = ClassLoader.class.getDeclaredMethod("findNative", ClassLoader.class, String.class);
            a.setAccessible(true);
            a = true;
        }
        catch (Throwable throwable) {}
    }

    public static boolean a() {
        return a;
    }

    public static long a(String string) {
        if (!a) {
            return 0L;
        }
        try {
            return (Long)a.invoke(null, a, string);
        }
        catch (InvocationTargetException invocationTargetException) {
            throw new RuntimeException(invocationTargetException.getTargetException());
        }
        catch (IllegalAccessException illegalAccessException) {
            throw new RuntimeException(illegalAccessException);
        }
    }
}
