package p254i8;

import android.os.Environment;
import android.os.StatFs;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class FsJiNjAN {
    public static BgOcqi eszJ2B0a;

    public static int eszJ2B0a() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        float availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        return Math.round((availableBlocksLong / (statFs2.getBlockCountLong() * statFs2.getBlockSizeLong())) * 100.0f);
    }
}
