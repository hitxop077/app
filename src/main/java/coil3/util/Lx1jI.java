package coil3.util;

import android.os.StatFs;
import java.io.File;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final long eszJ2B0a(p090cr.Bv3FS bv3FS, UjGBKKw ujGBKKw) {
        File fileJAM6dcNA = ujGBKKw.jAM6dcNA();
        fileJAM6dcNA.mkdir();
        StatFs statFs = new StatFs(fileJAM6dcNA.getAbsolutePath());
        return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
    }
}
