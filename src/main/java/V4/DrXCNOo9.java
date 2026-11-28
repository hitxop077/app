package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class DrXCNOo9 implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "NanoMountOverlay";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/nanomount")) {
            return Boxing.boxBoolean(false);
        }
        if (UjGBKKw.aXYSYCVY("/data/adb/modules/nanomount/module.prop", "id=nanomount").length() == 0) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("NanoMountOverlay", "module_found", "/data/adb/modules/nanomount");
        return Boxing.boxBoolean(true);
    }
}
