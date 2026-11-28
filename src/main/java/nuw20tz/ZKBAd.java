package nuw20tz;

import android.os.Handler;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.Xad7syi;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZKBAd implements o6e1e5.Gyx10a {
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR akPTh9t;
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR bzHsCEa;
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR gOqrBax;
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR jNLC3lHE;
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR kOOHmYh;
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR oqgjooY;
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR wZvYQ;
    public final androidx.camera.core.impl.OTtpwH fIz14cTt;
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR sVizei = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camerax.core.appConfig.cameraFactoryProvider", androidx.camera.core.impl.I1KGSb0S.MY3jR.class);
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR m7KrVcu = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camerax.core.appConfig.deviceSurfaceManagerProvider", androidx.camera.core.impl.RNKsLmd.MY3jR.class);
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR rrOpSI = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camerax.core.appConfig.useCaseConfigFactoryProvider", CkUmZ9.RFQ3AA8.class);
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR hOK23P5 = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camerax.core.appConfig.cameraExecutor", Executor.class);
    public static final androidx.camera.core.impl.D4KLUvX.MY3jR yiLiUsMh = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camerax.core.appConfig.schedulerHandler", Handler.class);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        ZKBAd getCameraXConfig();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final androidx.camera.core.impl.B7jyquGm eszJ2B0a;

        public MY3jR() {
            this(androidx.camera.core.impl.B7jyquGm.zlPyDfl());
        }

        public androidx.camera.core.impl.MkXy0K3 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public MY3jR dUI84(Class cls) {
            aXYSYCVY().f4bPf(o6e1e5.Gyx10a.ydGaB1bU, cls);
            if (aXYSYCVY().zDWsfFRp(o6e1e5.Gyx10a.sgXstV, null) == null) {
                oZ7qYn(cls.getCanonicalName() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + UUID.randomUUID());
            }
            return this;
        }

        public MY3jR eLbhX59K(androidx.camera.core.impl.I1KGSb0S.MY3jR mY3jR) {
            aXYSYCVY().f4bPf(ZKBAd.sVizei, mY3jR);
            return this;
        }

        public ZKBAd eszJ2B0a() {
            return new ZKBAd(androidx.camera.core.impl.OTtpwH.baBvqf(this.eszJ2B0a));
        }

        public MY3jR ivfTYNl(androidx.camera.core.impl.RNKsLmd.MY3jR mY3jR) {
            aXYSYCVY().f4bPf(ZKBAd.m7KrVcu, mY3jR);
            return this;
        }

        public MY3jR oZ7qYn(String str) {
            aXYSYCVY().f4bPf(o6e1e5.Gyx10a.sgXstV, str);
            return this;
        }

        public MY3jR osx7Pl0E(boolean z10) {
            aXYSYCVY().f4bPf(ZKBAd.oqgjooY, Boolean.valueOf(z10));
            return this;
        }

        public MY3jR rjljd6i(CkUmZ9.RFQ3AA8 rfq3aa8) {
            aXYSYCVY().f4bPf(ZKBAd.rrOpSI, rfq3aa8);
            return this;
        }

        public MY3jR zDWsfFRp(int i10) {
            aXYSYCVY().f4bPf(ZKBAd.akPTh9t, Integer.valueOf(i10));
            return this;
        }

        public MY3jR(androidx.camera.core.impl.B7jyquGm b7jyquGm) {
            this.eszJ2B0a = b7jyquGm;
            Class cls = (Class) b7jyquGm.zDWsfFRp(o6e1e5.Gyx10a.ydGaB1bU, null);
            if (cls == null || cls.equals(GMtmhHQ.class)) {
                dUI84(GMtmhHQ.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    static {
        Class cls = Integer.TYPE;
        gOqrBax = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camerax.core.appConfig.minimumLoggingLevel", cls);
        bzHsCEa = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camerax.core.appConfig.availableCamerasLimiter", JmXmcSi.class);
        jNLC3lHE = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE);
        kOOHmYh = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camerax.core.appConfig.cameraProviderInitRetryPolicy", CpUzy.class);
        wZvYQ = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camerax.core.appConfig.quirksSettings", Xad7syi.class);
        akPTh9t = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camerax.core.appConfig.configImplType", cls);
        oqgjooY = androidx.camera.core.impl.D4KLUvX.MY3jR.eszJ2B0a("camerax.core.appConfig.repeatingStreamForced", Boolean.TYPE);
    }

    public ZKBAd(androidx.camera.core.impl.OTtpwH oTtpwH) {
        this.fIz14cTt = oTtpwH;
    }

    public boolean ajI4U() {
        return ((Boolean) this.fIz14cTt.zDWsfFRp(oqgjooY, Boolean.TRUE)).booleanValue();
    }

    public androidx.camera.core.impl.I1KGSb0S.MY3jR baBvqf(androidx.camera.core.impl.I1KGSb0S.MY3jR mY3jR) {
        return (androidx.camera.core.impl.I1KGSb0S.MY3jR) this.fIz14cTt.zDWsfFRp(sVizei, mY3jR);
    }

    public Xad7syi cn2fu() {
        return (Xad7syi) this.fIz14cTt.zDWsfFRp(wZvYQ, null);
    }

    public JmXmcSi dhljW(JmXmcSi jmXmcSi) {
        return (JmXmcSi) this.fIz14cTt.zDWsfFRp(bzHsCEa, jmXmcSi);
    }

    public CkUmZ9.RFQ3AA8 e13FQ6(CkUmZ9.RFQ3AA8 rfq3aa8) {
        return (CkUmZ9.RFQ3AA8) this.fIz14cTt.zDWsfFRp(rrOpSI, rfq3aa8);
    }

    public int gbFHS2() {
        return ((Integer) this.fIz14cTt.zDWsfFRp(akPTh9t, -1)).intValue();
    }

    @Override // androidx.camera.core.impl.ArqY6z
    public androidx.camera.core.impl.D4KLUvX getConfig() {
        return this.fIz14cTt;
    }

    public CpUzy oFBLnx7() {
        CpUzy cpUzy = (CpUzy) this.fIz14cTt.zDWsfFRp(kOOHmYh, CpUzy.aXYSYCVY);
        Objects.requireNonNull(cpUzy);
        return cpUzy;
    }

    public Executor pXVfQS(Executor executor) {
        return (Executor) this.fIz14cTt.zDWsfFRp(hOK23P5, executor);
    }

    public Handler qCP0O(Handler handler) {
        return (Handler) this.fIz14cTt.zDWsfFRp(yiLiUsMh, handler);
    }

    public androidx.camera.core.impl.RNKsLmd.MY3jR supclA(androidx.camera.core.impl.RNKsLmd.MY3jR mY3jR) {
        return (androidx.camera.core.impl.RNKsLmd.MY3jR) this.fIz14cTt.zDWsfFRp(m7KrVcu, mY3jR);
    }

    public long zlPyDfl() {
        return ((Long) this.fIz14cTt.zDWsfFRp(jNLC3lHE, -1L)).longValue();
    }
}
