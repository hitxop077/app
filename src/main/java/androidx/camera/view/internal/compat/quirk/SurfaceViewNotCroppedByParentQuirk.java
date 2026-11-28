package androidx.camera.view.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SurfaceViewNotCroppedByParentQuirk implements S104V {
    public static boolean dUI84() {
        return "XIAOMI".equalsIgnoreCase(Build.MANUFACTURER) && "M2101K7AG".equalsIgnoreCase(Build.MODEL);
    }
}
