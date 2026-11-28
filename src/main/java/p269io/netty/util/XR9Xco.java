package p269io.netty.util;

import java.lang.reflect.Constructor;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XR9Xco {
    public static final LNd998w eszJ2B0a = N1vNRFSd.aXYSYCVY(XR9Xco.class);
    public static volatile XR9Xco aXYSYCVY = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XR9Xco {
        public final Constructor eLbhX59K;
        public final Constructor zDWsfFRp;

        public MY3jR() {
            String strAXYSYCVY;
            try {
                strAXYSYCVY = LksRT6.aXYSYCVY("io.netty.customResourceLeakDetector");
            } catch (Throwable th2) {
                XR9Xco.eszJ2B0a.error("Could not access System property: io.netty.customResourceLeakDetector", th2);
                strAXYSYCVY = null;
            }
            if (strAXYSYCVY == null) {
                this.zDWsfFRp = null;
                this.eLbhX59K = null;
            } else {
                this.eLbhX59K = osx7Pl0E(strAXYSYCVY);
                this.zDWsfFRp = ivfTYNl(strAXYSYCVY);
            }
        }

        public static Constructor ivfTYNl(String str) {
            try {
                Class<?> cls = Class.forName(str, true, U080F.ydGaB1bU());
                if (Jg4Z0Io9.class.isAssignableFrom(cls)) {
                    return cls.getConstructor(Class.class, Integer.TYPE);
                }
                XR9Xco.eszJ2B0a.error("Class {} does not inherit from ResourceLeakDetector.", str);
                return null;
            } catch (Throwable th2) {
                XR9Xco.eszJ2B0a.error("Could not load custom resource leak detector class provided: {}", str, th2);
                return null;
            }
        }

        public static Constructor osx7Pl0E(String str) {
            try {
                Class<?> cls = Class.forName(str, true, U080F.ydGaB1bU());
                if (Jg4Z0Io9.class.isAssignableFrom(cls)) {
                    return cls.getConstructor(Class.class, Integer.TYPE, Long.TYPE);
                }
                XR9Xco.eszJ2B0a.error("Class {} does not inherit from ResourceLeakDetector.", str);
                return null;
            } catch (Throwable th2) {
                XR9Xco.eszJ2B0a.error("Could not load custom resource leak detector class provided: {}", str, th2);
                return null;
            }
        }

        @Override // p269io.netty.util.XR9Xco
        public Jg4Z0Io9 zDWsfFRp(Class cls, int i10) {
            Constructor constructor = this.zDWsfFRp;
            if (constructor != null) {
                try {
                    Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) constructor.newInstance(cls, Integer.valueOf(i10));
                    XR9Xco.eszJ2B0a.debug("Loaded custom ResourceLeakDetector: {}", this.zDWsfFRp.getDeclaringClass().getName());
                    return jg4Z0Io9;
                } catch (Throwable th2) {
                    XR9Xco.eszJ2B0a.error("Could not load custom resource leak detector provided: {} with the given resource: {}", this.zDWsfFRp.getDeclaringClass().getName(), cls, th2);
                }
            }
            Jg4Z0Io9 jg4Z0Io10 = new Jg4Z0Io9(cls, i10);
            XR9Xco.eszJ2B0a.debug("Loaded default ResourceLeakDetector: {}", jg4Z0Io10);
            return jg4Z0Io10;
        }
    }

    public static XR9Xco aXYSYCVY() {
        return aXYSYCVY;
    }

    public final Jg4Z0Io9 eLbhX59K(Class cls) {
        return zDWsfFRp(cls, Jg4Z0Io9.oZ7qYn);
    }

    public abstract Jg4Z0Io9 zDWsfFRp(Class cls, int i10);
}
