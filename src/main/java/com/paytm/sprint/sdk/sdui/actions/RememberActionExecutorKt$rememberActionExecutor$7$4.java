package com.paytm.sprint.sdk.sdui.actions;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.RememberActionExecutorKt$rememberActionExecutor$7$4", f = "RememberActionExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RememberActionExecutorKt$rememberActionExecutor$7$4 extends SuspendLambda implements Function2<Action.ScrollTo, Continuation<? super Unit>, Object> {
    int label;

    public RememberActionExecutorKt$rememberActionExecutor$7$4(Continuation<? super RememberActionExecutorKt$rememberActionExecutor$7$4> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RememberActionExecutorKt$rememberActionExecutor$7$4(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Action.ScrollTo scrollTo, Continuation<? super Unit> continuation) {
        return ((RememberActionExecutorKt$rememberActionExecutor$7$4) create(scrollTo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Unit.INSTANCE;
    }
}
