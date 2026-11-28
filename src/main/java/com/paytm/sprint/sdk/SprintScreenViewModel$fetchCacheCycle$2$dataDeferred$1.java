package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.cache.CacheDataResponse;
import com.paytm.sprint.sdk.cache.CacheRequest;
import com.paytm.sprint.sdk.cache.CacheType;
import com.paytm.sprint.sdk.sdui.dependencies.CacheService;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lkotlin/Pair;", "", "Lcom/paytm/sprint/sdk/cache/CacheType;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchCacheCycle$2$dataDeferred$1", f = "SprintScreenViewModel.kt", i = {}, l = {1279}, m = "invokeSuspend", n = {}, s = {})
public final class SprintScreenViewModel$fetchCacheCycle$2$dataDeferred$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Pair<? extends String, ? extends CacheType>>, Object> {
    final /* synthetic */ CacheService $cacheService;
    final /* synthetic */ boolean $isDarkMode;
    final /* synthetic */ SprintModel $model;
    final /* synthetic */ long $timeoutMs;
    int label;
    final /* synthetic */ SprintScreenViewModel this$0;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchCacheCycle$2$dataDeferred$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/cache/CacheDataResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchCacheCycle$2$dataDeferred$1$1", f = "SprintScreenViewModel.kt", i = {}, l = {1280}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super ResponseResult<? extends CacheDataResponse>>, Object> {
        final /* synthetic */ CacheService $cacheService;
        final /* synthetic */ boolean $isDarkMode;
        final /* synthetic */ SprintModel $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CacheService cacheService, SprintModel sprintModel, boolean z10, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$cacheService = cacheService;
            this.$model = sprintModel;
            this.$isDarkMode = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$cacheService, this.$model, this.$isDarkMode, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super ResponseResult<? extends CacheDataResponse>> continuation) {
            return invoke2((Continuation<? super ResponseResult<CacheDataResponse>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CacheService cacheService = this.$cacheService;
            CacheRequest cacheRequestFromDataConfigWithTheme = CacheRequest.INSTANCE.fromDataConfigWithTheme(this.$model.getData(), this.$isDarkMode);
            this.label = 1;
            Object objFetch = cacheService.fetch(cacheRequestFromDataConfigWithTheme, this);
            return objFetch == coroutine_suspended ? coroutine_suspended : objFetch;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super ResponseResult<CacheDataResponse>> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SprintScreenViewModel$fetchCacheCycle$2$dataDeferred$1(SprintModel sprintModel, SprintScreenViewModel sprintScreenViewModel, long j10, CacheService cacheService, boolean z10, Continuation<? super SprintScreenViewModel$fetchCacheCycle$2$dataDeferred$1> continuation) {
        super(2, continuation);
        this.$model = sprintModel;
        this.this$0 = sprintScreenViewModel;
        this.$timeoutMs = j10;
        this.$cacheService = cacheService;
        this.$isDarkMode = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SprintScreenViewModel$fetchCacheCycle$2$dataDeferred$1(this.$model, this.this$0, this.$timeoutMs, this.$cacheService, this.$isDarkMode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Pair<? extends String, ? extends CacheType>> continuation) {
        return invoke2(qLaNltKD, (Continuation<? super Pair<String, ? extends CacheType>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$model.getData().getResolvedDataType() == SprintDataType.INLINE) {
                String dataInline = this.$model.getData().getDataInline();
                if (dataInline == null) {
                    dataInline = "{}";
                }
                return TuplesKt.to(dataInline, null);
            }
            SprintScreenViewModel sprintScreenViewModel = this.this$0;
            String dataUrl = this.$model.getData().getDataUrl();
            long j10 = this.$timeoutMs;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$cacheService, this.$model, this.$isDarkMode, null);
            this.label = 1;
            obj = sprintScreenViewModel.fetchCacheComponent(dataUrl, j10, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (Pair) obj;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Pair<String, ? extends CacheType>> continuation) {
        return ((SprintScreenViewModel$fetchCacheCycle$2$dataDeferred$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
