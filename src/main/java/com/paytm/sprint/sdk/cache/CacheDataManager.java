package com.paytm.sprint.sdk.cache;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.sdui.actions.DataConfig;
import com.paytm.sprint.sdk.sdui.actions.LayoutConfig;
import com.paytm.sprint.sdk.sdui.dependencies.CacheService;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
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
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0006\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0006\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001bJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001c\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u001dJ$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010 J$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010!J\u0010\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/paytm/sprint/sdk/cache/CacheDataManager;", "Lcom/paytm/sprint/sdk/sdui/dependencies/CacheService;", "<init>", "()V", "delegate", "Lcom/paytm/sprint/sdk/cache/SprintCacheDataDelegate;", "config", "Lcom/paytm/sprint/sdk/SprintConfig;", "isInitialized", "", "initialize", "", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "hasCustomDelegate", "getDelegateName", "", "fetch", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/cache/CacheDataResponse;", "request", "Lcom/paytm/sprint/sdk/cache/CacheRequest;", "(Lcom/paytm/sprint/sdk/cache/CacheRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchLayout", "Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "(Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchData", "Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "(Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", SFConstants.ACTION_UPDATE_CACHE_HOME, "jsonBody", "(Lcom/paytm/sprint/sdk/cache/CacheRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "log", "message", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CacheDataManager implements CacheService {
    private static SprintConfig config;
    private static boolean isInitialized;
    public static final CacheDataManager INSTANCE = new CacheDataManager();
    private static SprintCacheDataDelegate delegate = PlatformJsonLoaderCacheDelegate.INSTANCE;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.cache.CacheDataManager$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.cache.CacheDataManager", f = "CacheDataManager.kt", i = {0, 1}, l = {119, 121}, m = "fetch", n = {"request", "result"}, s = {"L$0", "L$0"})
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
            return CacheDataManager.this.fetch((CacheRequest) null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.cache.CacheDataManager$fetch$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lcom/paytm/sprint/sdk/cache/CacheDataResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.cache.CacheDataManager$fetch$2", f = "CacheDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CacheDataResponse, Continuation<? super Unit>, Object> {
        final /* synthetic */ CacheRequest $request;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CacheRequest cacheRequest, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = cacheRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$request, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CacheDataResponse cacheDataResponse, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(cacheDataResponse, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CacheDataResponse cacheDataResponse = (CacheDataResponse) this.L$0;
            CacheDataManager.INSTANCE.log("Cache fetch successful: tag=" + this.$request.getTag() + ", url=" + this.$request.getUrl() + " (type: " + cacheDataResponse.getCacheType() + ")");
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.cache.CacheDataManager$fetch$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", AddMoneyConstants.THIRD_PARTY_ERROR, ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.cache.CacheDataManager$fetch$3", f = "CacheDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ CacheRequest $request;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(CacheRequest cacheRequest, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$request = cacheRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$request, continuation);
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
            CacheDataManager.INSTANCE.log("Cache fetch failed: tag=" + this.$request.getTag() + ", url=" + this.$request.getUrl() + " - " + th2.getMessage());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Throwable th2, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(th2, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.cache.CacheDataManager$updateCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.cache.CacheDataManager", f = "CacheDataManager.kt", i = {0, 1}, l = {183, 185}, m = SFConstants.ACTION_UPDATE_CACHE_HOME, n = {"request", "result"}, s = {"L$0", "L$0"})
    public static final class C24801 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C24801(Continuation<? super C24801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CacheDataManager.this.updateCache((CacheRequest) null, (String) null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.cache.CacheDataManager$updateCache$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.cache.CacheDataManager$updateCache$2", f = "CacheDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24812 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
        final /* synthetic */ CacheRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24812(CacheRequest cacheRequest, Continuation<? super C24812> continuation) {
            super(2, continuation);
            this.$request = cacheRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C24812(this.$request, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CacheDataManager.INSTANCE.log("Cache update successful: tag=" + this.$request.getTag() + ", url=" + this.$request.getUrl());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((C24812) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.cache.CacheDataManager$updateCache$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", AddMoneyConstants.THIRD_PARTY_ERROR, ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.cache.CacheDataManager$updateCache$3", f = "CacheDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24823 extends SuspendLambda implements Function2<Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ CacheRequest $request;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24823(CacheRequest cacheRequest, Continuation<? super C24823> continuation) {
            super(2, continuation);
            this.$request = cacheRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C24823 c24823 = new C24823(this.$request, continuation);
            c24823.L$0 = obj;
            return c24823;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Throwable th2 = (Throwable) this.L$0;
            CacheDataManager.INSTANCE.log("Cache update failed: tag=" + this.$request.getTag() + ", url=" + this.$request.getUrl() + " - " + th2.getMessage());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Throwable th2, Continuation<? super Unit> continuation) {
            return ((C24823) create(th2, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private CacheDataManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String message) {
        SprintLogger.INSTANCE.d("SprintCache", message);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.sprint.sdk.sdui.dependencies.CacheService
    public Object fetch(CacheRequest cacheRequest, Continuation<? super ResponseResult<CacheDataResponse>> continuation) {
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
        Object objFetch = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objFetch);
            log("Fetching cache data: tag=" + cacheRequest.getTag() + ", url=" + cacheRequest.getUrl());
            SprintCacheDataDelegate sprintCacheDataDelegate = delegate;
            anonymousClass1.L$0 = cacheRequest;
            anonymousClass1.label = 1;
            objFetch = sprintCacheDataDelegate.fetch(cacheRequest, anonymousClass1);
            if (objFetch != coroutine_suspended) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResponseResult responseResult = (ResponseResult) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objFetch);
            return responseResult;
        }
        cacheRequest = (CacheRequest) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objFetch);
        ResponseResult responseResult2 = (ResponseResult) objFetch;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(cacheRequest, null);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(cacheRequest, null);
        anonymousClass1.L$0 = responseResult2;
        anonymousClass1.label = 2;
        return responseResult2.fold(anonymousClass2, anonymousClass3, anonymousClass1) == coroutine_suspended ? coroutine_suspended : responseResult2;
    }

    public final Object fetchData(DataConfig dataConfig, Continuation<? super ResponseResult<CacheDataResponse>> continuation) {
        return fetch(CacheRequest.INSTANCE.fromDataConfig(dataConfig), continuation);
    }

    public final Object fetchLayout(LayoutConfig layoutConfig, Continuation<? super ResponseResult<CacheDataResponse>> continuation) {
        return fetch(CacheRequest.INSTANCE.fromLayoutConfig(layoutConfig), continuation);
    }

    public final String getDelegateName() {
        if (!isInitialized) {
            return "Not Initialized";
        }
        if (!hasCustomDelegate()) {
            return "PlatformJsonLoaderCacheDelegate (Default)";
        }
        String simpleName = Reflection.getOrCreateKotlinClass(delegate.getClass()).getSimpleName();
        return simpleName == null ? "Custom Delegate" : simpleName;
    }

    public final boolean hasCustomDelegate() {
        SprintConfig sprintConfig = config;
        return sprintConfig != null && sprintConfig.hasCustomCacheDataDelegate();
    }

    public final void initialize(SprintConfig config2) {
        Intrinsics.checkNotNullParameter(config2, "config");
        config = config2;
        delegate = config2.getCacheDataDelegate();
        isInitialized = true;
        log("CacheDataManager initialized with delegate: " + (config2.hasCustomCacheDataDelegate() ? "custom" : "PlatformJsonLoaderCacheDelegate"));
    }

    public final boolean isInitialized() {
        return isInitialized;
    }

    public final void reset() {
        delegate = PlatformJsonLoaderCacheDelegate.INSTANCE;
        config = null;
        isInitialized = false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.sprint.sdk.sdui.dependencies.CacheService
    public Object updateCache(CacheRequest cacheRequest, String str, Continuation<? super ResponseResult<Unit>> continuation) {
        C24801 c24801;
        if (continuation instanceof C24801) {
            c24801 = (C24801) continuation;
            int i10 = c24801.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24801.label = i10 - Integer.MIN_VALUE;
            } else {
                c24801 = new C24801(continuation);
            }
        } else {
            c24801 = new C24801(continuation);
        }
        Object objUpdate = c24801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24801.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objUpdate);
            log("Updating cache data: tag=" + cacheRequest.getTag() + ", url=" + cacheRequest.getUrl());
            SprintCacheDataDelegate sprintCacheDataDelegate = delegate;
            c24801.L$0 = cacheRequest;
            c24801.label = 1;
            objUpdate = sprintCacheDataDelegate.update(cacheRequest, str, c24801);
            if (objUpdate != coroutine_suspended) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResponseResult responseResult = (ResponseResult) c24801.L$0;
            ResultKt.throwOnFailure(objUpdate);
            return responseResult;
        }
        cacheRequest = (CacheRequest) c24801.L$0;
        ResultKt.throwOnFailure(objUpdate);
        ResponseResult responseResult2 = (ResponseResult) objUpdate;
        C24812 c24812 = new C24812(cacheRequest, null);
        C24823 c24823 = new C24823(cacheRequest, null);
        c24801.L$0 = responseResult2;
        c24801.label = 2;
        return responseResult2.fold(c24812, c24823, c24801) == coroutine_suspended ? coroutine_suspended : responseResult2;
    }

    public final Object fetch(String str, Continuation<? super ResponseResult<CacheDataResponse>> continuation) {
        return fetch(new CacheRequest(str, null, MapsKt.emptyMap()), continuation);
    }

    public final Object updateCache(String str, String str2, Continuation<? super ResponseResult<Unit>> continuation) {
        return updateCache(new CacheRequest(str, null, null, 4, null), str2, continuation);
    }
}
