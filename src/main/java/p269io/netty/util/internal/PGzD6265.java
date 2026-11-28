package p269io.netty.util.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PGzD6265 {
    public static boolean aXYSYCVY() {
        return U080F.gbFHS2() >= 7;
    }

    public static String eLbhX59K(Throwable th2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(byteArrayOutputStream);
        th2.printStackTrace(printStream);
        printStream.flush();
        try {
            return new String(byteArrayOutputStream.toByteArray());
        } finally {
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void eszJ2B0a(Throwable th2, Throwable th3) {
        if (aXYSYCVY()) {
            th2.addSuppressed(th3);
        }
    }

    public static Throwable zDWsfFRp(Throwable th2, Class cls, String str) {
        th2.setStackTrace(new StackTraceElement[]{new StackTraceElement(cls.getName(), str, null, -1)});
        return th2;
    }
}
