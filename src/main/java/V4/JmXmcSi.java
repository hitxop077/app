package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JmXmcSi implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "YuriKeyboxManager";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/modules/yurikey_keybox_manager";
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/yurikey_keybox_manager")) {
            str = "/data/adb/modules/yurikey";
            if (!UjGBKKw.osx7Pl0E("/data/adb/modules/yurikey")) {
                str = null;
            }
        }
        if (str == null) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("YuriKeyboxManager", "module_found", str);
        return Boxing.boxBoolean(true);
    }
}
