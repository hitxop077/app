package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class ImageCaptureWashedOutImageQuirk implements UseTorchAsFlashQuirk {
    public static final List eszJ2B0a = Arrays.asList("SM-G9300", "SM-G930R", "SM-G930A", "SM-G930V", "SM-G930T", "SM-G930U", "SM-G930P", "SM-SC02H", "SM-SCV33", "SM-G9350", "SM-G935R", "SM-G935A", "SM-G935V", lqJkkIVotwJU.hRhbrQoinjuiHYc, "SM-G935U", "SM-G935P");

    public static boolean dUI84(GMtmhHQ gMtmhHQ) {
        return eszJ2B0a.contains(Build.MODEL.toUpperCase(Locale.US)) && ((Integer) gMtmhHQ.eszJ2B0a(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
