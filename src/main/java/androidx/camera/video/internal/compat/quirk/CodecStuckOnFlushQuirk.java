package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CodecStuckOnFlushQuirk implements S104V {
    public static boolean dUI84() {
        return "Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean rjljd6i() {
        return dUI84();
    }

    public boolean oZ7qYn(String str) {
        return "video/mp4v-es".equals(str);
    }
}
