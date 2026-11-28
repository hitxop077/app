package w1kfa9;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class JWMyM {
    public final androidx.lifecycle.AfGFIA aXYSYCVY;
    public boolean dUI84;
    public final androidx.lifecycle.AfGFIA eLbhX59K;
    public final LksRT6 eszJ2B0a;
    public final Executor ivfTYNl;
    public int oZ7qYn;
    public boolean osx7Pl0E;
    public boolean q1ORKN;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR qLLw0g;
    public int rjljd6i;
    public final boolean zDWsfFRp;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR zPJpxWz;

    public JWMyM(LksRT6 lksRT6, androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, Executor executor) {
        this.eszJ2B0a = lksRT6;
        this.ivfTYNl = executor;
        Objects.requireNonNull(gMtmhHQ);
        boolean zEszJ2B0a = pahtxf.W7Cnq5.eszJ2B0a(new Db8eU7XV(gMtmhHQ));
        this.zDWsfFRp = zEszJ2B0a;
        boolean zOZ7qYn = gMtmhHQ.oZ7qYn();
        this.dUI84 = zOZ7qYn;
        int iELbhX59K = (zEszJ2B0a && zOZ7qYn) ? gMtmhHQ.eLbhX59K() : 0;
        this.oZ7qYn = iELbhX59K;
        this.rjljd6i = iELbhX59K;
        this.aXYSYCVY = new androidx.lifecycle.AfGFIA(0);
        this.eLbhX59K = new androidx.lifecycle.AfGFIA(Integer.valueOf(this.oZ7qYn));
        lksRT6.wtGiK9b(new LksRT6.RFQ3AA8() { // from class: w1kfa9.Ic4QO
            @Override // w1kfa9.LksRT6.RFQ3AA8
            public final boolean eszJ2B0a(TotalCaptureResult totalCaptureResult) {
                return JWMyM.aXYSYCVY(this.eszJ2B0a, totalCaptureResult);
            }
        });
    }

    public static /* synthetic */ boolean aXYSYCVY(JWMyM jWMyM, TotalCaptureResult totalCaptureResult) {
        Integer num;
        if (jWMyM.qLLw0g != null) {
            Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num2 != null && num2.intValue() == 2) == jWMyM.q1ORKN) {
                jWMyM.qLLw0g.eLbhX59K(null);
                jWMyM.qLLw0g = null;
            }
        }
        if (jWMyM.dUI84 && Build.VERSION.SDK_INT >= 35 && jWMyM.zPJpxWz != null && (num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STRENGTH_LEVEL)) != null && num.intValue() == jWMyM.rjljd6i) {
            jWMyM.zPJpxWz.eLbhX59K(null);
            jWMyM.zPJpxWz = null;
        }
        return false;
    }

    public static /* synthetic */ Object eLbhX59K(final JWMyM jWMyM, final int i10, boolean z10, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        jWMyM.ivfTYNl.execute(new Runnable() { // from class: w1kfa9.Kzoay5
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.ivfTYNl(mY3jR, i10);
            }
        });
        return "enableTorch: " + z10;
    }

    public androidx.lifecycle.ZKBAd dUI84() {
        return this.aXYSYCVY;
    }

    public void ivfTYNl(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, int i10) {
        if (!this.zDWsfFRp) {
            if (mY3jR != null) {
                mY3jR.osx7Pl0E(new IllegalStateException("No flash unit"));
                return;
            }
            return;
        }
        if (!this.osx7Pl0E) {
            qLLw0g(0);
            if (mY3jR != null) {
                mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
                return;
            }
            return;
        }
        if (this.eszJ2B0a.dhljW()) {
            if (mY3jR != null) {
                mY3jR.osx7Pl0E(new IllegalStateException("Torch can not be enabled when low-light boost is on!"));
                return;
            }
            return;
        }
        this.q1ORKN = i10 != 0;
        this.eszJ2B0a.z3luKc(i10);
        qLLw0g(i10);
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2 = this.qLLw0g;
        if (mY3jR2 != null) {
            mY3jR2.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("There is a new enableTorch being set"));
        }
        this.qLLw0g = mY3jR;
    }

    public androidx.lifecycle.ZKBAd oZ7qYn() {
        return this.eLbhX59K;
    }

    public void osx7Pl0E() {
        if (this.q1ORKN) {
            this.q1ORKN = false;
            qLLw0g(0);
        }
    }

    public final void qLLw0g(int i10) {
        zPJpxWz(this.aXYSYCVY, Integer.valueOf(i10 != 1 ? 0 : 1));
    }

    public void rjljd6i(boolean z10) {
        if (this.osx7Pl0E == z10) {
            return;
        }
        this.osx7Pl0E = z10;
        if (z10) {
            return;
        }
        if (this.q1ORKN) {
            this.q1ORKN = false;
            this.rjljd6i = this.oZ7qYn;
            this.eszJ2B0a.z3luKc(0);
            qLLw0g(0);
            zPJpxWz(this.eLbhX59K, Integer.valueOf(this.oZ7qYn));
        }
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.qLLw0g;
        if (mY3jR != null) {
            mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
            this.qLLw0g = null;
        }
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2 = this.zPJpxWz;
        if (mY3jR2 != null) {
            mY3jR2.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
            this.zPJpxWz = null;
        }
    }

    public final void zPJpxWz(androidx.lifecycle.AfGFIA afGFIA, Object obj) {
        if (irvr1b.LksRT6.zDWsfFRp()) {
            afGFIA.setValue(obj);
        } else {
            afGFIA.postValue(obj);
        }
    }

    public kh5243.N1vNRFSd zDWsfFRp(final boolean z10) {
        if (!this.zDWsfFRp) {
            nuw20tz.BcXKTU.eszJ2B0a(cGjUweLtXwkulA.BgtO, "Unable to enableTorch due to there is no flash unit.");
            return z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("No flash unit"));
        }
        qLLw0g(z10 ? 1 : 0);
        final int i10 = z10 ? 1 : 0;
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.RVhqXS
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return JWMyM.eLbhX59K(this.eszJ2B0a, i10, z10, mY3jR);
            }
        });
    }
}
