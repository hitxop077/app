package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class H8UuVVi implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "APatchKpm";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String str = "/data/adb/ap/kpm";
        if (!UjGBKKw.osx7Pl0E("/data/adb/ap/kpm")) {
            str = "/data/adb/kpmodules";
            if (!UjGBKKw.osx7Pl0E("/data/adb/kpmodules")) {
                str = null;
            }
        }
        if (str != null) {
            ujGBKKw.zDWsfFRp("APatchKpm", "APatch KPM directory present", str);
            return Boxing.boxBoolean(true);
        }
        String strAXYSYCVY = UjGBKKw.aXYSYCVY("/proc/modules", "apatch");
        if (strAXYSYCVY.length() <= 0) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("APatchKpm", "APatch module loaded in kernel", strAXYSYCVY);
        return Boxing.boxBoolean(true);
    }
}
