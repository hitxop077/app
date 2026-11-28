package com.paytm.sprint.sdk.network;

import com.paytm.sprint.sdk.ResponseResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/network/NoOpNetworkDelegate;", "Lcom/paytm/sprint/sdk/network/SprintNetworkDelegate;", "<init>", "()V", "execute", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/network/NetworkResponse;", "request", "Lcom/paytm/sprint/sdk/network/NetworkRequest;", "(Lcom/paytm/sprint/sdk/network/NetworkRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoOpNetworkDelegate implements SprintNetworkDelegate {
    public static final int $stable = 0;

    @Override // com.paytm.sprint.sdk.network.SprintNetworkDelegate
    public Object execute(NetworkRequest networkRequest, Continuation<? super ResponseResult<NetworkResponse>> continuation) {
        return ResponseResult.INSTANCE.success(NetworkResponse.Companion.success$default(NetworkResponse.INSTANCE, "{}", 0, null, 6, null));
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
}
