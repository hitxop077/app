package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JQAVH implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "SusfsUserspace";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/ksu/ksu_susfs";
        if (!UjGBKKw.osx7Pl0E("/data/adb/ksu/ksu_susfs")) {
            str = "/data/adb/ksu/sus_su";
            if (!UjGBKKw.osx7Pl0E("/data/adb/ksu/sus_su")) {
                str = "/data/adb/modules/susfs4ksu";
                if (!UjGBKKw.osx7Pl0E("/data/adb/modules/susfs4ksu")) {
                    str = null;
                }
            }
        }
        if (str == null) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("SusfsUserspace", "SUSFS v2 userspace binary present", str);
        return Boxing.boxBoolean(true);
    }
}
