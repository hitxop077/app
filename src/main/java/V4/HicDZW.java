package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "SuiRikkaHelper";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        Intrinsics.checkNotNullParameter("rikka.sui.Sui", "className");
        try {
            Class.forName("rikka.sui.Sui");
            ujGBKKw.zDWsfFRp("SuiRikkaHelper", "sui_found", "rikka.sui.Sui");
            return Boxing.boxBoolean(true);
        } catch (Throwable unused) {
            String str = "/data/adb/modules/sui";
            if (!UjGBKKw.osx7Pl0E("/data/adb/modules/sui")) {
                str = "/data/adb/sui";
                if (!UjGBKKw.osx7Pl0E("/data/adb/sui")) {
                    str = null;
                }
            }
            if (str == null) {
                return Boxing.boxBoolean(false);
            }
            ujGBKKw.zDWsfFRp("SuiRikkaHelper", "sui_found", str);
            return Boxing.boxBoolean(true);
        }
    }
}
