package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "NeoZygisk";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/neozygisk")) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("NeoZygisk", "NeoZygisk module directory present", "/data/adb/modules/neozygisk");
        return Boxing.boxBoolean(true);
    }
}
