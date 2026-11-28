package com.paytm.network.download.cronet;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.NetworkModuleErrorInterface;
import com.paytm.network.download.BaseResponse;
import com.paytm.network.download.FileDownloadManager;
import com.paytm.network.download.FileDownloadRequest;
import com.paytm.network.model.CacheMatrices;
import com.paytm.network.model.ConnectionMatrices;
import com.paytm.network.model.Header;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.network.utils.CommonUtils;
import com.paytm.network.utils.CronetUtils;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.PaytmNetworkConstants;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlResponseInfo;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0012H\u0001¢\u0006\u0002\b\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/paytm/network/download/cronet/CronetHawkeyeLogger;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "uploadDataLog", "", "response", "Lcom/paytm/network/download/BaseResponse;", SFMiYa.KEY_SEATS_INFO, "Lorg/chromium/net/RequestFinishedInfo;", "request", "Lcom/paytm/network/download/FileDownloadRequest;", "retried", "", "getResponse", "Lcom/paytm/network/model/NetworkResponse;", "Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "getResponse$networkmodule_release", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CronetHawkeyeLogger {
    public static final CronetHawkeyeLogger INSTANCE = new CronetHawkeyeLogger();
    private static final String TAG = "CronetHawkeyeLogger";

    private CronetHawkeyeLogger() {
    }

    public final NetworkResponse getResponse$networkmodule_release(BaseResponse.FileDownloadResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        int statusCode = response.getStatusCode();
        byte[] responseByteArray$networkmodule_release = response.getResponseByteArray$networkmodule_release();
        long totalTime = response.getTotalTime();
        CronetUtils cronetUtils = CronetUtils.INSTANCE;
        return new NetworkResponse(statusCode, responseByteArray$networkmodule_release, true, totalTime, cronetUtils.generateHeadersAsKeyValueMap(response.getHeaders()), (List<Header>) cronetUtils.getNetworkHeaderAsList(response.getHeaders()));
    }

    public final void uploadDataLog(BaseResponse response, RequestFinishedInfo info, FileDownloadRequest request, int retried) {
        UrlResponseInfo responseInfo;
        UrlResponseInfo responseInfo2;
        Map<String, List<String>> allHeaders;
        List<String> list;
        UrlResponseInfo responseInfo3;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(request, "request");
        NetworkModuleErrorInterface errorListner = NetworkModule.getErrorListner();
        if (errorListner == null || request.getMVerticalId() == CJRCommonNetworkCall.VerticalId.ERROR_SDK) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("network_library_name", request.getEngine$networkmodule_release().toString());
        map.put("protocol", String.valueOf((info == null || (responseInfo3 = info.getResponseInfo()) == null) ? null : responseInfo3.getNegotiatedProtocol()));
        map.put("screen_name", request.getScreenName());
        map.put("retryCount", String.valueOf(retried));
        map.put("source_vertical_name", request.getMVerticalId().name());
        map.put(PaytmNetworkConstants.NETWORK_REQUEST_TYPE, PaytmNetworkConstants.DOWNLOAD_MANAGER);
        ConnectionMatrices connectionMatrices = new ConnectionMatrices();
        String str = "cache-miss";
        if (info != null) {
            RequestFinishedInfo.Metrics metrics = info.getMetrics();
            if (metrics != null) {
                CommonUtils commonUtils = CommonUtils.INSTANCE;
                Date dnsStart = metrics.getDnsStart();
                Long lValueOf = dnsStart != null ? Long.valueOf(dnsStart.getTime()) : null;
                Date dnsEnd = metrics.getDnsEnd();
                connectionMatrices.setMetricDomainLookupTime(commonUtils.getDelta(lValueOf, dnsEnd != null ? Long.valueOf(dnsEnd.getTime()) : null));
                Date sslStart = metrics.getSslStart();
                Long lValueOf2 = sslStart != null ? Long.valueOf(sslStart.getTime()) : null;
                Date sslEnd = metrics.getSslEnd();
                connectionMatrices.setMetricSecureConnectionTime(commonUtils.getDelta(lValueOf2, sslEnd != null ? Long.valueOf(sslEnd.getTime()) : null));
                Date connectStart = metrics.getConnectStart();
                Long lValueOf3 = connectStart != null ? Long.valueOf(connectStart.getTime()) : null;
                Date connectEnd = metrics.getConnectEnd();
                connectionMatrices.setMetricConnectionTime(commonUtils.getDelta(lValueOf3, connectEnd != null ? Long.valueOf(connectEnd.getTime()) : null));
                Date sendingStart = metrics.getSendingStart();
                Long lValueOf4 = sendingStart != null ? Long.valueOf(sendingStart.getTime()) : null;
                Date sendingEnd = metrics.getSendingEnd();
                connectionMatrices.setMetricRequestTime(commonUtils.getDelta(lValueOf4, sendingEnd != null ? Long.valueOf(sendingEnd.getTime()) : null));
                Date responseStart = metrics.getResponseStart();
                Long lValueOf5 = responseStart != null ? Long.valueOf(responseStart.getTime()) : null;
                Date requestEnd = metrics.getRequestEnd();
                connectionMatrices.setMetricResponseTime(commonUtils.getDelta(lValueOf5, requestEnd != null ? Long.valueOf(requestEnd.getTime()) : null));
                Date requestStart = metrics.getRequestStart();
                Long lValueOf6 = requestStart != null ? Long.valueOf(requestStart.getTime()) : null;
                Date requestEnd2 = metrics.getRequestEnd();
                connectionMatrices.setMetricTotalTime(commonUtils.getDelta(lValueOf6, requestEnd2 != null ? Long.valueOf(requestEnd2.getTime()) : null));
                UrlResponseInfo responseInfo4 = info.getResponseInfo();
                connectionMatrices.setServerResponseTime(commonUtils.getServerResponseTime(responseInfo4 != null ? responseInfo4.getAllHeaders() : null));
                UrlResponseInfo responseInfo5 = info.getResponseInfo();
                String str2 = (responseInfo5 == null || (allHeaders = responseInfo5.getAllHeaders()) == null || (list = allHeaders.get(CJRNetworkConstants.HEADER_AKAMAI_DATA)) == null) ? null : list.get(0);
                if (str2 != null) {
                    Map<String, String> akamaiData = commonUtils.parseAkamaiData(str2);
                    connectionMatrices.setGrn(akamaiData.get(CJRNetworkConstants.HEADER_AKAMAI_DATA_GRN));
                    commonUtils.addServerAndEdgeLatenciesData(connectionMatrices, akamaiData);
                    connectionMatrices.setXAkaDataReceived(true);
                }
            }
            UrlResponseInfo responseInfo6 = info.getResponseInfo();
            if (responseInfo6 != null && responseInfo6.wasCached()) {
                str = "cache-hit";
            }
        }
        int httpStatusCode = -1;
        if (response instanceof BaseResponse.FileDownloadResponse) {
            BaseResponse.FileDownloadResponse fileDownloadResponse = (BaseResponse.FileDownloadResponse) response;
            connectionMatrices.setCacheMatrices(new CacheMatrices(str, fileDownloadResponse.getTotalTime()));
            Context context$networkmodule_release = FileDownloadManager.INSTANCE.getContext$networkmodule_release();
            if (info != null && (responseInfo2 = info.getResponseInfo()) != null) {
                httpStatusCode = responseInfo2.getHttpStatusCode();
            }
            errorListner.onApiSuccess(context$networkmodule_release, httpStatusCode, request.getFinalUrl(), null, fileDownloadResponse.getTotalTime(), INSTANCE.getResponse$networkmodule_release(fileDownloadResponse), CJRCommonNetworkCall.UserFacing.SILENT, map, request.getMVerticalId().name(), connectionMatrices, NetworkModule.getNetworkSpeed(), CronetUtils.INSTANCE.generateHeadersAsKeyValueMap(fileDownloadResponse.getHeaders()));
            return;
        }
        if (!(response instanceof BaseResponse.FileDownloadError)) {
            throw new NoWhenBranchMatchedException();
        }
        BaseResponse.FileDownloadError fileDownloadError = (BaseResponse.FileDownloadError) response;
        BaseResponse.FileDownloadResponse networkDownloadResponse = fileDownloadError.getNetworkDownloadResponse();
        connectionMatrices.setCacheMatrices(new CacheMatrices(str, networkDownloadResponse != null ? networkDownloadResponse.getTotalTime() : -1L));
        Context context$networkmodule_release2 = FileDownloadManager.INSTANCE.getContext$networkmodule_release();
        if (info != null && (responseInfo = info.getResponseInfo()) != null) {
            httpStatusCode = responseInfo.getHttpStatusCode();
        }
        int i10 = httpStatusCode;
        String finalUrl = request.getFinalUrl();
        long totalTime = -1;
        String extraMessage = fileDownloadError.getExtraMessage();
        BaseResponse.FileDownloadResponse networkDownloadResponse2 = fileDownloadError.getNetworkDownloadResponse();
        if (networkDownloadResponse2 != null) {
            totalTime = networkDownloadResponse2.getTotalTime();
        }
        CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.SILENT;
        String strName = request.getMVerticalId().name();
        CronetUtils cronetUtils = CronetUtils.INSTANCE;
        BaseResponse.FileDownloadResponse networkDownloadResponse3 = fileDownloadError.getNetworkDownloadResponse();
        errorListner.onApiError(context$networkmodule_release2, i10, finalUrl, null, extraMessage, totalTime, userFacing, map, strName, connectionMatrices, cronetUtils.generateHeadersAsKeyValueMap(networkDownloadResponse3 != null ? networkDownloadResponse3.getHeaders() : null));
    }
}
