package com.paytm.sprint.sdk.sdui.network;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.network.NetworkManager;
import com.paytm.sprint.sdk.network.NetworkResponse;
import com.paytm.sprint.sdk.sdui.dependencies.HttpClient;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\tH\u0096@¢\u0006\u0002\u0010\nJH\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\tH\u0086@¢\u0006\u0002\u0010\rJ:\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\tH\u0096@¢\u0006\u0002\u0010\u0010JT\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\tH\u0086@¢\u0006\u0002\u0010\u0011J\\\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\tH\u0086@¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/network/HttpClientProvider;", "Lcom/paytm/sprint/sdk/sdui/dependencies/HttpClient;", "<init>", "()V", CJRConstants.KEY_ACTION_GET, "Lcom/paytm/sprint/sdk/ResponseResult;", "", "url", "headers", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "metadata", "", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "post", ScanNPayPaymentsConstants.BODY, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "request", "method", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadJson", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpClientProvider implements HttpClient {
    public static final int $stable = 0;
    public static final HttpClientProvider INSTANCE = new HttpClientProvider();

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.network.HttpClientProvider$get$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.network.HttpClientProvider", f = "HttpClientProvider.kt", i = {}, l = {28}, m = CJRConstants.KEY_ACTION_GET, n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpClientProvider.this.get(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.network.HttpClientProvider$get$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.network.HttpClientProvider", f = "HttpClientProvider.kt", i = {}, l = {44}, m = CJRConstants.KEY_ACTION_GET, n = {}, s = {})
    public static final class AnonymousClass3 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpClientProvider.this.get(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.network.HttpClientProvider$post$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.network.HttpClientProvider", f = "HttpClientProvider.kt", i = {}, l = {60}, m = "post", n = {}, s = {})
    public static final class C25351 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C25351(Continuation<? super C25351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpClientProvider.this.post(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.network.HttpClientProvider$post$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.network.HttpClientProvider", f = "HttpClientProvider.kt", i = {}, l = {78}, m = "post", n = {}, s = {})
    public static final class C25363 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C25363(Continuation<? super C25363> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpClientProvider.this.post(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.network.HttpClientProvider$request$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.network.HttpClientProvider", f = "HttpClientProvider.kt", i = {}, l = {98}, m = "request", n = {}, s = {})
    public static final class C25371 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C25371(Continuation<? super C25371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpClientProvider.this.request(null, null, null, null, null, this);
        }
    }

    private HttpClientProvider() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object get$default(HttpClientProvider httpClientProvider, String str, Map map, Map map2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i10 & 4) != 0) {
            map2 = MapsKt.emptyMap();
        }
        return httpClientProvider.get(str, map, map2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String get$lambda$0(NetworkResponse it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getBody();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String get$lambda$1(NetworkResponse it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getBody();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object post$default(HttpClientProvider httpClientProvider, String str, String str2, Map map, Map map2, Continuation continuation, int i10, Object obj) {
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
        return httpClientProvider.post(str, str3, map3, map2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String post$lambda$2(NetworkResponse it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getBody();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String post$lambda$3(NetworkResponse it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getBody();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object request$default(HttpClientProvider httpClientProvider, String str, String str2, String str3, Map map, Map map2, Continuation continuation, int i10, Object obj) {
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
        return httpClientProvider.request(str, str2, str4, map3, map2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String request$lambda$4(NetworkResponse it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getBody();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.sprint.sdk.sdui.dependencies.HttpClient
    public Object get(String str, Map<String, String> map, Continuation<? super ResponseResult<String>> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            NetworkManager networkManager = NetworkManager.INSTANCE;
            Map<String, ? extends Object> mapEmptyMap = MapsKt.emptyMap();
            anonymousClass1.label = 1;
            obj = networkManager.get(str, map, mapEmptyMap, anonymousClass1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return ((ResponseResult) obj).map(new Function1() { // from class: com.paytm.sprint.sdk.sdui.network.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return HttpClientProvider.get$lambda$0((NetworkResponse) obj2);
            }
        });
    }

    public final Object loadJson(String str, Continuation<? super ResponseResult<String>> continuation) {
        return HttpClient.DefaultImpls.get$default(this, str, null, continuation, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.paytm.sprint.sdk.sdui.dependencies.HttpClient
    public Object post(String str, String str2, Map<String, String> map, Continuation<? super ResponseResult<String>> continuation) {
        C25351 c25351;
        if (continuation instanceof C25351) {
            c25351 = (C25351) continuation;
            int i10 = c25351.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25351.label = i10 - Integer.MIN_VALUE;
            } else {
                c25351 = new C25351(continuation);
            }
        } else {
            c25351 = new C25351(continuation);
        }
        C25351 c25352 = c25351;
        Object objPost = c25352.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c25352.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objPost);
            NetworkManager networkManager = NetworkManager.INSTANCE;
            Map<String, ? extends Object> mapEmptyMap = MapsKt.emptyMap();
            c25352.label = 1;
            objPost = networkManager.post(str, str2, map, mapEmptyMap, c25352);
            if (objPost == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPost);
        }
        return ((ResponseResult) objPost).map(new Function1() { // from class: com.paytm.sprint.sdk.sdui.network.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HttpClientProvider.post$lambda$2((NetworkResponse) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object request(String str, String str2, String str3, Map<String, String> map, Map<String, ? extends Object> map2, Continuation<? super ResponseResult<String>> continuation) {
        C25371 c25371;
        if (continuation instanceof C25371) {
            c25371 = (C25371) continuation;
            int i10 = c25371.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25371.label = i10 - Integer.MIN_VALUE;
            } else {
                c25371 = new C25371(continuation);
            }
        } else {
            c25371 = new C25371(continuation);
        }
        C25371 c25372 = c25371;
        Object objRequest = c25372.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c25372.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRequest);
            NetworkManager networkManager = NetworkManager.INSTANCE;
            c25372.label = 1;
            objRequest = networkManager.request(str, str2, str3, map, map2, c25372);
            if (objRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRequest);
        }
        return ((ResponseResult) objRequest).map(new Function1() { // from class: com.paytm.sprint.sdk.sdui.network.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HttpClientProvider.request$lambda$4((NetworkResponse) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object get(String str, Map<String, String> map, Map<String, ? extends Object> map2, Continuation<? super ResponseResult<String>> continuation) {
        AnonymousClass3 anonymousClass3;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i10 = anonymousClass3.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        Object obj = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass3.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            NetworkManager networkManager = NetworkManager.INSTANCE;
            anonymousClass3.label = 1;
            obj = networkManager.get(str, map, map2, anonymousClass3);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return ((ResponseResult) obj).map(new Function1() { // from class: com.paytm.sprint.sdk.sdui.network.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return HttpClientProvider.get$lambda$1((NetworkResponse) obj2);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object post(String str, String str2, Map<String, String> map, Map<String, ? extends Object> map2, Continuation<? super ResponseResult<String>> continuation) {
        C25363 c25363;
        if (continuation instanceof C25363) {
            c25363 = (C25363) continuation;
            int i10 = c25363.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25363.label = i10 - Integer.MIN_VALUE;
            } else {
                c25363 = new C25363(continuation);
            }
        } else {
            c25363 = new C25363(continuation);
        }
        C25363 c25364 = c25363;
        Object objPost = c25364.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c25364.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objPost);
            NetworkManager networkManager = NetworkManager.INSTANCE;
            c25364.label = 1;
            objPost = networkManager.post(str, str2, map, map2, c25364);
            if (objPost == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPost);
        }
        return ((ResponseResult) objPost).map(new Function1() { // from class: com.paytm.sprint.sdk.sdui.network.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HttpClientProvider.post$lambda$3((NetworkResponse) obj);
            }
        });
    }
}
