package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import androidx.camera.core.impl.S104V;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import w1kfa9.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class TorchFlashRequiredFor3aUpdateQuirk implements S104V {
    public static final List aXYSYCVY = Arrays.asList("PIXEL 6A", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7A", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO");
    public final GMtmhHQ eszJ2B0a;

    public TorchFlashRequiredFor3aUpdateQuirk(GMtmhHQ gMtmhHQ) {
        this.eszJ2B0a = gMtmhHQ;
    }

    public static boolean dUI84(GMtmhHQ gMtmhHQ) {
        return oZ7qYn() && qLLw0g(gMtmhHQ);
    }

    private static boolean oZ7qYn() {
        Iterator it2 = aXYSYCVY.iterator();
        while (it2.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).equals((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean q1ORKN(GMtmhHQ gMtmhHQ) {
        return dUI84(gMtmhHQ);
    }

    public static boolean qLLw0g(GMtmhHQ gMtmhHQ) {
        return ((Integer) gMtmhHQ.eszJ2B0a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }

    public static boolean rjljd6i(GMtmhHQ gMtmhHQ) {
        return Build.VERSION.SDK_INT >= 28 && LksRT6.hOK23P5(gMtmhHQ, 5) == 5;
    }

    public boolean zPJpxWz() {
        return !rjljd6i(this.eszJ2B0a);
    }
}
