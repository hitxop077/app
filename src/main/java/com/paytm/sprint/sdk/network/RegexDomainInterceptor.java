package com.paytm.sprint.sdk.network;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/paytm/sprint/sdk/network/RegexDomainInterceptor;", "Lcom/paytm/sprint/sdk/network/SprintDomainRequestInterceptor;", "pattern", "", "transform", "Lkotlin/Function1;", "Lcom/paytm/sprint/sdk/network/NetworkRequest;", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "regex", "Lkotlin/text/Regex;", "matches", "", "url", "intercept", "request", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RegexDomainInterceptor implements SprintDomainRequestInterceptor {
    public static final int $stable = 8;
    private final String pattern;
    private final Regex regex;
    private final Function1<NetworkRequest, NetworkRequest> transform;

    /* JADX WARN: Multi-variable type inference failed */
    public RegexDomainInterceptor(String pattern, Function1<? super NetworkRequest, NetworkRequest> transform) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.pattern = pattern;
        this.transform = transform;
        this.regex = new Regex(pattern);
    }

    @Override // com.paytm.sprint.sdk.network.SprintRequestInterceptor
    public NetworkRequest intercept(NetworkRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.transform.invoke(request);
    }

    @Override // com.paytm.sprint.sdk.network.SprintDomainRequestInterceptor
    public boolean matches(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.regex.matches(url);
    }
}
