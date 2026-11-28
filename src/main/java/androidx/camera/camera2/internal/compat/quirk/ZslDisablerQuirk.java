package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ZslDisablerQuirk implements S104V {
    public static final List eszJ2B0a = Arrays.asList("SM-F936", "SM-S901U", "SM-S908U", "SM-S908U1", "SM-F721U1", "SM-S928U1");
    public static final List aXYSYCVY = Arrays.asList("MI 8");

    public static boolean dUI84(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).startsWith((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean oZ7qYn() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && dUI84(eszJ2B0a);
    }

    public static boolean rjljd6i() {
        return "xiaomi".equalsIgnoreCase(Build.BRAND) && dUI84(aXYSYCVY);
    }

    public static boolean zPJpxWz() {
        return oZ7qYn() || rjljd6i();
    }
}
