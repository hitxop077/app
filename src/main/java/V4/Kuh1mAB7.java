package V4;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Kuh1mAB7 implements RNKsLmd {
    public static final List eszJ2B0a = CollectionsKt.listOf((Object[]) new String[]{"/data/local/tmp/ksud", "/data/local/tmp/preload.so", "/data/local/tmp/su_daemon"});

    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "GhostLockStagedKsud";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        for (String str : eszJ2B0a) {
            ujGBKKw.getClass();
            if (UjGBKKw.osx7Pl0E(str)) {
                ujGBKKw.zDWsfFRp("GhostLockStagedKsud", "staged_artifact_found", str);
                return Boxing.boxBoolean(true);
            }
        }
        return Boxing.boxBoolean(false);
    }
}
