package w1kfa9;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class TL9Sj {
    public final Executor aXYSYCVY;
    public final Qx6rZux1 eLbhX59K;
    public final LksRT6 eszJ2B0a;
    public final AAnYcst ivfTYNl;
    public final androidx.lifecycle.AfGFIA zDWsfFRp;
    public boolean osx7Pl0E = false;
    public LksRT6.RFQ3AA8 dUI84 = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        float aXYSYCVY();

        Rect dUI84();

        float eLbhX59K();

        void eszJ2B0a(TotalCaptureResult totalCaptureResult);

        void ivfTYNl(n0wir8t.MY3jR.C1570MY3jR c1570MY3jR);

        void osx7Pl0E();

        void zDWsfFRp(float f10, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements LksRT6.RFQ3AA8 {
        public MY3jR() {
        }

        @Override // w1kfa9.LksRT6.RFQ3AA8
        public boolean eszJ2B0a(TotalCaptureResult totalCaptureResult) {
            TL9Sj.this.ivfTYNl.eszJ2B0a(totalCaptureResult);
            return false;
        }
    }

    public TL9Sj(LksRT6 lksRT6, androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, Executor executor) {
        this.eszJ2B0a = lksRT6;
        this.aXYSYCVY = executor;
        AAnYcst aAnYcstOsx7Pl0E = osx7Pl0E(gMtmhHQ);
        this.ivfTYNl = aAnYcstOsx7Pl0E;
        Qx6rZux1 qx6rZux1 = new Qx6rZux1(aAnYcstOsx7Pl0E.eLbhX59K(), aAnYcstOsx7Pl0E.aXYSYCVY());
        this.eLbhX59K = qx6rZux1;
        qx6rZux1.osx7Pl0E(1.0f);
        this.zDWsfFRp = new androidx.lifecycle.AfGFIA(o6e1e5.GU39Hcg.osx7Pl0E(qx6rZux1));
        lksRT6.wtGiK9b(this.dUI84);
    }

    public static /* synthetic */ Object eLbhX59K(final TL9Sj tL9Sj, final nuw20tz.QeEV5ji qeEV5ji, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        tL9Sj.aXYSYCVY.execute(new Runnable() { // from class: w1kfa9.WNxFDvX
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.yxejkub(mY3jR, qeEV5ji);
            }
        });
        return "setLinearZoom";
    }

    public static nuw20tz.QeEV5ji oZ7qYn(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ) {
        AAnYcst aAnYcstOsx7Pl0E = osx7Pl0E(gMtmhHQ);
        Qx6rZux1 qx6rZux1 = new Qx6rZux1(aAnYcstOsx7Pl0E.eLbhX59K(), aAnYcstOsx7Pl0E.aXYSYCVY());
        qx6rZux1.osx7Pl0E(1.0f);
        return o6e1e5.GU39Hcg.osx7Pl0E(qx6rZux1);
    }

    public static AAnYcst osx7Pl0E(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ) {
        return qLLw0g(gMtmhHQ) ? new RFQ3AA8(gMtmhHQ) : new DfHk7(gMtmhHQ);
    }

    public static boolean qLLw0g(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ) {
        return Build.VERSION.SDK_INT >= 30 && rjljd6i(gMtmhHQ) != null;
    }

    public static Range rjljd6i(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ) {
        try {
            return (Range) gMtmhHQ.eszJ2B0a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        } catch (AssertionError e10) {
            nuw20tz.BcXKTU.uTIfLNK0("ZoomControl", "AssertionError, fail to get camera characteristic.", e10);
            return null;
        }
    }

    public static /* synthetic */ Object zDWsfFRp(final TL9Sj tL9Sj, final nuw20tz.QeEV5ji qeEV5ji, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        tL9Sj.aXYSYCVY.execute(new Runnable() { // from class: w1kfa9.PmBelf
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.yxejkub(mY3jR, qeEV5ji);
            }
        });
        return "setZoomRatio";
    }

    public Rect dUI84() {
        return this.ivfTYNl.dUI84();
    }

    public void ivfTYNl(n0wir8t.MY3jR.C1570MY3jR c1570MY3jR) {
        this.ivfTYNl.ivfTYNl(c1570MY3jR);
    }

    public final void mTWLV(nuw20tz.QeEV5ji qeEV5ji) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.zDWsfFRp.setValue(qeEV5ji);
        } else {
            this.zDWsfFRp.postValue(qeEV5ji);
        }
    }

    public void q1ORKN(boolean z10) {
        nuw20tz.QeEV5ji qeEV5jiOsx7Pl0E;
        if (this.osx7Pl0E == z10) {
            return;
        }
        this.osx7Pl0E = z10;
        if (z10) {
            return;
        }
        synchronized (this.eLbhX59K) {
            this.eLbhX59K.osx7Pl0E(1.0f);
            qeEV5jiOsx7Pl0E = o6e1e5.GU39Hcg.osx7Pl0E(this.eLbhX59K);
        }
        mTWLV(qeEV5jiOsx7Pl0E);
        this.ivfTYNl.osx7Pl0E();
        this.eszJ2B0a.asrpyB();
    }

    public kh5243.N1vNRFSd uTIfLNK0(float f10) {
        final nuw20tz.QeEV5ji qeEV5jiOsx7Pl0E;
        synchronized (this.eLbhX59K) {
            try {
                this.eLbhX59K.ivfTYNl(f10);
                qeEV5jiOsx7Pl0E = o6e1e5.GU39Hcg.osx7Pl0E(this.eLbhX59K);
            } catch (IllegalArgumentException e10) {
                return z4yzqcs.SFMiYa.uYRSwDm(e10);
            }
        }
        mTWLV(qeEV5jiOsx7Pl0E);
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.BfwhFBL
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return TL9Sj.eLbhX59K(this.eszJ2B0a, qeEV5jiOsx7Pl0E, mY3jR);
            }
        });
    }

    public kh5243.N1vNRFSd uYRSwDm(float f10) {
        final nuw20tz.QeEV5ji qeEV5jiOsx7Pl0E;
        synchronized (this.eLbhX59K) {
            try {
                this.eLbhX59K.osx7Pl0E(f10);
                qeEV5jiOsx7Pl0E = o6e1e5.GU39Hcg.osx7Pl0E(this.eLbhX59K);
            } catch (IllegalArgumentException e10) {
                return z4yzqcs.SFMiYa.uYRSwDm(e10);
            }
        }
        mTWLV(qeEV5jiOsx7Pl0E);
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.MF0hzK
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return TL9Sj.zDWsfFRp(this.eszJ2B0a, qeEV5jiOsx7Pl0E, mY3jR);
            }
        });
    }

    public final void yxejkub(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, nuw20tz.QeEV5ji qeEV5ji) {
        nuw20tz.QeEV5ji qeEV5jiOsx7Pl0E;
        if (this.osx7Pl0E) {
            this.ivfTYNl.zDWsfFRp(qeEV5ji.zDWsfFRp(), mY3jR);
            this.eszJ2B0a.asrpyB();
            return;
        }
        synchronized (this.eLbhX59K) {
            this.eLbhX59K.osx7Pl0E(1.0f);
            qeEV5jiOsx7Pl0E = o6e1e5.GU39Hcg.osx7Pl0E(this.eLbhX59K);
        }
        mTWLV(qeEV5jiOsx7Pl0E);
        mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
    }

    public androidx.lifecycle.ZKBAd zPJpxWz() {
        return this.zDWsfFRp;
    }
}
