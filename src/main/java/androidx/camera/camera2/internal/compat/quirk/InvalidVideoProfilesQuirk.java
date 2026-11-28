package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class InvalidVideoProfilesQuirk implements S104V {
    public static final List eszJ2B0a = Arrays.asList("pixel 4", "pixel 4a", "pixel 4a (5g)", "pixel 4 xl", "pixel 5", "pixel 5a", "pixel 6", "pixel 6a", "pixel 6 pro", "pixel 7", "pixel 7 pro");
    public static final List aXYSYCVY = Arrays.asList("cph2417", "cph2451");
    public static final List eLbhX59K = Arrays.asList("cph2437", "cph2525", "pht110");

    public static boolean dUI84() {
        return Build.VERSION.SDK_INT == 33;
    }

    public static boolean jAM6dcNA() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tkq1");
    }

    public static boolean mTWLV() {
        String str = Build.BRAND;
        if ("redmi".equalsIgnoreCase(str) || "xiaomi".equalsIgnoreCase(str)) {
            return jAM6dcNA() || rtsRj();
        }
        return false;
    }

    public static boolean oZ7qYn() {
        return rjljd6i() && dUI84();
    }

    public static boolean oyaOvpOs() {
        return yxejkub() || uTIfLNK0() || mTWLV() || oZ7qYn() || zPJpxWz();
    }

    public static boolean q1ORKN() {
        return rtsRj() || rJCQt16();
    }

    public static boolean qLLw0g() {
        return eLbhX59K.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    public static boolean rJCQt16() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("td1a");
    }

    public static boolean rjljd6i() {
        return aXYSYCVY.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    public static boolean rtsRj() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a");
    }

    public static boolean uTIfLNK0() {
        return uYRSwDm() && q1ORKN();
    }

    public static boolean uYRSwDm() {
        return eszJ2B0a.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    public static boolean yxejkub() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && rtsRj();
    }

    public static boolean zPJpxWz() {
        return qLLw0g() && dUI84();
    }
}
