package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LargeJpegImageQuirk implements S104V {
    public static final Set eszJ2B0a = new HashSet(Arrays.asList("SM-A520F", "SM-A520L", "SM-A520K", "SM-A520S", "SM-A520X", "SM-A520W", "SM-A525F", "SM-A525M", "SM-A705F", "SM-A705FN", "SM-A705GM", "SM-A705MN", "SM-A7050", "SM-A705W", "SM-A705YN", "SM-A705U", "SM-A715F", "SM-A715F/DS", "SM-A715F/DSM", "SM-A715F/DSN", "SM-A715W", "SM-A715X", "SM-A725F", "SM-A725M", "SM-M515F", "SM-M515F/DSN", "SM-G930T", "SM-G930V", "SM-S901B", "SM-S901B/DS", "SM-S906B"));
    public static final Set aXYSYCVY = new HashSet(Arrays.asList("V2244A", "V2045", "V2046"));

    public static boolean dUI84() {
        return "Samsung".equalsIgnoreCase(Build.BRAND);
    }

    private static boolean oZ7qYn() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && eszJ2B0a.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    public static boolean rjljd6i() {
        return "Vivo".equalsIgnoreCase(Build.BRAND) && aXYSYCVY.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    public static boolean zPJpxWz() {
        return dUI84() || rjljd6i();
    }

    public boolean qLLw0g(byte[] bArr) {
        return oZ7qYn() || rjljd6i() || bArr.length > 10000000;
    }
}
