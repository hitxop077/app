package net.one97.paytm.deeplink;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.google.gson.Gson;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.net.URISyntaxException;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public final boolean aXYSYCVY(DeepLinkData deepLinkData, String str) {
        return (str == null || (deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null) == null || !Intrinsics.areEqual(str, p497q7.SFMiYa.URL_TYPE_CITY_BUS)) ? false : true;
    }

    public final String eLbhX59K(Uri uri, String str) {
        String strSubstringAfter$default = null;
        if (uri != null) {
            try {
                String query = uri.getQuery();
                if (query != null) {
                    strSubstringAfter$default = StringsKt.substringAfter$default(query, str, (String) null, 2, (Object) null);
                }
            } catch (URISyntaxException unused) {
            }
        }
        return String.valueOf(strSubstringAfter$default);
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return aXYSYCVY(deepLinkData, deepLinkData.getMUrlType());
    }

    public final JmXmcSi zDWsfFRp(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Bundle bundle = new Bundle();
        bundle.putString("environment", p480pl.MY3jR.eLbhX59K());
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        bundle.putString("defaultParams", mY3jR.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        String strELbhX59K = eLbhX59K(deepLinkData.getMDeepLinkUri(), p497q7.SFMiYa.DEEPLINK_URL_PREFIX);
        net.one97.paytm.recharge.XbU7b xbU7b = new net.one97.paytm.recharge.XbU7b();
        String strAXYSYCVY = mY3jR.aXYSYCVY();
        if (strELbhX59K == null || strELbhX59K.length() == 0 || Intrinsics.areEqual(strELbhX59K, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
            UjGBKKw.qLLw0g().n84TFkA9("CityBus", mY3jR.eLbhX59K(), strAXYSYCVY, bundle, new Gson().toJson(xbU7b), false, context);
        } else {
            Iterator it2 = ArrayIteratorKt.iterator(net.one97.paytm.recharge.LNd998w.eszJ2B0a);
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (!StringsKt.isBlank(strELbhX59K)) {
                    Intrinsics.checkNotNull(str);
                    if (p454op.AAnYcst.aXYSYCVY(strELbhX59K, str)) {
                        strELbhX59K = StringsKt.replace$default(strELbhX59K, str, strAXYSYCVY, false, 4, (Object) null);
                        break;
                    }
                }
            }
            xbU7b.setUrl(strELbhX59K);
            xbU7b.setParam(eLbhX59K(deepLinkData.getMDeepLinkUri(), PMConstants.PARAM));
            xbU7b.setId(eLbhX59K(deepLinkData.getMDeepLinkUri(), "id"));
            UjGBKKw ujGBKKwQLLw0g = UjGBKKw.qLLw0g();
            String strELbhX59K2 = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K.eLbhX59K();
            if (strELbhX59K != null) {
                strAXYSYCVY = strELbhX59K;
            }
            ujGBKKwQLLw0g.n84TFkA9("CityBus", strELbhX59K2, strAXYSYCVY, bundle, new Gson().toJson(xbU7b), false, context);
        }
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }
}
