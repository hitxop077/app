package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$TransitionsWrapper$controller$1$1$1", f = "DynamicLayout.kt", i = {}, l = {499}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$TransitionsWrapper$controller$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent $component;
    final /* synthetic */ Action $parsed;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$TransitionsWrapper$controller$1$1$1(ActionDispatcher actionDispatcher, Action action, LayoutComponent layoutComponent, BindsValue bindsValue, Continuation<? super DynamicLayoutKt$TransitionsWrapper$controller$1$1$1> continuation) {
        super(2, continuation);
        this.$actionDispatcher = actionDispatcher;
        this.$parsed = action;
        this.$component = layoutComponent;
        this.$bindValue = bindsValue;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$TransitionsWrapper$controller$1$1$1(this.$actionDispatcher, this.$parsed, this.$component, this.$bindValue, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            ActionDispatcher actionDispatcher = this.$actionDispatcher;
            Action action = this.$parsed;
            String id2 = this.$component.getId();
            BindsValue bindsValue = this.$bindValue;
            this.label = 1;
            if (ActionDispatcher.dispatch$default(actionDispatcher, action, null, id2, null, bindsValue, this, 10, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$TransitionsWrapper$controller$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
