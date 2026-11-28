package p269io.netty.util.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;
import p269io.netty.util.internal.logging.N1vNRFSd;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w implements p269io.netty.util.internal.AAnYcst {
    public static final Method aXYSYCVY;
    public static final p269io.netty.util.internal.logging.LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements PrivilegedAction {
        public final /* synthetic */ ByteBuffer eszJ2B0a;

        public AAnYcst(ByteBuffer byteBuffer) {
            this.eszJ2B0a = byteBuffer;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Exception run() {
            try {
                LNd998w.aXYSYCVY.invoke(VI3TfJlk.n84TFkA9, this.eszJ2B0a);
                return null;
            } catch (IllegalAccessException | InvocationTargetException e10) {
                return e10;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements PrivilegedAction {
        public final /* synthetic */ ByteBuffer eszJ2B0a;

        public MY3jR(ByteBuffer byteBuffer) {
            this.eszJ2B0a = byteBuffer;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                Unsafe unsafe = VI3TfJlk.n84TFkA9;
                Method declaredMethod = unsafe.getClass().getDeclaredMethod("invokeCleaner", ByteBuffer.class);
                declaredMethod.invoke(unsafe, this.eszJ2B0a);
                return declaredMethod;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                return e10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    static {
        Throwable unsupportedOperationException;
        Method method;
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = N1vNRFSd.aXYSYCVY(LNd998w.class);
        eszJ2B0a = lNd998wAXYSYCVY;
        Throwable th2 = null;
        if (VI3TfJlk.ceTXybVl()) {
            Object objDoPrivileged = AccessController.doPrivileged(new MY3jR(ByteBuffer.allocateDirect(1)));
            if (objDoPrivileged instanceof Throwable) {
                unsupportedOperationException = (Throwable) objDoPrivileged;
            } else {
                method = (Method) objDoPrivileged;
            }
            if (th2 == null) {
                lNd998wAXYSYCVY.debug("java.nio.ByteBuffer.cleaner(): available");
            } else {
                lNd998wAXYSYCVY.debug("java.nio.ByteBuffer.cleaner(): unavailable", th2);
            }
            aXYSYCVY = method;
        }
        unsupportedOperationException = new UnsupportedOperationException("sun.misc.Unsafe unavailable");
        th2 = unsupportedOperationException;
        method = null;
        if (th2 == null) {
            lNd998wAXYSYCVY.debug("java.nio.ByteBuffer.cleaner(): available");
        } else {
            lNd998wAXYSYCVY.debug("java.nio.ByteBuffer.cleaner(): unavailable", th2);
        }
        aXYSYCVY = method;
    }

    private static void eLbhX59K(ByteBuffer byteBuffer) {
        Exception exc = (Exception) AccessController.doPrivileged(new AAnYcst(byteBuffer));
        if (exc != null) {
            VI3TfJlk.qCP0O(exc);
        }
    }

    public static boolean zDWsfFRp() {
        return aXYSYCVY != null;
    }

    @Override // p269io.netty.util.internal.AAnYcst
    public void eszJ2B0a(ByteBuffer byteBuffer) {
        if (System.getSecurityManager() != null) {
            eLbhX59K(byteBuffer);
            return;
        }
        try {
            aXYSYCVY.invoke(VI3TfJlk.n84TFkA9, byteBuffer);
        } catch (Throwable th2) {
            VI3TfJlk.qCP0O(th2);
        }
    }
}
