package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import androidx.camera.core.impl.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LegacyCameraSurfaceCleanupQuirk implements S104V {
    public static boolean dUI84(GMtmhHQ gMtmhHQ) {
        Integer num = (Integer) gMtmhHQ.eszJ2B0a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    public static boolean oZ7qYn(GMtmhHQ gMtmhHQ) {
        return Build.VERSION.SDK_INT < 29 && dUI84(gMtmhHQ);
    }
}
