package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RkdvoZ implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "AlwaysStrongModule";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/modules/alwaysstrong/module.prop";
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/alwaysstrong/module.prop")) {
            str = "/data/adb/tricky_store/tee_classes.dex";
            if (!UjGBKKw.osx7Pl0E("/data/adb/tricky_store/tee_classes.dex")) {
                str = null;
            }
        }
        if (str == null) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("AlwaysStrongModule", "AlwaysStrong/TEESimulator-RS artifact present", str);
        return Boxing.boxBoolean(true);
    }
}
