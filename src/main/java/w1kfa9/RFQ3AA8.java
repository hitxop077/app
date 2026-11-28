package w1kfa9;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements TL9Sj.AAnYcst {
    public final Range aXYSYCVY;
    public final androidx.camera.camera2.internal.compat.GMtmhHQ eszJ2B0a;
    public boolean osx7Pl0E;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR zDWsfFRp;
    public float eLbhX59K = 1.0f;
    public float ivfTYNl = 1.0f;

    public RFQ3AA8(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ) {
        this.osx7Pl0E = false;
        this.eszJ2B0a = gMtmhHQ;
        this.aXYSYCVY = (Range) gMtmhHQ.eszJ2B0a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        this.osx7Pl0E = gMtmhHQ.rjljd6i();
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public float aXYSYCVY() {
        return ((Float) this.aXYSYCVY.getLower()).floatValue();
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public Rect dUI84() {
        return (Rect) wodoxfe.HicDZW.dUI84((Rect) this.eszJ2B0a.eszJ2B0a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public float eLbhX59K() {
        return ((Float) this.aXYSYCVY.getUpper()).floatValue();
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public void eszJ2B0a(TotalCaptureResult totalCaptureResult) {
        if (this.zDWsfFRp != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f10 = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f10 == null) {
                return;
            }
            if (this.ivfTYNl == f10.floatValue()) {
                this.zDWsfFRp.eLbhX59K(null);
                this.zDWsfFRp = null;
            }
        }
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public void ivfTYNl(n0wir8t.MY3jR.C1570MY3jR c1570MY3jR) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float fValueOf = Float.valueOf(this.eLbhX59K);
        androidx.camera.core.impl.D4KLUvX.RFQ3AA8 rfq3aa8 = androidx.camera.core.impl.D4KLUvX.RFQ3AA8.REQUIRED;
        c1570MY3jR.dUI84(key, fValueOf, rfq3aa8);
        if (this.osx7Pl0E) {
            n31mu2.AAnYcst.eszJ2B0a(c1570MY3jR, rfq3aa8);
        }
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public void osx7Pl0E() {
        this.eLbhX59K = 1.0f;
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.zDWsfFRp;
        if (mY3jR != null) {
            mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
            this.zDWsfFRp = null;
        }
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public void zDWsfFRp(float f10, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        this.eLbhX59K = f10;
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2 = this.zDWsfFRp;
        if (mY3jR2 != null) {
            mY3jR2.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("There is a new zoomRatio being set"));
        }
        this.ivfTYNl = this.eLbhX59K;
        this.zDWsfFRp = mY3jR;
    }
}
