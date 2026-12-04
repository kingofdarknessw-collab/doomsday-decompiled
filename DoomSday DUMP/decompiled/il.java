import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

final class il
extends Thread {
    private final /* synthetic */ int a;

    il(int n) {
        this.a = n;
    }

    public final void run() {
        try {
            File file = new File(System.getProperty("java.io.tmpdir"), String.valueOf(System.nanoTime()) + "close_terminal.txt");
            String string = file.getAbsolutePath();
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            bufferedWriter.append("tell application \"Terminal\"");
            bufferedWriter.newLine();
            bufferedWriter.append("    close (every window whose id is " + this.a + ")");
            bufferedWriter.newLine();
            bufferedWriter.append("end tell");
            bufferedWriter.close();
            file.setExecutable(true);
            new ProcessBuilder("osascript", string).start().waitFor();
            file.delete();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }
}
