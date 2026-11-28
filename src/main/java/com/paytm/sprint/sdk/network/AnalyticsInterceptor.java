package com.paytm.sprint.sdk.network;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B3\u0012*\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016R2\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0005\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/paytm/sprint/sdk/network/AnalyticsInterceptor;", "Lcom/paytm/sprint/sdk/network/SprintRequestInterceptor;", "trackFunction", "Lkotlin/Function3;", "", "", "", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "intercept", "Lcom/paytm/sprint/sdk/network/NetworkRequest;", "request", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnalyticsInterceptor implements SprintRequestInterceptor {
    public static final int $stable = 0;
    private final Function3<String, String, Map<String, String>, Unit> trackFunction;

    /* JADX WARN: Multi-variable type inference failed */
    public AnalyticsInterceptor(Function3<? super String, ? super String, ? super Map<String, String>, Unit> trackFunction) {
        Intrinsics.checkNotNullParameter(trackFunction, "trackFunction");
        this.trackFunction = trackFunction;
    }

    @Override // com.paytm.sprint.sdk.network.SprintRequestInterceptor
    public NetworkRequest intercept(NetworkRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.trackFunction.invoke(request.getMethod().name(), request.getUrl(), request.getHeaders());
        return request;
    }
}
