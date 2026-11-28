package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZTkvew3 implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "HiddenApiBypass";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        Intrinsics.checkNotNullParameter("org.lsposed.hiddenapibypass.HiddenApiBypass", "className");
        try {
            Class.forName("org.lsposed.hiddenapibypass.HiddenApiBypass");
            ujGBKKw.zDWsfFRp("HiddenApiBypass", "HiddenApiBypass class loaded in process", "org.lsposed.hiddenapibypass.HiddenApiBypass");
            return Boxing.boxBoolean(true);
        } catch (Throwable unused) {
            return Boxing.boxBoolean(false);
        }
    }
}
