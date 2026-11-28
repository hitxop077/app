package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AudioTimestampFramePositionIncorrectQuirk implements S104V {
    public static final List eszJ2B0a = Arrays.asList("cph1920", "cph1923", "cph2015", "cph2083");

    private static boolean dUI84() {
        return "oppo".equalsIgnoreCase(Build.BRAND) && eszJ2B0a.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    public static boolean oZ7qYn() {
        return "lge".equalsIgnoreCase(Build.BRAND) && "lg-m250".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean q1ORKN() {
        return "vivo".equalsIgnoreCase(Build.BRAND) && "vivo 1820".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean qLLw0g() {
        return "Xiaomi".equalsIgnoreCase(Build.BRAND) && "Redmi 6A".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean rjljd6i() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean uTIfLNK0() {
        return "vivo".equalsIgnoreCase(Build.BRAND) && "VIVO Y17".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean uYRSwDm() {
        return dUI84() || oZ7qYn() || rjljd6i() || zPJpxWz() || qLLw0g() || q1ORKN() || uTIfLNK0();
    }

    public static boolean zPJpxWz() {
        return "realme".equalsIgnoreCase(Build.BRAND) && "rmx1941".equalsIgnoreCase(Build.MODEL);
    }
}
