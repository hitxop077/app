package net.one97.paytm.referral.utility;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.referral.activity.ContactReferralActivity;
import net.one97.paytm.referral.activity.RefereeTransparentActivity;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public final boolean aXYSYCVY(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return Intrinsics.areEqual("referral", deepLinkData.getUrlType()) || Intrinsics.areEqual("merchant_referral", deepLinkData.getUrlType());
    }

    public final W7Cnq5 dUI84(Uri uri) {
        String str;
        boolean z10;
        String queryParameter = uri.getQueryParameter(Item.KEY_TAG);
        String queryParameter2 = uri.getQueryParameter("utm_source");
        String queryParameter3 = uri.getQueryParameter("campaign_id_key");
        String queryParameter4 = uri.getQueryParameter("flow");
        String queryParameter5 = uri.getQueryParameter(SFMiYa.CONTACT_MSG);
        if (queryParameter5 == null) {
            queryParameter5 = "";
        }
        String queryParameter6 = uri.getQueryParameter("verticleName");
        if (queryParameter6 == null) {
            queryParameter6 = "";
        }
        String queryParameter7 = uri.getQueryParameter("group");
        if (queryParameter7 == null) {
            queryParameter7 = "";
        }
        String queryParameter8 = uri.getQueryParameter("sfname");
        if (queryParameter8 == null) {
            queryParameter8 = "";
        }
        String queryParameter9 = uri.getQueryParameter("action");
        if (queryParameter9 == null) {
            queryParameter9 = "";
        }
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("showHomeOnBack", false);
        String queryParameter10 = uri.getQueryParameter("weburl");
        if (queryParameter10 == null) {
            queryParameter10 = "";
        }
        boolean booleanQueryParameter2 = uri.getBooleanQueryParameter("isMC", false);
        String queryParameter11 = uri.getQueryParameter("source");
        if (queryParameter11 == null) {
            z10 = booleanQueryParameter2;
            str = "";
        } else {
            str = queryParameter11;
            z10 = booleanQueryParameter2;
        }
        new W7Cnq5(queryParameter, queryParameter2, queryParameter3, queryParameter4, queryParameter5, queryParameter6, queryParameter7, queryParameter8, queryParameter9, booleanQueryParameter, queryParameter10, z10, str);
        return r1;
    }

    public final Intent eLbhX59K(Context context, W7Cnq5 w7Cnq5) {
        Intent intent = new Intent(context, (Class<?>) ContactReferralActivity.class);
        intent.setFlags(67108864);
        intent.putExtra("sfname", w7Cnq5.eLbhX59K());
        return intent;
    }

    public final void eszJ2B0a(Intent intent, Context context, boolean z10) {
        if (z10) {
            intent.addFlags(67108864);
            intent.addFlags(268435456);
        }
        if (context instanceof Activity) {
            return;
        }
        intent.addFlags(268435456);
    }

    public final W7Cnq5 ivfTYNl(DeepLinkData deepLinkData) {
        W7Cnq5 w7Cnq5DUI84;
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri != null && (w7Cnq5DUI84 = eszJ2B0a.dUI84(mDeepLinkUri)) != null) {
            return w7Cnq5DUI84;
        }
        Bundle pushBundle = deepLinkData.getPushBundle();
        Intrinsics.checkNotNull(pushBundle);
        return osx7Pl0E(pushBundle);
    }

    public final void oZ7qYn(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (deepLinkData.getPushBundle() == null && deepLinkData.getMDeepLinkUri() == null) {
            return;
        }
        W7Cnq5 w7Cnq5IvfTYNl = ivfTYNl(deepLinkData);
        if (aXYSYCVY(deepLinkData)) {
            Intent intentZDWsfFRp = zDWsfFRp(context, w7Cnq5IvfTYNl);
            rjljd6i(intentZDWsfFRp, w7Cnq5IvfTYNl);
            eszJ2B0a(intentZDWsfFRp, context, deepLinkData.getPushBundle() != null);
            context.startActivity(intentZDWsfFRp);
        }
    }

    public final W7Cnq5 osx7Pl0E(Bundle bundle) {
        String str;
        String str2;
        String string = bundle.getString(Item.KEY_TAG, "");
        String string2 = bundle.getString("utm_source");
        String string3 = bundle.getString("campaign_id_key", "");
        String string4 = bundle.getString("flow", "");
        String string5 = bundle.getString(SFMiYa.CONTACT_MSG, "");
        if (string5 == null) {
            string5 = "";
        }
        String string6 = bundle.getString("verticleName", "");
        if (string6 == null) {
            string6 = "";
        }
        String string7 = bundle.getString("group", "");
        if (string7 == null) {
            string7 = "";
        }
        String string8 = bundle.getString("sfname");
        if (string8 == null) {
            string8 = "";
        }
        String string9 = bundle.getString("action");
        if (string9 == null) {
            string9 = "";
        }
        boolean z10 = bundle.getBoolean("showHomeOnBack");
        String string10 = bundle.getString("weburl");
        if (string10 == null) {
            string10 = "";
        }
        boolean z11 = bundle.getBoolean("isMC", false);
        String string11 = bundle.getString("source");
        if (string11 == null) {
            String str3 = string10;
            str2 = "";
            str = str3;
        } else {
            str = string10;
            str2 = string11;
        }
        return new W7Cnq5(string, string2, string3, string4, string5, string6, string7, string8, string9, z10, str, z11, str2);
    }

    public final Intent qLLw0g(Context context, W7Cnq5 w7Cnq5) {
        Intent intent = new Intent(context, (Class<?>) RefereeTransparentActivity.class);
        intent.putExtra("verticleName", w7Cnq5.rjljd6i());
        return intent;
    }

    public final void rjljd6i(Intent intent, W7Cnq5 w7Cnq5) {
        intent.putExtra("showHomeOnBack", w7Cnq5.ivfTYNl());
        intent.putExtra("flow", w7Cnq5.zDWsfFRp());
        intent.putExtra(Item.KEY_TAG, w7Cnq5.dUI84());
        intent.putExtra("source", w7Cnq5.osx7Pl0E());
        intent.putExtra("group", w7Cnq5.aXYSYCVY());
        intent.putExtra("utm_source", w7Cnq5.oZ7qYn());
        intent.putExtra("isMC", w7Cnq5.zPJpxWz());
    }

    public final Intent zDWsfFRp(Context context, W7Cnq5 w7Cnq5) {
        String strZDWsfFRp = w7Cnq5.zDWsfFRp();
        if (strZDWsfFRp != null && strZDWsfFRp.length() != 0 && (Intrinsics.areEqual(strZDWsfFRp, "new") || Intrinsics.areEqual(strZDWsfFRp, "dashboard"))) {
            return eLbhX59K(context, w7Cnq5);
        }
        if (strZDWsfFRp != null && strZDWsfFRp.length() != 0 && Intrinsics.areEqual(strZDWsfFRp, "multi")) {
            return eLbhX59K(context, w7Cnq5);
        }
        if (strZDWsfFRp == null || strZDWsfFRp.length() == 0 || !Intrinsics.areEqual(strZDWsfFRp, "invite")) {
            return (strZDWsfFRp == null || strZDWsfFRp.length() == 0 || !Intrinsics.areEqual(strZDWsfFRp, "more")) ? new Intent(context, (Class<?>) ContactReferralActivity.class) : qLLw0g(context, w7Cnq5);
        }
        return zPJpxWz(context, w7Cnq5);
    }

    public final Intent zPJpxWz(Context context, W7Cnq5 w7Cnq5) {
        Intent intent = new Intent(context, (Class<?>) RefereeTransparentActivity.class);
        intent.putExtra(SFMiYa.CONTACT_MSG, w7Cnq5.eszJ2B0a());
        intent.putExtra("verticleName", w7Cnq5.rjljd6i());
        return intent;
    }
}
