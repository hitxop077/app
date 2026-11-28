package w1kfa9;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class DfHk7 implements TL9Sj.AAnYcst {
    public androidx.concurrent.futures.RFQ3AA8.MY3jR eLbhX59K;
    public final androidx.camera.camera2.internal.compat.GMtmhHQ eszJ2B0a;
    public Rect aXYSYCVY = null;
    public Rect zDWsfFRp = null;

    public DfHk7(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ) {
        this.eszJ2B0a = gMtmhHQ;
    }

    public static Rect oZ7qYn(Rect rect, float f10) {
        float fWidth = rect.width() / f10;
        float fHeight = rect.height() / f10;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        return new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public float aXYSYCVY() {
        return 1.0f;
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public Rect dUI84() {
        Rect rect = this.aXYSYCVY;
        return rect != null ? rect : rjljd6i();
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public float eLbhX59K() {
        Float f10 = (Float) this.eszJ2B0a.eszJ2B0a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f10 == null) {
            return 1.0f;
        }
        return f10.floatValue() < aXYSYCVY() ? aXYSYCVY() : f10.floatValue();
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public void eszJ2B0a(TotalCaptureResult totalCaptureResult) {
        if (this.eLbhX59K != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.zDWsfFRp;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.eLbhX59K.eLbhX59K(null);
            this.eLbhX59K = null;
            this.zDWsfFRp = null;
        }
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public void ivfTYNl(n0wir8t.MY3jR.C1570MY3jR c1570MY3jR) {
        Rect rect = this.aXYSYCVY;
        if (rect != null) {
            c1570MY3jR.dUI84(CaptureRequest.SCALER_CROP_REGION, rect, androidx.camera.core.impl.D4KLUvX.RFQ3AA8.REQUIRED);
        }
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public void osx7Pl0E() {
        this.zDWsfFRp = null;
        this.aXYSYCVY = null;
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.eLbhX59K;
        if (mY3jR != null) {
            mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
            this.eLbhX59K = null;
        }
    }

    public final Rect rjljd6i() {
        return (Rect) wodoxfe.HicDZW.dUI84((Rect) this.eszJ2B0a.eszJ2B0a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // w1kfa9.TL9Sj.AAnYcst
    public void zDWsfFRp(float f10, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        this.aXYSYCVY = oZ7qYn(rjljd6i(), f10);
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2 = this.eLbhX59K;
        if (mY3jR2 != null) {
            mY3jR2.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("There is a new zoomRatio being set"));
        }
        this.zDWsfFRp = this.aXYSYCVY;
        this.eLbhX59K = mY3jR;
    }
}
