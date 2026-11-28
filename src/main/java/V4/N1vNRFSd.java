package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "PlaycurlAutoPifModule";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/modules/playcurl";
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/playcurl")) {
            str = "/data/adb/modules/autopif";
            if (!UjGBKKw.osx7Pl0E("/data/adb/modules/autopif")) {
                str = null;
            }
        }
        if (str == null) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("PlaycurlAutoPifModule", "module_found", str);
        return Boxing.boxBoolean(true);
    }
}
