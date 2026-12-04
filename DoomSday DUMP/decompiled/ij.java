import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;

/*
 * Duplicate member names detected
 */
public final class ij {
    private static volatile boolean a;
    private byte[] a;
    private int a;
    private int b;
    private int c;
    private int d;
    private byte[] b;
    private int e;
    public ArrayList a;
    private ArrayList b;

    public static int a(String object, int n, String string, String string2, String string3, String string4, OutputStream outputStream) {
        Process process;
        Object object2 = String.valueOf(System.getProperty("java.home")) + File.separator + "bin" + File.separator + "java";
        ServerSocket serverSocket = new ServerSocket(0);
        serverSocket.setSoTimeout(10000);
        int n2 = serverSocket.getLocalPort();
        try {
            process = new ProcessBuilder(new String[]{"sudo", "-u", object, object2, "-Djava.awt.headless=true", "-XX:-UsePerfData", "-splash:", "-jar", ba.e(), "--jattach=".concat(String.valueOf(n2))}).start();
        }
        catch (Throwable throwable) {
            process = new ProcessBuilder(new String[]{"sudo", "-u", object, object2, "-jar", ba.e(), "--jattach=".concat(String.valueOf(n2))}).start();
        }
        object = serverSocket.accept();
        object2 = new DataOutputStream(((Socket)object).getOutputStream());
        object = new DataInputStream(((Socket)object).getInputStream());
        ((DataOutputStream)object2).writeInt(n);
        ((DataOutputStream)object2).writeUTF(string);
        if (string2 != null) {
            ((DataOutputStream)object2).writeUTF(string2);
        } else {
            ((DataOutputStream)object2).writeUTF("");
        }
        ((DataOutputStream)object2).writeUTF(string3);
        if (string4 != null) {
            ((DataOutputStream)object2).writeUTF(string4);
        } else {
            ((DataOutputStream)object2).writeUTF("");
        }
        ((DataOutputStream)object2).flush();
        n = ((DataInputStream)object).readInt();
        object = ((DataInputStream)object).readUTF();
        try {
            outputStream.write(((String)object).getBytes(Charset.forName("UTF-8")));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        process.waitFor();
        serverSocket.close();
        return n;
    }

    public static void a(String string) {
        block13: {
            Object object = new Socket[1];
            string = string.substring(13);
            Object object2 = new ik((Socket[])object);
            ((Thread)object2).setDaemon(true);
            ((Thread)object2).start();
            object2 = null;
            try {
                try {
                    int n = Integer.parseInt(string);
                    object[0] = object2 = new Socket("localhost", n);
                    DataOutputStream dataOutputStream = new DataOutputStream(((Socket)object2).getOutputStream());
                    object = new DataInputStream(((Socket)object2).getInputStream());
                    int n2 = ((DataInputStream)object).readInt();
                    if (n2 != -1) {
                        new il(n2).start();
                    }
                    n2 = ((DataInputStream)object).readInt();
                    byte[] byArray = new byte[((DataInputStream)object).readInt()];
                    ((DataInputStream)object).readFully(byArray);
                    object = ((DataInputStream)object).readUTF();
                    if (((String)object).length() == 0) {
                        object = null;
                    }
                    cq cq2 = new cq(dataOutputStream);
                    boolean bl = is.a(n2, byArray, (String)object, cq2);
                    dataOutputStream.write(0);
                    dataOutputStream.writeBoolean(bl);
                    ((Socket)object2).close();
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                    try {
                        ((Socket)object2).close();
                    }
                    catch (Throwable throwable2) {}
                    break block13;
                }
            }
            catch (Throwable throwable) {
                try {
                    ((Socket)object2).close();
                }
                catch (Throwable throwable3) {}
                throw throwable;
            }
            try {
                ((Socket)object2).close();
            }
            catch (Throwable throwable) {}
        }
        System.exit(0);
    }

    public static void b(String string) {
        block15: {
            Object object = new Socket[1];
            string = string.substring(8);
            Object object2 = new im((Socket[])object);
            ((Thread)object2).setDaemon(true);
            ((Thread)object2).start();
            object2 = null;
            try {
                try {
                    int n = Integer.parseInt(string);
                    object[0] = object2 = new Socket("localhost", n);
                    DataOutputStream dataOutputStream = new DataOutputStream(((Socket)object2).getOutputStream());
                    object = new DataInputStream(((Socket)object2).getInputStream());
                    int n2 = ((DataInputStream)object).readInt();
                    if (n2 != -1) {
                        new in(n2).start();
                    }
                    n2 = ((DataInputStream)object).readInt();
                    String string2 = ((DataInputStream)object).readUTF();
                    if (string2.length() == 0) {
                        string2 = null;
                    }
                    byte[] byArray = new byte[((DataInputStream)object).readInt()];
                    ((DataInputStream)object).readFully(byArray);
                    String string3 = ((DataInputStream)object).readUTF();
                    if (string3.length() == 0) {
                        string3 = null;
                    }
                    if (((String)(object = ((DataInputStream)object).readUTF())).length() == 0) {
                        object = null;
                    }
                    cq cq2 = new cq(dataOutputStream);
                    boolean bl = is.a(n2, string2, byArray, string3, (String)object, cq2);
                    dataOutputStream.write(0);
                    dataOutputStream.writeBoolean(bl);
                    ((Socket)object2).close();
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                    try {
                        ((Socket)object2).close();
                    }
                    catch (Throwable throwable2) {}
                    break block15;
                }
            }
            catch (Throwable throwable) {
                try {
                    ((Socket)object2).close();
                }
                catch (Throwable throwable3) {}
                throw throwable;
            }
            try {
                ((Socket)object2).close();
            }
            catch (Throwable throwable) {}
        }
        System.exit(0);
    }

    /*
     * Loose catch block
     */
    private static boolean b(int n, String string, byte[] byArray, String string2, String string3, cb cb2) {
        boolean bl;
        a = false;
        ServerSocket serverSocket = new ServerSocket(0);
        serverSocket.setSoTimeout(7500);
        Object object = ba.e();
        cb2.a();
        Object object2 = String.valueOf(System.getProperty("java.home")) + File.separatorChar + "bin" + File.separatorChar + "java";
        object = new ProcessBuilder(new String[]{"pkexec", "env", "DISPLAY=" + System.getenv("DISPLAY"), "XAUTHORITY=" + System.getenv("XAUTHORITY"), object2, "-splash:", "-jar", object, "--jvmti=" + serverSocket.getLocalPort()});
        object2 = new StringBuilder();
        object = ((ProcessBuilder)object).command().toArray(new String[0]);
        int n2 = 0;
        while (n2 < ((String[])object).length) {
            ((StringBuilder)object2).append(object[n2]);
            ((StringBuilder)object2).append(" ");
            ++n2;
        }
        Object object3 = new Socket[1];
        object = Runtime.getRuntime().exec((String[])object);
        object = new io((Process)object, serverSocket, (Socket[])object3, cb2);
        ((Thread)object).setDaemon(true);
        ((Thread)object).start();
        cb2.b();
        object2 = null;
        object3[0] = object2 = serverSocket.accept();
        object3 = new DataOutputStream(((Socket)object2).getOutputStream());
        DataInputStream dataInputStream = new DataInputStream(((Socket)object2).getInputStream());
        ((DataOutputStream)object3).writeInt(-1);
        ((DataOutputStream)object3).writeInt(n);
        if (string != null) {
            ((DataOutputStream)object3).writeUTF(string);
        } else {
            ((DataOutputStream)object3).writeUTF("");
        }
        ((DataOutputStream)object3).writeInt(byArray.length);
        ((FilterOutputStream)object3).write(byArray);
        if (string2 != null) {
            ((DataOutputStream)object3).writeUTF(string2);
        } else {
            ((DataOutputStream)object3).writeUTF("");
        }
        if (string3 != null) {
            ((DataOutputStream)object3).writeUTF(string3);
        } else {
            ((DataOutputStream)object3).writeUTF("");
        }
        ((DataOutputStream)object3).flush();
        while (true) {
            if (!(bl = dataInputStream.read())) break;
            if (bl) {
                String string4 = dataInputStream.readUTF();
                if (string4.length() == 0) {
                    string4 = null;
                }
                RuntimeException runtimeException = null;
                String string5 = dataInputStream.readUTF();
                if (string5.length() != 0) {
                    runtimeException = new RuntimeException(string5);
                }
                cb2.b(string4, runtimeException);
                continue;
            }
            if (!bl) continue;
            long l = dataInputStream.readLong();
            cb2.b(l);
        }
        bl = dataInputStream.readBoolean();
        ((Thread)object).interrupt();
        ((Socket)object2).close();
        serverSocket.close();
        try {
            ((Socket)object2).close();
        }
        catch (Throwable throwable) {}
        try {
            serverSocket.close();
        }
        catch (Throwable throwable) {}
        return bl;
        catch (IOException iOException) {
            block28: {
                try {
                    if (!a) break block28;
                }
                catch (Throwable throwable) {
                    try {
                        ((Socket)object2).close();
                    }
                    catch (Throwable throwable2) {}
                    try {
                        serverSocket.close();
                    }
                    catch (Throwable throwable3) {}
                    throw throwable;
                }
                try {
                    ((Socket)object2).close();
                }
                catch (Throwable throwable) {}
                try {
                    serverSocket.close();
                }
                catch (Throwable throwable) {}
                return false;
            }
            throw iOException;
        }
    }

    private static int a(Process object) {
        int n;
        object = ((Process)object).getInputStream();
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = 0;
        while ((n = ((InputStream)object).read()) >= 0) {
            stringBuilder.append((char)n);
            if (n == 65535 || ++n2 > 100) break;
        }
        object = stringBuilder.toString();
        int n3 = -1;
        try {
            n3 = Integer.parseInt(((String)object).substring(0, ((String)object).indexOf(44)));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return n3;
    }

    /*
     * Exception decompiling
     */
    private static boolean c(int var0, String var1_5, byte[] var2_6, String var3_7, String var4_8, cb var5_9) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[TRYBLOCK]], but top level block is 47[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at software.coley.recaf.services.decompile.cfr.CfrDecompiler.decompileInternal(CfrDecompiler.java:61)
         *     at software.coley.recaf.services.decompile.AbstractJvmDecompiler.decompile(AbstractJvmDecompiler.java:49)
         *     at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
         *     at java.base/java.lang.reflect.Method.invoke(Method.java:565)
         *     at org.jboss.weld.bean.proxy.AbstractBeanInstance.invoke(AbstractBeanInstance.java:39)
         *     at org.jboss.weld.bean.proxy.ProxyMethodHandler.invoke(ProxyMethodHandler.java:109)
         *     at software.coley.recaf.services.decompile.Decompiler$JvmDecompiler$1269202896$Proxy$_$$_WeldClientProxy.decompile(Unknown Source)
         *     at software.coley.recaf.services.decompile.DecompilerManager.lambda$decompile$2(DecompilerManager.java:156)
         *     at java.base/java.util.concurrent.CompletableFuture$AsyncSupply.run(CompletableFuture.java:1789)
         *     at software.coley.recaf.util.threading.ThreadUtil.lambda$wrap$2(ThreadUtil.java:250)
         *     at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1090)
         *     at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:614)
         *     at java.base/java.lang.Thread.run(Thread.java:1474)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static boolean a(int n, byte[] byArray, String string, cb cb2) {
        if (fy.h()) {
            return ij.d(n, byArray, string, cb2);
        }
        if (fy.j() || fy.k()) {
            return ij.c(n, byArray, string, cb2);
        }
        if (fy.i()) {
            return ij.b(n, byArray, string, cb2);
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private static boolean b(int var0, byte[] var1_5, String var2_6, cb var3_7) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[TRYBLOCK]], but top level block is 47[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at software.coley.recaf.services.decompile.cfr.CfrDecompiler.decompileInternal(CfrDecompiler.java:61)
         *     at software.coley.recaf.services.decompile.AbstractJvmDecompiler.decompile(AbstractJvmDecompiler.java:49)
         *     at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
         *     at java.base/java.lang.reflect.Method.invoke(Method.java:565)
         *     at org.jboss.weld.bean.proxy.AbstractBeanInstance.invoke(AbstractBeanInstance.java:39)
         *     at org.jboss.weld.bean.proxy.ProxyMethodHandler.invoke(ProxyMethodHandler.java:109)
         *     at software.coley.recaf.services.decompile.Decompiler$JvmDecompiler$1269202896$Proxy$_$$_WeldClientProxy.decompile(Unknown Source)
         *     at software.coley.recaf.services.decompile.DecompilerManager.lambda$decompile$2(DecompilerManager.java:156)
         *     at java.base/java.util.concurrent.CompletableFuture$AsyncSupply.run(CompletableFuture.java:1789)
         *     at software.coley.recaf.util.threading.ThreadUtil.lambda$wrap$2(ThreadUtil.java:250)
         *     at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1090)
         *     at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:614)
         *     at java.base/java.lang.Thread.run(Thread.java:1474)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Loose catch block
     */
    private static boolean c(int n, byte[] byArray, String string, cb cb2) {
        boolean bl;
        a = false;
        ServerSocket serverSocket = new ServerSocket(0);
        serverSocket.setSoTimeout(7500);
        Object object = ba.e();
        cb2.a();
        Object object2 = String.valueOf(System.getProperty("java.home")) + File.separatorChar + "bin" + File.separatorChar + "java";
        object = new ProcessBuilder(new String[]{"pkexec", "env", "DISPLAY=" + System.getenv("DISPLAY"), "XAUTHORITY=" + System.getenv("XAUTHORITY"), object2, "-splash:", "-jar", object, "--ishellcode=" + serverSocket.getLocalPort()});
        object2 = new StringBuilder();
        object = ((ProcessBuilder)object).command().toArray(new String[0]);
        int n2 = 0;
        while (n2 < ((String[])object).length) {
            ((StringBuilder)object2).append(object[n2]);
            ((StringBuilder)object2).append(" ");
            ++n2;
        }
        Object object3 = new Socket[1];
        object = Runtime.getRuntime().exec((String[])object);
        object = new ip((Process)object, serverSocket, (Socket[])object3, cb2);
        ((Thread)object).setDaemon(true);
        ((Thread)object).start();
        cb2.b();
        object2 = null;
        object3[0] = object2 = serverSocket.accept();
        object3 = new DataOutputStream(((Socket)object2).getOutputStream());
        DataInputStream dataInputStream = new DataInputStream(((Socket)object2).getInputStream());
        ((DataOutputStream)object3).writeInt(-1);
        ((DataOutputStream)object3).writeInt(n);
        ((DataOutputStream)object3).writeInt(byArray.length);
        ((FilterOutputStream)object3).write(byArray);
        if (string != null) {
            ((DataOutputStream)object3).writeUTF(string);
        } else {
            ((DataOutputStream)object3).writeUTF("");
        }
        ((DataOutputStream)object3).flush();
        while (true) {
            if (!(bl = dataInputStream.read())) break;
            if (bl) {
                String string2 = dataInputStream.readUTF();
                if (string2.length() == 0) {
                    string2 = null;
                }
                RuntimeException runtimeException = null;
                String string3 = dataInputStream.readUTF();
                if (string3.length() != 0) {
                    runtimeException = new RuntimeException(string3);
                }
                cb2.b(string2, runtimeException);
                continue;
            }
            if (!bl) continue;
            long l = dataInputStream.readLong();
            cb2.b(l);
        }
        bl = dataInputStream.readBoolean();
        ((Thread)object).interrupt();
        ((Socket)object2).close();
        serverSocket.close();
        try {
            ((Socket)object2).close();
        }
        catch (Throwable throwable) {}
        try {
            serverSocket.close();
        }
        catch (Throwable throwable) {}
        return bl;
        catch (IOException iOException) {
            block24: {
                try {
                    if (!a) break block24;
                }
                catch (Throwable throwable) {
                    try {
                        ((Socket)object2).close();
                    }
                    catch (Throwable throwable2) {}
                    try {
                        serverSocket.close();
                    }
                    catch (Throwable throwable3) {}
                    throw throwable;
                }
                try {
                    ((Socket)object2).close();
                }
                catch (Throwable throwable) {}
                try {
                    serverSocket.close();
                }
                catch (Throwable throwable) {}
                return false;
            }
            throw iOException;
        }
    }

    private static boolean d(int n, byte[] byArray, String string, cb cb2) {
        boolean bl;
        Socket socket;
        ServerSocket serverSocket;
        block21: {
            serverSocket = new ServerSocket(0);
            serverSocket.setSoTimeout(7500);
            socket = null;
            String string2 = ba.e();
            cb2.a();
            int n2 = fj.a((String.valueOf(System.getProperty("java.home")) + File.separator + "bin" + File.separator + "javaw.exe").toCharArray(), ("-splash: -jar \"" + string2 + "\" --ishellcode=" + serverSocket.getLocalPort()).toCharArray());
            cb2.b();
            if (n2 != 1223) break block21;
            serverSocket.close();
            cb2.b(null, new RuntimeException("Failed injection: canceled by user"));
            try {
                serverSocket.close();
            }
            catch (Throwable throwable) {}
            try {
                socket.close();
            }
            catch (Throwable throwable) {}
            return false;
        }
        try {
            socket = serverSocket.accept();
            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
            DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
            dataOutputStream.writeInt(-1);
            dataOutputStream.writeInt(n);
            dataOutputStream.writeInt(byArray.length);
            dataOutputStream.write(byArray);
            if (string != null) {
                dataOutputStream.writeUTF(string);
            } else {
                dataOutputStream.writeUTF("");
            }
            dataOutputStream.flush();
            while (true) {
                if (!(bl = dataInputStream.read())) break;
                if (bl) {
                    String string3 = dataInputStream.readUTF();
                    if (string3.length() == 0) {
                        string3 = null;
                    }
                    RuntimeException runtimeException = null;
                    String string4 = dataInputStream.readUTF();
                    if (string4.length() != 0) {
                        runtimeException = new RuntimeException(string4);
                    }
                    cb2.b(string3, runtimeException);
                    continue;
                }
                if (!bl) continue;
                long l = dataInputStream.readLong();
                cb2.b(l);
            }
            bl = dataInputStream.readBoolean();
            socket.close();
            serverSocket.close();
        }
        catch (Throwable throwable) {
            try {
                serverSocket.close();
            }
            catch (Throwable throwable2) {}
            try {
                socket.close();
            }
            catch (Throwable throwable3) {}
            throw throwable;
        }
        try {
            serverSocket.close();
        }
        catch (Throwable throwable) {}
        try {
            socket.close();
        }
        catch (Throwable throwable) {}
        return bl;
    }

    public static boolean a(int n, String string, byte[] byArray, String string2, String string3, cb cb2) {
        if (fy.h()) {
            return ij.d(n, string, byArray, string2, string3, cb2);
        }
        if (fy.j() || fy.k()) {
            return ij.b(n, string, byArray, string2, string3, cb2);
        }
        if (fy.i()) {
            return ij.c(n, string, byArray, string2, string3, cb2);
        }
        return false;
    }

    private static boolean d(int n, String string, byte[] byArray, String string2, String string3, cb cb2) {
        boolean bl;
        Socket socket;
        ServerSocket serverSocket;
        block25: {
            serverSocket = new ServerSocket(0);
            serverSocket.setSoTimeout(7500);
            socket = null;
            String string4 = ba.e();
            cb2.a();
            int n2 = fj.a((String.valueOf(System.getProperty("java.home")) + File.separator + "bin" + File.separator + "javaw.exe").toCharArray(), ("-splash: -jar \"" + string4 + "\" --jvmti=" + serverSocket.getLocalPort()).toCharArray());
            cb2.b();
            if (n2 != 1223) break block25;
            serverSocket.close();
            cb2.b(null, new RuntimeException("Failed injection: canceled by user"));
            try {
                serverSocket.close();
            }
            catch (Throwable throwable) {}
            try {
                socket.close();
            }
            catch (Throwable throwable) {}
            return false;
        }
        try {
            socket = serverSocket.accept();
            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
            DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
            dataOutputStream.writeInt(-1);
            dataOutputStream.writeInt(n);
            if (string != null) {
                dataOutputStream.writeUTF(string);
            } else {
                dataOutputStream.writeUTF("");
            }
            dataOutputStream.writeInt(byArray.length);
            dataOutputStream.write(byArray);
            if (string2 != null) {
                dataOutputStream.writeUTF(string2);
            } else {
                dataOutputStream.writeUTF("");
            }
            if (string3 != null) {
                dataOutputStream.writeUTF(string3);
            } else {
                dataOutputStream.writeUTF("");
            }
            dataOutputStream.flush();
            while (true) {
                if (!(bl = dataInputStream.read())) break;
                if (bl) {
                    String string5 = dataInputStream.readUTF();
                    if (string5.length() == 0) {
                        string5 = null;
                    }
                    RuntimeException runtimeException = null;
                    String string6 = dataInputStream.readUTF();
                    if (string6.length() != 0) {
                        runtimeException = new RuntimeException(string6);
                    }
                    cb2.b(string5, runtimeException);
                    continue;
                }
                if (!bl) continue;
                long l = dataInputStream.readLong();
                cb2.b(l);
            }
            bl = dataInputStream.readBoolean();
            socket.close();
            serverSocket.close();
        }
        catch (Throwable throwable) {
            try {
                serverSocket.close();
            }
            catch (Throwable throwable2) {}
            try {
                socket.close();
            }
            catch (Throwable throwable3) {}
            throw throwable;
        }
        try {
            serverSocket.close();
        }
        catch (Throwable throwable) {}
        try {
            socket.close();
        }
        catch (Throwable throwable) {}
        return bl;
    }

    static /* synthetic */ void a() {
        a = true;
    }

    public ij() {
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public ij(byte[] byArray, int n, byte[] byArray2) {
        this.e = n;
        this.b = byArray2;
        this.a = new byte[2];
        this.a(byArray);
    }

    private void a(byte[] byArray) {
        byte[] byArray2 = byArray;
        ij ij2 = this;
        ij2.a[0] = byArray2[0];
        ij2.a[1] = byArray2[1];
        byte by = byArray2[3];
        ij2.a = by & 0xF;
        ij2.b = byArray2[6] << 8 | byArray2[7];
        ij2.c = byArray2[8] << 8 | byArray2[9];
        ij2.d = byArray2[10] << 8 | byArray2[11];
        ij2 = this;
        int n = 0;
        while (n < 2) {
            if (ij2.a[n] != ij2.b[n]) {
                throw new RuntimeException("The response ID and the request ID do not match");
            }
            ++n;
        }
        switch (this.a) {
            case 1: {
                throw new RuntimeException("The name server was unable to interpret the query");
            }
            case 2: {
                throw new RuntimeException("Server failure: the name server was unable to process the query due to a problem with the name server");
            }
            case 3: {
                throw new RuntimeException("NOTFOUND");
            }
            case 4: {
                throw new RuntimeException("Not implemented: The name server does not support the requested kind of query");
            }
            case 5: {
                throw new RuntimeException("Refused: the name server refuses to perform the requested operation for policy reasons");
            }
        }
        int n2 = this.e;
        this.a = new ArrayList();
        n = 0;
        while (n < this.b) {
            this.a.add(new aw(byArray, n2));
            n2 = ((aw)this.a.get(n)).a();
            if (n2 == -1) {
                this.a.remove(n);
                break;
            }
            ++n;
        }
        n = this.b;
        while (n < this.c + this.b) {
            this.a.add(new aw(byArray, n2));
            n2 = ((aw)this.a.get(n)).a();
            if (n2 == -1) {
                this.a.remove(n);
                break;
            }
            ++n;
        }
        this.b = new ArrayList();
        n = 0;
        while (n < this.d) {
            this.b.add(new aw(byArray, n2));
            n2 = ((aw)this.b.get(n)).a();
            if (n2 == -1) {
                this.a.remove(n);
                return;
            }
            ++n;
        }
    }

    public final boolean a() {
        return this.a.size() == 0;
    }
}
