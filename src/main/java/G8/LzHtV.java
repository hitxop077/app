package G8;

import android.content.Context;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytmbank.commontools.securesharedprefs.BankSharedPrefUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LzHtV {
    public static final LzHtV eszJ2B0a = new LzHtV();

    public final long aXYSYCVY(Context context, String key, long j10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankSharedPrefUtil.INSTANCE.getLongFromPref(key, j10);
    }

    public final void dUI84(Context context, String key, long j10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil.INSTANCE.putLongInPref(key, j10);
    }

    public final String eLbhX59K(Context context, String key, String defaultValue, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return BankSharedPrefUtil.INSTANCE.getStringFromPref(key, defaultValue);
    }

    public final int eszJ2B0a(Context context, String key, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankSharedPrefUtil.INSTANCE.getIntFromPref(key, i10);
    }

    public final void oZ7qYn(Context context, String key, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil bankSharedPrefUtil = BankSharedPrefUtil.INSTANCE;
        if (str == null) {
            str = "";
        }
        bankSharedPrefUtil.putStringInPref(key, str);
    }

    public final void osx7Pl0E(Context context, String key, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil.INSTANCE.putIntInPref(key, i10);
    }

    public final void rjljd6i(Context context, String key, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil.INSTANCE.putBooleanInPref(key, z10);
    }

    public final void zDWsfFRp(Context context, String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil.INSTANCE.deleteKeyInPref(key);
    }

    public final boolean ivfTYNl(Context context, String str, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(str, tqdchUKWAvwgVj.UgBuqKPQAOSG);
        return BankSharedPrefUtil.INSTANCE.getBooleanFromPref(str, z10);
    }
}
