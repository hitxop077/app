package com.paytmbank.walletnew;

import android.content.Context;
import com.paytmbank.commontools.securesharedprefs.BankSharedPrefUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AZpXlk8 {
    public static final AZpXlk8 eszJ2B0a = new AZpXlk8();

    public final int aXYSYCVY(Context context, String key, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankSharedPrefUtil.INSTANCE.getIntFromPref(key, i10);
    }

    public final void dUI84(Context context, String key, float f10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil.INSTANCE.putFloatInPref(key, f10);
    }

    public final long eLbhX59K(Context context, String key, long j10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankSharedPrefUtil.INSTANCE.getLongFromPref(key, j10);
    }

    public final float eszJ2B0a(Context context, String key, float f10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankSharedPrefUtil.INSTANCE.getFloatFromPref(key, f10);
    }

    public final void ivfTYNl(Context context, String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil.INSTANCE.deleteKeyInPref(key);
    }

    public final void oZ7qYn(Context context, String key, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil.INSTANCE.putIntInPref(key, i10);
    }

    public final boolean osx7Pl0E(Context context, String key, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankSharedPrefUtil.INSTANCE.getBooleanFromPref(key, z10);
    }

    public final void qLLw0g(Context context, String key, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil.INSTANCE.putBooleanInPref(key, z10);
    }

    public final void rjljd6i(Context context, String key, long j10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil.INSTANCE.putLongInPref(key, j10);
    }

    public final String zDWsfFRp(Context context, String key, String defaultValue, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return BankSharedPrefUtil.INSTANCE.getStringFromPref(key, defaultValue);
    }

    public final void zPJpxWz(Context context, String key, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil bankSharedPrefUtil = BankSharedPrefUtil.INSTANCE;
        if (str == null) {
            str = "";
        }
        bankSharedPrefUtil.putStringInPref(key, str);
    }
}
