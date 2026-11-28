package net.one97.paytm.recharge;

import android.content.Context;
import android.content.Intent;
import com.paytm.paymentsettings.merchantSubscriptions.view.ActiveSubscriptionActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.AJROrderSummaryActivity;
import net.one97.paytm.AJRRechargePaymentActivity;
import net.one97.paytm.AJRUpdateMessage;
import net.one97.paytm.AJRWebViewActivity;
import net.one97.paytm.AJRYoutubeVideoPlay;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.utils.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Jg4Z0Io9 implements Pl.MY3jR {
    public final Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.recharge.JmXmcSi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Jg4Z0Io9.eLbhX59K();
        }
    });

    public static final Map eLbhX59K() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Pl.MY3jR.EnumC0159MY3jR.AJRRechargePaymentActivity, AJRRechargePaymentActivity.class);
        linkedHashMap.put(Pl.MY3jR.EnumC0159MY3jR.AJRUpdateMessage, AJRUpdateMessage.class);
        linkedHashMap.put(Pl.MY3jR.EnumC0159MY3jR.ActiveSubscriptionActivity, ActiveSubscriptionActivity.class);
        linkedHashMap.put(Pl.MY3jR.EnumC0159MY3jR.AuthActivity, AJRAuthActivity.class);
        linkedHashMap.put(Pl.MY3jR.EnumC0159MY3jR.ORDER_SUMMARY, AJROrderSummaryActivity.class);
        linkedHashMap.put(Pl.MY3jR.EnumC0159MY3jR.WebViewActivity, AJRWebViewActivity.class);
        linkedHashMap.put(Pl.MY3jR.EnumC0159MY3jR.AJRYoutubeVideoPlay, AJRYoutubeVideoPlay.class);
        try {
            Class<?> cls = Class.forName(net.one97.paytm.deeplink.AAnYcst.dUI84());
            Pl.MY3jR.EnumC0159MY3jR enumC0159MY3jR = Pl.MY3jR.EnumC0159MY3jR.AJRCSTOrderIssues;
            Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<android.app.Activity>");
            linkedHashMap.put(enumC0159MY3jR, cls);
            return linkedHashMap;
        } catch (Exception e10) {
            e10.getMessage();
            return linkedHashMap;
        }
    }

    public final Map aXYSYCVY() {
        return (Map) this.eszJ2B0a.getValue();
    }

    @Override // Pl.MY3jR
    public Map getActivityMap() {
        return aXYSYCVY();
    }

    @Override // Pl.MY3jR
    public Intent getMainActivityIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return YcaGN.eszJ2B0a.eLbhX59K(context);
    }
}
