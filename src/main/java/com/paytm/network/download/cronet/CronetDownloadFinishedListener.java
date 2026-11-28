package com.paytm.network.download.cronet;

import com.paytm.network.utils.CommonUtils;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AliKj1I;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/paytm/network/download/cronet/CronetDownloadFinishedListener;", "Lorg/chromium/net/RequestFinishedInfo$Listener;", "Ljava/util/concurrent/Executor;", "executor", "Lkotlinx/coroutines/flow/AliKj1I;", "Lorg/chromium/net/RequestFinishedInfo;", "fileDownloadInfoCallback", "<init>", "(Ljava/util/concurrent/Executor;Lkotlinx/coroutines/flow/AliKj1I;)V", "requestInfo", "", "onRequestFinished", "(Lorg/chromium/net/RequestFinishedInfo;)V", "Lkotlinx/coroutines/flow/AliKj1I;", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CronetDownloadFinishedListener extends RequestFinishedInfo.Listener {
    private static final String TAG = "CronetDownloadFinishedListener";
    private final AliKj1I fileDownloadInfoCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CronetDownloadFinishedListener(Executor executor, AliKj1I fileDownloadInfoCallback) {
        super(executor);
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(fileDownloadInfoCallback, "fileDownloadInfoCallback");
        this.fileDownloadInfoCallback = fileDownloadInfoCallback;
    }

    @Override // org.chromium.net.RequestFinishedInfo.Listener
    public void onRequestFinished(RequestFinishedInfo requestInfo) {
        UrlResponseInfo responseInfo;
        UrlResponseInfo responseInfo2;
        Map<String, List<String>> allHeaders;
        List<String> list;
        this.fileDownloadInfoCallback.eLbhX59K(requestInfo);
        RequestFinishedInfo.Metrics metrics = requestInfo != null ? requestInfo.getMetrics() : null;
        if (requestInfo != null && (responseInfo2 = requestInfo.getResponseInfo()) != null && (allHeaders = responseInfo2.getAllHeaders()) != null && (list = allHeaders.get("x-server-response-time")) != null) {
            list.get(0);
        }
        if (requestInfo != null && (responseInfo = requestInfo.getResponseInfo()) != null) {
            responseInfo.getReceivedByteCount();
        }
        if (metrics != null) {
            UrlResponseInfo responseInfo3 = requestInfo.getResponseInfo();
            if (responseInfo3 != null) {
                responseInfo3.getNegotiatedProtocol();
            }
            UrlResponseInfo responseInfo4 = requestInfo.getResponseInfo();
            if (responseInfo4 != null) {
                responseInfo4.getHttpStatusCode();
            }
            CommonUtils commonUtils = CommonUtils.INSTANCE;
            Date dnsStart = metrics.getDnsStart();
            Long lValueOf = dnsStart != null ? Long.valueOf(dnsStart.getTime()) : null;
            Date dnsEnd = metrics.getDnsEnd();
            commonUtils.getDelta(lValueOf, dnsEnd != null ? Long.valueOf(dnsEnd.getTime()) : null);
            Date connectStart = metrics.getConnectStart();
            Long lValueOf2 = connectStart != null ? Long.valueOf(connectStart.getTime()) : null;
            Date connectEnd = metrics.getConnectEnd();
            commonUtils.getDelta(lValueOf2, connectEnd != null ? Long.valueOf(connectEnd.getTime()) : null);
            Date sslStart = metrics.getSslStart();
            Long lValueOf3 = sslStart != null ? Long.valueOf(sslStart.getTime()) : null;
            Date sslEnd = metrics.getSslEnd();
            commonUtils.getDelta(lValueOf3, sslEnd != null ? Long.valueOf(sslEnd.getTime()) : null);
            Date sendingStart = metrics.getSendingStart();
            Long lValueOf4 = sendingStart != null ? Long.valueOf(sendingStart.getTime()) : null;
            Date sendingEnd = metrics.getSendingEnd();
            commonUtils.getDelta(lValueOf4, sendingEnd != null ? Long.valueOf(sendingEnd.getTime()) : null);
            Date responseStart = metrics.getResponseStart();
            Long lValueOf5 = responseStart != null ? Long.valueOf(responseStart.getTime()) : null;
            Date requestEnd = metrics.getRequestEnd();
            commonUtils.getDelta(lValueOf5, requestEnd != null ? Long.valueOf(requestEnd.getTime()) : null);
            Date requestStart = metrics.getRequestStart();
            Long lValueOf6 = requestStart != null ? Long.valueOf(requestStart.getTime()) : null;
            Date requestEnd2 = metrics.getRequestEnd();
            commonUtils.getDelta(lValueOf6, requestEnd2 != null ? Long.valueOf(requestEnd2.getTime()) : null);
            requestInfo.getUrl();
        }
    }
}
