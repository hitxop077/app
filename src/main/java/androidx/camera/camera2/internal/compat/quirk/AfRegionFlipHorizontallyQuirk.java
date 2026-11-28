package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import androidx.camera.core.impl.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AfRegionFlipHorizontallyQuirk implements S104V {
    public static boolean dUI84(GMtmhHQ gMtmhHQ) {
        return Build.BRAND.equalsIgnoreCase("SAMSUNG") && Build.VERSION.SDK_INT < 33 && ((Integer) gMtmhHQ.eszJ2B0a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
