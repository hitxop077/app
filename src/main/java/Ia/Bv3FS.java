package Ia;

import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Bv3FS implements ThreadFactory {
    public static final AtomicInteger fdmP9GD = new AtomicInteger();
    public final boolean gmzPK;
    public final AtomicInteger njNibPNp;
    public final String vo5p9AUA;
    public final ThreadGroup xINpNt2d;
    public final int zYD7SXW6;

    public Bv3FS(Class cls, int i10) {
        this(cls, false, i10);
    }

    public static String aXYSYCVY(Class cls) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(cls, "poolType");
        String strOZ7qYn = p269io.netty.util.internal.H8UuVVi.oZ7qYn(cls);
        int length = strOZ7qYn.length();
        if (length == 0) {
            return SDKConstants.UNKNOWN;
        }
        if (length == 1) {
            return strOZ7qYn.toLowerCase(Locale.US);
        }
        if (!Character.isUpperCase(strOZ7qYn.charAt(0)) || !Character.isLowerCase(strOZ7qYn.charAt(1))) {
            return strOZ7qYn;
        }
        return Character.toLowerCase(strOZ7qYn.charAt(0)) + strOZ7qYn.substring(1);
    }

    public Thread eszJ2B0a(Runnable runnable, String str) {
        return new O5Z56VT6(this.xINpNt2d, runnable, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadEszJ2B0a = eszJ2B0a(NUIvmoc.eszJ2B0a(runnable), this.vo5p9AUA + this.njNibPNp.incrementAndGet());
        try {
            boolean zIsDaemon = threadEszJ2B0a.isDaemon();
            boolean z10 = this.gmzPK;
            if (zIsDaemon != z10) {
                threadEszJ2B0a.setDaemon(z10);
            }
            int priority = threadEszJ2B0a.getPriority();
            int i10 = this.zYD7SXW6;
            if (priority != i10) {
                threadEszJ2B0a.setPriority(i10);
            }
        } catch (Exception unused) {
        }
        return threadEszJ2B0a;
    }

    public Bv3FS(Class cls, boolean z10, int i10) {
        this(aXYSYCVY(cls), z10, i10);
    }

    public Bv3FS(String str, boolean z10, int i10, ThreadGroup threadGroup) {
        this.njNibPNp = new AtomicInteger();
        p269io.netty.util.internal.VVpVRy.eLbhX59K(str, "poolName");
        if (i10 >= 1 && i10 <= 10) {
            this.vo5p9AUA = str + '-' + fdmP9GD.incrementAndGet() + '-';
            this.gmzPK = z10;
            this.zYD7SXW6 = i10;
            this.xINpNt2d = threadGroup;
            return;
        }
        throw new IllegalArgumentException("priority: " + i10 + " (expected: Thread.MIN_PRIORITY <= priority <= Thread.MAX_PRIORITY)");
    }

    public Bv3FS(String str, boolean z10, int i10) {
        this(str, z10, i10, null);
    }
}
