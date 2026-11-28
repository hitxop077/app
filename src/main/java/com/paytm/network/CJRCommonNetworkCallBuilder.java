package com.paytm.network;

import android.content.Context;
import com.android.volley.RetryPolicy;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.CJRCommonNetworkUtils;
import com.paytm.network.utils.CommonRequestUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CJRCommonNetworkCallBuilder {
    private ApiRequestPriority apiPriority;
    private Context context;
    private Map<String, File> fileMap;
    private String flowName;
    private Map<String, String> formDataMap;
    private boolean mCartUrlSigningNeeded;
    private JSONObject mDialogContentJson;
    private String mRequestBodyContentType;
    private RetryPolicy mRetryPolicy;
    private String mVolleyCacheKey;
    private String mid;
    private IJRPaytmDataModel model;
    private String path;
    private PaytmCommonApiListener paytmCommonApiListener;
    private ApiRequestPriority priority;
    private String requestBody;
    private Map<String, String> requestHeaders;
    private Map<String, String> requestQueryParamsMap;
    private String screenName;
    private boolean shouldDisplayErrorAfterParsing;
    private String sourceVerticalName;
    private String subVertical;
    private int timeOut;
    private CJRCommonNetworkCall.MethodType type;
    private String url;
    private CJRCommonNetworkCall.UserFacing userFacing;
    private CJRCommonNetworkCall.VerticalId verticalId;
    private String verticalName;
    private boolean isGzipRequestBody = false;
    private boolean isDefaultParamsNeeded = true;
    private boolean shouldSkipCache = true;
    private boolean retryAfterRequestSent = true;
    private boolean shouldAddSiteIdInUrl = true;
    private int retryCount = 1;
    private boolean forceReceiveUiThread = true;
    private boolean mEnableHeaderCaching = true;
    private boolean appendSimSubscriptionId = false;
    private boolean returnInputStream = false;
    private boolean retryOnTimeoutForNonIdempotentRequest = false;
    private boolean allowNoNetwork = false;
    private boolean enableRetryCount = false;
    private boolean noNetworkCache = false;
    private boolean sendIntegrityToken = false;
    private boolean sendDeviceFingerprint = false;
    private boolean extraLoggingEnabled = false;
    private boolean enableIpv6 = false;
    private boolean enableOkhttp = false;
    private boolean enableNetworkSwitch = false;
    private boolean sendApt = false;
    private boolean sendZrt = false;
    private String nonce = null;
    private boolean e2eEncryption = false;
    private boolean enableSigner = false;
    private String[] signerHeaders = null;
    private JSONObject networkCallJsonObject = null;
    private String networkCallJsonObjectString = "";

    private void createNetworkRequestBuilderFromJson() {
        String strD3penA;
        CJRCommonNetworkCall.VerticalId verticalIdFromValue;
        String str = this.networkCallJsonObjectString;
        if (str != null && !MY3jR.eszJ2B0a(str)) {
            try {
                this.networkCallJsonObject = new JSONObject(this.networkCallJsonObjectString);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        JSONObject jSONObject = this.networkCallJsonObject;
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("url");
        if (!MY3jR.eszJ2B0a(strOptString)) {
            setUrl(strOptString);
        }
        String strOptString2 = this.networkCallJsonObject.optString("method");
        if (!MY3jR.eszJ2B0a(strOptString2)) {
            setType(CJRCommonNetworkCall.MethodType.valueOf(strOptString2.toUpperCase()));
        }
        if (this.networkCallJsonObject.optBoolean("user_facing")) {
            setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING);
        } else {
            setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT);
        }
        String strOptString3 = this.networkCallJsonObject.optString("screen_name");
        if (!MY3jR.eszJ2B0a(strOptString3)) {
            setScreenName(strOptString3);
        }
        String strOptString4 = this.networkCallJsonObject.optString("vertical_id");
        if (!MY3jR.eszJ2B0a(strOptString4) && (verticalIdFromValue = CJRCommonNetworkCall.VerticalId.fromValue(strOptString4)) != null) {
            setVerticalId(verticalIdFromValue);
        }
        Object objOpt = this.networkCallJsonObject.opt("data");
        if (objOpt != null) {
            setRequestBody(objOpt.toString());
        }
        int iOptInt = this.networkCallJsonObject.optInt("timeout", IntCompanionObject.MAX_VALUE);
        if (iOptInt != Integer.MAX_VALUE) {
            setTimeOut(iOptInt);
        }
        int iOptInt2 = this.networkCallJsonObject.optInt("retry_count", IntCompanionObject.MAX_VALUE);
        if (iOptInt2 != Integer.MAX_VALUE) {
            setRetryCount(iOptInt2);
        }
        JSONObject jSONObjectOptJSONObject = this.networkCallJsonObject.optJSONObject("headers");
        if (jSONObjectOptJSONObject != null) {
            HashMap<String, String> headersFromJsonObject = CommonRequestUtils.INSTANCE.getHeadersFromJsonObject(jSONObjectOptJSONObject);
            Map<String, String> map = this.requestHeaders;
            if (map != null) {
                map.putAll(headersFromJsonObject);
            } else {
                this.requestHeaders = headersFromJsonObject;
            }
        }
        String strOptString5 = this.networkCallJsonObject.optString("sso_key");
        if (!MY3jR.eszJ2B0a(strOptString5) && (strD3penA = p497q7.LNd998w.d3penA(this.context)) != null) {
            if (this.requestHeaders == null) {
                this.requestHeaders = new HashMap();
            }
            this.requestHeaders.put(strOptString5, strD3penA);
        }
        setDefaultParamsNeeded(this.networkCallJsonObject.optBoolean("setDefaultParamsNeeded", this.isDefaultParamsNeeded));
    }

    private int getFinalTimeout() {
        int i10 = this.timeOut;
        if (i10 == 0) {
            this.timeOut = 60000;
        } else if (i10 < 2500) {
            this.timeOut = 2500;
        }
        return this.timeOut;
    }

    public CJRCommonNetworkCallBuilder addJsonNetworkCallData(JSONObject jSONObject) {
        this.networkCallJsonObject = jSONObject;
        return this;
    }

    public CJRCommonNetworkCallBuilder allowNoNetwork(boolean z10) {
        this.allowNoNetwork = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder appendSimSubscriptionId(boolean z10) {
        this.appendSimSubscriptionId = z10;
        return this;
    }

    public CJRCommonNetworkCall build() {
        createNetworkRequestBuilderFromJson();
        return new CJRCommonNetworkCall(this);
    }

    public CJRCommonNetworkCallBuilder enableExtraLogging() {
        this.extraLoggingEnabled = true;
        return this;
    }

    public CJRCommonNetworkCallBuilder enableIpv6(boolean z10) {
        this.enableIpv6 = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder enableNetworkSwitch(boolean z10) {
        this.enableNetworkSwitch = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder enableOkhttp(boolean z10) {
        this.enableOkhttp = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder enableRetryCount(boolean z10) {
        this.enableRetryCount = z10;
        return this;
    }

    public ApiRequestPriority getApiPriority() {
        return this.apiPriority;
    }

    public Context getContext() {
        return this.context;
    }

    public Map<String, File> getFileMap() {
        return this.fileMap;
    }

    public int getFinalRetryCount() {
        int i10 = this.retryCount;
        if (i10 < 0) {
            this.retryCount = 1;
        } else if (i10 > 3) {
            this.retryCount = 3;
        }
        return this.retryCount;
    }

    public String getFlowName() {
        return this.flowName;
    }

    public boolean getForceReceiveUiThread() {
        return this.forceReceiveUiThread;
    }

    public Map<String, String> getFormDataMap() {
        return this.formDataMap;
    }

    public String getMid() {
        return this.mid;
    }

    public IJRPaytmDataModel getModel() {
        return this.model;
    }

    public String getNonce() {
        return this.nonce;
    }

    public String getPath() {
        return this.path;
    }

    public PaytmCommonApiListener getPaytmCommonApiListener() {
        return this.paytmCommonApiListener;
    }

    public String getRequestBody() {
        return this.requestBody;
    }

    public String getRequestBodyContentType() {
        return this.mRequestBodyContentType;
    }

    public Map<String, String> getRequestHeaders() {
        return this.requestHeaders;
    }

    public Map<String, String> getRequestQueryParamsMap() {
        return this.requestQueryParamsMap;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public NetworkRetryPolicy getRetryPolicy() {
        RetryPolicy retryPolicy = this.mRetryPolicy;
        if (retryPolicy == null) {
            int finalTimeout = getFinalTimeout();
            this.mRetryPolicy = new NetworkRetryPolicy(finalTimeout, finalTimeout, finalTimeout, getFinalRetryCount(), 1.0f);
        } else if (retryPolicy instanceof NetworkRetryPolicy) {
            ((NetworkRetryPolicy) this.mRetryPolicy).getConnectTimeout();
            ((NetworkRetryPolicy) this.mRetryPolicy).getWriteTimeout();
            ((NetworkRetryPolicy) this.mRetryPolicy).getReadTimeout();
            ((NetworkRetryPolicy) this.mRetryPolicy).getCurrentRetryCount();
        }
        return (NetworkRetryPolicy) this.mRetryPolicy;
    }

    public String getScreenName() {
        return this.screenName;
    }

    public String[] getSignerHeaders() {
        return this.signerHeaders;
    }

    public String getSourceVerticalName() {
        return getFlowName();
    }

    public String getSubVertical() {
        return this.subVertical;
    }

    public int getTimeOut() {
        return this.timeOut;
    }

    public CJRCommonNetworkCall.MethodType getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public CJRCommonNetworkCall.UserFacing getUserFacing() {
        return this.userFacing;
    }

    public CJRCommonNetworkCall.VerticalId getVerticalId() {
        return this.verticalId;
    }

    public String getVerticalIdOrName() {
        return CJRCommonNetworkUtils.getVerticalId(this.verticalId, this.verticalName);
    }

    public String getVerticalName() {
        return this.verticalName;
    }

    public String getVolleyCacheKey() {
        return this.mVolleyCacheKey;
    }

    public boolean isAllowNoNetwork() {
        return this.allowNoNetwork;
    }

    public boolean isAppendSimSubscriptionId() {
        return this.appendSimSubscriptionId;
    }

    public boolean isCartUrlSigningNeeded() {
        return this.mCartUrlSigningNeeded;
    }

    public boolean isDefaultParamsNeeded() {
        return this.isDefaultParamsNeeded;
    }

    public boolean isE2EEncryption() {
        return this.e2eEncryption;
    }

    public boolean isEnableIpv6() {
        return this.enableIpv6;
    }

    public boolean isEnableNetworkSwitch() {
        return this.enableNetworkSwitch;
    }

    public boolean isEnableOkhttp() {
        return this.enableOkhttp;
    }

    public boolean isEnableRetryCount() {
        return this.enableRetryCount;
    }

    public boolean isEnableSigner() {
        return this.enableSigner;
    }

    public boolean isExtraLoggingEnabled() {
        return this.extraLoggingEnabled;
    }

    public boolean isGzipRequestBody() {
        return this.isGzipRequestBody;
    }

    public boolean isNoNetworkCache() {
        return this.noNetworkCache;
    }

    public boolean isRetryAfterRequestSent() {
        return this.retryAfterRequestSent;
    }

    public boolean isRetryNonIdempotentRequestWithoutSideEffectsOnTimeout() {
        return this.retryOnTimeoutForNonIdempotentRequest;
    }

    public boolean isReturnInputStream() {
        return this.returnInputStream;
    }

    public boolean isSendApt() {
        return this.sendApt;
    }

    public boolean isSendDeviceFingerprint() {
        return this.sendDeviceFingerprint;
    }

    public boolean isSendIntegrityToken() {
        return this.sendIntegrityToken;
    }

    public boolean isSendZrt() {
        return this.sendZrt;
    }

    public boolean ismEnableHeaderCaching() {
        return this.mEnableHeaderCaching;
    }

    public CJRCommonNetworkCallBuilder retryAfterRequestSent(boolean z10) {
        this.retryAfterRequestSent = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder retryNonIdempotentRequestWithoutSideEffectsOnTimeout(boolean z10) {
        this.retryOnTimeoutForNonIdempotentRequest = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setApiRequestPriority(ApiRequestPriority apiRequestPriority) {
        this.apiPriority = apiRequestPriority;
        return this;
    }

    public CJRCommonNetworkCallBuilder setCartUrlSigningNeeded(boolean z10) {
        this.mCartUrlSigningNeeded = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setContext(Context context) {
        this.context = context;
        return this;
    }

    public CJRCommonNetworkCallBuilder setDefaultParamsNeeded(boolean z10) {
        this.isDefaultParamsNeeded = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setDisplayErrorDialogContent(JSONObject jSONObject) {
        this.mDialogContentJson = jSONObject;
        return this;
    }

    public CJRCommonNetworkCallBuilder setE2EEncryption(boolean z10) {
        this.e2eEncryption = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setEnableSigner(boolean z10) {
        this.enableSigner = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setFileMap(Map<String, File> map) {
        this.fileMap = map;
        return this;
    }

    public CJRCommonNetworkCallBuilder setFlowName(String str) {
        this.flowName = str;
        return this;
    }

    public CJRCommonNetworkCallBuilder setForceReceiveUiThread(boolean z10) {
        this.forceReceiveUiThread = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setFormDataMap(Map<String, String> map) {
        this.formDataMap = map;
        return this;
    }

    public CJRCommonNetworkCallBuilder setGzipRequestBody(boolean z10) {
        this.isGzipRequestBody = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setMid(String str) {
        this.mid = str;
        return this;
    }

    public CJRCommonNetworkCallBuilder setModel(IJRPaytmDataModel iJRPaytmDataModel) {
        this.model = iJRPaytmDataModel;
        return this;
    }

    public CJRCommonNetworkCallBuilder setNoNetworkCache(Boolean bool) {
        this.noNetworkCache = bool.booleanValue();
        return this;
    }

    public CJRCommonNetworkCallBuilder setNonce(String str) {
        this.nonce = str;
        return this;
    }

    public CJRCommonNetworkCallBuilder setPath(String str) {
        this.path = str;
        return this;
    }

    public CJRCommonNetworkCallBuilder setPaytmCommonApiListener(PaytmCommonApiListener paytmCommonApiListener) {
        this.paytmCommonApiListener = paytmCommonApiListener;
        return this;
    }

    @Deprecated
    public CJRCommonNetworkCallBuilder setPriority(ApiRequestPriority apiRequestPriority) {
        this.priority = apiRequestPriority;
        return this;
    }

    public CJRCommonNetworkCallBuilder setRequestBody(String str) {
        this.requestBody = str;
        return this;
    }

    public CJRCommonNetworkCallBuilder setRequestBodyContentType(String str) {
        this.mRequestBodyContentType = str;
        return this;
    }

    public CJRCommonNetworkCallBuilder setRequestHeaders(Map<String, String> map) {
        this.requestHeaders = map;
        return this;
    }

    public CJRCommonNetworkCallBuilder setRequestQueryParamsMap(Map map) {
        this.requestQueryParamsMap = map;
        return this;
    }

    public CJRCommonNetworkCallBuilder setRetryCount(int i10) {
        this.retryCount = i10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setRetryPolicy(RetryPolicy retryPolicy) {
        this.mRetryPolicy = retryPolicy;
        return this;
    }

    public CJRCommonNetworkCallBuilder setReturnInputStream(boolean z10) {
        this.returnInputStream = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setScreenName(String str) {
        this.screenName = str;
        return this;
    }

    public CJRCommonNetworkCallBuilder setSendApt(boolean z10) {
        this.sendApt = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setSendDeviceFingerprint(boolean z10) {
        this.sendDeviceFingerprint = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setSendIntegrityToken(boolean z10) {
        this.sendIntegrityToken = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setSendZrt(boolean z10) {
        this.sendZrt = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setShouldAddSiteIdInUrl(boolean z10) {
        this.shouldAddSiteIdInUrl = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setShouldDisplayErrorAfterParsing(boolean z10) {
        this.shouldDisplayErrorAfterParsing = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setShouldSkipCache(boolean z10) {
        this.shouldSkipCache = z10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setSignerHeaders(String[] strArr) {
        this.signerHeaders = strArr;
        return this;
    }

    public CJRCommonNetworkCallBuilder setSourceVerticalName(String str) {
        setFlowName(str);
        return this;
    }

    public CJRCommonNetworkCallBuilder setSubVertical(String str) {
        this.subVertical = str;
        return this;
    }

    public CJRCommonNetworkCallBuilder setTimeOut(int i10) {
        this.timeOut = i10;
        return this;
    }

    public CJRCommonNetworkCallBuilder setType(CJRCommonNetworkCall.MethodType methodType) {
        this.type = methodType;
        return this;
    }

    public CJRCommonNetworkCallBuilder setUrl(String str) {
        this.url = str;
        return this;
    }

    public CJRCommonNetworkCallBuilder setUserFacing(CJRCommonNetworkCall.UserFacing userFacing) {
        this.userFacing = userFacing;
        return this;
    }

    public CJRCommonNetworkCallBuilder setVerticalId(CJRCommonNetworkCall.VerticalId verticalId) {
        this.verticalId = verticalId;
        return this;
    }

    public CJRCommonNetworkCallBuilder setVerticalName(String str) {
        this.verticalName = str;
        return this;
    }

    public CJRCommonNetworkCallBuilder setVolleyCacheKey(String str) {
        this.mVolleyCacheKey = str;
        return this;
    }

    public CJRCommonNetworkCallBuilder setmEnableHeaderCaching(boolean z10) {
        this.mEnableHeaderCaching = z10;
        return this;
    }

    public boolean shouldAddSiteIdInUrl() {
        return this.shouldAddSiteIdInUrl;
    }

    public boolean shouldDisplayErrorAfterParsing() {
        return this.shouldDisplayErrorAfterParsing;
    }

    public boolean shouldSkipCache() {
        return this.shouldSkipCache;
    }

    public CJRCommonNetworkCallBuilder addJsonNetworkCallData(String str) {
        this.networkCallJsonObjectString = str;
        return this;
    }
}
