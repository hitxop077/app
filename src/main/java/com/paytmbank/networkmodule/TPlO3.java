package com.paytmbank.networkmodule;

import com.paytmbank.networkmodule.utils.PBNetworkModule;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class TPlO3 implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        String gaid = PBNetworkModule.getGaid();
        Intrinsics.checkNotNullExpressionValue(gaid, "getGaid(...)");
        return chain.proceed(builderNewBuilder.header("Advertising_ID", gaid).method(request.method(), request.body()).build());
    }
}
