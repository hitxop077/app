package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.dynamic.module.eduforms.activity.EduformsInitActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class XR9Xco {
    public static final HashMap eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends HashMap {
        public MY3jR() {
            put("199289", "net.one97.paytm.eduforms.predictor.activities.EduPredictorOrderSummaryActivity");
            put("164035", "net.one97.paytm.eduforms.predictor.activities.EduPredictorOrderSummaryActivity");
        }
    }

    public static Intent aXYSYCVY(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "net.one97.paytm.eduforms.predictor.activities.EduPredictorOrderSummaryActivity");
        return intent;
    }

    public static void dUI84(Context context, String str) {
        osx7Pl0E(context);
        Intent intent = new Intent();
        intent.setClass(context, EduformsInitActivity.class);
        intent.putExtra("H5_URL", str);
        context.startActivity(intent);
    }

    public static Intent eLbhX59K(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "net.one97.paytm.eduforms.activities.EduformOrderSummaryActivity");
        return intent;
    }

    public static boolean eszJ2B0a(DeepLinkData deepLinkData) {
        if (TextUtils.isEmpty(deepLinkData.getUrlType())) {
            return false;
        }
        return "edu-forms".equalsIgnoreCase(deepLinkData.getUrlType()) || "edu-predictor".equalsIgnoreCase(deepLinkData.getUrlType()) || "edu-coaching".equalsIgnoreCase(deepLinkData.getUrlType()) || "edu-explore".equalsIgnoreCase(deepLinkData.getUrlType()) || "education-forms".equalsIgnoreCase(deepLinkData.getUrlType()) || "edu-insurance".equalsIgnoreCase(deepLinkData.getUrlType()) || "edu-deals".equalsIgnoreCase(deepLinkData.getUrlType()) || "edu-open-h5".equalsIgnoreCase(deepLinkData.getUrlType());
    }

    public static boolean ivfTYNl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("catalog.paytm.com/v1/mobile/getproductlist/46006") || str.contains("catalog.paytm.com/v1/mobile/getproductlist/46007");
    }

    public static void osx7Pl0E(Context context) {
        new CJRHomePageItem().setUrl(net.one97.paytm.utils.CPitRVD.aXYSYCVY(context.getApplicationContext()).bsO5Vo("home_url", "", true));
        Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
        intentELbhX59K.addFlags(67108864);
        intentELbhX59K.addFlags(268435456);
        intentELbhX59K.setFlags(536870912);
        intentELbhX59K.putExtra(p497q7.SFMiYa.CLEAR_MOBILE_DATA, true);
        intentELbhX59K.putExtra(p497q7.SFMiYa.INTENT_EXTRA_RESET_FF, true);
        context.startActivity(intentELbhX59K);
    }

    public static JmXmcSi zDWsfFRp(Context context, DeepLinkData deepLinkData) {
        Intent intent = new Intent();
        intent.setClass(context, EduformsInitActivity.class);
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
        intent.addFlags(603979776);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }
}
