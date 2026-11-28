package Cj;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.pluginupi.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LNd998w {
    public static final void eszJ2B0a(GU39Hcg gU39Hcg, String accRefId, Activity context, String requestId, String mpin, String str, net.one97.paytm.pluginupi.AAnYcst aAnYcst, UPICheckBalanceWrapper.UPICheckBalanceListener callback) {
        Intrinsics.checkNotNullParameter(gU39Hcg, "<this>");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(callback, "callback");
        new RFQ3AA8(context, aAnYcst, callback, null, null, null, null, 120, null).yxejkub(accRefId, requestId, mpin, str);
    }
}
