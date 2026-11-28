package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.dynamic.module.creditcard.CreditCardInitActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        CCPassbookAuthActivity,
        AJRCreditCardLanding,
        AJRApplicationStatus;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public static final void eLbhX59K(Intent intent, CJRRechargePayment rechargePayment) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(rechargePayment, "rechargePayment");
        net.one97.paytm.recharge.common.utils.Qq2TyU2J.osx7Pl0E(rechargePayment, intent);
    }

    public final JmXmcSi aXYSYCVY(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (StringsKt.equals(deepLinkData.getMFeatureType(), "passbook", true)) {
            zDWsfFRp(context);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getMFeatureType(), p497q7.SFMiYa.INTENT_OFFER_LIST, true)) {
            ivfTYNl(context);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getMFeatureType(), "form", true)) {
            osx7Pl0E(context, deepLinkData);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (!StringsKt.equals(deepLinkData.getMFeatureType(), "url", true)) {
            return new JmXmcSi.MY3jR("CreditCard: feature type not supported");
        }
        osx7Pl0E(context, deepLinkData);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return StringsKt.equals$default(deepLinkData.getUrlType(), "paytmfirstcard", false, 2, null);
    }

    public final void ivfTYNl(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, CreditCardInitActivity.class);
        intent.putExtra("EXTRA_ACTIVITY_FLAG", "AJRCreditCardLanding");
        context.startActivity(intent);
    }

    public final void osx7Pl0E(Context context, DeepLinkData deepLinkData) {
        String queryParameter;
        Intent intent = new Intent();
        intent.setClass(context, CreditCardInitActivity.class);
        intent.putExtra("EXTRA_ACTIVITY_FLAG", "AJRApplicationStatus");
        String mFeatureType = deepLinkData.getMFeatureType();
        if (mFeatureType != null && "url".equals(mFeatureType)) {
            Bundle bundle = new Bundle();
            bundle.putString("formType", mFeatureType);
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri == null || (queryParameter = mDeepLinkUri.getQueryParameter("value")) == null) {
                queryParameter = "";
            }
            bundle.putString("url", queryParameter);
            intent.putExtras(bundle);
        }
        context.startActivity(intent);
    }

    public final void zDWsfFRp(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, CreditCardInitActivity.class);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        intent.putExtra("EXTRA_ACTIVITY_FLAG", "CCPassbookAuthActivity");
        context.startActivity(intent);
    }
}
