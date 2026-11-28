package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class ImageCaptureFlashNotFireQuirk implements UseTorchAsFlashQuirk {
    public static final List eszJ2B0a = Arrays.asList(pJAFbdR.EMHBOR);
    public static final List aXYSYCVY = Arrays.asList("sm-j700f", "sm-j710f");

    public static boolean dUI84(GMtmhHQ gMtmhHQ) {
        List list = aXYSYCVY;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        return (list.contains(str.toLowerCase(locale)) && ((Integer) gMtmhHQ.eszJ2B0a(CameraCharacteristics.LENS_FACING)).intValue() == 0) || eszJ2B0a.contains(str.toLowerCase(locale));
    }
}
