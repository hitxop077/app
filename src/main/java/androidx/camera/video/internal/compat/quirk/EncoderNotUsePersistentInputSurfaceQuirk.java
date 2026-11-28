package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class EncoderNotUsePersistentInputSurfaceQuirk implements S104V {
    public static final List eszJ2B0a = Arrays.asList("SM-N9208", "SM-G920V");

    public static boolean dUI84() {
        return eszJ2B0a.contains(Build.MODEL.toUpperCase());
    }
}
