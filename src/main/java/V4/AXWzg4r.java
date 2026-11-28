package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AXWzg4r implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "WaydroidFakeWifi";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String strUTIfLNK0 = UjGBKKw.uTIfLNK0("persist.waydroid.fake_wifi");
        if (strUTIfLNK0.length() <= 0) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("WaydroidFakeWifi", "persist.waydroid.fake_wifi is set", strUTIfLNK0);
        return Boxing.boxBoolean(true);
    }
}
