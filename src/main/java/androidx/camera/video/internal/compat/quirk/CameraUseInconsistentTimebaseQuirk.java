package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CameraUseInconsistentTimebaseQuirk implements S104V {
    public static final Set eszJ2B0a = new HashSet(Arrays.asList("samsungexynos7570", "samsungexynos7870", "qcom"));
    public static final Set aXYSYCVY = new HashSet(Arrays.asList("sm4350", "sm6375", "sm7325"));
    public static final Set eLbhX59K = new HashSet(Arrays.asList("m2007j20cg", "m2007j20ct"));

    private static boolean dUI84() {
        return eLbhX59K.contains(Build.MODEL.toLowerCase());
    }

    public static boolean oZ7qYn() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && eszJ2B0a.contains(Build.HARDWARE.toLowerCase());
    }

    public static boolean rjljd6i() {
        return zPJpxWz() || oZ7qYn() || dUI84();
    }

    public static boolean zPJpxWz() {
        return Build.VERSION.SDK_INT >= 31 && aXYSYCVY.contains(Build.SOC_MODEL.toLowerCase());
    }
}
