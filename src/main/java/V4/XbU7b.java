package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "RelSposedInject";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/modules/relsposed";
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/relsposed")) {
            str = "/data/adb/modules/ReLSPosed";
            if (!UjGBKKw.osx7Pl0E("/data/adb/modules/ReLSPosed")) {
                str = null;
            }
        }
        if (str == null) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("RelSposedInject", "ReLSPosed module directory present", str);
        return Boxing.boxBoolean(true);
    }
}
