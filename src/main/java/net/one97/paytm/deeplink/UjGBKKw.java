package net.one97.paytm.deeplink;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.navigation.internal.BX.meAnPBps;
import com.google.firebase.perf.metrics.Trace;
import com.paytmbank.walletnew.provider.AddMoneySdkHelper;
import java.net.URI;
import java.util.HashMap;
import java.util.Objects;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.h5sdk.H5CommunicatorImpl;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.utils.FtzTzIH2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class UjGBKKw {
    public static final UjGBKKw aXYSYCVY = new UjGBKKw();
    public static String eLbhX59K = "";
    public static String zDWsfFRp = "verticalName";
    public MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public interface MY3jR {
        boolean canHandleUrl(String str);

        void clearCache(Activity activity);

        void clearCacheWebViewSpecific(Activity activity);

        net.one97.paytm.phoenix.containerBuilder.RFQ3AA8 getPhoenixContainerFactory();

        void getQRPattersData(Context context);

        void handleDeeplink(Context context, String str, String str2, PhoenixLaunchAnalytics phoenixLaunchAnalytics);

        void handleUniversalQr(Context context, String str);

        void init(Application application, String str);

        void launchPhoenixContainerActivity(Context context, String str, PhoenixLaunchAnalytics phoenixLaunchAnalytics);

        void loadPage(String str, String str2, String str3, Bundle bundle, String str4, boolean z10, Context context);

        void performBatchRequest(Context context);
    }

    public static void eszJ2B0a(Activity activity, double d10, Ni.MY3jR mY3jR) {
        mY3jR.eszJ2B0a(9901, "paytmAddMoney");
        AddMoneySdkHelper.INSTANCE.launchAddMoneyActivity(activity, true, 9901, d10, p497q7.SFMiYa.EDIT_DONE);
    }

    public static String oZ7qYn(Activity activity) {
        return "Basic bWFya2V0LWFwcDo5YTA3MTc2Mi1hNDk5LTRiZDktOTE0YS00MzYxZTdjM2Y0YmM=";
    }

    public static UjGBKKw qLLw0g() {
        return aXYSYCVY;
    }

    public static String uTIfLNK0(Activity activity) {
        String strBsO5Vo = net.one97.paytm.utils.CPitRVD.eszJ2B0a(activity.getApplicationContext()).bsO5Vo("sso_token=", "", false);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public boolean aXYSYCVY(DeepLinkData deepLinkData) {
        if (deepLinkData.getMDeepLinkUri() != null) {
            return deepLinkData.getMDeepLinkUri().toString().startsWith("uhi") || "phr.abdm.gov.in".equals(deepLinkData.getMDeepLinkUri().getHost());
        }
        return false;
    }

    public void bsO5Vo(Context context) {
        if (this.eszJ2B0a == null) {
            rtsRj();
        }
        this.eszJ2B0a.performBatchRequest(context);
    }

    public void c1pvtY(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public void dUI84(Activity activity) {
        if (this.eszJ2B0a == null) {
            rtsRj();
        }
        this.eszJ2B0a.clearCacheWebViewSpecific(activity);
    }

    public void eImdmIyv(DeepLinkData deepLinkData, String str) {
        if (PaytmPhoenixCommonUtil.osx7Pl0E()) {
            net.one97.paytm.phoenix.analytics.W7Cnq5 w7Cnq5 = new net.one97.paytm.phoenix.analytics.W7Cnq5("MiniApps Deeplink Engine", "MiniApps Deeplink Engine", ContainerType.FULL_SCREEN);
            w7Cnq5.aXYSYCVY("Event Triggered");
            w7Cnq5.eLbhX59K(str);
            if (deepLinkData.getMDeepLinkUrl() != null) {
                w7Cnq5.q1ORKN(deepLinkData.getMDeepLinkUrl());
            }
            if (deepLinkData.getMDeepLinkUri() != null) {
                w7Cnq5.oZ7qYn(deepLinkData.getMDeepLinkUri().toString());
            } else {
                w7Cnq5.oZ7qYn("Deeplink uri is null");
            }
            net.one97.paytm.phoenix.analytics.JQAVH.eszJ2B0a.dUI84(w7Cnq5);
        }
    }

    public boolean eLbhX59K(DeepLinkData deepLinkData) {
        if (deepLinkData.getMDeepLinkUri() != null) {
            return deepLinkData.getMDeepLinkUri().toString().startsWith("paytmmp://mini-app?");
        }
        return false;
    }

    public boolean ivfTYNl(Context context, String str) {
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            return mY3jR.canHandleUrl(str);
        }
        return false;
    }

    public void jAM6dcNA(Context context, String str) {
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.handleUniversalQr(context, str);
        }
    }

    public JmXmcSi mTWLV(Context context, String str, DeepLinkData deepLinkData, PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        if (context == null || str == null) {
            return new JmXmcSi.MY3jR("handleDeeplink failed due to null context or deeplinkData");
        }
        if (this.eszJ2B0a == null) {
            rtsRj();
        }
        if (GTMLoader.pGHyP().mK94T("fr_df", false)) {
            this.eszJ2B0a.launchPhoenixContainerActivity(context, str, phoenixLaunchAnalytics);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        this.eszJ2B0a.handleDeeplink(context, str, rjljd6i(deepLinkData), phoenixLaunchAnalytics);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public void n84TFkA9(String str, String str2, String str3, Bundle bundle, String str4, boolean z10, Context context) {
        net.one97.paytm.utils.Db8eU7XV db8eU7XV = net.one97.paytm.utils.Db8eU7XV.eszJ2B0a;
        db8eU7XV.eszJ2B0a();
        db8eU7XV.qLLw0g(null);
        if (this.eszJ2B0a == null) {
            rtsRj();
        }
        this.eszJ2B0a.loadPage(str, str2, str3, bundle, str4, z10, context);
    }

    public void osx7Pl0E(Activity activity) {
        if (this.eszJ2B0a == null) {
            rtsRj();
        }
        this.eszJ2B0a.clearCache(activity);
    }

    public void oyaOvpOs(Application application) {
        Trace traceOsx7Pl0E = Y.N1vNRFSd.osx7Pl0E("jarvisH5InitTrace");
        if (this.eszJ2B0a == null) {
            rtsRj();
        }
        traceOsx7Pl0E.stop();
    }

    public net.one97.paytm.phoenix.containerBuilder.RFQ3AA8 q1ORKN() {
        if (this.eszJ2B0a == null) {
            rtsRj();
        }
        return this.eszJ2B0a.getPhoenixContainerFactory();
    }

    public JmXmcSi rJCQt16(Context context, DeepLinkData deepLinkData) {
        if (deepLinkData.getMDeepLinkUri() == null) {
            eImdmIyv(deepLinkData, "Deeplink uri is null");
            return new JmXmcSi.MY3jR("Deeplink uri is null for JarvisH5Manager");
        }
        Objects.toString(deepLinkData.getMDeepLinkUri());
        String strZDWsfFRp = PaytmPhoenixCommonUtil.zDWsfFRp(deepLinkData.getMDeepLinkUri());
        if (TextUtils.isEmpty(strZDWsfFRp)) {
            eImdmIyv(deepLinkData, "Aid extracted from deeplink is null");
        }
        JmXmcSi jmXmcSiMTWLV = mTWLV(context, deepLinkData.getMDeepLinkUri().toString(), deepLinkData, PaytmPhoenixCommonUtil.dUI84(strZDWsfFRp, deepLinkData.getMDeepLinkUri().toString()));
        sMxPLer(context, deepLinkData);
        return jmXmcSiMTWLV;
    }

    public String rjljd6i(DeepLinkData deepLinkData) {
        if (deepLinkData == null || deepLinkData.getMBundle() == null || !deepLinkData.getMBundle().containsKey(p497q7.SFMiYa.EXTRA_REFERRER)) {
            return null;
        }
        return deepLinkData.getMBundle().getString(p497q7.SFMiYa.EXTRA_REFERRER);
    }

    public final void rtsRj() {
        new H5CommunicatorImpl();
        this.eszJ2B0a.init(CJRJarvisApplication.getAppContext(), eLbhX59K);
    }

    public void sMxPLer(Context context, DeepLinkData deepLinkData) {
        String strSubstring = "";
        String[] strArrSplit = deepLinkData.getMDeepLinkUri().toString().replace("paytmmp://mini-app?", "").split("&");
        int length = strArrSplit.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArrSplit[i10];
            if (str.startsWith("aId=")) {
                try {
                    strSubstring = str.substring(4);
                    if (strSubstring.charAt(0) == '\"') {
                        strSubstring = strSubstring.substring(1);
                    }
                    if (strSubstring.charAt(strSubstring.length() - 1) != '\"') {
                        break;
                    }
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    break;
                } catch (Exception e10) {
                    String.valueOf(e10);
                }
            }
        }
        HashMap map = new HashMap();
        map.put("flowName", "Deeplink Recognised");
        map.put("categoryId", "MiniApps DeepLink");
        map.put("uri", deepLinkData.getMDeepLinkUri().toString());
        map.put("mid", strSubstring);
        if (p497q7.Lx1jI.ywA25jds(context)) {
            map.put("customMessage", "UserSession_Valid");
        } else {
            map.put("customMessage", "UserSession_Invalid");
        }
        FtzTzIH2.aXYSYCVY(map, context);
    }

    public void uYRSwDm(Context context) {
        if (this.eszJ2B0a == null) {
            rtsRj();
        }
        this.eszJ2B0a.getQRPattersData(context);
    }

    public JmXmcSi yxejkub(Context context, String str, DeepLinkData deepLinkData) {
        return mTWLV(context, str, deepLinkData, PaytmPhoenixCommonUtil.dUI84(PaytmPhoenixCommonUtil.ivfTYNl(str), str));
    }

    public boolean zDWsfFRp(DeepLinkData deepLinkData) {
        HashMap mapIvfTYNl;
        if (deepLinkData.getMDeepLinkUrl() != null) {
            try {
                URI uri = new URI(deepLinkData.getMDeepLinkUrl());
                if (uri.getHost() == null) {
                    return false;
                }
                if ((deepLinkData.getMDeepLinkUrl().startsWith("https") || deepLinkData.getMDeepLinkUrl().startsWith("http")) && (mapIvfTYNl = net.one97.paytm.phoenix.SFMiYa.eszJ2B0a.ivfTYNl()) != null) {
                    return mapIvfTYNl.containsKey(uri.getHost());
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static Bundle zPJpxWz(Context context) {
        Bundle bundle = new Bundle();
        try {
            bundle.putString(PayUtility.DEVICE_NAME, p497q7.LNd998w.oyaOvpOs());
            bundle.putString("appVersion", p497q7.Lx1jI.aNB31q(context));
            bundle.putString("osVersion", String.valueOf(p497q7.Lx1jI.wzitIAJ8()));
            bundle.putString("deviceId", p497q7.LNd998w.yxejkub(context));
            bundle.putString("applicationName", meAnPBps.llhnT);
            bundle.putString("applicationId", "net.one97.paytm");
            return bundle;
        } catch (Exception e10) {
            e10.getMessage();
            return bundle;
        }
    }
}
