package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PGzD6265 implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "Bindhosts";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/modules/bindhosts";
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/bindhosts")) {
            str = "/data/adb/bindhosts";
            if (!UjGBKKw.osx7Pl0E("/data/adb/bindhosts")) {
                str = null;
            }
        }
        if (str == null) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("Bindhosts", "Bindhosts module directory present", str);
        return Boxing.boxBoolean(true);
    }
}
