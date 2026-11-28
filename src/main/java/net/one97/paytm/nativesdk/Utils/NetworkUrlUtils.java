package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\nH\u0007J\b\u0010\f\u001a\u00020\nH\u0007J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u001c\u0010\u0012\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007J\u001c\u0010\u0014\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0005H\u0007J(\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001bH\u0007J&\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 H\u0007J\u001c\u0010!\u001a\u00020\u001d2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 H\u0007J\u0012\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0007J\u0012\u0010%\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/NetworkUrlUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "TAG_CLIENT", "TAG_LATITUDE", "TAG_LONGITUDE", "getNecessaryHeadersParams", "Lorg/json/JSONObject;", "getNecessaryHeadersParamsWithSSO", "getNecessaryHeaderParamsWIthAccess", "isNetworkAvailable", "", "context", "Landroid/content/Context;", "getNetworkType", "addAuthDefaultParams", "mainUrl", "addAuthDefaultParamsWebViewUrl", "appendSimSubscriptionID", "authParams", "getNativeSdkDefaultParams", "params", "addParams", "url", "", "setSSOTokenHeader", "", "key", "headers", "", "setLangCodeHeader", "generateUrlForSavedInstruments", SDKConstants.KEY_BANK_CODE, "setRefIdInQueryParam", "getThreeDSDetails", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkUrlUtils {
    public static final int $stable = 0;
    public static final NetworkUrlUtils INSTANCE = new NetworkUrlUtils();
    private static final String TAG = "NetworkUrlUtils";
    private static final String TAG_CLIENT = "client";
    private static final String TAG_LATITUDE = "lat";
    private static final String TAG_LONGITUDE = "long";

    private NetworkUrlUtils() {
    }

    @JvmStatic
    public static final String addAuthDefaultParams(Context context, String mainUrl) {
        if (context == null) {
            return mainUrl == null ? "" : mainUrl;
        }
        String nativeSdkDefaultParams = getNativeSdkDefaultParams(context, "?");
        if (!TextUtils.isEmpty(mainUrl)) {
            Intrinsics.checkNotNull(mainUrl);
            if (StringsKt.contains$default((CharSequence) mainUrl, (CharSequence) "?", false, 2, (Object) null)) {
                String strSubstring = nativeSdkDefaultParams.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                nativeSdkDefaultParams = "&" + strSubstring;
            }
        }
        if (mainUrl == null) {
            mainUrl = "";
        }
        return mainUrl + nativeSdkDefaultParams;
    }

    @JvmStatic
    public static final String addAuthDefaultParamsWebViewUrl(Context context, String mainUrl) {
        if (context == null) {
            return mainUrl == null ? "" : mainUrl;
        }
        String strELbhX59K = p497q7.Bv3FS.eLbhX59K(context, false);
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getDefaultParams(...)");
        String nativeSdkDefaultParams = getNativeSdkDefaultParams(context, strELbhX59K);
        if (!TextUtils.isEmpty(mainUrl)) {
            Intrinsics.checkNotNull(mainUrl);
            if (StringsKt.contains$default((CharSequence) mainUrl, (CharSequence) "?", false, 2, (Object) null)) {
                String strSubstring = nativeSdkDefaultParams.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                nativeSdkDefaultParams = "&" + strSubstring;
            }
        }
        if (DirectPaymentBL.getInstance().isWalletChecked()) {
            nativeSdkDefaultParams = INSTANCE.appendSimSubscriptionID(context, nativeSdkDefaultParams);
        }
        if (mainUrl == null) {
            mainUrl = "";
        }
        return mainUrl + nativeSdkDefaultParams;
    }

    @JvmStatic
    public static final String addParams(String url, Map<String, String> params) {
        if (TextUtils.isEmpty(url)) {
            return "";
        }
        if (params == null) {
            Intrinsics.checkNotNull(url);
            return url;
        }
        StringBuilder sb2 = new StringBuilder(url);
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (StringsKt.contains$default((CharSequence) sb2, (CharSequence) "?", false, 2, (Object) null)) {
                sb2.append("&");
                sb2.append(key);
                sb2.append(p497q7.SFMiYa.EQUAL_TO);
                sb2.append(value);
            } else {
                sb2.append("?");
                sb2.append(key);
                sb2.append(p497q7.SFMiYa.EQUAL_TO);
                sb2.append(value);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String appendSimSubscriptionID(Context context, String authParams) {
        StringBuilder sb2 = new StringBuilder(authParams);
        String SIM_SUBSCRIPTION_ID = SDKConstants.SIM_SUBSCRIPTION_ID;
        Intrinsics.checkNotNullExpressionValue(SIM_SUBSCRIPTION_ID, "SIM_SUBSCRIPTION_ID");
        if (!StringsKt.contains$default((CharSequence) authParams, (CharSequence) SIM_SUBSCRIPTION_ID, false, 2, (Object) null) && DirectPaymentBL.getInstance().isWalletChecked()) {
            if (sb2.length() > 1) {
                sb2.append("&");
                sb2.append(SDKConstants.SIM_SUBSCRIPTION_ID);
                sb2.append(p497q7.SFMiYa.EQUAL_TO);
                sb2.append(DeviceInfoUtils.getSimRegisterInfo(context));
            } else {
                sb2.append(SDKConstants.SIM_SUBSCRIPTION_ID);
                sb2.append(p497q7.SFMiYa.EQUAL_TO);
                sb2.append(DeviceInfoUtils.getSimRegisterInfo(context));
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final String generateUrlForSavedInstruments(String bankCode) {
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if ((cjPayMethodResponse != null ? cjPayMethodResponse.getBody() : null) == null || TextUtils.isEmpty(cjPayMethodResponse.getBody().getIconBaseUrl())) {
            return "";
        }
        return cjPayMethodResponse.getBody().getIconBaseUrl() + bankCode + ".png";
    }

    @JvmStatic
    public static final String getNativeSdkDefaultParams(Context context, String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb2 = new StringBuilder(params);
        if (!StringsKt.contains$default((CharSequence) params, (CharSequence) "client", false, 2, (Object) null)) {
            String str = SDKUtility.mClient;
            if (str == null) {
                str = "androidapp";
            }
            if (sb2.length() > 1) {
                sb2.append("&");
                sb2.append("client");
                sb2.append(p497q7.SFMiYa.EQUAL_TO);
                sb2.append(str);
            } else {
                sb2.append("client");
                sb2.append(p497q7.SFMiYa.EQUAL_TO);
                sb2.append(str);
            }
        }
        if (!StringsKt.contains$default((CharSequence) params, (CharSequence) "lat", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) params, (CharSequence) "long", false, 2, (Object) null)) {
            String strH50zL1N = p497q7.Lx1jI.h50zL1N(context);
            String strSxIF4R1 = p497q7.Lx1jI.sxIF4R1(context);
            if (TextUtils.isEmpty(strH50zL1N) && TextUtils.isEmpty(strSxIF4R1)) {
                if (sb2.length() > 1) {
                    sb2.append("&");
                    sb2.append("lat");
                    sb2.append("=0.0&");
                    sb2.append("long");
                    sb2.append("=0.0");
                } else {
                    sb2.append("lat");
                    sb2.append("=0.0&");
                    sb2.append("long");
                    sb2.append("=0.0");
                }
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final JSONObject getNecessaryHeaderParamsWIthAccess() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("requestTimestamp", String.valueOf(System.currentTimeMillis()));
            jSONObject.put("channelId", "WAP");
            jSONObject.put(SDKConstants.VERSION, "1.0");
            jSONObject.put(SDKConstants.TOKEN_TYPE, SDKConstants.ACCESS);
            jSONObject.put("token", MerchantBL.getMerchantInstance().getAccessToken());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @JvmStatic
    public static final JSONObject getNecessaryHeadersParams() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("requestTimestamp", String.valueOf(System.currentTimeMillis()));
            jSONObject.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            jSONObject.put("channelId", "WAP");
            jSONObject.put(SDKConstants.VERSION, "1.0");
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @JvmStatic
    public static final JSONObject getNecessaryHeadersParamsWithSSO() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("requestTimestamp", String.valueOf(System.currentTimeMillis()));
            jSONObject.put("channelId", "WAP");
            jSONObject.put(SDKConstants.VERSION, "1.0");
            jSONObject.put("tokenType", SDKConstants.SSO);
            jSONObject.put("token", MerchantBL.getMerchantInstance().getSsoToken());
            return jSONObject;
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            LogUtility.d(TAG, message);
            return jSONObject;
        }
    }

    @JvmStatic
    public static final String getNetworkType(Context context) {
        Object systemService;
        NetworkInfo activeNetworkInfo;
        if (context != null) {
            try {
                systemService = context.getSystemService("connectivity");
            } catch (Exception e10) {
                LogUtility.printStackTrace(TAG, e10);
                return null;
            }
        } else {
            systemService = null;
        }
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 1) {
                return "WIFI";
            }
            if (activeNetworkInfo.getType() == 0) {
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return "2G";
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return "3G";
                    case 13:
                        return "4G";
                    default:
                        return null;
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final JSONObject getThreeDSDetails(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ipAddress", p497q7.LNd998w.c1pvtY(context));
            jSONObject.put(SDKConstants.HTTP_BROWSER_TIME_DIFFERENCE, String.valueOf(new Date().getTimezoneOffset()));
            return jSONObject;
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return jSONObject;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    @JvmStatic
    public static final boolean isNetworkAvailable(Context context) {
        boolean z10;
        if (context != null) {
            try {
                Object systemService = context.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null) {
                            z10 = activeNetworkInfo.isConnected();
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                return false;
            }
        }
        if (!z10) {
            HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, SDKConstants.HE_NO_NETWORK, SDKConstants.EventType.LocalLog);
        }
        return z10;
    }

    @JvmStatic
    public static final void setLangCodeHeader(Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        String langCode = DirectPaymentBL.getInstance().getLangCode();
        if (TextUtils.isEmpty(langCode)) {
            return;
        }
        headers.put(SDKConstants.ACCEPT_LANGUAGE, langCode);
    }

    @JvmStatic
    public static final String setRefIdInQueryParam(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            return url;
        }
        return url + "&referenceId=" + MerchantBL.getMerchantInstance().getRefId();
    }

    @JvmStatic
    public static final void setSSOTokenHeader(String key, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        String ssoToken = MerchantBL.getMerchantInstance().getSsoToken();
        if (ssoToken == null || key == null) {
            return;
        }
        headers.put(key, ssoToken);
    }
}
