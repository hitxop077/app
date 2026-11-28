package com.paytmbank.networkmodule;

import com.paytmbank.networkmodule.model.PBNetworkConnectionMatrices;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class UjGBKKw extends RequestFinishedInfo.Listener {
    public final IDClkQ0 eszJ2B0a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjGBKKw(Executor executor, IDClkQ0 iDClkQ0) {
        super(executor);
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.eszJ2B0a = iDClkQ0;
    }

    @Override // org.chromium.net.RequestFinishedInfo.Listener
    public final void onRequestFinished(RequestFinishedInfo uriInfo) {
        UrlResponseInfo responseInfo;
        Map<String, List<String>> allHeaders;
        List<String> list;
        IDClkQ0 iDClkQ0;
        if (uriInfo != null && (iDClkQ0 = this.eszJ2B0a) != null) {
            IGmZk iGmZk = (IGmZk) iDClkQ0;
            Intrinsics.checkNotNullParameter(uriInfo, "uriInfo");
            PBNetworkConnectionMatrices matricesObject = new PBNetworkConnectionMatrices();
            RequestFinishedInfo.Metrics metrics = uriInfo.getMetrics();
            if (metrics != null) {
                AAnYcst aAnYcst = iGmZk.eszJ2B0a;
                Date dnsStart = metrics.getDnsStart();
                Long lValueOf = dnsStart != null ? Long.valueOf(dnsStart.getTime()) : null;
                Date dnsEnd = metrics.getDnsEnd();
                matricesObject.setMetricDomainLookupTime(HUwff.aXYSYCVY(lValueOf, dnsEnd != null ? Long.valueOf(dnsEnd.getTime()) : null));
                Date sslStart = metrics.getSslStart();
                Long lValueOf2 = sslStart != null ? Long.valueOf(sslStart.getTime()) : null;
                Date sslEnd = metrics.getSslEnd();
                matricesObject.setMetricSecureConnectionTime(HUwff.aXYSYCVY(lValueOf2, sslEnd != null ? Long.valueOf(sslEnd.getTime()) : null));
                Date connectStart = metrics.getConnectStart();
                Long lValueOf3 = connectStart != null ? Long.valueOf(connectStart.getTime()) : null;
                Date connectEnd = metrics.getConnectEnd();
                matricesObject.setMetricConnectionTime(HUwff.aXYSYCVY(lValueOf3, connectEnd != null ? Long.valueOf(connectEnd.getTime()) : null));
                Date sendingStart = metrics.getSendingStart();
                Long lValueOf4 = sendingStart != null ? Long.valueOf(sendingStart.getTime()) : null;
                Date sendingEnd = metrics.getSendingEnd();
                matricesObject.setMetricRequestTime(HUwff.aXYSYCVY(lValueOf4, sendingEnd != null ? Long.valueOf(sendingEnd.getTime()) : null));
                Date responseStart = metrics.getResponseStart();
                Long lValueOf5 = responseStart != null ? Long.valueOf(responseStart.getTime()) : null;
                Date requestEnd = metrics.getRequestEnd();
                matricesObject.setMetricResponseTime(HUwff.aXYSYCVY(lValueOf5, requestEnd != null ? Long.valueOf(requestEnd.getTime()) : null));
                Date requestStart = metrics.getRequestStart();
                Long lValueOf6 = requestStart != null ? Long.valueOf(requestStart.getTime()) : null;
                Date requestEnd2 = metrics.getRequestEnd();
                matricesObject.setMetricTotalTime(HUwff.aXYSYCVY(lValueOf6, requestEnd2 != null ? Long.valueOf(requestEnd2.getTime()) : null));
                matricesObject.setDnsPrefetchStatus(aAnYcst.qLLw0g);
            }
            QLaNltKD qLaNltKD = iGmZk.eszJ2B0a.zPJpxWz.eTQUrp;
            Intrinsics.checkNotNullParameter(matricesObject, "matricesObject");
            FsJiNjAN fsJiNjAN = qLaNltKD.eszJ2B0a;
            fsJiNjAN.bsO5Vo = true;
            fsJiNjAN.n84TFkA9 = matricesObject;
            FsJiNjAN.eLbhX59K(fsJiNjAN);
        }
        RequestFinishedInfo.Metrics metrics2 = uriInfo != null ? uriInfo.getMetrics() : null;
        if (uriInfo != null && (responseInfo = uriInfo.getResponseInfo()) != null && (allHeaders = responseInfo.getAllHeaders()) != null && (list = allHeaders.get("x-server-response-time")) != null) {
            list.get(0);
        }
        if (metrics2 != null) {
            UrlResponseInfo responseInfo2 = uriInfo.getResponseInfo();
            if (responseInfo2 != null) {
                responseInfo2.getNegotiatedProtocol();
            }
            UrlResponseInfo responseInfo3 = uriInfo.getResponseInfo();
            if (responseInfo3 != null) {
                responseInfo3.getHttpStatusCode();
            }
            Date dnsStart2 = metrics2.getDnsStart();
            Long lValueOf7 = dnsStart2 != null ? Long.valueOf(dnsStart2.getTime()) : null;
            Date dnsEnd2 = metrics2.getDnsEnd();
            HUwff.aXYSYCVY(lValueOf7, dnsEnd2 != null ? Long.valueOf(dnsEnd2.getTime()) : null);
            Date connectStart2 = metrics2.getConnectStart();
            Long lValueOf8 = connectStart2 != null ? Long.valueOf(connectStart2.getTime()) : null;
            Date connectEnd2 = metrics2.getConnectEnd();
            HUwff.aXYSYCVY(lValueOf8, connectEnd2 != null ? Long.valueOf(connectEnd2.getTime()) : null);
            Date sslStart2 = metrics2.getSslStart();
            Long lValueOf9 = sslStart2 != null ? Long.valueOf(sslStart2.getTime()) : null;
            Date sslEnd2 = metrics2.getSslEnd();
            HUwff.aXYSYCVY(lValueOf9, sslEnd2 != null ? Long.valueOf(sslEnd2.getTime()) : null);
            Date sendingStart2 = metrics2.getSendingStart();
            Long lValueOf10 = sendingStart2 != null ? Long.valueOf(sendingStart2.getTime()) : null;
            Date sendingEnd2 = metrics2.getSendingEnd();
            HUwff.aXYSYCVY(lValueOf10, sendingEnd2 != null ? Long.valueOf(sendingEnd2.getTime()) : null);
            Date responseStart2 = metrics2.getResponseStart();
            Long lValueOf11 = responseStart2 != null ? Long.valueOf(responseStart2.getTime()) : null;
            Date requestEnd3 = metrics2.getRequestEnd();
            HUwff.aXYSYCVY(lValueOf11, requestEnd3 != null ? Long.valueOf(requestEnd3.getTime()) : null);
            Date requestStart2 = metrics2.getRequestStart();
            Long lValueOf12 = requestStart2 != null ? Long.valueOf(requestStart2.getTime()) : null;
            Date requestEnd4 = metrics2.getRequestEnd();
            HUwff.aXYSYCVY(lValueOf12, requestEnd4 != null ? Long.valueOf(requestEnd4.getTime()) : null);
            uriInfo.getUrl();
        }
    }
}
