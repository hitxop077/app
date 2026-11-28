package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.GMtmhHQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class TemporalNoiseQuirk implements CaptureIntentPreviewQuirk {
    public static boolean dUI84() {
        return "Pixel 8".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean oZ7qYn(GMtmhHQ gMtmhHQ) {
        return dUI84() && ((Integer) gMtmhHQ.eszJ2B0a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
