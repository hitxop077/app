package com.paytm.network.cronet;

import com.paytm.network.listener.CronetMatricesListener;
import com.paytm.network.utils.CommonUtils;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlResponseInfo;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/paytm/network/cronet/RequestFinishedInfoListener;", "Lorg/chromium/net/RequestFinishedInfo$Listener;", "executor", "Ljava/util/concurrent/Executor;", "listener", "Lcom/paytm/network/listener/CronetMatricesListener;", "<init>", "(Ljava/util/concurrent/Executor;Lcom/paytm/network/listener/CronetMatricesListener;)V", "getListener", "()Lcom/paytm/network/listener/CronetMatricesListener;", RkpDetection.RKP_TAG, "", "onRequestFinished", "", "requestInfo", "Lorg/chromium/net/RequestFinishedInfo;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RequestFinishedInfoListener extends RequestFinishedInfo.Listener {
    private final String TAG;
    private final CronetMatricesListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestFinishedInfoListener(Executor executor, CronetMatricesListener cronetMatricesListener) {
        super(executor);
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.listener = cronetMatricesListener;
        this.TAG = " RequestFinishedInfo";
    }

    public final CronetMatricesListener getListener() {
        return this.listener;
    }

    @Override // org.chromium.net.RequestFinishedInfo.Listener
    public void onRequestFinished(RequestFinishedInfo requestInfo) {
        UrlResponseInfo responseInfo;
        Map<String, List<String>> allHeaders;
        List<String> list;
        CronetMatricesListener cronetMatricesListener;
        if (requestInfo != null && (cronetMatricesListener = this.listener) != null) {
            cronetMatricesListener.onReceiveApiInfo(requestInfo);
        }
        RequestFinishedInfo.Metrics metrics = requestInfo != null ? requestInfo.getMetrics() : null;
        if (requestInfo != null && (responseInfo = requestInfo.getResponseInfo()) != null && (allHeaders = responseInfo.getAllHeaders()) != null && (list = allHeaders.get("x-server-response-time")) != null) {
            list.get(0);
        }
        if (metrics != null) {
            UrlResponseInfo responseInfo2 = requestInfo.getResponseInfo();
            if (responseInfo2 != null) {
                responseInfo2.getNegotiatedProtocol();
            }
            UrlResponseInfo responseInfo3 = requestInfo.getResponseInfo();
            if (responseInfo3 != null) {
                responseInfo3.getHttpStatusCode();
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
