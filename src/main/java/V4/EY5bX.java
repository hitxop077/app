package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class EY5bX implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "CopgSpoofer";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/modules/copg";
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/copg")) {
            str = "/data/adb/copg";
            if (!UjGBKKw.osx7Pl0E("/data/adb/copg")) {
                str = null;
            }
        }
        if (str == null) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("CopgSpoofer", "module_found", str);
        return Boxing.boxBoolean(true);
    }
}
