package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.cache.CacheDataResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/cache/CacheDataResponse;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lcom/paytm/sprint/sdk/ResponseResult;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchCacheComponent$result$1", f = "SprintScreenViewModel.kt", i = {}, l = {1312}, m = "invokeSuspend", n = {}, s = {})
public final class SprintScreenViewModel$fetchCacheComponent$result$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super ResponseResult<? extends CacheDataResponse>>, Object> {
    final /* synthetic */ Function1<Continuation<? super ResponseResult<CacheDataResponse>>, Object> $fetcher;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SprintScreenViewModel$fetchCacheComponent$result$1(Function1<? super Continuation<? super ResponseResult<CacheDataResponse>>, ? extends Object> function1, Continuation<? super SprintScreenViewModel$fetchCacheComponent$result$1> continuation) {
        super(2, continuation);
        this.$fetcher = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SprintScreenViewModel$fetchCacheComponent$result$1(this.$fetcher, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super ResponseResult<? extends CacheDataResponse>> continuation) {
        return invoke2(qLaNltKD, (Continuation<? super ResponseResult<CacheDataResponse>>) continuation);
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
        Function1<Continuation<? super ResponseResult<CacheDataResponse>>, Object> function1 = this.$fetcher;
        this.label = 1;
        Object objInvoke = function1.invoke(this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super ResponseResult<CacheDataResponse>> continuation) {
        return ((SprintScreenViewModel$fetchCacheComponent$result$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
