package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.UjGBKKw;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import dyzrs.Bv3FS;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ReportedVideoQualityNotSupportedQuirk implements VideoQualityQuirk, SurfaceProcessingQuirk {
    public static boolean dUI84() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "HMA-L29".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean oZ7qYn() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "LYA-AL00".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean q1ORKN() {
        return dUI84() || oZ7qYn() || qLLw0g() || rjljd6i() || zPJpxWz();
    }

    public static boolean qLLw0g() {
        return "Vivo".equalsIgnoreCase(Build.BRAND) && "vivo 1820".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean rjljd6i() {
        return "Huawei".equalsIgnoreCase(Build.MANUFACTURER) && Arrays.asList("JNY-L21A", "JNY-L01A", "JNY-L21B", "JNY-L22A", "JNY-L02A", "JNY-L22B", "JNY-LX1").contains(Build.MODEL.toUpperCase(Locale.US));
    }

    public static boolean zPJpxWz() {
        return "OPPO".equalsIgnoreCase(Build.BRAND) && "PHT110".equalsIgnoreCase(Build.MODEL);
    }

    @Override // androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk
    public boolean aXYSYCVY() {
        return dUI84() || oZ7qYn() || rjljd6i() || zPJpxWz();
    }

    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    public boolean zDWsfFRp(UjGBKKw ujGBKKw, Bv3FS bv3FS) {
        if (dUI84() || oZ7qYn()) {
            return bv3FS == Bv3FS.zDWsfFRp;
        }
        if (qLLw0g()) {
            return bv3FS == Bv3FS.aXYSYCVY || bv3FS == Bv3FS.eLbhX59K;
        }
        if (rjljd6i()) {
            return ujGBKKw.eszJ2B0a() == 0 && (bv3FS == Bv3FS.eLbhX59K || bv3FS == Bv3FS.aXYSYCVY);
        }
        return zPJpxWz() && ujGBKKw.eszJ2B0a() == 1 && bv3FS == Bv3FS.zDWsfFRp;
    }
}
