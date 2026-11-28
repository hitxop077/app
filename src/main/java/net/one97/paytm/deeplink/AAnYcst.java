package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import net.one97.paytm.CSTInitActivity;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AAnYcst {
    public static void aXYSYCVY(Activity activity, Bundle bundle, DuA2vx duA2vx) {
        if (duA2vx != null) {
            duA2vx.dismiss();
        }
        bundle.putString("EXTRA_ACTION_ACTIVITY", "net.one97.paytm.cst.activity.AJRCSTOrderIssues");
        qLLw0g(activity, bundle, duA2vx);
    }

    public static String dUI84() {
        return "net.one97.paytm.cst.activity.AJRCSTOrderIssues";
    }

    public static void eLbhX59K(Context context, Bundle bundle) {
        bundle.putString("EXTRA_ACTION_ACTIVITY", "net.one97.paytm.cst.activity.AJRCSTOrderIssues");
        rjljd6i(context, bundle);
    }

    public static boolean eszJ2B0a(DeepLinkData deepLinkData) {
        return deepLinkData.getUrlType().equals(p497q7.SFMiYa.URL_TYPE_CST_ALL) || deepLinkData.getUrlType().equals("cst") || deepLinkData.getUrlType().equals(p497q7.SFMiYa.URL_TYPE_CST_ADHAAR) || deepLinkData.getUrlType().equals(p497q7.SFMiYa.URL_TYPE_CST_NEW_FLOW) || deepLinkData.getUrlType().equals(p497q7.SFMiYa.URL_TYPE_CONTACT_US);
    }

    public static String ivfTYNl() {
        return "net.one97.paytm.cst.activity.AJRCSTIssueDetail";
    }

    public static JmXmcSi oZ7qYn(Context context, DeepLinkData deepLinkData) {
        zPJpxWz(context, null, deepLinkData);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public static String osx7Pl0E() {
        return "net.one97.paytm.cst.cstWidgetization.view.AJRCSTWidgetLanding";
    }

    public static void q1ORKN(Context context, Bundle bundle, DuA2vx duA2vx) {
        if (duA2vx != null) {
            duA2vx.dismiss();
        }
        zPJpxWz(context, bundle, null);
    }

    public static void qLLw0g(Activity activity, Bundle bundle, DuA2vx duA2vx) {
        if (duA2vx != null) {
            duA2vx.dismiss();
        }
        q1ORKN(activity, bundle, duA2vx);
    }

    public static void rjljd6i(Context context, Bundle bundle) {
        Intent intent = new Intent();
        intent.setFlags(268435456);
        intent.setClass(context, CSTInitActivity.class);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        context.startActivity(intent);
    }

    public static void zDWsfFRp(Context context, Bundle bundle) {
        if (!GTMLoader.pGHyP().pOWyalWZ()) {
            bundle.putString("EXTRA_ACTION_ACTIVITY", "net.one97.paytm.cst.cstWidgetization.view.AJRCSTWidgetLanding");
            rjljd6i(context, bundle);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean(p497q7.SFMiYa.IS_FROM_UPI, true);
            bundle2.putBoolean("isH5FromHome", true);
            rjljd6i(context, bundle2);
        }
    }

    public static void zPJpxWz(Context context, Bundle bundle, DeepLinkData deepLinkData) {
        Intent intent = new Intent();
        intent.setFlags(268435456);
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.setClass(context, CSTInitActivity.class);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        context.startActivity(intent);
    }
}
