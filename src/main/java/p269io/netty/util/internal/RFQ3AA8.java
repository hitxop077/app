package p269io.netty.util.internal;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 implements p269io.netty.util.internal.AAnYcst {
    public static final Method aXYSYCVY;
    public static final Field eLbhX59K;
    public static final long eszJ2B0a;
    public static final LNd998w zDWsfFRp = N1vNRFSd.aXYSYCVY(RFQ3AA8.class);

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements PrivilegedAction {
        public final /* synthetic */ ByteBuffer eszJ2B0a;

        public AAnYcst(ByteBuffer byteBuffer) {
            this.eszJ2B0a = byteBuffer;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Throwable run() {
            try {
                RFQ3AA8.eLbhX59K(this.eszJ2B0a);
                return null;
            } catch (Throwable th2) {
                return th2;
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
                Field declaredField = this.eszJ2B0a.getClass().getDeclaredField("cleaner");
                if (U080F.sVizei()) {
                    return declaredField;
                }
                declaredField.setAccessible(true);
                return declaredField;
            } catch (Throwable th2) {
                return th2;
            }
        }
    }

    static {
        Field field;
        Method declaredMethod;
        Object objETQUrp;
        long jAkPTh9t;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
        long j10 = -1;
        Throwable th2 = null;
        try {
            Object objDoPrivileged = AccessController.doPrivileged(new MY3jR(byteBufferAllocateDirect));
            if (objDoPrivileged instanceof Throwable) {
                throw ((Throwable) objDoPrivileged);
            }
            field = (Field) objDoPrivileged;
            if (U080F.sVizei()) {
                jAkPTh9t = VI3TfJlk.akPTh9t(field);
                objETQUrp = VI3TfJlk.eTQUrp(byteBufferAllocateDirect, jAkPTh9t);
            } else {
                objETQUrp = field.get(byteBufferAllocateDirect);
                jAkPTh9t = -1;
            }
            declaredMethod = objETQUrp.getClass().getDeclaredMethod("clean", null);
            declaredMethod.invoke(objETQUrp, null);
            j10 = jAkPTh9t;
            if (th2 == null) {
                zDWsfFRp.debug("java.nio.ByteBuffer.cleaner(): available");
            } else {
                zDWsfFRp.debug("java.nio.ByteBuffer.cleaner(): unavailable", th2);
            }
            eLbhX59K = field;
            eszJ2B0a = j10;
            aXYSYCVY = declaredMethod;
        } catch (Throwable th3) {
            field = null;
            declaredMethod = null;
            th2 = th3;
        }
    }

    public static void eLbhX59K(ByteBuffer byteBuffer) throws IllegalAccessException, InvocationTargetException {
        long j10 = eszJ2B0a;
        Object objETQUrp = j10 == -1 ? eLbhX59K.get(byteBuffer) : VI3TfJlk.eTQUrp(byteBuffer, j10);
        if (objETQUrp != null) {
            aXYSYCVY.invoke(objETQUrp, null);
        }
    }

    public static boolean ivfTYNl() {
        return (eszJ2B0a == -1 && eLbhX59K == null) ? false : true;
    }

    public static void zDWsfFRp(ByteBuffer byteBuffer) {
        Throwable th2 = (Throwable) AccessController.doPrivileged(new AAnYcst(byteBuffer));
        if (th2 != null) {
            VI3TfJlk.qCP0O(th2);
        }
    }

    @Override // p269io.netty.util.internal.AAnYcst
    public void eszJ2B0a(ByteBuffer byteBuffer) {
        if (byteBuffer.isDirect()) {
            if (System.getSecurityManager() != null) {
                zDWsfFRp(byteBuffer);
                return;
            }
            try {
                eLbhX59K(byteBuffer);
            } catch (Throwable th2) {
                VI3TfJlk.qCP0O(th2);
            }
        }
    }
}
