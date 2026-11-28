package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "NoHelloHide";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        if (!UjGBKKw.osx7Pl0E("/data/adb/nohello") && !UjGBKKw.osx7Pl0E("/data/adb/nohello/whitelist")) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("NoHelloHide", "NoHello cloaking module present", "/data/adb/nohello");
        return Boxing.boxBoolean(true);
    }
}
