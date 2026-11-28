package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AliKj1I implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "BootloaderSpooferModule";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/bootloaderspoofer")) {
            return Boxing.boxBoolean(false);
        }
        if (UjGBKKw.aXYSYCVY("/data/adb/modules/bootloaderspoofer/module.prop", "id=bootloaderspoofer").length() == 0) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("BootloaderSpooferModule", "module_found", "/data/adb/modules/bootloaderspoofer");
        return Boxing.boxBoolean(true);
    }
}
