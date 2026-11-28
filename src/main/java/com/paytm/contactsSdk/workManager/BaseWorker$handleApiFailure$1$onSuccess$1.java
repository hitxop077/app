package com.paytm.contactsSdk.workManager;

import com.paytm.contactsSdk.utils.SafeContinuation;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class BaseWorker$handleApiFailure$1$onSuccess$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ SafeContinuation $continuationResult;
    public final /* synthetic */ BaseWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseWorker$handleApiFailure$1$onSuccess$1(BaseWorker baseWorker, SafeContinuation safeContinuation, Continuation continuation) {
        super(2, continuation);
        this.this$0 = baseWorker;
        this.$continuationResult = safeContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseWorker$handleApiFailure$1$onSuccess$1(this.this$0, this.$continuationResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new BaseWorker$handleApiFailure$1$onSuccess$1(this.this$0, this.$continuationResult, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.this$0.retryApiCallOnTokenRefresh(this.$continuationResult);
        return Unit.INSTANCE;
    }
}
