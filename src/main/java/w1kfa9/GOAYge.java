package w1kfa9;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GOAYge {
    public static boolean eszJ2B0a(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ) {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 33 && (iArr = (int[]) gMtmhHQ.eszJ2B0a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) != null && iArr.length != 0) {
            for (int i10 : iArr) {
                if (i10 == 2) {
                    return true;
                }
            }
        }
        return false;
    }
}
