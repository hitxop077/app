package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LowMemoryQuirk implements S104V {
    public static final Set eszJ2B0a = new HashSet(Arrays.asList("SM-A520W", "MOTOG3"));

    public static boolean dUI84() {
        return eszJ2B0a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
