package com.paytm.network.sse;

import com.paytm.network.utils.AdIdHeaderInterceptor;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.SSLPinningUtils;
import com.paytm.network.utils.UserAgentInterceptor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.CertificatePinner;
import okhttp3.ConnectionPool;
import okhttp3.CookieJar;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\t\u001a\u00020\u0005H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/paytm/network/sse/SseClientProvider;", "", "<init>", "()V", "cachedClient", "Lokhttp3/OkHttpClient;", "client", "evictIdle", "", "build", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SseClientProvider {
    public static final SseClientProvider INSTANCE = new SseClientProvider();
    private static volatile OkHttpClient cachedClient;

    private SseClientProvider() {
    }

    private final OkHttpClient build() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient.Builder builderConnectionPool = builder.connectionPool(new ConnectionPool(0, 1L, timeUnit));
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        OkHttpClient.Builder builderCookieJar = builderConnectionPool.connectTimeout(10L, timeUnit2).writeTimeout(10L, timeUnit2).readTimeout(60L, timeUnit2).callTimeout(0L, timeUnit).retryOnConnectionFailure(false).cookieJar(CookieJar.NO_COOKIES);
        Dispatcher dispatcher = new Dispatcher();
        dispatcher.setMaxRequests(NetworkModule.getSseMaxRequests());
        dispatcher.setMaxRequestsPerHost(NetworkModule.getSseMaxRequestsPerHost());
        OkHttpClient.Builder builderPingInterval = builderCookieJar.dispatcher(dispatcher).pingInterval(0L, timeUnit);
        if (NetworkModule.getGaid() != null) {
            builderPingInterval.addInterceptor(new AdIdHeaderInterceptor());
        }
        if (NetworkModule.getUserAgent() != null) {
            builderPingInterval.addInterceptor(new UserAgentInterceptor());
        }
        if (NetworkModule.isDebug()) {
            Yq.MY3jR mY3jR = new Yq.MY3jR(new Yq.MY3jR.RFQ3AA8() { // from class: com.paytm.network.sse.AAnYcst
                @Override // Yq.MY3jR.RFQ3AA8
                public final void log(String str) {
                    Intrinsics.checkNotNullParameter(str, "message");
                }
            });
            mY3jR.eLbhX59K(Yq.MY3jR.AAnYcst.HEADERS);
            mY3jR.ivfTYNl("Authorization");
            mY3jR.ivfTYNl("Cookie");
            mY3jR.ivfTYNl("x-auth-integrity");
            builderPingInterval.addInterceptor(mY3jR);
        }
        CertificatePinner certificatePinnerBuildCertificatePinner = SSLPinningUtils.buildCertificatePinner(NetworkModule.getContext());
        if (certificatePinnerBuildCertificatePinner != null) {
            builderPingInterval.certificatePinner(certificatePinnerBuildCertificatePinner);
        }
        return builderPingInterval.build();
    }

    public final OkHttpClient client() {
        OkHttpClient okHttpClient = cachedClient;
        if (okHttpClient != null) {
            return okHttpClient;
        }
        synchronized (this) {
            OkHttpClient okHttpClient2 = cachedClient;
            if (okHttpClient2 != null) {
                return okHttpClient2;
            }
            OkHttpClient okHttpClientBuild = INSTANCE.build();
            cachedClient = okHttpClientBuild;
            okHttpClientBuild.dispatcher().getMaxRequests();
            okHttpClientBuild.dispatcher().getMaxRequestsPerHost();
            okHttpClientBuild.callTimeoutMillis();
            okHttpClientBuild.readTimeoutMillis();
            okHttpClientBuild.interceptors().size();
            StringsKt.contains$default((CharSequence) okHttpClientBuild.certificatePinner().toString(), (CharSequence) p497q7.SFMiYa.KEY_PIN, false, 2, (Object) null);
            return okHttpClientBuild;
        }
    }

    public final void evictIdle() {
        ConnectionPool connectionPool;
        OkHttpClient okHttpClient = cachedClient;
        if (okHttpClient == null || (connectionPool = okHttpClient.connectionPool()) == null) {
            return;
        }
        connectionPool.idleConnectionCount();
        connectionPool.evictAll();
    }
}
