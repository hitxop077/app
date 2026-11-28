package net.one97.paytm.sprintSdk;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.platform.PlatformContext_androidKt;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.UjGBKKw;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();
    public static final String aXYSYCVY = Reflection.getOrCreateKotlinClass(HicDZW.class).getSimpleName();

    public final Bundle aXYSYCVY() {
        Bundle bundle = new Bundle();
        bundle.putString("initParams", new Gson().toJson(new Gc.AAnYcst()).toString());
        bundle.putBoolean("showTitleBar", true);
        bundle.putBoolean("setSupportMultipleWindows", false);
        return bundle;
    }

    public final String eLbhX59K(DeepLinkData deepLinkData) {
        if (TextUtils.isEmpty(deepLinkData.getUrlType())) {
            return Intrinsics.areEqual("paytmmp://", deepLinkData.getMDeepLinkUrl()) ? Uri.parse(deepLinkData.getMDeepLinkUrl()).getHost() : "";
        }
        return deepLinkData.getUrlType();
    }

    public final boolean eszJ2B0a(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String strELbhX59K = eLbhX59K(deepLinkData);
        return "sprinth5".equals(strELbhX59K) || "sprint".equals(strELbhX59K);
    }

    public final JSONObject ivfTYNl(String url) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        JSONObject jSONObject = new JSONObject();
        Uri uri = Uri.parse(url);
        for (String str : uri.getQueryParameterNames()) {
            List<String> queryParameters = uri.getQueryParameters(str);
            if (queryParameters.isEmpty()) {
                jSONObject.put(str, JSONObject.NULL);
            } else if (queryParameters.size() == 1) {
                Intrinsics.checkNotNull(queryParameters);
                jSONObject.put(str, CollectionsKt.first((List) queryParameters));
            } else {
                jSONObject.put(str, queryParameters);
            }
        }
        return jSONObject;
    }

    public final net.one97.paytm.deeplink.JmXmcSi zDWsfFRp(Context context, DeepLinkData deepLinkData) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
        if (mDeepLinkUrl == null) {
            mDeepLinkUrl = "";
        }
        String strELbhX59K = eLbhX59K(deepLinkData);
        if (Intrinsics.areEqual(strELbhX59K, "sprint")) {
            if (SprintSDK.INSTANCE.handleDeeplink(PlatformContext_androidKt.toPlatformContext(context), mDeepLinkUrl)) {
                return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
            }
            p724xq.RFQ3AA8.eszJ2B0a.eszJ2B0a("Failed to handle deeplink: " + mDeepLinkUrl);
            return new net.one97.paytm.deeplink.JmXmcSi.MY3jR("Unable to open deeplink " + deepLinkData.getMDeepLinkUrl());
        }
        if (!Intrinsics.areEqual(strELbhX59K, "sprinth5")) {
            return new net.one97.paytm.deeplink.JmXmcSi.MY3jR("Deeplink cant be handled");
        }
        JSONObject jSONObjectIvfTYNl = ivfTYNl(mDeepLinkUrl);
        p724xq.RFQ3AA8 rfq3aa8 = p724xq.RFQ3AA8.eszJ2B0a;
        rfq3aa8.eszJ2B0a("pushWindowJson = " + jSONObjectIvfTYNl);
        String strOptString = jSONObjectIvfTYNl.optString(fhlIYZ.RuABKLFNruKBIUG, "ABC");
        String strOptString2 = jSONObjectIvfTYNl.optString("url", "");
        boolean z10 = Boolean.parseBoolean(jSONObjectIvfTYNl.optString("isTransparent", ""));
        rfq3aa8.eszJ2B0a("aid = " + strOptString + " url = " + strOptString2 + ", isTrans = " + z10 + "  " + context);
        UjGBKKw.qLLw0g().n84TFkA9(CJRCommonNetworkCall.VerticalId.HOME.toString(), strOptString, strOptString2, aXYSYCVY(), null, z10, context);
        return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
    }
}
