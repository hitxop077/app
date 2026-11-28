package net.one97.paytm.oauth.h5;

import android.content.Context;
import android.os.Build;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import hby71.NwCF.cGjUweLtXwkulA;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class NUIvmoc {
    public static final NUIvmoc eszJ2B0a = new NUIvmoc();

    public final boolean aXYSYCVY(TelephonyManager telephonyManager, boolean z10) {
        if (Build.VERSION.SDK_INT < 26 || !z10) {
            return telephonyManager.getSimState() == 5 && telephonyManager.getDataState() == 2;
        }
        return telephonyManager.isDataEnabled();
    }

    public final int eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") != 0) {
            return -1;
        }
        return Build.VERSION.SDK_INT >= 30 ? SubscriptionManager.getActiveDataSubscriptionId() : SubscriptionManager.getDefaultDataSubscriptionId();
    }

    public final void eLbhX59K(Context context, int i10, Function2 callback) {
        Intrinsics.checkNotNullParameter(context, cGjUweLtXwkulA.iXPfpXFnng);
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object systemService = context.getSystemService(p524r4.HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        boolean z10 = fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") == 0;
        if (i10 <= 0) {
            callback.invoke(Boolean.FALSE, Boolean.valueOf(aXYSYCVY(telephonyManager, z10)));
            return;
        }
        if (!z10) {
            Boolean bool = Boolean.FALSE;
            callback.invoke(bool, bool);
        }
        if (!aXYSYCVY(telephonyManager, z10)) {
            Boolean bool2 = Boolean.FALSE;
            callback.invoke(bool2, bool2);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            callback.invoke(Boolean.valueOf(i10 == SubscriptionManager.getActiveDataSubscriptionId()), Boolean.TRUE);
        } else {
            callback.invoke(Boolean.valueOf(i10 == SubscriptionManager.getDefaultDataSubscriptionId()), Boolean.TRUE);
        }
    }
}
