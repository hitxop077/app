package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class O5Z56VT6 implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "VectorFramework";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/modules/vector";
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/vector")) {
            str = "/data/adb/lspd/dex";
            if (!UjGBKKw.osx7Pl0E("/data/adb/lspd/dex")) {
                str = null;
            }
        }
        if (str == null) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("VectorFramework", "Vector/LSPosed successor artifact present", str);
        return Boxing.boxBoolean(true);
    }
}
