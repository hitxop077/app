package net.one97.paytm.notification;

import Ac.HicDZW;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.utils.YcaGN;
import net.one97.storefront.utils.GAUtil;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NotificationDeeplinkHandler {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ AAnYcst njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public MY3jR(AAnYcst aAnYcst, Context context) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Intent intent = new Intent();
                intent.putExtra(SFMiYa.NOTIFICATION_BUNDLE, this.njNibPNp.aXYSYCVY());
                net.one97.paytm.gtm.LNd998w.asrpyB(this.vo5p9AUA, intent);
            } catch (Exception unused) {
            }
        }
    }

    public static String aXYSYCVY(String str) {
        if (str != null && !str.isEmpty()) {
            Uri uri = Uri.parse(str.replace(Typography.dollar, Typography.amp));
            if (uri != null && uri.isHierarchical()) {
                List<String> queryParameters = uri.getQueryParameters("fs");
                return (queryParameters == null || queryParameters.isEmpty()) ? "push" : queryParameters.get(queryParameters.size() - 1);
            }
            HicDZW.zDWsfFRp(new Exception("uri not Hierarchical" + uri));
        }
        return "push";
    }

    public static /* synthetic */ void eszJ2B0a(Bundle bundle, Context context) {
        try {
            Intent intent = new Intent();
            intent.putExtra(SFMiYa.NOTIFICATION_BUNDLE, bundle);
            net.one97.paytm.gtm.LNd998w.asrpyB(context, intent);
        } catch (Exception unused) {
        }
    }

    public final void dUI84(Context context, String str, String str2) {
        try {
            HashMap map = new HashMap();
            map.put(Ac.RFQ3AA8.GTM_KEY_NAV_PUSH_TEXT, str);
            if (!TextUtils.isEmpty(str2)) {
                map.put("nav_push_destination_url", str2);
            }
            if (p497q7.LNd998w.iQPti(context)) {
                String strGOqrBax = p497q7.LNd998w.gOqrBax(context);
                if (!TextUtils.isEmpty(strGOqrBax)) {
                    map.put(GAUtil.CUSTOMER_ID, strGOqrBax);
                    map.put(Ac.RFQ3AA8.GTM_KEY_NAV_PUSH_USER_ID, strGOqrBax);
                }
            }
            net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_EVENT_NAV_PUSH_NOTIFICATION_CLICKED, map, context);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public boolean eLbhX59K() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        int i10 = runningAppProcessInfo.importance;
        return i10 == 100 || i10 == 200;
    }

    public void ivfTYNl(final Context context, String str) {
        boolean zELbhX59K = eLbhX59K();
        final Bundle bundle = new Bundle();
        bundle.putString("url", str);
        if (zELbhX59K) {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.notification.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationDeeplinkHandler.eszJ2B0a(bundle, context);
                }
            });
        }
        zDWsfFRp(context, bundle);
        dUI84(context, "", str);
    }

    public boolean osx7Pl0E(final Context context, final AAnYcst aAnYcst) {
        String strAXYSYCVY;
        aAnYcst.eszJ2B0a();
        Bi.LNd998w.eszJ2B0a.mTWLV(Bi.LNd998w.MY3jR.NOTIFICATION);
        if (aAnYcst.aXYSYCVY() != null && aAnYcst.aXYSYCVY().get("is_local_push") != null) {
            net.one97.paytm.local.notification.AAnYcst.eszJ2B0a.jAM6dcNA(context, aAnYcst.aXYSYCVY());
        }
        if (aAnYcst.aXYSYCVY() != null && aAnYcst.aXYSYCVY().get("is_home_local_push") != null) {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.notification.NotificationDeeplinkHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Object obj = aAnYcst.aXYSYCVY().get("homePulseData");
                        if (obj != null) {
                            obj.toString();
                            net.one97.paytm.gtm.LNd998w.xtDvlagA("custom_event", (Map) new Gson().fromJson(obj.toString(), new TypeToken<Map<String, Object>>() { // from class: net.one97.paytm.notification.NotificationDeeplinkHandler.1.1
                            }.getType()), context, 0, false);
                        }
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                }
            });
        }
        boolean zELbhX59K = eLbhX59K();
        Bundle bundleAXYSYCVY = aAnYcst.aXYSYCVY();
        if (bundleAXYSYCVY != null) {
            bundleAXYSYCVY.putBoolean(SFMiYa.IS_FROM_NOTIFICATION, true);
            strAXYSYCVY = aXYSYCVY(bundleAXYSYCVY.getString("url", null));
        } else {
            strAXYSYCVY = "push";
        }
        com.paytm.paicommon.HicDZW.bsO5Vo.myMyVU(strAXYSYCVY);
        aAnYcst.aXYSYCVY().getString("url");
        if (zELbhX59K) {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new MY3jR(aAnYcst, context));
            if (bundleAXYSYCVY != null) {
                bundleAXYSYCVY.putBoolean(SFMiYa.KEY_DEEPLINK_IS_INTERNAL, true);
            }
            Gyx10a.eszJ2B0a.rjljd6i(context, null, bundleAXYSYCVY);
        } else {
            zDWsfFRp(context, bundleAXYSYCVY);
        }
        dUI84(context, aAnYcst.eszJ2B0a(), aAnYcst.aXYSYCVY().getString("url"));
        return true;
    }

    public final void zDWsfFRp(Context context, Bundle bundle) {
        if (context != null && (context.getApplicationContext() instanceof CJRJarvisApplication)) {
            ((CJRJarvisApplication) context.getApplicationContext()).resetLastBGTIme("Launching App from notification and app in BG");
        }
        Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(context);
        intentELbhX59K.putExtra(SFMiYa.NOTIFICATION_BUNDLE, bundle);
        intentELbhX59K.putExtra(SFMiYa.IS_FROM_NOTIFICATION, true);
        intentELbhX59K.setAction("android.intent.action.MAIN");
        intentELbhX59K.addCategory("android.intent.category.LAUNCHER");
        intentELbhX59K.setFlags(872415232);
        context.startActivity(intentELbhX59K);
    }
}
