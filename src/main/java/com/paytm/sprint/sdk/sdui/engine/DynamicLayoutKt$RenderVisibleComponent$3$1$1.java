package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import com.paytm.sprint.sdk.sdui.actions.SprintEventSink;
import java.util.List;
import java.util.Map;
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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderVisibleComponent$3$1$1", f = "DynamicLayout.kt", i = {}, l = {1058}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderVisibleComponent$3$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent $component;
    final /* synthetic */ Map<ActionEvent, List<Action>> $eventActions;
    final /* synthetic */ SprintEventSink $eventSink;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderVisibleComponent$3$1$1(Map<ActionEvent, ? extends List<? extends Action>> map, ActionDispatcher actionDispatcher, BindsValue bindsValue, LayoutComponent layoutComponent, SprintEventSink sprintEventSink, Continuation<? super DynamicLayoutKt$RenderVisibleComponent$3$1$1> continuation) {
        super(2, continuation);
        this.$eventActions = map;
        this.$actionDispatcher = actionDispatcher;
        this.$bindValue = bindsValue;
        this.$component = layoutComponent;
        this.$eventSink = sprintEventSink;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderVisibleComponent$3$1$1(this.$eventActions, this.$actionDispatcher, this.$bindValue, this.$component, this.$eventSink, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Map<ActionEvent, List<Action>> map = this.$eventActions;
            ActionEvent actionEvent = ActionEvent.ON_APPEAR;
            List<Action> list = map.get(actionEvent);
            if (list != null) {
                ActionDispatcher actionDispatcher = this.$actionDispatcher;
                BindsValue bindsValue = this.$bindValue;
                LayoutComponent layoutComponent = this.$component;
                SprintEventSink sprintEventSink = this.$eventSink;
                if (!list.isEmpty() && actionDispatcher != null) {
                    SprintEventPayload sprintEventPayloadEventPayload$default = DynamicLayoutKt.eventPayload$default(actionEvent, layoutComponent, null, null, 12, null);
                    this.label = 1;
                    if (DynamicLayoutKt.dispatchForEvent(actionDispatcher, list, bindsValue, sprintEventPayloadEventPayload$default, sprintEventSink, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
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
        return ((DynamicLayoutKt$RenderVisibleComponent$3$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
