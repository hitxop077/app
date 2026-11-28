package com.paytm.sprint.sdk.network;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scannpay.BR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u0011J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017JH\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0019\u001a\u00020\u00112\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001b2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u001bH\u0086@¢\u0006\u0002\u0010\u001dJT\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0019\u001a\u00020\u00112\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00112\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001b2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u001bH\u0086@¢\u0006\u0002\u0010 J\\\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00112\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001b2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u001bH\u0086@¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/paytm/sprint/sdk/network/NetworkManager;", "", "<init>", "()V", "delegate", "Lcom/paytm/sprint/sdk/network/SprintNetworkDelegate;", "config", "Lcom/paytm/sprint/sdk/SprintConfig;", "interceptorChain", "Lcom/paytm/sprint/sdk/network/InterceptorChain;", "isInitialized", "", "initialize", "", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "hasCustomDelegate", "getDelegateName", "", "execute", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/network/NetworkResponse;", "request", "Lcom/paytm/sprint/sdk/network/NetworkRequest;", "(Lcom/paytm/sprint/sdk/network/NetworkRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CJRConstants.KEY_ACTION_GET, "url", "headers", "", "metadata", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "post", ScanNPayPaymentsConstants.BODY, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "method", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "log", "message", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkManager {
    private static SprintConfig config;
    private static InterceptorChain interceptorChain;
    private static boolean isInitialized;
    public static final NetworkManager INSTANCE = new NetworkManager();
    private static SprintNetworkDelegate delegate = new FailingNetworkDelegate("NetworkManager not initialized. Call SprintSDK.init() first.");
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.network.NetworkManager$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.network.NetworkManager", f = "NetworkManager.kt", i = {1}, l = {BR.viewModel, 142}, m = "execute", n = {"result"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetworkManager.this.execute(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.network.NetworkManager$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lcom/paytm/sprint/sdk/network/NetworkResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.network.NetworkManager$execute$2", f = "NetworkManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<NetworkResponse, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NetworkResponse networkResponse, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(networkResponse, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NetworkResponse networkResponse = (NetworkResponse) this.L$0;
            NetworkManager.INSTANCE.log("Request successful: " + networkResponse.getStatusCode());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.network.NetworkManager$execute$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", AddMoneyConstants.THIRD_PARTY_ERROR, ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.network.NetworkManager$execute$3", f = "NetworkManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Throwable th2 = (Throwable) this.L$0;
            NetworkManager.INSTANCE.log("Request failed: " + th2.getMessage());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Throwable th2, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(th2, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private NetworkManager() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object get$default(NetworkManager networkManager, String str, Map map, Map map2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i10 & 4) != 0) {
            map2 = MapsKt.emptyMap();
        }
        return networkManager.get(str, map, map2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String message) {
        SprintLogger.INSTANCE.d("SprintNetwork", message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object post$default(NetworkManager networkManager, String str, String str2, Map map, Map map2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        Map map3 = map;
        if ((i10 & 8) != 0) {
            map2 = MapsKt.emptyMap();
        }
        return networkManager.post(str, str3, map3, map2, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object request$default(NetworkManager networkManager, String str, String str2, String str3, Map map, Map map2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        String str4 = str3;
        if ((i10 & 8) != 0) {
            map = MapsKt.emptyMap();
        }
        Map map3 = map;
        if ((i10 & 16) != 0) {
            map2 = MapsKt.emptyMap();
        }
        return networkManager.request(str, str2, str4, map3, map2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object execute(NetworkRequest networkRequest, Continuation<? super ResponseResult<NetworkResponse>> continuation) {
        AnonymousClass1 anonymousClass1;
        NetworkRequest networkRequestApply;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objExecute = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objExecute);
            log("Executing request: " + networkRequest.getMethod() + " " + networkRequest.getUrl());
            InterceptorChain interceptorChain2 = interceptorChain;
            if (interceptorChain2 == null || (networkRequestApply = interceptorChain2.apply(networkRequest)) == null) {
                networkRequestApply = networkRequest;
            }
            if (!Intrinsics.areEqual(networkRequestApply, networkRequest)) {
                log("Request transformed: " + networkRequest.getMethod() + " -> " + networkRequestApply.getMethod() + ", URL: " + networkRequestApply.getUrl());
            }
            SprintNetworkDelegate sprintNetworkDelegate = delegate;
            anonymousClass1.label = 1;
            objExecute = sprintNetworkDelegate.execute(networkRequestApply, anonymousClass1);
            if (objExecute != coroutine_suspended) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResponseResult responseResult = (ResponseResult) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objExecute);
            return responseResult;
        }
        ResultKt.throwOnFailure(objExecute);
        ResponseResult responseResult2 = (ResponseResult) objExecute;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(null);
        anonymousClass1.L$0 = responseResult2;
        anonymousClass1.label = 2;
        return responseResult2.fold(anonymousClass2, anonymousClass3, anonymousClass1) == coroutine_suspended ? coroutine_suspended : responseResult2;
    }

    public final Object get(String str, Map<String, String> map, Map<String, ? extends Object> map2, Continuation<? super ResponseResult<NetworkResponse>> continuation) {
        NetworkRequest.Builder builderMetadata = NetworkRequest.INSTANCE.builder().url(str).method(HttpMethod.GET).headers(map).metadata(map2);
        SprintConfig sprintConfig = config;
        return execute(builderMetadata.timeout(sprintConfig != null ? sprintConfig.getDefaultTimeout() : 30000L).build(), continuation);
    }

    public final String getDelegateName() {
        if (!isInitialized) {
            return "Not Initialized";
        }
        String simpleName = Reflection.getOrCreateKotlinClass(delegate.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = "Unknown Delegate";
        }
        if (hasCustomDelegate()) {
            return simpleName;
        }
        return simpleName + " (Default)";
    }

    public final boolean hasCustomDelegate() {
        SprintConfig sprintConfig = config;
        return sprintConfig != null && sprintConfig.hasCustomNetworkDelegate();
    }

    public final void initialize(SprintConfig config2) {
        String str;
        Intrinsics.checkNotNullParameter(config2, "config");
        config = config2;
        delegate = config2.getNetworkDelegate();
        interceptorChain = config2.getInterceptorChain();
        isInitialized = true;
        String str2 = config2.hasCustomNetworkDelegate() ? "custom" : "none (FailingNetworkDelegate)";
        if (config2.hasInterceptors()) {
            InterceptorChain interceptorChain2 = config2.getInterceptorChain();
            str = " with " + (interceptorChain2 != null ? interceptorChain2.size() : 0) + " interceptor(s)";
        } else {
            str = "";
        }
        log("NetworkManager initialized with delegate: " + str2 + str);
    }

    public final boolean isInitialized() {
        return isInitialized;
    }

    public final Object post(String str, String str2, Map<String, String> map, Map<String, ? extends Object> map2, Continuation<? super ResponseResult<NetworkResponse>> continuation) {
        NetworkRequest.Builder builderMetadata = NetworkRequest.INSTANCE.builder().url(str).method(HttpMethod.POST).body(str2).headers(map).metadata(map2);
        SprintConfig sprintConfig = config;
        return execute(builderMetadata.timeout(sprintConfig != null ? sprintConfig.getDefaultTimeout() : 30000L).build(), continuation);
    }

    public final Object request(String str, String str2, String str3, Map<String, String> map, Map<String, ? extends Object> map2, Continuation<? super ResponseResult<NetworkResponse>> continuation) {
        try {
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            NetworkRequest.Builder builderMetadata = NetworkRequest.INSTANCE.builder().url(str2).method(HttpMethod.valueOf(upperCase)).body(str3).headers(map).metadata(map2);
            SprintConfig sprintConfig = config;
            return execute(builderMetadata.timeout(sprintConfig != null ? sprintConfig.getDefaultTimeout() : 30000L).build(), continuation);
        } catch (IllegalArgumentException unused) {
            return ResponseResult.INSTANCE.failure(new NetworkException(new NetworkError(-1, "Unsupported HTTP method: " + str, null, 4, null)));
        }
    }

    public final void reset() {
        delegate = new FailingNetworkDelegate("NetworkManager not initialized. Call SprintSDK.init() first.");
        config = null;
        interceptorChain = null;
        isInitialized = false;
    }
}
