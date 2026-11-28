package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AL02fFI implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "MagicMountRsHybrid";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/modules/magic_mount_rs";
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/magic_mount_rs")) {
            str = "/data/adb/modules/hybrid_mount";
            if (!UjGBKKw.osx7Pl0E("/data/adb/modules/hybrid_mount")) {
                str = null;
            }
        }
        if (str == null) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("MagicMountRsHybrid", "module_found", str);
        return Boxing.boxBoolean(true);
    }
}
