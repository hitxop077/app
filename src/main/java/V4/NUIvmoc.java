package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class NUIvmoc implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "TrickyStorePatch";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/tricky_store/security_patch.txt";
        if (!UjGBKKw.osx7Pl0E("/data/adb/tricky_store/security_patch.txt")) {
            str = "/data/adb/tricky_store/target.txt";
            if (!UjGBKKw.osx7Pl0E("/data/adb/tricky_store/target.txt")) {
                str = null;
            }
        }
        if (str == null) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("TrickyStorePatch", "TrickyStore patch-level spoof file present", str);
        return Boxing.boxBoolean(true);
    }
}
