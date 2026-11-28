package V4;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w implements RNKsLmd {
    public static final List eszJ2B0a = CollectionsKt.listOf((Object[]) new String[]{"/data/adb/modules/playintegrityfix/pif.prop", "/data/adb/modules/playintegrityfork/custom.pif.prop", "/data/adb/modules/playintegrityfork/custom.pif.json", "/data/adb/pif.prop"});

    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "PifProp";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        for (String str : eszJ2B0a) {
            ujGBKKw.getClass();
            if (UjGBKKw.osx7Pl0E(str)) {
                ujGBKKw.zDWsfFRp("PifProp", "pif.prop / custom.pif.* present", str);
                return Boxing.boxBoolean(true);
            }
        }
        return Boxing.boxBoolean(false);
    }
}
