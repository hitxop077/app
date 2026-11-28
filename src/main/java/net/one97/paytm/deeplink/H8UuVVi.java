package net.one97.paytm.deeplink;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.dynamicModule.CommonDynamicLoaderActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class H8UuVVi {
    public static final String[] eszJ2B0a = {"events", p497q7.SFMiYa.URL_TYPE_EVENT_ORDER_SUMMARY};

    public static Intent aXYSYCVY(Context context, String str, HashMap map) {
        Intent intent = new Intent();
        if (net.one97.paytm.dynamicModule.RFQ3AA8.jAM6dcNA().bsO5Vo("movie")) {
            intent.setClassName(context, "net.one97.paytm.dynamic.module.movie.EventInitActivity");
            intent.putExtra(p497q7.SFMiYa.EXTRA_KEY_URL_TYPE, "events");
        } else {
            intent.setClass(context, CommonDynamicLoaderActivity.class);
            intent.putExtra(CommonDynamicLoaderActivity.fdmP9GD, "net.one97.paytm.dynamic.module.movie.EventInitActivity");
            intent.putExtra(p497q7.SFMiYa.EXTRA_KEY_URL_TYPE, "events");
            intent.putExtra(CommonDynamicLoaderActivity.vskcqLTQ, "movie");
        }
        if (map != null && map.size() > 0) {
            for (Map.Entry entry : map.entrySet()) {
                intent.putExtra((String) entry.getKey(), (String) entry.getValue());
            }
        }
        intent.putExtra("RESULTANT_ACTIVITY_NAME", str);
        return intent;
    }

    public static JmXmcSi eLbhX59K(Context context, DeepLinkData deepLinkData) {
        if (net.one97.paytm.dynamicModule.RFQ3AA8.jAM6dcNA().bsO5Vo("movie")) {
            Intent intent = new Intent();
            intent.setClassName(context, "net.one97.paytm.dynamic.module.movie.EventInitActivity");
            intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
            intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
            if (context instanceof Application) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } else {
            Intent intent2 = new Intent(context, (Class<?>) CommonDynamicLoaderActivity.class);
            intent2.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
            intent2.putExtra("EXTRA_DEEP_LINK_FLAG", true);
            intent2.putExtra(CommonDynamicLoaderActivity.fdmP9GD, "net.one97.paytm.dynamic.module.movie.EventInitActivity");
            intent2.putExtra(CommonDynamicLoaderActivity.vskcqLTQ, "movie");
            if (context instanceof Application) {
                intent2.addFlags(268435456);
            }
            context.startActivity(intent2);
        }
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public static boolean eszJ2B0a(DeepLinkData deepLinkData) {
        if (TextUtils.isEmpty(deepLinkData.getUrlType())) {
            return false;
        }
        for (String str : eszJ2B0a) {
            String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
            if (str.equalsIgnoreCase(deepLinkData.getUrlType()) || "https://paytm.com/event".equalsIgnoreCase(mDeepLinkUrl)) {
                return true;
            }
        }
        return false;
    }
}
