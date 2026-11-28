package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import java.util.Iterator;
import java.util.List;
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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderRichText$annotated$1$1$1$link$1$1", f = "DynamicLayout.kt", i = {}, l = {2314}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderRichText$annotated$1$1$1$link$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ List<Action> $actions;
    final /* synthetic */ BindsValue $bindValue;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderRichText$annotated$1$1$1$link$1$1(List<? extends Action> list, ActionDispatcher actionDispatcher, BindsValue bindsValue, Continuation<? super DynamicLayoutKt$RenderRichText$annotated$1$1$1$link$1$1> continuation) {
        super(2, continuation);
        this.$actions = list;
        this.$actionDispatcher = actionDispatcher;
        this.$bindValue = bindsValue;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderRichText$annotated$1$1$1$link$1$1(this.$actions, this.$actionDispatcher, this.$bindValue, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BindsValue bindsValue;
        ActionDispatcher actionDispatcher;
        Iterator it2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            List<Action> list = this.$actions;
            ActionDispatcher actionDispatcher2 = this.$actionDispatcher;
            bindsValue = this.$bindValue;
            actionDispatcher = actionDispatcher2;
            it2 = list.iterator();
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) this.L$2;
            BindsValue bindsValue2 = (BindsValue) this.L$1;
            ActionDispatcher actionDispatcher3 = (ActionDispatcher) this.L$0;
            ResultKt.throwOnFailure(obj);
            bindsValue = bindsValue2;
            actionDispatcher = actionDispatcher3;
        }
        while (it2.hasNext()) {
            Action action = (Action) it2.next();
            this.L$0 = actionDispatcher;
            this.L$1 = bindsValue;
            this.L$2 = it2;
            this.label = 1;
            if (DynamicLayoutKt.dispatchResolved$default(actionDispatcher, action, bindsValue, null, null, this, 12, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderRichText$annotated$1$1$1$link$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
