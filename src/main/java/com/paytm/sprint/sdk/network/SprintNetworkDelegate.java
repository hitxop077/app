package com.paytm.sprint.sdk.network;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0007J,\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004H\u0016¨\u0006\u0013"}, d2 = {"Lcom/paytm/sprint/sdk/network/SprintNetworkDelegate;", "", "execute", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/network/NetworkResponse;", "request", "Lcom/paytm/sprint/sdk/network/NetworkRequest;", "(Lcom/paytm/sprint/sdk/network/NetworkRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeBinary", "", "shouldRetry", "Lcom/paytm/sprint/sdk/network/RetryConfig;", "response", AddMoneyConstants.THIRD_PARTY_ERROR, "", "attemptNumber", "", "transformRequest", "transformResponse", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SprintNetworkDelegate {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object executeBinary(SprintNetworkDelegate sprintNetworkDelegate, NetworkRequest networkRequest, Continuation<? super ResponseResult<byte[]>> continuation) {
            return ResponseResult.INSTANCE.failure(new SprintNetworkBinaryUnsupportedException());
        }

        public static RetryConfig shouldRetry(SprintNetworkDelegate sprintNetworkDelegate, NetworkRequest request, NetworkResponse networkResponse, Throwable error, int i10) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(error, "error");
            return null;
        }

        public static NetworkRequest transformRequest(SprintNetworkDelegate sprintNetworkDelegate, NetworkRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return request;
        }

        public static NetworkResponse transformResponse(SprintNetworkDelegate sprintNetworkDelegate, NetworkRequest request, NetworkResponse response) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(response, "response");
            return response;
        }
    }

    Object execute(NetworkRequest networkRequest, Continuation<? super ResponseResult<NetworkResponse>> continuation);

    Object executeBinary(NetworkRequest networkRequest, Continuation<? super ResponseResult<byte[]>> continuation);

    RetryConfig shouldRetry(NetworkRequest request, NetworkResponse response, Throwable error, int attemptNumber);

    NetworkRequest transformRequest(NetworkRequest request);

    NetworkResponse transformResponse(NetworkRequest request, NetworkResponse response);
}
