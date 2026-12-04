import com.sun.management.OperatingSystemMXBean;
import java.lang.management.ManagementFactory;

public class dx {
    public static long a() {
        try {
            return ((OperatingSystemMXBean)ManagementFactory.getOperatingSystemMXBean()).getTotalPhysicalMemorySize();
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }
}
