package B8;

import android.content.Context;
import com.paytmbank.commontools.securesharedprefs.BankSharedPrefUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final boolean aXYSYCVY(Context context, String key, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return BankSharedPrefUtil.INSTANCE.getBooleanFromPref(key, z10);
    }

    public final void eLbhX59K(Context context, String key, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil.INSTANCE.putBooleanInPref(key, z10);
    }

    public final void eszJ2B0a(Context context, String key, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil.INSTANCE.deleteKeyInPref(key);
    }

    public final void zDWsfFRp(Context context, String key, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil bankSharedPrefUtil = BankSharedPrefUtil.INSTANCE;
        if (str == null) {
            str = "";
        }
        bankSharedPrefUtil.putStringInPref(key, str);
    }
}
