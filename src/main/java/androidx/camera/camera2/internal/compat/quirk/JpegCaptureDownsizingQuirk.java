package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JpegCaptureDownsizingQuirk implements SoftwareJpegEncodingPreferredQuirk {
    public static final Set eszJ2B0a = new HashSet(Arrays.asList("redmi note 8 pro"));

    public static boolean dUI84(GMtmhHQ gMtmhHQ) {
        return eszJ2B0a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) gMtmhHQ.eszJ2B0a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
