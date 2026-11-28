package com.paytm.sprint.sdk.network;

import com.paytm.sprint.sdk.ResponseResult;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/paytm/sprint/sdk/network/SprintNetworkDelegateCallback;", "Lcom/paytm/sprint/sdk/network/SprintNetworkDelegate;", "<init>", "()V", "execute", "", "request", "Lcom/paytm/sprint/sdk/network/NetworkRequest;", "callback", "Lcom/paytm/sprint/sdk/network/NetworkCallback;", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/network/NetworkResponse;", "(Lcom/paytm/sprint/sdk/network/NetworkRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SprintNetworkDelegateCallback implements SprintNetworkDelegate {
    public static final int $stable = 0;

    public static /* synthetic */ Object execute$suspendImpl(SprintNetworkDelegateCallback sprintNetworkDelegateCallback, NetworkRequest networkRequest, Continuation<? super ResponseResult<NetworkResponse>> continuation) throws Throwable {
        final VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        sprintNetworkDelegateCallback.execute(networkRequest, new NetworkCallback() { // from class: com.paytm.sprint.sdk.network.SprintNetworkDelegateCallback$execute$2$1
            @Override // com.paytm.sprint.sdk.network.NetworkCallback
            public void onError(NetworkError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                if (vI3TfJlk.isActive()) {
                    SFMiYa sFMiYa = vI3TfJlk;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(ResponseResult.INSTANCE.failure(new NetworkException(error))));
                }
            }

            @Override // com.paytm.sprint.sdk.network.NetworkCallback
            public void onSuccess(NetworkResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                if (vI3TfJlk.isActive()) {
                    SFMiYa sFMiYa = vI3TfJlk;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(ResponseResult.INSTANCE.success(response)));
                }
            }
        });
        vI3TfJlk.wtGiK9b(new Function1<Throwable, Unit>() { // from class: com.paytm.sprint.sdk.network.SprintNetworkDelegateCallback$execute$2$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }
        });
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // com.paytm.sprint.sdk.network.SprintNetworkDelegate
    public Object execute(NetworkRequest networkRequest, Continuation<? super ResponseResult<NetworkResponse>> continuation) {
        return execute$suspendImpl(this, networkRequest, continuation);
    }

    public abstract void execute(NetworkRequest request, NetworkCallback callback);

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
