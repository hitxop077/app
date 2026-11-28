package w1kfa9;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class C0PPI {
    public final androidx.lifecycle.AfGFIA aXYSYCVY;
    public final Executor dUI84;
    public final LksRT6 eszJ2B0a;
    public boolean oZ7qYn;
    public final LksRT6.RFQ3AA8 qLLw0g;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR rjljd6i;
    public final boolean zDWsfFRp;
    public boolean zPJpxWz;
    public final AtomicInteger eLbhX59K = new AtomicInteger(-1);
    public final Object ivfTYNl = new Object();
    public boolean osx7Pl0E = false;

    public C0PPI(LksRT6 lksRT6, androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, Executor executor) {
        this.eszJ2B0a = lksRT6;
        this.dUI84 = executor;
        boolean zAXYSYCVY = aXYSYCVY(gMtmhHQ);
        this.zDWsfFRp = zAXYSYCVY;
        this.aXYSYCVY = new androidx.lifecycle.AfGFIA(-1);
        LksRT6.RFQ3AA8 rfq3aa8 = new LksRT6.RFQ3AA8() { // from class: w1kfa9.FjpcyPCD
            @Override // w1kfa9.LksRT6.RFQ3AA8
            public final boolean eszJ2B0a(TotalCaptureResult totalCaptureResult) {
                return C0PPI.eszJ2B0a(this.eszJ2B0a, totalCaptureResult);
            }
        };
        this.qLLw0g = rfq3aa8;
        if (zAXYSYCVY) {
            lksRT6.wtGiK9b(rfq3aa8);
        }
    }

    public static boolean aXYSYCVY(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ) {
        int[] iArr;
        if (Build.VERSION.SDK_INT > 34 && (iArr = (int[]) gMtmhHQ.eszJ2B0a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES)) != null) {
            for (int i10 : iArr) {
                if (i10 == 6) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ boolean eszJ2B0a(C0PPI c0ppi, TotalCaptureResult totalCaptureResult) {
        Integer num;
        if (c0ppi.rjljd6i != null) {
            Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.CONTROL_AE_MODE);
            if (num2 != null) {
                if ((num2.intValue() == 6) == c0ppi.zPJpxWz) {
                    c0ppi.rjljd6i.eLbhX59K(null);
                    c0ppi.rjljd6i = null;
                    if (Build.VERSION.SDK_INT >= 35) {
                        c0ppi.ivfTYNl(c0ppi.aXYSYCVY, num.intValue());
                    }
                }
            }
        } else if (Build.VERSION.SDK_INT >= 35 && c0ppi.zPJpxWz && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_LOW_LIGHT_BOOST_STATE)) != null) {
            c0ppi.ivfTYNl(c0ppi.aXYSYCVY, num.intValue());
        }
        return false;
    }

    public androidx.lifecycle.ZKBAd eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final void ivfTYNl(androidx.lifecycle.AfGFIA afGFIA, int i10) {
        if (this.eLbhX59K.getAndSet(i10) != i10) {
            if (irvr1b.LksRT6.zDWsfFRp()) {
                afGFIA.setValue(Integer.valueOf(i10));
            } else {
                afGFIA.postValue(Integer.valueOf(i10));
            }
        }
    }

    public void osx7Pl0E(boolean z10) {
        synchronized (this.ivfTYNl) {
            try {
                this.osx7Pl0E = z10;
                if (z10) {
                    if (this.zPJpxWz) {
                        this.zPJpxWz = false;
                        this.eszJ2B0a.fk0tr(false);
                        ivfTYNl(this.aXYSYCVY, -1);
                        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.rjljd6i;
                        if (mY3jR != null) {
                            mY3jR.osx7Pl0E(new IllegalStateException("Low-light boost is disabled when expected frame rate range exceeds 30 or HDR 10-bit is on."));
                            this.rjljd6i = null;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void zDWsfFRp(boolean z10) {
        if (this.oZ7qYn == z10) {
            return;
        }
        this.oZ7qYn = z10;
        if (z10) {
            return;
        }
        if (this.zPJpxWz) {
            this.zPJpxWz = false;
            this.eszJ2B0a.fk0tr(false);
            ivfTYNl(this.aXYSYCVY, -1);
        }
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.rjljd6i;
        if (mY3jR != null) {
            mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
            this.rjljd6i = null;
        }
    }
}
