package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Preview3AThreadCrashQuirk implements S104V {
    public static boolean dUI84() {
        return "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE);
    }
}
