package com.paytm.sprint.sdk.sdui.actions;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchParallel$2$results$1$1", f = "ActionRegistry.kt", i = {}, l = {369}, m = "invokeSuspend", n = {}, s = {})
public final class ActionRegistryImpl$dispatchParallel$2$results$1$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super ActionResult>, Object> {
    final /* synthetic */ Action $childAction;
    final /* synthetic */ ActionContext $context;
    int label;
    final /* synthetic */ ActionRegistryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionRegistryImpl$dispatchParallel$2$results$1$1(ActionRegistryImpl actionRegistryImpl, Action action, ActionContext actionContext, Continuation<? super ActionRegistryImpl$dispatchParallel$2$results$1$1> continuation) {
        super(2, continuation);
        this.this$0 = actionRegistryImpl;
        this.$childAction = action;
        this.$context = actionContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActionRegistryImpl$dispatchParallel$2$results$1$1(this.this$0, this.$childAction, this.$context, continuation);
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
        ActionRegistryImpl actionRegistryImpl = this.this$0;
        Action action = this.$childAction;
        ActionContext actionContext = this.$context;
        this.label = 1;
        Object objDispatch = actionRegistryImpl.dispatch(action, actionContext, this);
        return objDispatch == coroutine_suspended ? coroutine_suspended : objDispatch;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super ActionResult> continuation) {
        return ((ActionRegistryImpl$dispatchParallel$2$results$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
