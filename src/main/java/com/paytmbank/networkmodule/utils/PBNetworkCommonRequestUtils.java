package com.paytmbank.networkmodule.utils;

import android.content.Context;
import android.os.Build;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.networkmodule.BcXKTU;
import com.paytmbank.networkmodule.Ctz0A;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBNetworkApiUtils;
import com.paytmbank.networkmodule.PBNetworkModuleProvider;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0016\u001a\u00020\b2\u0016\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\b2\u0018\u0010\u0018\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001e\u001a\u00020\b2\u0018\u0010\u001c\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u0017J)\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00132\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\n #*\u0004\u0018\u00010\b0\bH\u0001¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\n #*\u0004\u0018\u00010\b0\bH\u0001¢\u0006\u0004\b'\u0010%J\u0015\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020\b¢\u0006\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b/\u0010.R\u0014\u00100\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00101\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b1\u0010.R\u0014\u00102\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b2\u0010.R\u0014\u00103\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b3\u0010.R\u0014\u00104\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b4\u0010.R\u0014\u00105\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b5\u0010.R\u0014\u00107\u001a\u0002068\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u00109\u001a\u0002068\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u00108R\u0014\u0010:\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010.R\u0014\u0010;\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010.R\u0014\u0010<\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010.R\u0014\u0010=\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010.R\u0014\u0010>\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010.R\u0014\u0010?\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010.R\u0014\u0010@\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b@\u0010.¨\u0006A"}, d2 = {"Lcom/paytmbank/networkmodule/utils/PBNetworkCommonRequestUtils;", "", "<init>", "()V", "Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;", "mApiListener", "Landroid/content/Context;", "mContext", "", "mUrl", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$UserFacing;", "mUserFacing", "mScreenName", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "mResponseModel", "mVerticalId", "Lcom/paytmbank/networkmodule/Ctz0A;", "validate", "(Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;Landroid/content/Context;Ljava/lang/String;Lcom/paytmbank/networkmodule/PBCommonNetworkCall$UserFacing;Ljava/lang/String;Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;Ljava/lang/String;)Lcom/paytmbank/networkmodule/Ctz0A;", "", "headerMap", SFMiYa.WX_CONTENT_TYPE, "getRequestBodyContentType", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "formData", "createFromDataBody", "(Ljava/util/Map;)Ljava/lang/String;", "", "fields", "boundary", "createMultipartFormBody", "url", "context", "getAdditionalHeaders", "(Ljava/lang/String;Landroid/content/Context;)Ljava/util/Map;", "kotlin.jvm.PlatformType", "getDeviceManufacturer$networkmodule_release", "()Ljava/lang/String;", "getDeviceManufacturer", "getDeviceModel$networkmodule_release", "getDeviceModel", ScanNPayPaymentsConstants.BODY, "", "createGzippedBody", "(Ljava/lang/String;)[B", RkpDetection.RKP_TAG, "Ljava/lang/String;", "INVALID_PARAM_LISTENER", "INVALID_PARAM_CONTEXT", "INVALID_PARAM_USER_FACING", "INVALID_PARAM_URL", "INVALID_PARAM_SCREEN_NAME", "INVALID_PARAM_VERTICAL", "INVALID_PARAM_RESPONSE_MODEL", "", "DEFAULT_RETRY_COUNT", "I", "MAX_RETRY_COUNT", "CONTENT_TYPE_HEADER", "CONTENT_LENGTH_HEADER", "INTEGRITY_KEY", "ON_CALL_KEY", "TAMPERED_KEY", "CLONED_KEY", "DEFAULT_CONTENT_TYPE", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBNetworkCommonRequestUtils {
    public static final String CLONED_KEY = "x-clon";
    public static final String CONTENT_LENGTH_HEADER = "Content-Length";
    public static final String CONTENT_TYPE_HEADER = "Content-Type";
    public static final String DEFAULT_CONTENT_TYPE = "application/json; charset=utf-8";
    public static final int DEFAULT_RETRY_COUNT = 1;
    public static final PBNetworkCommonRequestUtils INSTANCE = new PBNetworkCommonRequestUtils();
    public static final String INTEGRITY_KEY = "x-intg";
    public static final String INVALID_PARAM_CONTEXT = "Invalid Params : Context can not be null";
    public static final String INVALID_PARAM_LISTENER = "Invalid Params : No Listener registered for this api call";
    public static final String INVALID_PARAM_RESPONSE_MODEL = "Invalid Params : ResponseModel is null";
    public static final String INVALID_PARAM_SCREEN_NAME = "Invalid Params : ScreenName Param is either null or blank";
    public static final String INVALID_PARAM_URL = "Invalid Params : Url cannot be null";
    public static final String INVALID_PARAM_USER_FACING = "Invalid Params : User Facing Param is null";
    public static final String INVALID_PARAM_VERTICAL = "Invalid Params : VerticalId/VerticalName Param is either null or blank";
    public static final int MAX_RETRY_COUNT = 3;
    public static final String ON_CALL_KEY = "x-call";
    public static final String TAG = "CommonRequestUtils";
    public static final String TAMPERED_KEY = "x-tamp";

    private PBNetworkCommonRequestUtils() {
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
        byte[] gzippedBody = PBNetworkGzipUtils.getGzippedBody(body);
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
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String simRegistryInfo = PBNetworkModule.getProvider().getSimRegistryInfo(context);
        if (!StringsKt.isBlank(simRegistryInfo)) {
            linkedHashMap.put("x-sim-sub-id", simRegistryInfo);
        }
        String api = (String) StringsKt.split$default((CharSequence) url, new String[]{"?"}, false, 0, 6, (Object) null).get(0);
        if (PBNetworkApiUtils.isServerLatencyApisEnabled(api)) {
            linkedHashMap.put("x-get-server-response-time", "true");
        }
        if (BcXKTU.zDWsfFRp()) {
            Intrinsics.checkNotNullParameter(api, "api");
            if (BcXKTU.eszJ2B0a.contains(api)) {
                linkedHashMap.put(CJRNetworkConstants.ENABLE_BOTF_KEY, "true");
            }
        }
        String gaid = PBNetworkModule.getGaid();
        if (gaid != null) {
            linkedHashMap.put("Advertising_ID", gaid);
        }
        String userAgent = PBNetworkModule.getUserAgent();
        if (userAgent != null) {
            linkedHashMap.put("User-Agent", userAgent);
        }
        PBNetworkModuleProvider provider = PBNetworkModule.getProvider();
        if (provider != null) {
            Boolean deviceBindingStatus = provider.getDeviceBindingStatus();
            if (deviceBindingStatus != null) {
                linkedHashMap.put("x-deb-status", String.valueOf(deviceBindingStatus.booleanValue()));
            }
            linkedHashMap.put("x-intg", String.valueOf(provider.getIntegrityLevel(context)));
            linkedHashMap.put("x-call", String.valueOf(provider.isCallActive(context) ? 1 : 0));
            linkedHashMap.put("x-tamp", String.valueOf(provider.getAppTemperVerdict(context) ? 1 : 0));
            linkedHashMap.put("x-clon", String.valueOf(provider.getCloneEnvironmentVerdict(context) ? 1 : 0));
        }
        linkedHashMap.put("x-id", PBNetworkModule.getProvider().getUniqueDeviceId(context));
        linkedHashMap.put("x-mfg", getDeviceManufacturer$networkmodule_release());
        linkedHashMap.put("x-model", getDeviceModel$networkmodule_release());
        return linkedHashMap;
    }

    public final String getDeviceManufacturer$networkmodule_release() {
        return Build.MANUFACTURER;
    }

    public final String getDeviceModel$networkmodule_release() {
        return Build.MODEL;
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

    public final Ctz0A validate(PBNetworkCommonApiListener mApiListener, Context mContext, String mUrl, PBCommonNetworkCall.UserFacing mUserFacing, String mScreenName, PBNetworkDataModel mResponseModel, String mVerticalId) {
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
            return new Ctz0A();
        } catch (IllegalArgumentException e10) {
            e10.getMessage();
            if (Intrinsics.areEqual(e10.getMessage(), "Invalid Params : No Listener registered for this api call")) {
                throw e10;
            }
            return new Ctz0A(e10.getMessage());
        }
    }
}
