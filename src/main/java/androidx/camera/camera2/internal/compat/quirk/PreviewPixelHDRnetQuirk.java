package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class PreviewPixelHDRnetQuirk implements S104V {
    public static final List eszJ2B0a = Arrays.asList("sunfish", "bramble", "redfin", "barbet");

    public static boolean dUI84() {
        return "Google".equals(Build.MANUFACTURER) && eszJ2B0a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
