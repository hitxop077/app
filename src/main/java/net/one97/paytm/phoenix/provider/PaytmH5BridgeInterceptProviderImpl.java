package net.one97.paytm.phoenix.provider;

import android.content.Context;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072&\u0010\b\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tj\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b`\f2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PaytmH5BridgeInterceptProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixBridgeInterceptorProvider;", "<init>", "()V", "onBridgeCalled", "", "context", "Landroid/content/Context;", "params", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", p497q7.SFMiYa.EXTRAS, "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmH5BridgeInterceptProviderImpl implements PhoenixBridgeInterceptorProvider {
    public static final int $stable = 0;

    @Override // net.one97.paytm.phoenix.provider.PhoenixBridgeInterceptorProvider
    public void onBridgeCalled(Context context, HashMap<String, Object> params, String extras) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(params.get("event_action"), "paytmPayment")) {
            HashMap map = new HashMap();
            if (extras != null) {
                try {
                    map.put("mid", extras);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }
        net.one97.paytm.gtm.LNd998w.r5PETn(context, params, extras);
    }
}
