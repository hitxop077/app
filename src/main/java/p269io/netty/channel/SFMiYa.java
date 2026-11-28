package p269io.netty.channel;

import Ia.Gyx10a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.SocketAddress;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.Map;
import java.util.WeakHashMap;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class SFMiYa {
    public static final LNd998w eszJ2B0a = N1vNRFSd.aXYSYCVY(SFMiYa.class);
    public static final Gyx10a aXYSYCVY = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements PrivilegedExceptionAction {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ Class[] eLbhX59K;
        public final /* synthetic */ Class eszJ2B0a;

        public AAnYcst(Class cls, String str, Class[] clsArr) {
            this.eszJ2B0a = cls;
            this.aXYSYCVY = str;
            this.eLbhX59K = clsArr;
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Boolean run() {
            try {
                return Boolean.valueOf(this.eszJ2B0a.getMethod(this.aXYSYCVY, this.eLbhX59K).isAnnotationPresent(RFQ3AA8.class));
            } catch (NoSuchMethodException e10) {
                if (SFMiYa.eszJ2B0a.isDebugEnabled()) {
                    SFMiYa.eszJ2B0a.debug("Class {} missing method {}, assume we can not skip execution", this.eszJ2B0a, this.aXYSYCVY, e10);
                }
                return Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Gyx10a {
        @Override // Ia.Gyx10a
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public Map ivfTYNl() {
            return new WeakHashMap(32);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface RFQ3AA8 {
    }

    public static boolean aXYSYCVY(Class cls, String str, Class... clsArr) {
        return ((Boolean) AccessController.doPrivileged(new AAnYcst(cls, str, clsArr))).booleanValue();
    }

    public static int eLbhX59K(Class cls) {
        Map map = (Map) aXYSYCVY.aXYSYCVY();
        Integer numValueOf = (Integer) map.get(cls);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(zDWsfFRp(cls));
            map.put(cls, numValueOf);
        }
        return numValueOf.intValue();
    }

    public static int zDWsfFRp(Class cls) throws Throwable {
        int i10 = 1;
        try {
            if (VI3TfJlk.class.isAssignableFrom(cls)) {
                i10 = aXYSYCVY(cls, "channelRegistered", VVpVRy.class) ? 509 : 511;
                if (aXYSYCVY(cls, "channelUnregistered", VVpVRy.class)) {
                    i10 &= -5;
                }
                if (aXYSYCVY(cls, "channelActive", VVpVRy.class)) {
                    i10 &= -9;
                }
                if (aXYSYCVY(cls, "channelInactive", VVpVRy.class)) {
                    i10 &= -17;
                }
                if (aXYSYCVY(cls, "channelRead", VVpVRy.class, Object.class)) {
                    i10 &= -33;
                }
                if (aXYSYCVY(cls, "channelReadComplete", VVpVRy.class)) {
                    i10 &= -65;
                }
                if (aXYSYCVY(cls, "channelWritabilityChanged", VVpVRy.class)) {
                    i10 &= -257;
                }
                if (aXYSYCVY(cls, "userEventTriggered", VVpVRy.class, Object.class)) {
                    i10 &= -129;
                }
            }
            if (JmXmcSi.class.isAssignableFrom(cls)) {
                i10 |= 130561;
                if (aXYSYCVY(cls, "bind", VVpVRy.class, SocketAddress.class, IMpOqqn.class)) {
                    i10 &= -513;
                }
                if (aXYSYCVY(cls, "connect", VVpVRy.class, SocketAddress.class, SocketAddress.class, IMpOqqn.class)) {
                    i10 &= -1025;
                }
                if (aXYSYCVY(cls, "disconnect", VVpVRy.class, IMpOqqn.class)) {
                    i10 &= -2049;
                }
                if (aXYSYCVY(cls, p497q7.SFMiYa.CLOSE_ACTION, VVpVRy.class, IMpOqqn.class)) {
                    i10 &= -4097;
                }
                if (aXYSYCVY(cls, "deregister", VVpVRy.class, IMpOqqn.class)) {
                    i10 &= -8193;
                }
                if (aXYSYCVY(cls, p497q7.SFMiYa.READ, VVpVRy.class)) {
                    i10 &= -16385;
                }
                if (aXYSYCVY(cls, p497q7.SFMiYa.WRITE, VVpVRy.class, Object.class, IMpOqqn.class)) {
                    i10 = (-32769) & i10;
                }
                if (aXYSYCVY(cls, "flush", VVpVRy.class)) {
                    i10 = (-65537) & i10;
                }
            }
            return aXYSYCVY(cls, "exceptionCaught", VVpVRy.class, Throwable.class) ? i10 & (-2) : i10;
        } catch (Exception e10) {
            U080F.o2Yc6s8(e10);
            return i10;
        }
    }
}
