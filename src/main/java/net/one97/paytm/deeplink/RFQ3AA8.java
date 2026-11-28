package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.cashback.CashbackInitActivity;
import net.one97.paytm.dynamic.module.cashback.JarvisHelperInitializeFragment;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public static MY3jR aXYSYCVY;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final String eLbhX59K = "paytmcoins";
    public static final String zDWsfFRp = "redeemcoins";
    public static final String ivfTYNl = "business-app";
    public static final String osx7Pl0E = "cashback";
    public static final String dUI84 = "paytm_coins";
    public static final String oZ7qYn = "redeem_coins";
    public static final int rjljd6i = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void clearCashbackPreferences();
    }

    public static final void eLbhX59K() {
        MY3jR mY3jR = aXYSYCVY;
        if (mY3jR != null) {
            mY3jR.clearCashbackPreferences();
        }
    }

    public static final boolean ivfTYNl() {
        try {
            int i10 = JarvisHelperInitializeFragment.njNibPNp;
            JarvisHelperInitializeFragment.class.newInstance();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final void oZ7qYn(MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        aXYSYCVY = listener;
    }

    public final String aXYSYCVY(DeepLinkData deepLinkData) {
        Uri mDeepLinkUri;
        String queryParameter;
        Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
        String queryParameter2 = mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter(Item.KEY_TAG) : null;
        if (queryParameter2 == null || queryParameter2.length() == 0) {
            return "Tag is not present in deeplink";
        }
        Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
        String queryParameter3 = mDeepLinkUri3 != null ? mDeepLinkUri3.getQueryParameter("flow") : null;
        if (queryParameter3 == null || queryParameter3.length() == 0) {
            return "";
        }
        Uri mDeepLinkUri4 = deepLinkData.getMDeepLinkUri();
        return (!Intrinsics.areEqual(mDeepLinkUri4 != null ? mDeepLinkUri4.getQueryParameter("flow") : null, "multi") || (mDeepLinkUri = deepLinkData.getMDeepLinkUri()) == null || (queryParameter = mDeepLinkUri.getQueryParameter("sfname")) == null || queryParameter.length() != 0) ? "" : "Storefront Url is not present in deeplink";
    }

    public final JmXmcSi dUI84(Context context, DeepLinkData deepLinkData, String str) {
        Intent intent = new Intent();
        intent.setClass(context, CashbackInitActivity.class);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
        intent.putExtra("identifier", str);
        context.startActivity(intent);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (eLbhX59K.equals(deepLinkData.getUrlType()) || zDWsfFRp.equals(deepLinkData.getUrlType()) || ivfTYNl.equals(deepLinkData.getUrlType()) || "referral".equals(deepLinkData.getUrlType())) {
            return true;
        }
        return StringsKt.equals$default(deepLinkData.getUrlType(), "cash_wallet", false, 2, null) && StringsKt.equals(deepLinkData.getMFeatureType(), "vip", true);
    }

    public final boolean osx7Pl0E(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return StringsKt.equals(eLbhX59K, deepLinkData.getUrlType(), true) || StringsKt.equals(zDWsfFRp, deepLinkData.getUrlType(), true) || StringsKt.equals("referral", deepLinkData.getUrlType(), true);
    }

    public final JmXmcSi zDWsfFRp(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (StringsKt.equals(deepLinkData.getMFeatureType(), "vip", true)) {
            return dUI84(context, deepLinkData, osx7Pl0E);
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), eLbhX59K, true)) {
            return dUI84(context, deepLinkData, dUI84);
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), zDWsfFRp, true)) {
            return dUI84(context, deepLinkData, oZ7qYn);
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), "referral", true)) {
            String strAXYSYCVY = aXYSYCVY(deepLinkData);
            return strAXYSYCVY.length() > 0 ? new JmXmcSi.MY3jR(strAXYSYCVY) : dUI84(context, deepLinkData, "referral");
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), ivfTYNl, true)) {
            return dUI84(context, deepLinkData, "businessapp");
        }
        return new JmXmcSi.MY3jR("Unknown deeplink url type " + deepLinkData.getMDeepLinkUrl());
    }
}
