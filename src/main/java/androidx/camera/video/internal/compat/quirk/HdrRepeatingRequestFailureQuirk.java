package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;
import nuw20tz.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HdrRepeatingRequestFailureQuirk implements S104V {
    public static boolean dUI84() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && "pa3q".equalsIgnoreCase(Build.DEVICE);
    }

    public static boolean oZ7qYn() {
        return dUI84();
    }

    public boolean rjljd6i(AfGFIA afGFIA) {
        return dUI84() && (afGFIA != AfGFIA.zDWsfFRp);
    }
}
