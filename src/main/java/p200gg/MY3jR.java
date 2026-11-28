package p200gg;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.JmXmcSi;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.nearbuy_h5.NearbuyInitActivity;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final JmXmcSi aXYSYCVY(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intent intent = new Intent();
        intent.setClass(context, NearbuyInitActivity.class);
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
        intent.addFlags(603979776);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final void eLbhX59K(CJRRechargePayment rechargePayment, Intent intent) {
        Intrinsics.checkNotNullParameter(rechargePayment, "rechargePayment");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Qq2TyU2J.osx7Pl0E(rechargePayment, intent);
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (TextUtils.isEmpty(deepLinkData.getUrlType()) || TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
            return false;
        }
        return StringsKt.equals("nearbuy", deepLinkData.getUrlType(), true);
    }

    public final void zDWsfFRp(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Bundle bundle = new Bundle();
        bundle.putBoolean("canPullDown", false);
        bundle.putBoolean("pullRefresh", false);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("titleVerticalDivider", false);
        bundle.putString("paytmChangeBackButtonColor", "#000000");
        bundle.putString("showProgress", "NO");
        bundle.putString("backBehavior", "back");
        UjGBKKw.qLLw0g().n84TFkA9("nearbuy", "978832f7059a81e7c443187e5967fa4d9ac0b7fc", url, bundle, "", false, context);
    }
}
