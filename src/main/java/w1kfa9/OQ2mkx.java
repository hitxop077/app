package w1kfa9;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class OQ2mkx {
    public static boolean eszJ2B0a(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, int i10) {
        int[] iArr = (int[]) gMtmhHQ.eszJ2B0a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
        }
        return false;
    }
}
