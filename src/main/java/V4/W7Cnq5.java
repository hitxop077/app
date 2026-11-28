package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "ResetpropBuild";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String strOZ7qYn = UjGBKKw.oZ7qYn();
        String strUTIfLNK0 = UjGBKKw.uTIfLNK0("ro.build.fingerprint");
        if (strOZ7qYn.length() > 0 && strUTIfLNK0.length() > 0 && !Intrinsics.areEqual(strOZ7qYn, strUTIfLNK0)) {
            ujGBKKw.zDWsfFRp("ResetpropBuild", "Build.FINGERPRINT vs ro.build.fingerprint mismatch", "java=" + strOZ7qYn + "|native=" + strUTIfLNK0);
            return Boxing.boxBoolean(true);
        }
        String strQLLw0g = UjGBKKw.qLLw0g();
        String strUTIfLNK1 = UjGBKKw.uTIfLNK0("ro.build.tags");
        if (strQLLw0g.length() <= 0 || strUTIfLNK1.length() <= 0 || Intrinsics.areEqual(strQLLw0g, strUTIfLNK1)) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("ResetpropBuild", "Build.TAGS vs ro.build.tags mismatch", "java=" + strQLLw0g + "|native=" + strUTIfLNK1);
        return Boxing.boxBoolean(true);
    }
}
