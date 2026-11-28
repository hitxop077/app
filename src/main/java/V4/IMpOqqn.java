package V4;

import android.content.Context;
import java.util.Set;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "AppTamperExperimental";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        if (UjGBKKw.eszJ2B0a() < 28) {
            return Boxing.boxBoolean(false);
        }
        Set setELbhX59K = UjGBKKw.eLbhX59K(context);
        Set setZPJpxWz = UjGBKKw.zPJpxWz(context);
        if (setELbhX59K.isEmpty() || setZPJpxWz.isEmpty() || Intrinsics.areEqual(setELbhX59K, setZPJpxWz)) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("AppTamperExperimental", "Signing API mismatch (PM hook signal)", "v1=" + setELbhX59K.size() + " v3=" + setZPJpxWz.size());
        return Boxing.boxBoolean(true);
    }
}
