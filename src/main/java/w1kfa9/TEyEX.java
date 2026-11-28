package w1kfa9;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class TEyEX {
    public final IWF8xU2q aXYSYCVY;
    public final Executor eLbhX59K;
    public final LksRT6 eszJ2B0a;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR ivfTYNl;
    public LksRT6.RFQ3AA8 osx7Pl0E;
    public boolean zDWsfFRp = false;

    public TEyEX(LksRT6 lksRT6, androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, Executor executor) {
        this.eszJ2B0a = lksRT6;
        this.aXYSYCVY = new IWF8xU2q(gMtmhHQ, 0);
        this.eLbhX59K = executor;
    }

    public static /* synthetic */ Object aXYSYCVY(final TEyEX tEyEX, final int i10, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        tEyEX.eLbhX59K.execute(new Runnable() { // from class: w1kfa9.AWBQ0Hz
            @Override // java.lang.Runnable
            public final void run() {
                TEyEX.eszJ2B0a(this.njNibPNp, mY3jR, i10);
            }
        });
        return "setExposureCompensationIndex[" + i10 + "]";
    }

    public static /* synthetic */ boolean eLbhX59K(int i10, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION);
        if (num == null || num2 == null) {
            if (num2 == null || num2.intValue() != i10) {
                return false;
            }
            mY3jR.eLbhX59K(Integer.valueOf(i10));
            return true;
        }
        int iIntValue = num.intValue();
        if ((iIntValue != 2 && iIntValue != 3 && iIntValue != 4) || num2.intValue() != i10) {
            return false;
        }
        mY3jR.eLbhX59K(Integer.valueOf(i10));
        return true;
    }

    public static /* synthetic */ void eszJ2B0a(TEyEX tEyEX, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, final int i10) {
        if (!tEyEX.zDWsfFRp) {
            tEyEX.aXYSYCVY.zDWsfFRp(0);
            mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
            return;
        }
        tEyEX.zDWsfFRp();
        wodoxfe.HicDZW.zPJpxWz(tEyEX.ivfTYNl == null, "mRunningCompleter should be null when starting set a new exposure compensation value");
        wodoxfe.HicDZW.zPJpxWz(tEyEX.osx7Pl0E == null, "mRunningCaptureResultListener should be null when starting set a new exposure compensation value");
        LksRT6.RFQ3AA8 rfq3aa8 = new LksRT6.RFQ3AA8() { // from class: w1kfa9.XVd5q
            @Override // w1kfa9.LksRT6.RFQ3AA8
            public final boolean eszJ2B0a(TotalCaptureResult totalCaptureResult) {
                return TEyEX.eLbhX59K(i10, mY3jR, totalCaptureResult);
            }
        };
        tEyEX.osx7Pl0E = rfq3aa8;
        tEyEX.ivfTYNl = mY3jR;
        tEyEX.eszJ2B0a.wtGiK9b(rfq3aa8);
        tEyEX.eszJ2B0a.asrpyB();
    }

    public static nuw20tz.RNKsLmd ivfTYNl(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ) {
        return new IWF8xU2q(gMtmhHQ, 0);
    }

    public void dUI84(boolean z10) {
        if (z10 == this.zDWsfFRp) {
            return;
        }
        this.zDWsfFRp = z10;
        if (z10) {
            return;
        }
        this.aXYSYCVY.zDWsfFRp(0);
        zDWsfFRp();
    }

    public void oZ7qYn(n0wir8t.MY3jR.C1570MY3jR c1570MY3jR) {
        c1570MY3jR.dUI84(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.aXYSYCVY.eLbhX59K()), androidx.camera.core.impl.D4KLUvX.RFQ3AA8.REQUIRED);
    }

    public nuw20tz.RNKsLmd osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public kh5243.N1vNRFSd rjljd6i(final int i10) {
        if (!this.aXYSYCVY.eszJ2B0a()) {
            return z4yzqcs.SFMiYa.uYRSwDm(new IllegalArgumentException("ExposureCompensation is not supported"));
        }
        Range rangeAXYSYCVY = this.aXYSYCVY.aXYSYCVY();
        if (rangeAXYSYCVY.contains(Integer.valueOf(i10))) {
            this.aXYSYCVY.zDWsfFRp(i10);
            return z4yzqcs.SFMiYa.rtsRj(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.FgkUs1
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return TEyEX.aXYSYCVY(this.eszJ2B0a, i10, mY3jR);
                }
            }));
        }
        return z4yzqcs.SFMiYa.uYRSwDm(new IllegalArgumentException("Requested ExposureCompensation " + i10 + " is not within valid range [" + rangeAXYSYCVY.getUpper() + ".." + rangeAXYSYCVY.getLower() + "]"));
    }

    public final void zDWsfFRp() {
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.ivfTYNl;
        if (mY3jR != null) {
            mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Cancelled by another setExposureCompensationIndex()"));
            this.ivfTYNl = null;
        }
        LksRT6.RFQ3AA8 rfq3aa8 = this.osx7Pl0E;
        if (rfq3aa8 != null) {
            this.eszJ2B0a.gbFHS2(rfq3aa8);
            this.osx7Pl0E = null;
        }
    }
}
