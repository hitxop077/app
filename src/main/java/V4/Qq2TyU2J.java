package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Qq2TyU2J implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "CorePatchN";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/modules/CorePatchN";
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/CorePatchN")) {
            str = "/data/adb/modules/corepatch";
            if (!UjGBKKw.osx7Pl0E("/data/adb/modules/corepatch")) {
                str = "/data/adb/lspd/dex/org.lsposed.corepatch.dex";
                if (!UjGBKKw.osx7Pl0E("/data/adb/lspd/dex/org.lsposed.corepatch.dex")) {
                    str = null;
                }
            }
        }
        if (str == null) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("CorePatchN", "CorePatch N module artifact present", str);
        return Boxing.boxBoolean(true);
    }
}
