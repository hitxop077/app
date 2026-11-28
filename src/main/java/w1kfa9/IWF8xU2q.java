package w1kfa9;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class IWF8xU2q implements nuw20tz.RNKsLmd {
    public final androidx.camera.camera2.internal.compat.GMtmhHQ aXYSYCVY;
    public int eLbhX59K;
    public final Object eszJ2B0a = new Object();

    public IWF8xU2q(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, int i10) {
        this.aXYSYCVY = gMtmhHQ;
        this.eLbhX59K = i10;
    }

    @Override // nuw20tz.RNKsLmd
    public Range aXYSYCVY() {
        return (Range) this.aXYSYCVY.eszJ2B0a(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
    }

    public int eLbhX59K() {
        int i10;
        synchronized (this.eszJ2B0a) {
            i10 = this.eLbhX59K;
        }
        return i10;
    }

    @Override // nuw20tz.RNKsLmd
    public boolean eszJ2B0a() {
        Range range = (Range) this.aXYSYCVY.eszJ2B0a(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
        return (range == null || ((Integer) range.getLower()).intValue() == 0 || ((Integer) range.getUpper()).intValue() == 0) ? false : true;
    }

    public void zDWsfFRp(int i10) {
        synchronized (this.eszJ2B0a) {
            this.eLbhX59K = i10;
        }
    }
}
