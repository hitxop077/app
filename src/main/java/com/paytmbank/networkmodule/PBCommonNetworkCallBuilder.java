package com.paytmbank.networkmodule;

import android.content.Context;
import com.android.volley.Request;
import com.android.volley.RetryPolicy;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBCommonNetworkCallBuilder {
    private Context context;
    private Map<String, String> formDataMap;
    private boolean mCartUrlSigningNeeded;
    private JSONObject mDialogContentJson;
    private String mRequestBodyContentType;
    private RetryPolicy mRetryPolicy;
    private String mVolleyCacheKey;
    private String mid;
    private PBNetworkDataModel model;
    private String path;
    private PBNetworkCommonApiListener pbNetworkCommonApiListener;
    private Request.Priority priority;
    private String requestBody;
    private Map<String, String> requestHeaders;
    private Map<String, String> requestQueryParamsMap;
    private String screenName;
    private boolean shouldDisplayErrorAfterParsing;
    private String sourceVerticalName;
    private String subVertical;
    private int timeOut;
    private PBCommonNetworkCall.MethodType type;
    private String url;
    private PBCommonNetworkCall.UserFacing userFacing;
    private PBCommonNetworkCall.VerticalId verticalId;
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
    private boolean noNetworkCache = false;

    private int getFinalTimeout() {
        int i10 = this.timeOut;
        if (i10 == 0) {
            this.timeOut = 60000;
        } else if (i10 < 2500) {
            this.timeOut = 2500;
        }
        return this.timeOut;
    }

    public PBCommonNetworkCallBuilder appendSimSubscriptionId(boolean z10) {
        this.appendSimSubscriptionId = z10;
        return this;
    }

    public PBCommonNetworkCall build() {
        return new PBCommonNetworkCall(this);
    }

    public Context getContext() {
        return this.context;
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

    public boolean getForceReceiveUiThread() {
        return this.forceReceiveUiThread;
    }

    public Map<String, String> getFormDataMap() {
        return this.formDataMap;
    }

    public String getMid() {
        return this.mid;
    }

    public PBNetworkDataModel getModel() {
        return this.model;
    }

    public String getPath() {
        return this.path;
    }

    public PBNetworkCommonApiListener getPaytmBankCommonApiListener() {
        return this.pbNetworkCommonApiListener;
    }

    public Request.Priority getPriority() {
        return this.priority;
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

    public PBNetworkRetryPolicy getRetryPolicy() {
        RetryPolicy retryPolicy = this.mRetryPolicy;
        if (retryPolicy == null) {
            int finalTimeout = getFinalTimeout();
            this.mRetryPolicy = new PBNetworkRetryPolicy(finalTimeout, finalTimeout, finalTimeout, getFinalRetryCount(), 1.0f);
        } else if (retryPolicy instanceof PBNetworkRetryPolicy) {
            ((PBNetworkRetryPolicy) retryPolicy).getConnectTimeout();
            ((PBNetworkRetryPolicy) this.mRetryPolicy).getWriteTimeout();
            ((PBNetworkRetryPolicy) this.mRetryPolicy).getReadTimeout();
            ((PBNetworkRetryPolicy) this.mRetryPolicy).getCurrentRetryCount();
        }
        return (PBNetworkRetryPolicy) this.mRetryPolicy;
    }

    public String getScreenName() {
        return this.screenName;
    }

    public String getSourceVerticalName() {
        return this.sourceVerticalName;
    }

    public String getSubVertical() {
        return this.subVertical;
    }

    public int getTimeOut() {
        return this.timeOut;
    }

    public PBCommonNetworkCall.MethodType getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public PBCommonNetworkCall.UserFacing getUserFacing() {
        return this.userFacing;
    }

    public PBCommonNetworkCall.VerticalId getVerticalId() {
        return this.verticalId;
    }

    public String getVerticalIdOrName() {
        PBCommonNetworkCall.VerticalId verticalId = this.verticalId;
        String str = this.verticalName;
        if (verticalId != null) {
            return verticalId.toString();
        }
        if (str != null) {
            return str;
        }
        return null;
    }

    public String getVerticalName() {
        return this.verticalName;
    }

    public String getVolleyCacheKey() {
        return this.mVolleyCacheKey;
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

    public boolean ismEnableHeaderCaching() {
        return this.mEnableHeaderCaching;
    }

    public PBCommonNetworkCallBuilder retryAfterRequestSent(boolean z10) {
        this.retryAfterRequestSent = z10;
        return this;
    }

    public PBCommonNetworkCallBuilder retryNonIdempotentRequestWithoutSideEffectsOnTimeout(boolean z10) {
        this.retryOnTimeoutForNonIdempotentRequest = z10;
        return this;
    }

    public PBCommonNetworkCallBuilder setCartUrlSigningNeeded(boolean z10) {
        this.mCartUrlSigningNeeded = z10;
        return this;
    }

    public PBCommonNetworkCallBuilder setContext(Context context) {
        this.context = context;
        return this;
    }

    public PBCommonNetworkCallBuilder setDefaultParamsNeeded(boolean z10) {
        this.isDefaultParamsNeeded = z10;
        return this;
    }

    public PBCommonNetworkCallBuilder setDisplayErrorDialogContent(JSONObject jSONObject) {
        this.mDialogContentJson = jSONObject;
        return this;
    }

    public PBCommonNetworkCallBuilder setForceReceiveUiThread(boolean z10) {
        this.forceReceiveUiThread = z10;
        return this;
    }

    public PBCommonNetworkCallBuilder setFormDataMap(Map<String, String> map) {
        this.formDataMap = map;
        return this;
    }

    public PBCommonNetworkCallBuilder setGzipRequestBody(boolean z10) {
        this.isGzipRequestBody = z10;
        return this;
    }

    public PBCommonNetworkCallBuilder setMid(String str) {
        this.mid = str;
        return this;
    }

    public PBCommonNetworkCallBuilder setModel(PBNetworkDataModel pBNetworkDataModel) {
        this.model = pBNetworkDataModel;
        return this;
    }

    public PBCommonNetworkCallBuilder setNoNetworkCache(Boolean bool) {
        this.noNetworkCache = bool.booleanValue();
        return this;
    }

    public PBCommonNetworkCallBuilder setPath(String str) {
        this.path = str;
        return this;
    }

    public PBCommonNetworkCallBuilder setPaytmBankCommonApiListener(PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        this.pbNetworkCommonApiListener = pBNetworkCommonApiListener;
        return this;
    }

    public PBCommonNetworkCallBuilder setPriority(Request.Priority priority) {
        this.priority = priority;
        return this;
    }

    public PBCommonNetworkCallBuilder setRequestBody(String str) {
        this.requestBody = str;
        return this;
    }

    public PBCommonNetworkCallBuilder setRequestBodyContentType(String str) {
        this.mRequestBodyContentType = str;
        return this;
    }

    public PBCommonNetworkCallBuilder setRequestHeaders(Map<String, String> map) {
        this.requestHeaders = map;
        return this;
    }

    public PBCommonNetworkCallBuilder setRequestQueryParamsMap(Map map) {
        this.requestQueryParamsMap = map;
        return this;
    }

    public PBCommonNetworkCallBuilder setRetryCount(int i10) {
        this.retryCount = i10;
        return this;
    }

    @Deprecated
    public PBCommonNetworkCallBuilder setRetryPolicy(RetryPolicy retryPolicy) {
        this.mRetryPolicy = retryPolicy;
        return this;
    }

    public PBCommonNetworkCallBuilder setReturnInputStream(boolean z10) {
        this.returnInputStream = z10;
        return this;
    }

    public PBCommonNetworkCallBuilder setScreenName(String str) {
        this.screenName = str;
        return this;
    }

    public PBCommonNetworkCallBuilder setShouldAddSiteIdInUrl(boolean z10) {
        this.shouldAddSiteIdInUrl = z10;
        return this;
    }

    public PBCommonNetworkCallBuilder setShouldDisplayErrorAfterParsing(boolean z10) {
        this.shouldDisplayErrorAfterParsing = z10;
        return this;
    }

    public PBCommonNetworkCallBuilder setShouldSkipCache(boolean z10) {
        this.shouldSkipCache = z10;
        return this;
    }

    public PBCommonNetworkCallBuilder setSourceVerticalName(String str) {
        this.sourceVerticalName = str;
        return this;
    }

    public PBCommonNetworkCallBuilder setSubVertical(String str) {
        this.subVertical = str;
        return this;
    }

    public PBCommonNetworkCallBuilder setTimeOut(int i10) {
        this.timeOut = i10;
        return this;
    }

    public PBCommonNetworkCallBuilder setType(PBCommonNetworkCall.MethodType methodType) {
        this.type = methodType;
        return this;
    }

    public PBCommonNetworkCallBuilder setUrl(String str) {
        this.url = str;
        return this;
    }

    public PBCommonNetworkCallBuilder setUserFacing(PBCommonNetworkCall.UserFacing userFacing) {
        this.userFacing = userFacing;
        return this;
    }

    public PBCommonNetworkCallBuilder setVerticalId(PBCommonNetworkCall.VerticalId verticalId) {
        this.verticalId = verticalId;
        return this;
    }

    public PBCommonNetworkCallBuilder setVerticalName(String str) {
        this.verticalName = str;
        return this;
    }

    public PBCommonNetworkCallBuilder setVolleyCacheKey(String str) {
        this.mVolleyCacheKey = str;
        return this;
    }

    public PBCommonNetworkCallBuilder setmEnableHeaderCaching(boolean z10) {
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
}
