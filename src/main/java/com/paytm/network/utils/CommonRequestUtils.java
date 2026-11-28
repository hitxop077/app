package com.paytm.network.utils;

import android.content.Context;
import android.os.Build;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.NetworkApiUtils;
import com.paytm.network.NetworkModuleProvider;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.ValidRequestModel;
import com.paytm.utility.permission.VVpVRy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;
import p497q7.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010\u0005J(\u0010%\u001a\u00020\u00052\u0016\u0010&\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050'2\b\u0010(\u001a\u0004\u0018\u00010\u0005J \u0010)\u001a\u00020\u00052\u0018\u0010*\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010+J(\u0010,\u001a\u00020\u00052\u0018\u0010-\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010+2\u0006\u0010.\u001a\u00020\u0005J\"\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050'2\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u001dJ\u0017\u00102\u001a\n 3*\u0004\u0018\u00010\u00050\u0005H\u0001¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\n 3*\u0004\u0018\u00010\u00050\u0005H\u0001¢\u0006\u0004\b7\u00105J\u000e\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0005J\u000e\u00108\u001a\u0002092\u0006\u0010;\u001a\u000209J\u0006\u0010<\u001a\u00020=J*\u0010>\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050?j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`@2\u0006\u0010A\u001a\u00020BJ\u0017\u0010C\u001a\u0004\u0018\u00010\u000f2\u0006\u00101\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010DR\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0017¨\u0006E"}, d2 = {"Lcom/paytm/network/utils/CommonRequestUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "INVALID_PARAM_LISTENER", "INVALID_PARAM_CONTEXT", "INVALID_PARAM_USER_FACING", "INVALID_PARAM_URL", "INVALID_PARAM_URL_POST_PROCESSED", "INVALID_PARAM_SCREEN_NAME", "INVALID_PARAM_VERTICAL", "INVALID_PARAM_RESPONSE_MODEL", "DEFAULT_RETRY_COUNT", "", "MAX_RETRY_COUNT", "CONTENT_TYPE_HEADER", "CONTENT_LENGTH_HEADER", "CACHE_CONTROL_HEADER", "FILE_DOWNLOAD_DIRECTORY", "DEFAULT_CONTENT_TYPE", "installSource", "Ljava/lang/Integer;", "validate", "Lcom/paytm/network/model/ValidRequestModel;", "mApiListener", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "mContext", "Landroid/content/Context;", "mUrl", "mUserFacing", "Lcom/paytm/network/CJRCommonNetworkCall$UserFacing;", "mScreenName", "mResponseModel", "Lcom/paytm/network/model/IJRPaytmDataModel;", "mVerticalId", "getRequestBodyContentType", "headerMap", "", SFMiYa.WX_CONTENT_TYPE, "createFromDataBody", "formData", "", "createMultipartFormBody", "fields", "boundary", "getAdditionalHeaders", "url", "context", "getDeviceManufacturer", "kotlin.jvm.PlatformType", "getDeviceManufacturer$networkmodule_release", "()Ljava/lang/String;", "getDeviceModel", "getDeviceModel$networkmodule_release", "createGzippedBody", "", ScanNPayPaymentsConstants.BODY, "bodyBytes", "shouldInterceptRequest", "", "getHeadersFromJsonObject", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "jsonHeaders", "Lorg/json/JSONObject;", "getInstallSourceValue", "(Landroid/content/Context;)Ljava/lang/Integer;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommonRequestUtils {
    public static final String CACHE_CONTROL_HEADER = "Cache-Control";
    public static final String CONTENT_LENGTH_HEADER = "Content-Length";
    public static final String CONTENT_TYPE_HEADER = "Content-Type";
    public static final String DEFAULT_CONTENT_TYPE = "application/json; charset=utf-8";
    public static final int DEFAULT_RETRY_COUNT = 1;
    public static final String FILE_DOWNLOAD_DIRECTORY = "cronet_downloads";
    public static final CommonRequestUtils INSTANCE = new CommonRequestUtils();
    public static final String INVALID_PARAM_CONTEXT = "Invalid Params : Context can not be null";
    public static final String INVALID_PARAM_LISTENER = "Invalid Params : No Listener registered for this api call";
    public static final String INVALID_PARAM_RESPONSE_MODEL = "Invalid Params : ResponseModel is null";
    public static final String INVALID_PARAM_SCREEN_NAME = "Invalid Params : ScreenName Param is either null or blank";
    public static final String INVALID_PARAM_URL = "Invalid Params : Url cannot be null";
    public static final String INVALID_PARAM_URL_POST_PROCESSED = "Invalid Params : Url cannot be null/invalid after post processing";
    public static final String INVALID_PARAM_USER_FACING = "Invalid Params : User Facing Param is null";
    public static final String INVALID_PARAM_VERTICAL = "Invalid Params : VerticalId/VerticalName Param is either null or blank";
    public static final int MAX_RETRY_COUNT = 3;
    public static final String TAG = "CommonRequestUtils";
    private static Integer installSource;

    private CommonRequestUtils() {
    }

    private final Integer getInstallSourceValue(Context context) {
        if (installSource == null) {
            installSource = Integer.valueOf(p497q7.MY3jR.eszJ2B0a.aXYSYCVY(context));
        }
        return installSource;
    }

    public final String createFromDataBody(Map<String, String> formData) {
        StringBuilder sb2 = new StringBuilder();
        if (formData != null) {
            for (Map.Entry<String, String> entry : formData.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && !StringsKt.isBlank(key) && value != null && !StringsKt.isBlank(value)) {
                    if (!StringsKt.isBlank(sb2)) {
                        sb2.append("&");
                    }
                    sb2.append(key);
                    sb2.append(SFMiYa.EQUAL_TO);
                    sb2.append(value);
                }
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final byte[] createGzippedBody(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        byte[] gzippedBody = GzipUtils.getGzippedBody(body);
        if (gzippedBody != null) {
            return gzippedBody;
        }
        byte[] bytes = body.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public final String createMultipartFormBody(Map<String, String> fields, String boundary) {
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        StringBuilder sb2 = new StringBuilder();
        if (fields != null) {
            for (Map.Entry<String, String> entry : fields.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && !StringsKt.isBlank(key) && value != null && !StringsKt.isBlank(value)) {
                    sb2.append("--" + boundary + "\r\n");
                    sb2.append("Content-Disposition: form-data; name=\"" + key + "\"\r\n\r\n");
                    sb2.append(value);
                    sb2.append("\r\n");
                }
            }
        }
        sb2.append("--" + boundary + "--\r\n");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final Map<String, String> getAdditionalHeaders(String url, Context context) {
        String first;
        String second;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strOsx7Pl0E = XR9Xco.eszJ2B0a.osx7Pl0E(context);
        if (!StringsKt.isBlank(strOsx7Pl0E)) {
            linkedHashMap.put("x-sim-sub-id", strOsx7Pl0E);
        }
        String str = (String) StringsKt.split$default((CharSequence) url, new String[]{"?"}, false, 0, 6, (Object) null).get(0);
        if (NetworkApiUtils.isServerLatencyApisEnabled(str)) {
            linkedHashMap.put("x-get-server-response-time", "true");
        }
        BrotliUtils brotliUtils = BrotliUtils.INSTANCE;
        if (brotliUtils.isBrotliEnabledForClient() && brotliUtils.isBrotliEnabledForApi(str)) {
            linkedHashMap.put(CJRNetworkConstants.ENABLE_BOTF_KEY, "true");
        }
        String gaid = NetworkModule.getGaid();
        if (gaid != null) {
            linkedHashMap.put("Advertising_ID", gaid);
        }
        if (NetworkModule.getProvider() != null && !StringsKt.equals(NetworkModule.getNetworkStackUsed(), CJRNetworkConstants.KEY_CRONET_STACK, true)) {
            NetworkModule.setNetworkStackUsed(CJRNetworkConstants.KEY_CRONET_STACK);
            NetworkModule.getProvider().resetUserAgent();
        }
        String userAgent = NetworkModule.getUserAgent();
        if (userAgent != null) {
            linkedHashMap.put("User-Agent", userAgent);
        }
        NetworkModuleProvider provider = NetworkModule.getProvider();
        if (provider != null) {
            Boolean deviceBindingStatus = provider.getDeviceBindingStatus();
            if (deviceBindingStatus != null) {
                linkedHashMap.put("x-deb-status", String.valueOf(deviceBindingStatus.booleanValue()));
            }
            linkedHashMap.put("x-intg", String.valueOf(provider.getIntegrityLevel(context)));
            linkedHashMap.put("x-call", String.valueOf(provider.isCallActive(context) ? 1 : 0));
            linkedHashMap.put("x-tamp", String.valueOf(provider.getAppTemperVerdict(context) ? 1 : 0));
            linkedHashMap.put("x-clon", String.valueOf(provider.getCloneEnvironmentVerdict(context) ? 1 : 0));
            linkedHashMap.put(CJRNetworkConstants.INTEGRITY_SOURCE_KEY, String.valueOf(provider.getIntegritySource(context)));
            Pair<String, String> location = provider.getLocation(context);
            String str2 = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
            if (location == null || (first = location.getFirst()) == null) {
                first = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
            }
            if (location != null && (second = location.getSecond()) != null) {
                str2 = second;
            }
            linkedHashMap.put(CJRNetworkConstants.LOCATION_KEY, first + "," + str2);
            linkedHashMap.put(CJRNetworkConstants.STORE_INSTALL_KEY, String.valueOf(INSTANCE.getInstallSourceValue(context)));
        }
        boolean z10 = VVpVRy.eLbhX59K(context, "android.permission.ACCESS_LOCATION") || VVpVRy.eLbhX59K(context, "android.permission.ACCESS_COARSE_LOCATION") || VVpVRy.eLbhX59K(context, "android.permission.ACCESS_FINE_LOCATION");
        linkedHashMap.put(CJRNetworkConstants.LOCATION_INTEGRITY_KEY, z10 + "," + p497q7.LNd998w.eImdmIyv(context) + "," + p497q7.LNd998w.jdF33N(context));
        String strZ3luKc = p497q7.LNd998w.z3luKc(context);
        if (strZ3luKc == null) {
            strZ3luKc = "UNKNOWN";
        }
        linkedHashMap.put(CJRNetworkConstants.NETWORK_TYPE_KEY, strZ3luKc);
        linkedHashMap.put("x-id", p497q7.LNd998w.rrOpSI(context));
        linkedHashMap.put("x-mfg", getDeviceManufacturer$networkmodule_release());
        linkedHashMap.put("x-model", getDeviceModel$networkmodule_release());
        CommonUtils commonUtils = CommonUtils.INSTANCE;
        if (commonUtils.isDeviceOnVpn(context)) {
            linkedHashMap.put(CJRNetworkConstants.VPN_TRANSPORT_KEY, String.valueOf(commonUtils.isDeviceOnVpn(context)));
        }
        return linkedHashMap;
    }

    public final String getDeviceManufacturer$networkmodule_release() {
        return Build.MANUFACTURER;
    }

    public final String getDeviceModel$networkmodule_release() {
        return Build.MODEL;
    }

    public final HashMap<String, String> getHeadersFromJsonObject(JSONObject jsonHeaders) {
        Intrinsics.checkNotNullParameter(jsonHeaders, "jsonHeaders");
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jsonHeaders.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jsonHeaders.optString(next);
            if (next != null && !StringsKt.isBlank(next) && strOptString != null && !StringsKt.isBlank(strOptString)) {
                map.put(next, strOptString);
            }
        }
        return map;
    }

    public final String getRequestBodyContentType(Map<String, String> headerMap, String contentType) {
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        for (Map.Entry<String, String> entry : headerMap.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null && !StringsKt.isBlank(key) && value != null && !StringsKt.isBlank(value) && StringsKt.equals(key, "Content-Type", true)) {
                headerMap.remove(key);
                return value.toString();
            }
        }
        return (contentType == null || StringsKt.isBlank(contentType)) ? "application/json; charset=utf-8" : contentType;
    }

    public final boolean shouldInterceptRequest() {
        if (NetworkModule.isResponseIntercepted().booleanValue()) {
            return NetworkModule.isDebug() || NetworkModule.isLaunchJenkiBuild();
        }
        return false;
    }

    public final ValidRequestModel validate(PaytmCommonApiListener mApiListener, Context mContext, String mUrl, CJRCommonNetworkCall.UserFacing mUserFacing, String mScreenName, IJRPaytmDataModel mResponseModel, String mVerticalId) {
        try {
            if (mApiListener == null) {
                throw new IllegalArgumentException("Invalid Params : No Listener registered for this api call");
            }
            if (mContext == null) {
                throw new IllegalArgumentException("Invalid Params : Context can not be null");
            }
            if (mUrl == null || StringsKt.isBlank(mUrl)) {
                throw new IllegalArgumentException("Invalid Params : Url cannot be null");
            }
            if (mUserFacing == null) {
                throw new IllegalArgumentException("Invalid Params : User Facing Param is null");
            }
            if (mScreenName == null || StringsKt.isBlank(mScreenName)) {
                throw new IllegalArgumentException("Invalid Params : ScreenName Param is either null or blank");
            }
            if (mResponseModel == null) {
                throw new IllegalArgumentException("Invalid Params : ResponseModel is null");
            }
            if (mVerticalId == null || StringsKt.isBlank(mVerticalId)) {
                throw new IllegalArgumentException("Invalid Params : VerticalId/VerticalName Param is either null or blank");
            }
            return new ValidRequestModel(true, null, 2, 0 == true ? 1 : 0);
        } catch (IllegalArgumentException e10) {
            e10.getMessage();
            if (Intrinsics.areEqual(e10.getMessage(), "Invalid Params : No Listener registered for this api call")) {
                throw e10;
            }
            return new ValidRequestModel(false, e10.getMessage());
        }
    }

    public final byte[] createGzippedBody(byte[] bodyBytes) {
        Intrinsics.checkNotNullParameter(bodyBytes, "bodyBytes");
        byte[] gzippedBody = GzipUtils.getGzippedBody(bodyBytes);
        return gzippedBody != null ? gzippedBody : new byte[0];
    }
}
