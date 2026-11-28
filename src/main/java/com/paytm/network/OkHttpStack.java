package com.paytm.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.android.volley.AuthFailureError;
import com.android.volley.Header;
import com.android.volley.Request;
import com.android.volley.RetryPolicy;
import com.android.volley.toolbox.HttpResponse;
import com.android.volley.toolbox.HurlStack;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.paytm.network.listener.MatricesEventListener;
import com.paytm.network.utils.AdIdHeaderInterceptor;
import com.paytm.network.utils.CJRHttpLoggingInterceptor;
import com.paytm.network.utils.CommonRequestUtils;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.TLSSocketFactory;
import com.paytm.network.utils.UrlUtils;
import com.paytm.network.utils.UserAgentInterceptor;
import java.io.File;
import java.io.IOException;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.CipherSuite;
import okhttp3.Dns;
import okhttp3.FormBody;
import okhttp3.Handshake;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.TlsVersion;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class OkHttpStack extends HurlStack {
    private static final String HEADER_CONTENT_TYPE = "Content-Type";
    private static final int HTTP_CONTINUE = 100;
    private static final String TAG = "OkHttpStack";
    CertificatePinner mCertPinner;
    public OkHttpClient mClient;

    public OkHttpStack(X509TrustManager x509TrustManager, CertificatePinner certificatePinner) throws Exception {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        if (x509TrustManager != null) {
            builder.sslSocketFactory(new TLSSocketFactory(x509TrustManager), x509TrustManager);
        }
        if (certificatePinner != null) {
            this.mCertPinner = certificatePinner;
        }
        if (NetworkModule.isDebug() && NetworkModule.getNetworkLoggingEnable()) {
            CJRHttpLoggingInterceptor cJRHttpLoggingInterceptor = new CJRHttpLoggingInterceptor(NetworkModule.getNetworkLoggingHostFilter(), new CJRHttpLoggingInterceptor.Logger() { // from class: com.paytm.network.XR9Xco
                @Override // com.paytm.network.utils.CJRHttpLoggingInterceptor.Logger
                public final void log(String str) {
                    OkHttpStack.eszJ2B0a(str);
                }
            });
            cJRHttpLoggingInterceptor.setLevel(CJRHttpLoggingInterceptor.Level.BODY);
            builder.addInterceptor(cJRHttpLoggingInterceptor);
        }
        if (NetworkModule.getGaid() != null) {
            builder.addInterceptor(new AdIdHeaderInterceptor());
            NetworkModule.getGaid();
        }
        if (NetworkModule.getUserAgent() != null) {
            builder.addInterceptor(new UserAgentInterceptor());
            NetworkModule.getUserAgent();
        }
        this.mClient = builder.build();
    }

    public static List<Header> convertHeaders(Headers headers) {
        Set<String> setNames;
        if (headers == null || (setNames = headers.names()) == null || setNames.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : setNames) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(headers.get(str))) {
                arrayList.add(new Header(str, headers.get(str)));
            }
        }
        return arrayList;
    }

    public static RequestBody createRequestBody(Request request) throws AuthFailureError {
        RequestBody requestBodyCreate;
        if (request == null) {
            throw new IllegalArgumentException("Request Cannot be null");
        }
        byte[] body = request.getBody();
        boolean z10 = false;
        if (body == null) {
            body = new byte[0];
        }
        String lowerCase = CommonRequestUtils.INSTANCE.getRequestBodyContentType(request.getHeaders(), request.getBodyContentType()).toLowerCase();
        request.getHeaders().put("Content-Type", lowerCase);
        MediaType mediaType = MediaType.parse(lowerCase);
        boolean z11 = request instanceof CJRCommonNetworkRequest;
        boolean z12 = z11 && ((CJRCommonNetworkRequest) request).getParams() != null && mediaType != null && mediaType.subtype().equals("x-www-form-urlencoded");
        if (z11 && ((CJRCommonNetworkRequest) request).getParams() != null && mediaType != null && mediaType.type().equals("multipart") && mediaType.subtype().equals("form-data")) {
            z10 = true;
        }
        if (z12) {
            FormBody.Builder builder = new FormBody.Builder();
            for (Map.Entry<String, String> entry : ((CJRCommonNetworkRequest) request).getParams().entrySet()) {
                builder.add(entry.getKey(), entry.getValue());
            }
            requestBodyCreate = builder.build();
        } else if (z10) {
            CJRCommonNetworkRequest cJRCommonNetworkRequest = (CJRCommonNetworkRequest) request;
            Map<String, String> params = cJRCommonNetworkRequest.getParams();
            Map<String, File> fileMap = cJRCommonNetworkRequest.getFileMap();
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            for (Map.Entry<String, String> entry2 : params.entrySet()) {
                type.addFormDataPart(entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry<String, File> entry3 : fileMap.entrySet()) {
                type.addFormDataPart("file", entry3.getKey(), RequestBody.create(MediaType.parse(URLConnection.guessContentTypeFromName(entry3.getValue().getName())), entry3.getValue()));
            }
            requestBodyCreate = type.build();
        } else {
            requestBodyCreate = RequestBody.create(mediaType, body);
        }
        Objects.toString(mediaType);
        return requestBodyCreate;
    }

    private static boolean hasResponseBody(int i10, int i11) {
        if (i10 != 4) {
            return ((100 <= i11 && i11 < 200) || i11 == 204 || i11 == 304) ? false : true;
        }
        return false;
    }

    private static String hostForCustomDns(String str) {
        try {
            return Uri.parse(str).getHost();
        } catch (Exception unused) {
            return null;
        }
    }

    private void recordCustomDnsSuccess(Request<?> request, MatricesEventListener matricesEventListener) {
        int i10;
        String stickyResolver;
        List<String> list;
        if (NetworkModule.isCustomResolver() && (request instanceof CJRCommonNetworkRequest)) {
            CJRCommonNetworkRequest cJRCommonNetworkRequest = (CJRCommonNetworkRequest) request;
            String strHostForCustomDns = hostForCustomDns(request.getUrl());
            if (strHostForCustomDns == null) {
                return;
            }
            int i11 = cJRCommonNetworkRequest.customDnsAttemptIndex;
            if (i11 < 0 || (list = cJRCommonNetworkRequest.customDnsResolvers) == null || i11 >= list.size()) {
                i10 = -1;
                stickyResolver = cJRCommonNetworkRequest.customDnsStickyTried ? CustomDnsResolver.getStickyResolver(strHostForCustomDns) : null;
            } else {
                stickyResolver = cJRCommonNetworkRequest.customDnsResolvers.get(cJRCommonNetworkRequest.customDnsAttemptIndex);
                i10 = cJRCommonNetworkRequest.customDnsAttemptIndex;
            }
            if (stickyResolver == null) {
                return;
            }
            CustomDnsResolver.setStickyResolver(strHostForCustomDns, stickyResolver);
            long jElapsedRealtime = cJRCommonNetworkRequest.customDnsFallbackStartMs > 0 ? SystemClock.elapsedRealtime() - cJRCommonNetworkRequest.customDnsFallbackStartMs : 0L;
            if (matricesEventListener != null) {
                matricesEventListener.setCustomDnsResolver(stickyResolver);
                matricesEventListener.setCustomDnsAttemptIndex(i10);
                matricesEventListener.setCustomDnsLatencyMs(jElapsedRealtime);
            }
            request.getUrl();
        }
    }

    public static String resolveCustomDnsServer(CJRCommonNetworkRequest cJRCommonNetworkRequest, String str) {
        String stickyResolver;
        List<String> list;
        int i10 = cJRCommonNetworkRequest.customDnsAttemptIndex;
        if (i10 >= 0 && (list = cJRCommonNetworkRequest.customDnsResolvers) != null && i10 < list.size()) {
            return cJRCommonNetworkRequest.customDnsResolvers.get(cJRCommonNetworkRequest.customDnsAttemptIndex);
        }
        if (str == null || (stickyResolver = CustomDnsResolver.getStickyResolver(str)) == null) {
            return null;
        }
        cJRCommonNetworkRequest.customDnsStickyTried = true;
        return stickyResolver;
    }

    public static void setConnectionParametersForRequest(okhttp3.Request.Builder builder, Request<?> request) throws IOException, AuthFailureError {
        switch (request.getMethod()) {
            case -1:
                byte[] postBody = request.getPostBody();
                if (postBody != null) {
                    builder.post(RequestBody.create(MediaType.parse(request.getPostBodyContentType()), postBody));
                    return;
                }
                return;
            case 0:
                builder.get();
                return;
            case 1:
                builder.post(createRequestBody(request));
                return;
            case 2:
                builder.put(createRequestBody(request));
                return;
            case 3:
                builder.delete();
                return;
            case 4:
                builder.head();
                return;
            case 5:
                builder.method("OPTIONS", null);
                return;
            case 6:
                builder.method("TRACE", null);
                return;
            case 7:
                builder.patch(createRequestBody(request));
                return;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    public static boolean shouldAttachIpv6OnlyDnsForRequest(Request<?> request) {
        return (request instanceof CJRCommonNetworkRequest) && ((CJRCommonNetworkRequest) request).enableIpv6;
    }

    public static boolean shouldRedactHeader(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("authorization") || lowerCase.contains("cookie") || lowerCase.contains("token") || lowerCase.contains(p497q7.SFMiYa.KEY_SECRET) || lowerCase.contains("api-key") || lowerCase.contains("apikey") || lowerCase.contains("password");
    }

    public static boolean shouldUseCellularSocketFactory(Request<?> request) {
        return (request instanceof CJRCommonNetworkRequest) && ((CJRCommonNetworkRequest) request).enableNetworkSwitch;
    }

    public static boolean usesMatricesTrackedAlternateDns(Dns dns) {
        return (dns instanceof NettyDns) || (dns instanceof IPv6OnlyDns);
    }

    @Override // com.android.volley.toolbox.HurlStack, com.android.volley.toolbox.BaseHttpStack
    public HttpResponse executeRequest(Request<?> request, Map<String, String> map) throws IOException, AuthFailureError {
        ConnectivityManager.NetworkCallback networkCallback;
        String strResolveCustomDnsServer;
        int connectTimeout;
        int readTimeout;
        int writeTimeout;
        MatricesEventListener matricesEventListener;
        OkHttpClient okHttpClientBuild;
        Handshake handshake;
        int timeoutMs = request.getTimeoutMs();
        OkHttpClient.Builder builderNewBuilder = this.mClient.newBuilder();
        if (shouldUseCellularSocketFactory(request)) {
            Context context = ((CJRCommonNetworkRequest) request).mContext;
            int cellularNetworkAcquireTimeoutMs = NetworkModule.getCellularNetworkAcquireTimeoutMs();
            request.getUrl();
            Pair<Network, ConnectivityManager.NetworkCallback> pairAcquireForRequest = CellularNetworkHelper.acquireForRequest(context, cellularNetworkAcquireTimeoutMs);
            Object obj = pairAcquireForRequest.first;
            if (obj == null) {
                request.getUrl();
                request.getUrl();
                throw new IOException(CellularNetworkHelper.CELLULAR_UNAVAILABLE_IO_MESSAGE);
            }
            networkCallback = (ConnectivityManager.NetworkCallback) pairAcquireForRequest.second;
            builderNewBuilder.socketFactory(((Network) obj).getSocketFactory());
            request.getUrl();
            Objects.toString(pairAcquireForRequest.first);
            request.getUrl();
        } else {
            networkCallback = null;
        }
        try {
            if (shouldAttachIpv6OnlyDnsForRequest(request)) {
                builderNewBuilder.dns(IPv6OnlyDns.INSTANCE);
                request.getUrl();
            } else if (NetworkModule.isCustomResolver() && (request instanceof CJRCommonNetworkRequest) && (strResolveCustomDnsServer = resolveCustomDnsServer((CJRCommonNetworkRequest) request, hostForCustomDns(request.getUrl()))) != null) {
                builderNewBuilder.dns(CustomDnsResolver.getNettyDnsFor(strResolveCustomDnsServer));
                request.getUrl();
            }
            if ((request instanceof CJRCommonNetworkRequest) && (((CJRCommonNetworkRequest) request).getRetryPolicy() instanceof NetworkRetryPolicy)) {
                RetryPolicy retryPolicy = request.getRetryPolicy();
                connectTimeout = ((NetworkRetryPolicy) retryPolicy).getConnectTimeout();
                writeTimeout = ((NetworkRetryPolicy) retryPolicy).getWriteTimeout();
                readTimeout = ((NetworkRetryPolicy) retryPolicy).getReadTimeout();
            } else {
                connectTimeout = 0;
                readTimeout = 0;
                writeTimeout = 0;
            }
            CertificatePinner certificatePinner = this.mCertPinner;
            if (certificatePinner != null) {
                builderNewBuilder.certificatePinner(certificatePinner);
            }
            if (UrlUtils.isPaymentUrl(request.getUrl())) {
                matricesEventListener = request instanceof CJRCommonNetworkRequest ? ((CJRCommonNetworkRequest) request).getmMatricesEventListener() : null;
                if (matricesEventListener != null) {
                    long j10 = timeoutMs == -1 ? connectTimeout : timeoutMs;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    okHttpClientBuild = builderNewBuilder.connectTimeout(j10, timeUnit).readTimeout(timeoutMs == -1 ? readTimeout : timeoutMs, timeUnit).writeTimeout(timeoutMs == -1 ? writeTimeout : timeoutMs, timeUnit).connectionPool(PaymentPoolProvider.getInstance().getConnectionPool()).eventListener(matricesEventListener).build();
                } else {
                    long j11 = timeoutMs == -1 ? connectTimeout : timeoutMs;
                    TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                    okHttpClientBuild = builderNewBuilder.connectTimeout(j11, timeUnit2).readTimeout(timeoutMs == -1 ? readTimeout : timeoutMs, timeUnit2).writeTimeout(timeoutMs == -1 ? writeTimeout : timeoutMs, timeUnit2).connectionPool(PaymentPoolProvider.getInstance().getConnectionPool()).build();
                }
            } else {
                matricesEventListener = request instanceof CJRCommonNetworkRequest ? ((CJRCommonNetworkRequest) request).getmMatricesEventListener() : null;
                if (matricesEventListener != null) {
                    long j12 = timeoutMs == -1 ? connectTimeout : timeoutMs;
                    TimeUnit timeUnit3 = TimeUnit.MILLISECONDS;
                    okHttpClientBuild = builderNewBuilder.connectTimeout(j12, timeUnit3).readTimeout(timeoutMs == -1 ? readTimeout : timeoutMs, timeUnit3).writeTimeout(timeoutMs == -1 ? writeTimeout : timeoutMs, timeUnit3).connectionPool(CommonPoolProvider.getInstance().getConnectionPool()).eventListener(matricesEventListener).build();
                } else {
                    long j13 = timeoutMs == -1 ? connectTimeout : timeoutMs;
                    TimeUnit timeUnit4 = TimeUnit.MILLISECONDS;
                    okHttpClientBuild = builderNewBuilder.connectTimeout(j13, timeUnit4).readTimeout(timeoutMs == -1 ? readTimeout : timeoutMs, timeUnit4).writeTimeout(timeoutMs == -1 ? writeTimeout : timeoutMs, timeUnit4).connectionPool(CommonPoolProvider.getInstance().getConnectionPool()).build();
                }
            }
            okhttp3.Request.Builder builderUrl = new okhttp3.Request.Builder().url(request.getUrl());
            if (CommonRequestUtils.INSTANCE.shouldInterceptRequest()) {
                builderUrl = NetworkModule.mockedResponseInterceptor.modifyRequest(request, builderUrl);
            }
            Map<String, String> headers = request.getHeaders();
            String str = "";
            for (String str2 : headers.keySet()) {
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(headers.get(str2))) {
                    String str3 = headers.get(str2);
                    String str4 = shouldRedactHeader(str2) ? "***REDACTED***" : str3;
                    builderUrl.addHeader(str2, str3);
                    if (FtRxP0tp.rjljd6i()) {
                        str = str + str2 + p497q7.SFMiYa.COLON + str4 + ", ";
                    }
                }
            }
            request.getUrl();
            for (String str5 : map.keySet()) {
                if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(map.get(str5))) {
                    headers.get(str5);
                    builderUrl.addHeader(str5, map.get(str5));
                }
            }
            setConnectionParametersForRequest(builderUrl, request);
            okhttp3.Request requestBuild = builderUrl.build();
            Call callNewCall = okHttpClientBuild.newCall(requestBuild);
            Objects.toString(okHttpClientBuild.dns());
            Objects.toString(requestBuild.url());
            Thread.currentThread().getId();
            request.getPriority().name();
            CJRVolley.getTimeDiffFromStart();
            if (matricesEventListener != null) {
                matricesEventListener.setCustomDNSUsed(usesMatricesTrackedAlternateDns(okHttpClientBuild.dns()));
            }
            Response responseExecute = FirebasePerfOkHttpClient.execute(callNewCall);
            if (request instanceof CJRCommonNetworkRequest) {
                ((CJRCommonNetworkRequest) request).setProtocol(responseExecute.protocol().getProtocol());
            }
            if (responseExecute != null && (handshake = responseExecute.handshake()) != null) {
                CipherSuite cipherSuite = handshake.cipherSuite();
                TlsVersion tlsVersion = handshake.tlsVersion();
                tlsVersion.toString();
                cipherSuite.toString();
                if (matricesEventListener != null) {
                    matricesEventListener.setTlsVersion(tlsVersion.toString());
                    matricesEventListener.setCipherSuite(cipherSuite.toString());
                }
            }
            int iCode = responseExecute.code();
            if (iCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            recordCustomDnsSuccess(request, matricesEventListener);
            if (responseExecute.body() != null && hasResponseBody(request.getMethod(), iCode)) {
                HttpResponse httpResponse = new HttpResponse(iCode, responseExecute.headers() != null ? convertHeaders(responseExecute.headers().toMultimap()) : null, (int) responseExecute.body().get$contentLength(), responseExecute.body().getBodySource().cSLNcU());
                if (networkCallback != null && (request instanceof CJRCommonNetworkRequest)) {
                    request.getUrl();
                    CellularNetworkHelper.release(((CJRCommonNetworkRequest) request).mContext, networkCallback);
                }
                return httpResponse;
            }
            HttpResponse httpResponse2 = new HttpResponse(iCode, responseExecute.headers() != null ? convertHeaders(responseExecute.headers().toMultimap()) : null);
            if (networkCallback != null && (request instanceof CJRCommonNetworkRequest)) {
                request.getUrl();
                CellularNetworkHelper.release(((CJRCommonNetworkRequest) request).mContext, networkCallback);
            }
            return httpResponse2;
        } catch (Throwable th2) {
            if (networkCallback != null && (request instanceof CJRCommonNetworkRequest)) {
                request.getUrl();
                CellularNetworkHelper.release(((CJRCommonNetworkRequest) request).mContext, networkCallback);
            }
            throw th2;
        }
    }

    public void setCertificatePinner(CertificatePinner certificatePinner) {
        this.mCertPinner = certificatePinner;
    }

    public static List<Header> convertHeaders(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                for (String str : entry.getValue()) {
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(new Header(entry.getKey(), str));
                    }
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void eszJ2B0a(String str) {
    }
}
