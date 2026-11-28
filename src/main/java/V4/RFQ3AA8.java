package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "OnyxZygiskModule";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/onyxzygisk")) {
            return Boxing.boxBoolean(false);
        }
        if (UjGBKKw.aXYSYCVY("/data/adb/modules/onyxzygisk/module.prop", "id=onyxzygisk").length() == 0) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("OnyxZygiskModule", "module_found", "/data/adb/modules/onyxzygisk");
        return Boxing.boxBoolean(true);
    }
}
