package com.paytm.network.download;

import com.paytm.network.CJRCommonNetworkCall;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010.\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010/\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\u000e\u00100\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\tJ\u001a\u00101\u001a\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rJ\u001a\u00102\u001a\u00020\u00002\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rJ\u000e\u00103\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u00104\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u001bJ\u0010\u00107\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\tJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001bJ\u000e\u00108\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"J\u000e\u00109\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u001bJ\b\u0010;\u001a\u00020<H\u0007J\b\u0010=\u001a\u00020>H\u0002R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR:\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R:\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0004\u001a\u0004\u0018\u00010\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\"\u0010 \u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\fR\"\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0004\u001a\u0004\u0018\u00010\"@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\"\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u0004\u001a\u0004\u0018\u00010&@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\"\u0010*\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\fR\u001e\u0010,\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001d¨\u0006@"}, d2 = {"Lcom/paytm/network/download/FileDownloadRequestBuilder;", "", "<init>", "()V", "value", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "getVerticalId", "()Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "", "url", "getUrl", "()Ljava/lang/String;", "", "requestQueryParamsMap", "getRequestQueryParamsMap", "()Ljava/util/Map;", "requestHeaders", "getRequestHeaders", "Lcom/paytm/network/download/FileDownloadResponseListener;", "responseListener", "getResponseListener", "()Lcom/paytm/network/download/FileDownloadResponseListener;", "Lcom/paytm/network/download/FileDownloadProgressListener;", "progressListener", "getProgressListener", "()Lcom/paytm/network/download/FileDownloadProgressListener;", "", "isDefaultParamsNeeded", "()Z", "appendSimSubscriptionId", "getAppendSimSubscriptionId", "screenName", "getScreenName", "Lcom/paytm/network/download/FileDownloadRetry;", "retryPolicy", "getRetryPolicy", "()Lcom/paytm/network/download/FileDownloadRetry;", "Lnet/one97/paytm/eventflux/EventType;", "eventFluxEventType", "getEventFluxEventType", "()Lnet/one97/paytm/eventflux/EventType;", "cacheKey", "getCacheKey", "forceDownload", "getForceDownload", "setVerticalId", "setUrl", "setCacheKey", "setRequestQueryParamsMap", "setRequestHeaders", "setProgressListener", "setPostDownloadListener", "setDefaultParamsNeeded", "defaultParamsNeeded", "setScreenName", "setRetryPolicy", "setEventFluxEventType", "setForceDownload", "build", "Lcom/paytm/network/download/FileDownloadRequest;", "verifyRequest", "", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileDownloadRequestBuilder {
    private static final String TAG = "FileDownloadRequestBuilder";
    private boolean appendSimSubscriptionId;
    private String cacheKey;
    private EventType eventFluxEventType;
    private boolean forceDownload;
    private boolean isDefaultParamsNeeded = true;
    private FileDownloadProgressListener progressListener;
    private Map<String, String> requestHeaders;
    private Map<String, String> requestQueryParamsMap;
    private FileDownloadResponseListener responseListener;
    private FileDownloadRetry retryPolicy;
    private String screenName;
    private String url;
    private CJRCommonNetworkCall.VerticalId verticalId;

    private final void verifyRequest() throws IllegalArgumentException {
        if (this.verticalId == null) {
            throw new IllegalArgumentException("Invalid Params : VerticalId/VerticalName Param is either null or blank");
        }
        String str = this.screenName;
        if (str == null || StringsKt.isBlank(str)) {
            throw new IllegalArgumentException("Invalid Params : ScreenName Param is either null or blank");
        }
        String str2 = this.url;
        if (str2 == null || StringsKt.isBlank(str2)) {
            throw new IllegalArgumentException("Invalid Params : Url cannot be null");
        }
        if (this.responseListener == null) {
            throw new IllegalArgumentException("Invalid Params : No Listener registered for this api call");
        }
    }

    public final FileDownloadRequestBuilder appendSimSubscriptionId(boolean appendSimSubscriptionId) {
        this.appendSimSubscriptionId = appendSimSubscriptionId;
        return this;
    }

    public final FileDownloadRequest build() throws IllegalArgumentException {
        verifyRequest();
        CJRCommonNetworkCall.VerticalId verticalId = this.verticalId;
        Intrinsics.checkNotNull(verticalId);
        String strValueOf = String.valueOf(this.screenName);
        String str = this.url;
        Intrinsics.checkNotNull(str);
        String str2 = this.cacheKey;
        Map<String, String> map = this.requestHeaders;
        PostDownloadAction.SaveToPath saveToPath = new PostDownloadAction.SaveToPath(StorageType.PRIVATE);
        FileDownloadResponseListener fileDownloadResponseListener = this.responseListener;
        Intrinsics.checkNotNull(fileDownloadResponseListener);
        FileDownloadProgressListener fileDownloadProgressListener = this.progressListener;
        FileDownloadRetry fileDownloadRetry = this.retryPolicy;
        if (fileDownloadRetry == null) {
            fileDownloadRetry = new FileDownloadRetry(0, 0, 0, 0, 0.0f, 31, null);
        }
        return new FileDownloadRequest(verticalId, strValueOf, str, str2, map, saveToPath, fileDownloadResponseListener, fileDownloadProgressListener, fileDownloadRetry, this.forceDownload, this.eventFluxEventType, this.requestQueryParamsMap, this.isDefaultParamsNeeded, this.appendSimSubscriptionId, null, null, null, 114688, null);
    }

    public final boolean getAppendSimSubscriptionId() {
        return this.appendSimSubscriptionId;
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final EventType getEventFluxEventType() {
        return this.eventFluxEventType;
    }

    public final boolean getForceDownload() {
        return this.forceDownload;
    }

    public final FileDownloadProgressListener getProgressListener() {
        return this.progressListener;
    }

    public final Map<String, String> getRequestHeaders() {
        return this.requestHeaders;
    }

    public final Map<String, String> getRequestQueryParamsMap() {
        return this.requestQueryParamsMap;
    }

    public final FileDownloadResponseListener getResponseListener() {
        return this.responseListener;
    }

    public final FileDownloadRetry getRetryPolicy() {
        return this.retryPolicy;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final String getUrl() {
        return this.url;
    }

    public final CJRCommonNetworkCall.VerticalId getVerticalId() {
        return this.verticalId;
    }

    /* JADX INFO: renamed from: isDefaultParamsNeeded, reason: from getter */
    public final boolean getIsDefaultParamsNeeded() {
        return this.isDefaultParamsNeeded;
    }

    public final FileDownloadRequestBuilder setDefaultParamsNeeded(boolean defaultParamsNeeded) {
        this.isDefaultParamsNeeded = defaultParamsNeeded;
        return this;
    }

    public final FileDownloadRequestBuilder setEventFluxEventType(EventType eventFluxEventType) {
        Intrinsics.checkNotNullParameter(eventFluxEventType, "eventFluxEventType");
        this.eventFluxEventType = eventFluxEventType;
        return this;
    }

    public final FileDownloadRequestBuilder setForceDownload(boolean forceDownload) {
        this.forceDownload = forceDownload;
        return this;
    }

    public final FileDownloadRequestBuilder setPostDownloadListener(FileDownloadResponseListener responseListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        this.responseListener = responseListener;
        return this;
    }

    public final FileDownloadRequestBuilder setProgressListener(FileDownloadProgressListener progressListener) {
        Intrinsics.checkNotNullParameter(progressListener, "progressListener");
        this.progressListener = progressListener;
        return this;
    }

    public final FileDownloadRequestBuilder setRequestHeaders(Map<String, String> requestHeaders) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        this.requestHeaders = requestHeaders;
        return this;
    }

    public final FileDownloadRequestBuilder setRequestQueryParamsMap(Map<String, String> requestQueryParamsMap) {
        Intrinsics.checkNotNullParameter(requestQueryParamsMap, "requestQueryParamsMap");
        this.requestQueryParamsMap = requestQueryParamsMap;
        return this;
    }

    public final FileDownloadRequestBuilder setRetryPolicy(FileDownloadRetry retryPolicy) {
        Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
        this.retryPolicy = retryPolicy;
        return this;
    }

    public final FileDownloadRequestBuilder setScreenName(String screenName) {
        this.screenName = screenName;
        return this;
    }

    public final FileDownloadRequestBuilder setUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        return this;
    }

    public final FileDownloadRequestBuilder setVerticalId(CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.verticalId = verticalId;
        return this;
    }

    public final FileDownloadRequestBuilder setCacheKey(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, gVZkz.AYbpvUzgJqdFBJ);
        this.cacheKey = cacheKey;
        return this;
    }
}
