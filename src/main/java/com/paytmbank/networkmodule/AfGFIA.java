package com.paytmbank.networkmodule;

import android.text.TextUtils;
import com.android.volley.AuthFailureError;
import com.android.volley.Header;
import com.android.volley.Request;
import com.android.volley.toolbox.HttpResponse;
import com.android.volley.toolbox.HurlStack;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.paytmbank.networkmodule.utils.PBNetworkCommonRequestUtils;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.X509TrustManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.CipherSuite;
import okhttp3.Dns;
import okhttp3.FormBody;
import okhttp3.Handshake;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.TlsVersion;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AfGFIA extends HurlStack {
    public final CertificatePinner aXYSYCVY;
    public final OkHttpClient eszJ2B0a;

    public AfGFIA(X509TrustManager x509TrustManager, CertificatePinner certificatePinner) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        if (x509TrustManager != null) {
            builder.sslSocketFactory(new CPitRVD(x509TrustManager), x509TrustManager);
        }
        if (certificatePinner != null) {
            this.aXYSYCVY = certificatePinner;
        }
        if (PBNetworkModule.isDebug() && PBNetworkModule.getNetworkLoggingEnable()) {
            ZnYtB8l znYtB8l = new ZnYtB8l(PBNetworkModule.getNetworkLoggingHostFilter(), new AL02fFI() { // from class: com.paytmbank.networkmodule.Qq2TyU2J
                @Override // com.paytmbank.networkmodule.AL02fFI
                public final void a(String str) {
                    AfGFIA.eLbhX59K(str);
                }
            });
            ZTkvew3 level = ZTkvew3.BODY;
            Intrinsics.checkNotNullParameter(level, "level");
            znYtB8l.zDWsfFRp = level;
            builder.addInterceptor(znYtB8l);
        }
        if (PBNetworkModule.getGaid() != null) {
            builder.addInterceptor(new TPlO3());
            PBNetworkModule.getGaid();
        }
        if (PBNetworkModule.getUserAgent() != null) {
            builder.addInterceptor(new ZIAa4n());
            PBNetworkModule.getUserAgent();
        }
        this.eszJ2B0a = builder.build();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006c  */
    public static RequestBody aXYSYCVY(Request request) throws AuthFailureError {
        RequestBody requestBodyCreate;
        byte[] body = request.getBody();
        if (body == null) {
            body = new byte[0];
        }
        MediaType mediaType = MediaType.parse(PBNetworkCommonRequestUtils.INSTANCE.getRequestBodyContentType(request.getHeaders(), request.getBodyContentType()).toLowerCase());
        if (request instanceof PBCommonNetworkRequest) {
            PBCommonNetworkRequest pBCommonNetworkRequest = (PBCommonNetworkRequest) request;
            if (pBCommonNetworkRequest.getParams() == null || mediaType == null || !mediaType.subtype().equals("x-www-form-urlencoded")) {
                requestBodyCreate = RequestBody.create(mediaType, body);
            } else {
                FormBody.Builder builder = new FormBody.Builder();
                for (Map.Entry<String, String> entry : pBCommonNetworkRequest.getParams().entrySet()) {
                    builder.add(entry.getKey(), entry.getValue());
                }
                requestBodyCreate = builder.build();
            }
        } else {
            requestBodyCreate = RequestBody.create(mediaType, body);
        }
        Objects.toString(mediaType);
        return requestBodyCreate;
    }

    public static ArrayList eszJ2B0a(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                for (String str : (List) entry.getValue()) {
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(new Header((String) entry.getKey(), str));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.android.volley.toolbox.HurlStack, com.android.volley.toolbox.BaseHttpStack
    public final HttpResponse executeRequest(Request request, Map map) throws IOException, AuthFailureError {
        int readTimeout;
        int connectTimeout;
        int writeTimeout;
        ItX6BnZf itX6BnZf;
        OkHttpClient okHttpClientBuild;
        Handshake handshake;
        int timeoutMs = request.getTimeoutMs();
        OkHttpClient.Builder builderNewBuilder = this.eszJ2B0a.newBuilder();
        Lazy lazy = GU39Hcg.eszJ2B0a;
        if (GU39Hcg.eLbhX59K(request.getUrl())) {
            builderNewBuilder.dns((Dns) GU39Hcg.eszJ2B0a.getValue());
        } else if (PBNetworkModule.isCustomResolver() && (request instanceof PBCommonNetworkRequest) && ((PBCommonNetworkRequest) request).isCustomDNSEnabled) {
            builderNewBuilder.dns((Dns) GU39Hcg.eszJ2B0a.getValue());
            request.getUrl();
        }
        boolean z10 = request instanceof PBCommonNetworkRequest;
        if (z10 && (((PBCommonNetworkRequest) request).getRetryPolicy() instanceof PBNetworkRetryPolicy)) {
            PBNetworkRetryPolicy pBNetworkRetryPolicy = (PBNetworkRetryPolicy) request.getRetryPolicy();
            connectTimeout = pBNetworkRetryPolicy.getConnectTimeout();
            writeTimeout = pBNetworkRetryPolicy.getWriteTimeout();
            readTimeout = pBNetworkRetryPolicy.getReadTimeout();
        } else {
            readTimeout = 0;
            connectTimeout = 0;
            writeTimeout = 0;
        }
        CertificatePinner certificatePinner = this.aXYSYCVY;
        if (certificatePinner != null) {
            builderNewBuilder.certificatePinner(certificatePinner);
        }
        String url = request.getUrl();
        if (TextUtils.isEmpty(url) || TextUtils.isEmpty(PBNetworkModule.getPaymentUrlDomain()) || !url.startsWith(PBNetworkModule.getPaymentUrlDomain())) {
            itX6BnZf = z10 ? ((PBCommonNetworkRequest) request).getmMatricesEventListener() : null;
            if (itX6BnZf != null) {
                long j10 = timeoutMs == -1 ? connectTimeout : timeoutMs;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                okHttpClientBuild = builderNewBuilder.connectTimeout(j10, timeUnit).readTimeout(timeoutMs == -1 ? readTimeout : timeoutMs, timeUnit).writeTimeout(timeoutMs == -1 ? writeTimeout : timeoutMs, timeUnit).connectionPool(FjjWA4N.aXYSYCVY.eszJ2B0a()).eventListener(itX6BnZf).build();
            } else {
                long j11 = timeoutMs == -1 ? connectTimeout : timeoutMs;
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                okHttpClientBuild = builderNewBuilder.connectTimeout(j11, timeUnit2).readTimeout(timeoutMs == -1 ? readTimeout : timeoutMs, timeUnit2).writeTimeout(timeoutMs == -1 ? writeTimeout : timeoutMs, timeUnit2).connectionPool(FjjWA4N.aXYSYCVY.eszJ2B0a()).build();
            }
        } else {
            itX6BnZf = z10 ? ((PBCommonNetworkRequest) request).getmMatricesEventListener() : null;
            if (itX6BnZf != null) {
                long j12 = timeoutMs == -1 ? connectTimeout : timeoutMs;
                TimeUnit timeUnit3 = TimeUnit.MILLISECONDS;
                OkHttpClient.Builder builderWriteTimeout = builderNewBuilder.connectTimeout(j12, timeUnit3).readTimeout(timeoutMs == -1 ? readTimeout : timeoutMs, timeUnit3).writeTimeout(timeoutMs == -1 ? writeTimeout : timeoutMs, timeUnit3);
                RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
                rNKsLmd.eszJ2B0a.connectionCount();
                rNKsLmd.eszJ2B0a.idleConnectionCount();
                okHttpClientBuild = builderWriteTimeout.connectionPool(rNKsLmd.eszJ2B0a).eventListener(itX6BnZf).build();
            } else {
                long j13 = timeoutMs == -1 ? connectTimeout : timeoutMs;
                TimeUnit timeUnit4 = TimeUnit.MILLISECONDS;
                OkHttpClient.Builder builderWriteTimeout2 = builderNewBuilder.connectTimeout(j13, timeUnit4).readTimeout(timeoutMs == -1 ? readTimeout : timeoutMs, timeUnit4).writeTimeout(timeoutMs == -1 ? writeTimeout : timeoutMs, timeUnit4);
                RNKsLmd rNKsLmd2 = RNKsLmd.aXYSYCVY;
                rNKsLmd2.eszJ2B0a.connectionCount();
                rNKsLmd2.eszJ2B0a.idleConnectionCount();
                okHttpClientBuild = builderWriteTimeout2.connectionPool(rNKsLmd2.eszJ2B0a).build();
            }
        }
        okhttp3.Request.Builder builder = new okhttp3.Request.Builder().url(request.getUrl());
        if (PBNetworkModule.isDebug() && PBNetworkModule.isResponseIntercepted().booleanValue()) {
            ((ZKBAd) PBNetworkModule.PB_NETWORK_MOCKED_RESPONSE_INTERCEPTOR).getClass();
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(builder, "builder");
        }
        Map<String, String> headers = request.getHeaders();
        for (String str : headers.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(headers.get(str))) {
                headers.get(str);
                builder.addHeader(str, headers.get(str));
            }
        }
        for (String str2 : map.keySet()) {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty((CharSequence) map.get(str2))) {
                headers.get(str2);
                builder.addHeader(str2, (String) map.get(str2));
            }
        }
        switch (request.getMethod()) {
            case -1:
                byte[] postBody = request.getPostBody();
                if (postBody != null) {
                    builder.post(RequestBody.create(MediaType.parse(request.getPostBodyContentType()), postBody));
                }
                break;
            case 0:
                builder.get();
                break;
            case 1:
                builder.post(aXYSYCVY(request));
                break;
            case 2:
                builder.put(aXYSYCVY(request));
                break;
            case 3:
                builder.delete();
                break;
            case 4:
                builder.head();
                break;
            case 5:
                builder.method("OPTIONS", null);
                break;
            case 6:
                builder.method("TRACE", null);
                break;
            case 7:
                builder.patch(aXYSYCVY(request));
                break;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
        okhttp3.Request requestBuild = builder.build();
        Call callNewCall = okHttpClientBuild.newCall(requestBuild);
        Objects.toString(okHttpClientBuild.dns());
        Objects.toString(requestBuild.url());
        Thread.currentThread().getId();
        request.getPriority().name();
        PBNetworkVolley.getTimeDiffFromStart();
        if (itX6BnZf != null) {
            if (okHttpClientBuild.dns() instanceof EY5bX) {
                itX6BnZf.mK94T = true;
            } else {
                itX6BnZf.mK94T = false;
            }
        }
        Response responseExecute = FirebasePerfOkHttpClient.execute(callNewCall);
        if (z10) {
            ((PBCommonNetworkRequest) request).setProtocol(responseExecute.protocol().getProtocol());
        }
        if (responseExecute != null && (handshake = responseExecute.handshake()) != null) {
            CipherSuite cipherSuite = handshake.cipherSuite();
            TlsVersion tlsVersion = handshake.tlsVersion();
            tlsVersion.toString();
            cipherSuite.toString();
            if (itX6BnZf != null) {
                itX6BnZf.sMxPLer = tlsVersion.toString();
                itX6BnZf.c1pvtY = cipherSuite.toString();
            }
        }
        int iCode = responseExecute.code();
        if (iCode == -1) {
            throw new IOException("Could not retrieve response code from HttpUrlConnection.");
        }
        if (PBNetworkModule.isCustomResolver() && z10 && ((PBCommonNetworkRequest) request).isCustomDNSEnabled) {
            Lazy lazy2 = GU39Hcg.eszJ2B0a;
            if (!GU39Hcg.eLbhX59K(request.getUrl())) {
                GU39Hcg.aXYSYCVY(request.getUrl());
                request.getUrl();
            }
        }
        if (responseExecute.body() == null || request.getMethod() == 4 || ((100 <= iCode && iCode < 200) || iCode == 204 || iCode == 304)) {
            return new HttpResponse(iCode, responseExecute.headers() != null ? eszJ2B0a(responseExecute.headers().toMultimap()) : null);
        }
        return new HttpResponse(iCode, responseExecute.headers() != null ? eszJ2B0a(responseExecute.headers().toMultimap()) : null, (int) responseExecute.body().get$contentLength(), responseExecute.body().getBodySource().cSLNcU());
    }

    public static /* synthetic */ void eLbhX59K(String str) {
    }
}
