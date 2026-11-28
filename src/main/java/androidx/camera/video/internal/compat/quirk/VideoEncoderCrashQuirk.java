package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.UjGBKKw;
import dyzrs.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VideoEncoderCrashQuirk implements VideoQualityQuirk {
    private static boolean dUI84() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean oZ7qYn() {
        return dUI84();
    }

    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    public boolean zDWsfFRp(UjGBKKw ujGBKKw, Bv3FS bv3FS) {
        return dUI84() && ujGBKKw.eszJ2B0a() == 0 && bv3FS == Bv3FS.eszJ2B0a;
    }
}
