package net.one97.paytm.searchv2.utils;

import android.content.Context;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.UrlUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final CJRCommonNetworkCallBuilder aXYSYCVY(Context context) {
        CJRCommonNetworkCallBuilder screenName = new CJRCommonNetworkCallBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.MALL).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setScreenName(Ac.RFQ3AA8.GTM_KEY_SCREEN_SEARCH_SCREEN);
        Intrinsics.checkNotNullExpressionValue(screenName, "setScreenName(...)");
        return screenName;
    }

    public final String dUI84(String str, Context context, String str2, String str3) {
        String str4;
        if (str.length() <= 0) {
            String strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "digital_voice_search");
            if (strOZ7qYn == null || strOZ7qYn.length() == 0) {
                str = "https://digital-search.paytm.com/digital-search/v1/voice-search";
            } else {
                str = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "digital_voice_search");
                Intrinsics.checkNotNull(str);
            }
        }
        String str5 = "";
        if (str2.length() == 0) {
            str4 = "";
        } else {
            str4 = "?userQuery=" + str2;
        }
        if (str3.length() != 0 && !str3.equals("-1")) {
            str5 = "&verticalId=" + str3;
        }
        return str + str4 + str5;
    }

    public final CJRCommonNetworkCall eLbhX59K(Context context, PaytmCommonApiListener apiListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiListener, "apiListener");
        String strZDWsfFRp = zDWsfFRp(context);
        SFUtils sFUtils = SFUtils.INSTANCE;
        String strValidateAndModifyUrlForHttp3$default = SFUtils.validateAndModifyUrlForHttp3$default(sFUtils, strZDWsfFRp, null, null, null, 14, null);
        HashMap map = new HashMap();
        String strGOqrBax = p497q7.LNd998w.gOqrBax(context);
        String sSOToken = SFArtifact.getInstance().getCommunicationListener().getSSOToken(context);
        if (sFUtils.isStoreFrontUrl(strValidateAndModifyUrlForHttp3$default)) {
            if (!TextUtils.isEmpty(strGOqrBax) && p497q7.LNd998w.iQPti(context)) {
                map.put("user_id", strGOqrBax);
            }
            if (!TextUtils.isEmpty(sSOToken)) {
                map.put("sso_token", sSOToken);
            }
        }
        map.put("Content-Type", "application/json");
        return aXYSYCVY(context).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strValidateAndModifyUrlForHttp3$default).setRequestHeaders(map).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setModel(new Nd.LNd998w()).setPaytmCommonApiListener(apiListener).build();
    }

    public final CJRCommonNetworkCall eszJ2B0a(Context context, String url, String userQuery, String verticalId, PaytmCommonApiListener apiListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(userQuery, "userQuery");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(apiListener, "apiListener");
        String strIvfTYNl = ivfTYNl(context, url, userQuery, verticalId);
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        boolean z10 = false;
        if (mY3jRAXYSYCVY != null && mY3jRAXYSYCVY.isDarkThemeEnabled(context)) {
            z10 = true;
        }
        String strAppendDarkThemeInUrl = UrlUtils.appendDarkThemeInUrl(strIvfTYNl, null, z10);
        SFUtils sFUtils = SFUtils.INSTANCE;
        Intrinsics.checkNotNull(strAppendDarkThemeInUrl);
        String strValidateAndModifyUrlForHttp3 = sFUtils.validateAndModifyUrlForHttp3(strAppendDarkThemeInUrl, "digital-search.paytm.com", "api.paytm.com/search", "search");
        HashMap map = new HashMap();
        String strGOqrBax = p497q7.LNd998w.gOqrBax(context);
        if (!TextUtils.isEmpty(strGOqrBax) && p497q7.LNd998w.iQPti(context)) {
            map.put("user_id", strGOqrBax);
        }
        return aXYSYCVY(context).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strValidateAndModifyUrlForHttp3).setRequestHeaders(map).setModel(new net.one97.paytm.searchv2.model.LNd998w()).setPaytmCommonApiListener(apiListener).build();
    }

    public final String ivfTYNl(Context context, String str, String str2, String str3) {
        String str4;
        if (str.length() > 0) {
            return str;
        }
        String strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "digital_search_v3");
        String strOZ7qYn2 = (strOZ7qYn == null || strOZ7qYn.length() == 0) ? "https://digital-search.paytm.com/digital-search/v1/search?v3=true" : p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "digital_search_v3");
        String str5 = "";
        if (str2.length() == 0) {
            str4 = "";
        } else {
            str4 = "&userQuery=" + str2;
        }
        if (str3.length() != 0 && !str3.equals("-1")) {
            str5 = "&verticalId=" + str3;
        }
        return strOZ7qYn2 + str4 + str5;
    }

    public final CJRCommonNetworkCall osx7Pl0E(Context context, String url, String userQuery, String verticalId, PaytmCommonApiListener apiListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(userQuery, "userQuery");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(apiListener, "apiListener");
        String strValidateAndModifyUrlForHttp3 = SFUtils.INSTANCE.validateAndModifyUrlForHttp3(dUI84(url, context, userQuery, verticalId), "digital-search.paytm.com", "api.paytm.com/search", "search");
        HashMap map = new HashMap();
        String strGOqrBax = p497q7.LNd998w.gOqrBax(context);
        if (!TextUtils.isEmpty(strGOqrBax) && p497q7.LNd998w.iQPti(context)) {
            map.put("user_id", strGOqrBax);
        }
        return aXYSYCVY(context).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strValidateAndModifyUrlForHttp3).setTimeOut(5000).setModel(new net.one97.paytm.searchv2.model.LNd998w()).setRequestHeaders(map).setPaytmCommonApiListener(apiListener).build();
    }

    public final String zDWsfFRp(Context context) {
        String strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "digital_voice_search_no_result");
        if (strOZ7qYn == null || strOZ7qYn.length() == 0) {
            return "https://storefront.paytm.com/v2/h/home-voice-search-no-result";
        }
        String strOZ7qYn2 = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "digital_voice_search_no_result");
        Intrinsics.checkNotNull(strOZ7qYn2);
        return strOZ7qYn2;
    }
}
