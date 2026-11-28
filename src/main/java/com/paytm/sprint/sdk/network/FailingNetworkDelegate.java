package com.paytm.sprint.sdk.network;

import com.paytm.sprint.sdk.ResponseResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/paytm/sprint/sdk/network/FailingNetworkDelegate;", "Lcom/paytm/sprint/sdk/network/SprintNetworkDelegate;", "errorMessage", "", "<init>", "(Ljava/lang/String;)V", "execute", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/network/NetworkResponse;", "request", "Lcom/paytm/sprint/sdk/network/NetworkRequest;", "(Lcom/paytm/sprint/sdk/network/NetworkRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FailingNetworkDelegate implements SprintNetworkDelegate {
    public static final int $stable = 0;
    private final String errorMessage;

    public FailingNetworkDelegate() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.paytm.sprint.sdk.network.SprintNetworkDelegate
    public Object execute(NetworkRequest networkRequest, Continuation<? super ResponseResult<NetworkResponse>> continuation) {
        return ResponseResult.INSTANCE.failure(new NetworkException(NetworkError.Companion.unknown$default(NetworkError.INSTANCE, this.errorMessage, null, 2, null)));
    }

    @Override // com.paytm.sprint.sdk.network.SprintNetworkDelegate
    public Object executeBinary(NetworkRequest networkRequest, Continuation<? super ResponseResult<byte[]>> continuation) {
        return SprintNetworkDelegate.DefaultImpls.executeBinary(this, networkRequest, continuation);
    }

    @Override // com.paytm.sprint.sdk.network.SprintNetworkDelegate
    public RetryConfig shouldRetry(NetworkRequest networkRequest, NetworkResponse networkResponse, Throwable th2, int i10) {
        return SprintNetworkDelegate.DefaultImpls.shouldRetry(this, networkRequest, networkResponse, th2, i10);
    }

    @Override // com.paytm.sprint.sdk.network.SprintNetworkDelegate
    public NetworkRequest transformRequest(NetworkRequest networkRequest) {
        return SprintNetworkDelegate.DefaultImpls.transformRequest(this, networkRequest);
    }

    @Override // com.paytm.sprint.sdk.network.SprintNetworkDelegate
    public NetworkResponse transformResponse(NetworkRequest networkRequest, NetworkResponse networkResponse) {
        return SprintNetworkDelegate.DefaultImpls.transformResponse(this, networkRequest, networkResponse);
    }

    public FailingNetworkDelegate(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.errorMessage = errorMessage;
    }

    public /* synthetic */ FailingNetworkDelegate(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "Network delegate not configured" : str);
    }
}
