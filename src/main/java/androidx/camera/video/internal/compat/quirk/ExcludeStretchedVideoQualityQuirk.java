package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.UjGBKKw;
import dyzrs.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ExcludeStretchedVideoQualityQuirk implements VideoQualityQuirk {
    public static boolean dUI84() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J260F".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean oZ7qYn() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J400G".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean q1ORKN() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J701F".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean qLLw0g() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J710MN".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT >= 27;
    }

    private static boolean rjljd6i() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J530F".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean uTIfLNK0() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-G610M".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT >= 27;
    }

    public static boolean uYRSwDm() {
        return dUI84() || oZ7qYn() || rjljd6i() || zPJpxWz() || q1ORKN() || uTIfLNK0() || qLLw0g();
    }

    public static boolean zPJpxWz() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "sm-j600g".equalsIgnoreCase(Build.MODEL);
    }

    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    public boolean zDWsfFRp(UjGBKKw ujGBKKw, Bv3FS bv3FS) {
        if (oZ7qYn()) {
            return bv3FS == Bv3FS.eLbhX59K || bv3FS == Bv3FS.zDWsfFRp;
        }
        return (dUI84() || rjljd6i() || zPJpxWz() || q1ORKN() || uTIfLNK0() || qLLw0g()) && bv3FS == Bv3FS.eLbhX59K;
    }
}
