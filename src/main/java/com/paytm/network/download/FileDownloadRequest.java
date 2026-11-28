package com.paytm.network.download;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.download.domain.model.FileDownloadTrackerEntity;
import com.paytm.network.download.utils.CacheDataValidationType;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÃ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tHÆ\u0003J\t\u0010J\u001a\u00020\u000bHÆ\u0003J\t\u0010K\u001a\u00020\rHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010M\u001a\u00020\u0011HÆ\u0003J\t\u0010N\u001a\u00020\u0013HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u0017\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tHÆ\u0003J\t\u0010Q\u001a\u00020\u0013HÆ\u0003J\t\u0010R\u001a\u00020\u0013HÆ\u0003J\u000e\u0010S\u001a\u00020\u001aHÀ\u0003¢\u0006\u0002\bTJ\u0010\u0010U\u001a\u0004\u0018\u00010\u001cHÀ\u0003¢\u0006\u0002\bVJ\u000e\u0010W\u001a\u00020\u001eHÀ\u0003¢\u0006\u0002\bXJ×\u0001\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001eHÆ\u0001J\u0013\u0010Z\u001a\u00020\u00132\b\u0010[\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\\\u001a\u00020]HÖ\u0001J\t\u0010^\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u001f\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b7\u0010(R\u0011\u0010\u0017\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u00102R\u0011\u0010\u0018\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b8\u00102R\u001a\u0010\u0019\u001a\u00020\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010\u001d\u001a\u00020\u001eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006_"}, d2 = {"Lcom/paytm/network/download/FileDownloadRequest;", "", "mVerticalId", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "screenName", "", "finalUrl", "cacheKey", "mRequestHeaders", "", "postDownloadAction", "Lcom/paytm/network/download/PostDownloadAction;", "responseListener", "Lcom/paytm/network/download/FileDownloadResponseListener;", "progressListener", "Lcom/paytm/network/download/FileDownloadProgressListener;", "networkRetryPolicy", "Lcom/paytm/network/download/FileDownloadRetry;", "forceDownload", "", "eventFluxEventType", "Lnet/one97/paytm/eventflux/EventType;", "requestQueryParamsMap", "isDefaultParamsNeeded", "appendSimSubscriptionId", "downloadReason", "Lcom/paytm/network/download/utils/CacheDataValidationType;", "fileDownloadEntity", "Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "engine", "Lcom/paytm/network/download/DownloadEngine;", "<init>", "(Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/paytm/network/download/PostDownloadAction;Lcom/paytm/network/download/FileDownloadResponseListener;Lcom/paytm/network/download/FileDownloadProgressListener;Lcom/paytm/network/download/FileDownloadRetry;ZLnet/one97/paytm/eventflux/EventType;Ljava/util/Map;ZZLcom/paytm/network/download/utils/CacheDataValidationType;Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;Lcom/paytm/network/download/DownloadEngine;)V", "getMVerticalId", "()Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "getScreenName", "()Ljava/lang/String;", "getFinalUrl", "getCacheKey", "getMRequestHeaders", "()Ljava/util/Map;", "getPostDownloadAction", "()Lcom/paytm/network/download/PostDownloadAction;", "getResponseListener", "()Lcom/paytm/network/download/FileDownloadResponseListener;", "getProgressListener", "()Lcom/paytm/network/download/FileDownloadProgressListener;", "getNetworkRetryPolicy", "()Lcom/paytm/network/download/FileDownloadRetry;", "getForceDownload", "()Z", "setForceDownload", "(Z)V", "getEventFluxEventType", "()Lnet/one97/paytm/eventflux/EventType;", "getRequestQueryParamsMap", "getAppendSimSubscriptionId", "getDownloadReason$networkmodule_release", "()Lcom/paytm/network/download/utils/CacheDataValidationType;", "setDownloadReason$networkmodule_release", "(Lcom/paytm/network/download/utils/CacheDataValidationType;)V", "getFileDownloadEntity$networkmodule_release", "()Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "setFileDownloadEntity$networkmodule_release", "(Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;)V", "getEngine$networkmodule_release", "()Lcom/paytm/network/download/DownloadEngine;", "setEngine$networkmodule_release", "(Lcom/paytm/network/download/DownloadEngine;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component15$networkmodule_release", "component16", "component16$networkmodule_release", "component17", "component17$networkmodule_release", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FileDownloadRequest {
    private final boolean appendSimSubscriptionId;
    private final String cacheKey;
    private CacheDataValidationType downloadReason;
    private DownloadEngine engine;
    private final EventType eventFluxEventType;
    private FileDownloadTrackerEntity fileDownloadEntity;
    private final String finalUrl;
    private boolean forceDownload;
    private final boolean isDefaultParamsNeeded;
    private final Map<String, String> mRequestHeaders;
    private final CJRCommonNetworkCall.VerticalId mVerticalId;
    private final FileDownloadRetry networkRetryPolicy;
    private final PostDownloadAction postDownloadAction;
    private final FileDownloadProgressListener progressListener;
    private final Map<String, String> requestQueryParamsMap;
    private final FileDownloadResponseListener responseListener;
    private final String screenName;

    public FileDownloadRequest(CJRCommonNetworkCall.VerticalId mVerticalId, String screenName, String finalUrl, String str, Map<String, String> map, PostDownloadAction postDownloadAction, FileDownloadResponseListener responseListener, FileDownloadProgressListener fileDownloadProgressListener, FileDownloadRetry networkRetryPolicy, boolean z10, EventType eventType, Map<String, String> map2, boolean z11, boolean z12, CacheDataValidationType downloadReason, FileDownloadTrackerEntity fileDownloadTrackerEntity, DownloadEngine engine) {
        Intrinsics.checkNotNullParameter(mVerticalId, "mVerticalId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(finalUrl, "finalUrl");
        Intrinsics.checkNotNullParameter(postDownloadAction, "postDownloadAction");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(networkRetryPolicy, "networkRetryPolicy");
        Intrinsics.checkNotNullParameter(downloadReason, "downloadReason");
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.mVerticalId = mVerticalId;
        this.screenName = screenName;
        this.finalUrl = finalUrl;
        this.cacheKey = str;
        this.mRequestHeaders = map;
        this.postDownloadAction = postDownloadAction;
        this.responseListener = responseListener;
        this.progressListener = fileDownloadProgressListener;
        this.networkRetryPolicy = networkRetryPolicy;
        this.forceDownload = z10;
        this.eventFluxEventType = eventType;
        this.requestQueryParamsMap = map2;
        this.isDefaultParamsNeeded = z11;
        this.appendSimSubscriptionId = z12;
        this.downloadReason = downloadReason;
        this.fileDownloadEntity = fileDownloadTrackerEntity;
        this.engine = engine;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FileDownloadRequest copy$default(FileDownloadRequest fileDownloadRequest, CJRCommonNetworkCall.VerticalId verticalId, String str, String str2, String str3, Map map, PostDownloadAction postDownloadAction, FileDownloadResponseListener fileDownloadResponseListener, FileDownloadProgressListener fileDownloadProgressListener, FileDownloadRetry fileDownloadRetry, boolean z10, EventType eventType, Map map2, boolean z11, boolean z12, CacheDataValidationType cacheDataValidationType, FileDownloadTrackerEntity fileDownloadTrackerEntity, DownloadEngine downloadEngine, int i10, Object obj) {
        DownloadEngine downloadEngine2;
        FileDownloadTrackerEntity fileDownloadTrackerEntity2;
        CJRCommonNetworkCall.VerticalId verticalId2 = (i10 & 1) != 0 ? fileDownloadRequest.mVerticalId : verticalId;
        String str4 = (i10 & 2) != 0 ? fileDownloadRequest.screenName : str;
        String str5 = (i10 & 4) != 0 ? fileDownloadRequest.finalUrl : str2;
        String str6 = (i10 & 8) != 0 ? fileDownloadRequest.cacheKey : str3;
        Map map3 = (i10 & 16) != 0 ? fileDownloadRequest.mRequestHeaders : map;
        PostDownloadAction postDownloadAction2 = (i10 & 32) != 0 ? fileDownloadRequest.postDownloadAction : postDownloadAction;
        FileDownloadResponseListener fileDownloadResponseListener2 = (i10 & 64) != 0 ? fileDownloadRequest.responseListener : fileDownloadResponseListener;
        FileDownloadProgressListener fileDownloadProgressListener2 = (i10 & 128) != 0 ? fileDownloadRequest.progressListener : fileDownloadProgressListener;
        FileDownloadRetry fileDownloadRetry2 = (i10 & 256) != 0 ? fileDownloadRequest.networkRetryPolicy : fileDownloadRetry;
        boolean z13 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? fileDownloadRequest.forceDownload : z10;
        EventType eventType2 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? fileDownloadRequest.eventFluxEventType : eventType;
        Map map4 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? fileDownloadRequest.requestQueryParamsMap : map2;
        boolean z14 = (i10 & 4096) != 0 ? fileDownloadRequest.isDefaultParamsNeeded : z11;
        boolean z15 = (i10 & 8192) != 0 ? fileDownloadRequest.appendSimSubscriptionId : z12;
        CJRCommonNetworkCall.VerticalId verticalId3 = verticalId2;
        CacheDataValidationType cacheDataValidationType2 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? fileDownloadRequest.downloadReason : cacheDataValidationType;
        FileDownloadTrackerEntity fileDownloadTrackerEntity3 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? fileDownloadRequest.fileDownloadEntity : fileDownloadTrackerEntity;
        if ((i10 & 65536) != 0) {
            fileDownloadTrackerEntity2 = fileDownloadTrackerEntity3;
            downloadEngine2 = fileDownloadRequest.engine;
        } else {
            downloadEngine2 = downloadEngine;
            fileDownloadTrackerEntity2 = fileDownloadTrackerEntity3;
        }
        return fileDownloadRequest.copy(verticalId3, str4, str5, str6, map3, postDownloadAction2, fileDownloadResponseListener2, fileDownloadProgressListener2, fileDownloadRetry2, z13, eventType2, map4, z14, z15, cacheDataValidationType2, fileDownloadTrackerEntity2, downloadEngine2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CJRCommonNetworkCall.VerticalId getMVerticalId() {
        return this.mVerticalId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getForceDownload() {
        return this.forceDownload;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final EventType getEventFluxEventType() {
        return this.eventFluxEventType;
    }

    public final Map<String, String> component12() {
        return this.requestQueryParamsMap;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsDefaultParamsNeeded() {
        return this.isDefaultParamsNeeded;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getAppendSimSubscriptionId() {
        return this.appendSimSubscriptionId;
    }

    /* JADX INFO: renamed from: component15$networkmodule_release, reason: from getter */
    public final CacheDataValidationType getDownloadReason() {
        return this.downloadReason;
    }

    /* JADX INFO: renamed from: component16$networkmodule_release, reason: from getter */
    public final FileDownloadTrackerEntity getFileDownloadEntity() {
        return this.fileDownloadEntity;
    }

    /* JADX INFO: renamed from: component17$networkmodule_release, reason: from getter */
    public final DownloadEngine getEngine() {
        return this.engine;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFinalUrl() {
        return this.finalUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final Map<String, String> component5() {
        return this.mRequestHeaders;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PostDownloadAction getPostDownloadAction() {
        return this.postDownloadAction;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FileDownloadResponseListener getResponseListener() {
        return this.responseListener;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FileDownloadProgressListener getProgressListener() {
        return this.progressListener;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final FileDownloadRetry getNetworkRetryPolicy() {
        return this.networkRetryPolicy;
    }

    public final FileDownloadRequest copy(CJRCommonNetworkCall.VerticalId mVerticalId, String screenName, String finalUrl, String cacheKey, Map<String, String> mRequestHeaders, PostDownloadAction postDownloadAction, FileDownloadResponseListener responseListener, FileDownloadProgressListener progressListener, FileDownloadRetry networkRetryPolicy, boolean forceDownload, EventType eventFluxEventType, Map<String, String> requestQueryParamsMap, boolean isDefaultParamsNeeded, boolean appendSimSubscriptionId, CacheDataValidationType downloadReason, FileDownloadTrackerEntity fileDownloadEntity, DownloadEngine engine) {
        Intrinsics.checkNotNullParameter(mVerticalId, "mVerticalId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(finalUrl, "finalUrl");
        Intrinsics.checkNotNullParameter(postDownloadAction, "postDownloadAction");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(networkRetryPolicy, "networkRetryPolicy");
        Intrinsics.checkNotNullParameter(downloadReason, "downloadReason");
        Intrinsics.checkNotNullParameter(engine, "engine");
        return new FileDownloadRequest(mVerticalId, screenName, finalUrl, cacheKey, mRequestHeaders, postDownloadAction, responseListener, progressListener, networkRetryPolicy, forceDownload, eventFluxEventType, requestQueryParamsMap, isDefaultParamsNeeded, appendSimSubscriptionId, downloadReason, fileDownloadEntity, engine);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileDownloadRequest)) {
            return false;
        }
        FileDownloadRequest fileDownloadRequest = (FileDownloadRequest) other;
        return this.mVerticalId == fileDownloadRequest.mVerticalId && Intrinsics.areEqual(this.screenName, fileDownloadRequest.screenName) && Intrinsics.areEqual(this.finalUrl, fileDownloadRequest.finalUrl) && Intrinsics.areEqual(this.cacheKey, fileDownloadRequest.cacheKey) && Intrinsics.areEqual(this.mRequestHeaders, fileDownloadRequest.mRequestHeaders) && Intrinsics.areEqual(this.postDownloadAction, fileDownloadRequest.postDownloadAction) && Intrinsics.areEqual(this.responseListener, fileDownloadRequest.responseListener) && Intrinsics.areEqual(this.progressListener, fileDownloadRequest.progressListener) && Intrinsics.areEqual(this.networkRetryPolicy, fileDownloadRequest.networkRetryPolicy) && this.forceDownload == fileDownloadRequest.forceDownload && this.eventFluxEventType == fileDownloadRequest.eventFluxEventType && Intrinsics.areEqual(this.requestQueryParamsMap, fileDownloadRequest.requestQueryParamsMap) && this.isDefaultParamsNeeded == fileDownloadRequest.isDefaultParamsNeeded && this.appendSimSubscriptionId == fileDownloadRequest.appendSimSubscriptionId && this.downloadReason == fileDownloadRequest.downloadReason && Intrinsics.areEqual(this.fileDownloadEntity, fileDownloadRequest.fileDownloadEntity) && this.engine == fileDownloadRequest.engine;
    }

    public final boolean getAppendSimSubscriptionId() {
        return this.appendSimSubscriptionId;
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final CacheDataValidationType getDownloadReason$networkmodule_release() {
        return this.downloadReason;
    }

    public final DownloadEngine getEngine$networkmodule_release() {
        return this.engine;
    }

    public final EventType getEventFluxEventType() {
        return this.eventFluxEventType;
    }

    public final FileDownloadTrackerEntity getFileDownloadEntity$networkmodule_release() {
        return this.fileDownloadEntity;
    }

    public final String getFinalUrl() {
        return this.finalUrl;
    }

    public final boolean getForceDownload() {
        return this.forceDownload;
    }

    public final Map<String, String> getMRequestHeaders() {
        return this.mRequestHeaders;
    }

    public final CJRCommonNetworkCall.VerticalId getMVerticalId() {
        return this.mVerticalId;
    }

    public final FileDownloadRetry getNetworkRetryPolicy() {
        return this.networkRetryPolicy;
    }

    public final PostDownloadAction getPostDownloadAction() {
        return this.postDownloadAction;
    }

    public final FileDownloadProgressListener getProgressListener() {
        return this.progressListener;
    }

    public final Map<String, String> getRequestQueryParamsMap() {
        return this.requestQueryParamsMap;
    }

    public final FileDownloadResponseListener getResponseListener() {
        return this.responseListener;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public int hashCode() {
        int iHashCode = (this.finalUrl.hashCode() + ((this.screenName.hashCode() + (this.mVerticalId.hashCode() * 31)) * 31)) * 31;
        String str = this.cacheKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.mRequestHeaders;
        int iHashCode3 = (this.responseListener.hashCode() + ((this.postDownloadAction.hashCode() + ((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31)) * 31)) * 31;
        FileDownloadProgressListener fileDownloadProgressListener = this.progressListener;
        int iHashCode4 = (Boolean.hashCode(this.forceDownload) + ((this.networkRetryPolicy.hashCode() + ((iHashCode3 + (fileDownloadProgressListener == null ? 0 : fileDownloadProgressListener.hashCode())) * 31)) * 31)) * 31;
        EventType eventType = this.eventFluxEventType;
        int iHashCode5 = (iHashCode4 + (eventType == null ? 0 : eventType.hashCode())) * 31;
        Map<String, String> map2 = this.requestQueryParamsMap;
        int iHashCode6 = (this.downloadReason.hashCode() + ((Boolean.hashCode(this.appendSimSubscriptionId) + ((Boolean.hashCode(this.isDefaultParamsNeeded) + ((iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31)) * 31)) * 31)) * 31;
        FileDownloadTrackerEntity fileDownloadTrackerEntity = this.fileDownloadEntity;
        return this.engine.hashCode() + ((iHashCode6 + (fileDownloadTrackerEntity != null ? fileDownloadTrackerEntity.hashCode() : 0)) * 31);
    }

    public final boolean isDefaultParamsNeeded() {
        return this.isDefaultParamsNeeded;
    }

    public final void setDownloadReason$networkmodule_release(CacheDataValidationType cacheDataValidationType) {
        Intrinsics.checkNotNullParameter(cacheDataValidationType, "<set-?>");
        this.downloadReason = cacheDataValidationType;
    }

    public final void setEngine$networkmodule_release(DownloadEngine downloadEngine) {
        Intrinsics.checkNotNullParameter(downloadEngine, "<set-?>");
        this.engine = downloadEngine;
    }

    public final void setFileDownloadEntity$networkmodule_release(FileDownloadTrackerEntity fileDownloadTrackerEntity) {
        this.fileDownloadEntity = fileDownloadTrackerEntity;
    }

    public final void setForceDownload(boolean z10) {
        this.forceDownload = z10;
    }

    public String toString() {
        return "FileDownloadRequest(mVerticalId=" + this.mVerticalId + ", screenName=" + this.screenName + ", finalUrl=" + this.finalUrl + ", cacheKey=" + this.cacheKey + ", mRequestHeaders=" + this.mRequestHeaders + ", postDownloadAction=" + this.postDownloadAction + ", responseListener=" + this.responseListener + ", progressListener=" + this.progressListener + ", networkRetryPolicy=" + this.networkRetryPolicy + ", forceDownload=" + this.forceDownload + ", eventFluxEventType=" + this.eventFluxEventType + ", requestQueryParamsMap=" + this.requestQueryParamsMap + ", isDefaultParamsNeeded=" + this.isDefaultParamsNeeded + ", appendSimSubscriptionId=" + this.appendSimSubscriptionId + ", downloadReason=" + this.downloadReason + ", fileDownloadEntity=" + this.fileDownloadEntity + ", engine=" + this.engine + ")";
    }

    public /* synthetic */ FileDownloadRequest(CJRCommonNetworkCall.VerticalId verticalId, String str, String str2, String str3, Map map, PostDownloadAction postDownloadAction, FileDownloadResponseListener fileDownloadResponseListener, FileDownloadProgressListener fileDownloadProgressListener, FileDownloadRetry fileDownloadRetry, boolean z10, EventType eventType, Map map2, boolean z11, boolean z12, CacheDataValidationType cacheDataValidationType, FileDownloadTrackerEntity fileDownloadTrackerEntity, DownloadEngine downloadEngine, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(verticalId, str, str2, str3, map, postDownloadAction, fileDownloadResponseListener, fileDownloadProgressListener, fileDownloadRetry, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : eventType, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : map2, (i10 & 4096) != 0 ? true : z11, (i10 & 8192) != 0 ? false : z12, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? CacheDataValidationType.NO_ENTRY : cacheDataValidationType, (32768 & i10) != 0 ? null : fileDownloadTrackerEntity, (i10 & 65536) != 0 ? DownloadEngine.CRONET : downloadEngine);
    }
}
