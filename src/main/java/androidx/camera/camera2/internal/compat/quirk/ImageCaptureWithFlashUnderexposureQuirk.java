package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ImageCaptureWithFlashUnderexposureQuirk implements UseTorchAsFlashQuirk {
    public static final List eszJ2B0a = Arrays.asList("sm-a260f", "sm-j530f", "sm-j600g", "sm-j701f", "sm-g610f", "sm-j710mn");

    public static boolean dUI84(GMtmhHQ gMtmhHQ) {
        return eszJ2B0a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) gMtmhHQ.eszJ2B0a(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
