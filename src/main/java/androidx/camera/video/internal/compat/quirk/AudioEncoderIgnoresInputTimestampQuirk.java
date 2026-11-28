package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AudioEncoderIgnoresInputTimestampQuirk implements S104V {
    public static boolean dUI84() {
        return "Sony".equalsIgnoreCase(Build.BRAND) && "G3125".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean oZ7qYn() {
        return dUI84();
    }
}
