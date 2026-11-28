package p269io.netty.util;

import p269io.netty.util.internal.H8UuVVi;
import p269io.netty.util.internal.VVpVRy;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ReferenceCountUtil {
    private static final LNd998w logger = N1vNRFSd.aXYSYCVY(ReferenceCountUtil.class);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Runnable {
        public final JmXmcSi njNibPNp;
        public final int vo5p9AUA;

        public MY3jR(JmXmcSi jmXmcSi, int i10) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.njNibPNp.release(this.vo5p9AUA)) {
                    ReferenceCountUtil.logger.debug("Released: {}", this);
                } else {
                    ReferenceCountUtil.logger.warn("Non-zero refCnt: {}", this);
                }
            } catch (Exception e10) {
                ReferenceCountUtil.logger.warn("Failed to release an object: {}", this.njNibPNp, e10);
            }
        }

        public String toString() {
            return H8UuVVi.rjljd6i(this.njNibPNp) + ".release(" + this.vo5p9AUA + ") refCnt: " + this.njNibPNp.refCnt();
        }
    }

    static {
        Jg4Z0Io9.zDWsfFRp(ReferenceCountUtil.class, "touch");
    }

    private ReferenceCountUtil() {
    }

    public static int refCnt(Object obj) {
        if (obj instanceof JmXmcSi) {
            return ((JmXmcSi) obj).refCnt();
        }
        return -1;
    }

    public static boolean release(Object obj) {
        if (obj instanceof JmXmcSi) {
            return ((JmXmcSi) obj).release();
        }
        return false;
    }

    @Deprecated
    public static <T> T releaseLater(T t10) {
        return (T) releaseLater(t10, 1);
    }

    public static <T> T retain(T t10) {
        return t10 instanceof JmXmcSi ? (T) ((JmXmcSi) t10).retain() : t10;
    }

    public static void safeRelease(Object obj) {
        try {
            release(obj);
        } catch (Throwable th2) {
            logger.warn("Failed to release a message: {}", obj, th2);
        }
    }

    public static <T> T touch(T t10) {
        return t10 instanceof JmXmcSi ? (T) ((JmXmcSi) t10).touch() : t10;
    }

    @Deprecated
    public static <T> T releaseLater(T t10, int i10) {
        VVpVRy.osx7Pl0E(i10, "decrement");
        if (t10 instanceof JmXmcSi) {
            RkdvoZ.ivfTYNl(Thread.currentThread(), new MY3jR((JmXmcSi) t10, i10));
        }
        return t10;
    }

    public static boolean release(Object obj, int i10) {
        VVpVRy.osx7Pl0E(i10, "decrement");
        if (obj instanceof JmXmcSi) {
            return ((JmXmcSi) obj).release(i10);
        }
        return false;
    }

    public static <T> T retain(T t10, int i10) {
        VVpVRy.osx7Pl0E(i10, "increment");
        return t10 instanceof JmXmcSi ? (T) ((JmXmcSi) t10).retain(i10) : t10;
    }

    public static void safeRelease(Object obj, int i10) {
        try {
            VVpVRy.osx7Pl0E(i10, "decrement");
            release(obj, i10);
        } catch (Throwable th2) {
            LNd998w lNd998w = logger;
            if (lNd998w.isWarnEnabled()) {
                lNd998w.warn("Failed to release a message: {} (decrement: {})", obj, Integer.valueOf(i10), th2);
            }
        }
    }

    public static <T> T touch(T t10, Object obj) {
        return t10 instanceof JmXmcSi ? (T) ((JmXmcSi) t10).touch(obj) : t10;
    }
}
