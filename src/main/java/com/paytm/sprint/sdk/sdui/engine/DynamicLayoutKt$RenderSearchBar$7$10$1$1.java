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
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderSearchBar$7$10$1$1", f = "DynamicLayout.kt", i = {}, l = {6432}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderSearchBar$7$10$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.SearchBar $component;
    final /* synthetic */ Map<ActionEvent, List<Action>> $eventActions;
    final /* synthetic */ SprintEventSink $eventSink;
    final /* synthetic */ String $text;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderSearchBar$7$10$1$1(ActionDispatcher actionDispatcher, Map<ActionEvent, ? extends List<? extends Action>> map, BindsValue bindsValue, LayoutComponent.SearchBar searchBar, String str, SprintEventSink sprintEventSink, Continuation<? super DynamicLayoutKt$RenderSearchBar$7$10$1$1> continuation) {
        super(2, continuation);
        this.$actionDispatcher = actionDispatcher;
        this.$eventActions = map;
        this.$bindValue = bindsValue;
        this.$component = searchBar;
        this.$text = str;
        this.$eventSink = sprintEventSink;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderSearchBar$7$10$1$1(this.$actionDispatcher, this.$eventActions, this.$bindValue, this.$component, this.$text, this.$eventSink, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            ActionDispatcher actionDispatcher = this.$actionDispatcher;
            if (actionDispatcher != null) {
                Map<ActionEvent, List<Action>> map = this.$eventActions;
                ActionEvent actionEvent = ActionEvent.ON_CLICK;
                List<Action> listEmptyList = map.get(actionEvent);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                BindsValue bindsValue = this.$bindValue;
                SprintEventPayload sprintEventPayloadEventPayload$default = DynamicLayoutKt.eventPayload$default(actionEvent, this.$component, this.$text, null, 8, null);
                SprintEventSink sprintEventSink = this.$eventSink;
                this.label = 1;
                if (DynamicLayoutKt.dispatchForEvent(actionDispatcher, listEmptyList, bindsValue, sprintEventPayloadEventPayload$default, sprintEventSink, this) == coroutine_suspended) {
                    return coroutine_suspended;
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
        return ((DynamicLayoutKt$RenderSearchBar$7$10$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
