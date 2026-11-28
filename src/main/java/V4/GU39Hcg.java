package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "SpecterStack";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/modules/specter";
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/specter")) {
            str = "/data/adb/specter";
            if (!UjGBKKw.osx7Pl0E("/data/adb/specter")) {
                str = null;
            }
        }
        if (str == null) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("SpecterStack", "module_found", str);
        return Boxing.boxBoolean(true);
    }
}
