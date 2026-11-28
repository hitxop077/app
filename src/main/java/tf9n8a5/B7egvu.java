package tf9n8a5;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import kotlin.collections.ArraysKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class B7egvu {
    public static final int aXYSYCVY() {
        return aXYSYCVY() + 1;
    }

    /* JADX INFO: Infinite loop detected, blocks: 6, insns: 0 */
    public static void eszJ2B0a() {
        switch (Random.INSTANCE.nextInt(0, 12)) {
            case 0:
                int i10 = new int[]{1, 2, 3, 4, 5}[1000000];
                break;
            case 1:
                int i11 = 10 / 0;
                break;
            case 2:
                Intrinsics.checkNotNull(null);
                throw null;
            case 3:
                while (true) {
                    new ArrayList().add(new byte[1048576]);
                }
                break;
            case 4:
                aXYSYCVY();
                break;
            case 5:
                while (true) {
                    new ArrayList().add(new byte[1048576]);
                }
                break;
            case 6:
                break;
            case 7:
            default:
                throw new RuntimeException("Default crash type triggered");
            case 8:
                ThreadsKt.thread$default(false, false, null, null, 0, LoLNhIF.ihueSqAL, 31, null);
                Thread.sleep(100L);
                throw new RuntimeException("Thread termination fallback crash");
            case 9:
                new FileInputStream(new File("/system/build.prop")).read();
                break;
            case 10:
                try {
                    System.loadLibrary("nonexistent_library");
                } catch (UnsatisfiedLinkError e10) {
                    throw new RuntimeException("Native library crash fallback", e10);
                }
                break;
            case 11:
                throw new AssertionError("Assertion failure");
        }
        try {
            StackTraceElement[] stackTrace = new Throwable("sx-caller-trace").getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
            if (stackTraceElement != null) {
                stackTraceElement.getClassName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getMethodName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getFileName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getLineNumber();
            }
            ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
        } catch (Throwable unused) {
        }
    }
}
