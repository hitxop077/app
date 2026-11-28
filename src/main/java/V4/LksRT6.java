package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LksRT6 implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "AlterInstallerModule";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/alterinstaller")) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("AlterInstallerModule", "module_found", "/data/adb/modules/alterinstaller");
        return Boxing.boxBoolean(true);
    }
}
