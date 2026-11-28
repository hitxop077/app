package com.paytm.network.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/paytm/network/utils/UserAgentInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAgentInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (!StringsKt.equals(NetworkModule.getNetworkStackUsed(), CJRNetworkConstants.KEY_OKHTTP_STACK, true)) {
            NetworkModule.setNetworkStackUsed(CJRNetworkConstants.KEY_OKHTTP_STACK);
            if (NetworkModule.getProvider() != null) {
                NetworkModule.getProvider().resetUserAgent();
            }
        }
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        String userAgent = NetworkModule.getUserAgent();
        Intrinsics.checkNotNullExpressionValue(userAgent, "getUserAgent(...)");
        return chain.proceed(builderNewBuilder.header("User-Agent", userAgent).build());
    }
}
