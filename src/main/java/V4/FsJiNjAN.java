package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class FsJiNjAN implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "FuseFixer";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/fusefixer")) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("FuseFixer", "FuseFixer module directory present", "/data/adb/modules/fusefixer");
        return Boxing.boxBoolean(true);
    }
}
