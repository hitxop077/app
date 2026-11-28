package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import com.paytm.sprint.sdk.sdui.actions.ActionParamResolverKt;
import java.util.Iterator;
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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderSearchBar$7$9$1$1", f = "DynamicLayout.kt", i = {}, l = {6410}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderSearchBar$7$9$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.SearchBar $component;
    final /* synthetic */ Map<ActionEvent, List<Action>> $eventActions;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderSearchBar$7$9$1$1(ActionDispatcher actionDispatcher, Map<ActionEvent, ? extends List<? extends Action>> map, BindsValue bindsValue, LayoutComponent.SearchBar searchBar, Continuation<? super DynamicLayoutKt$RenderSearchBar$7$9$1$1> continuation) {
        super(2, continuation);
        this.$actionDispatcher = actionDispatcher;
        this.$eventActions = map;
        this.$bindValue = bindsValue;
        this.$component = searchBar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderSearchBar$7$9$1$1(this.$actionDispatcher, this.$eventActions, this.$bindValue, this.$component, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<Action> list;
        ActionDispatcher actionDispatcher;
        BindsValue bindsValue;
        Iterator it2;
        LayoutComponent.SearchBar searchBar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$actionDispatcher != null && (list = this.$eventActions.get(ActionEvent.ON_RESET)) != null) {
                BindsValue bindsValue2 = this.$bindValue;
                actionDispatcher = this.$actionDispatcher;
                LayoutComponent.SearchBar searchBar2 = this.$component;
                bindsValue = bindsValue2;
                it2 = list.iterator();
                searchBar = searchBar2;
            }
            return Unit.INSTANCE;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        it2 = (Iterator) this.L$3;
        LayoutComponent.SearchBar searchBar3 = (LayoutComponent.SearchBar) this.L$2;
        ActionDispatcher actionDispatcher2 = (ActionDispatcher) this.L$1;
        BindsValue bindsValue3 = (BindsValue) this.L$0;
        ResultKt.throwOnFailure(obj);
        searchBar = searchBar3;
        actionDispatcher = actionDispatcher2;
        bindsValue = bindsValue3;
        while (it2.hasNext()) {
            Action actionResolveActionParams = ActionParamResolverKt.resolveActionParams((Action) it2.next(), bindsValue);
            String id2 = searchBar.getId();
            this.L$0 = bindsValue;
            this.L$1 = actionDispatcher;
            this.L$2 = searchBar;
            this.L$3 = it2;
            this.label = 1;
            if (ActionDispatcher.dispatch$default(actionDispatcher, actionResolveActionParams, "", id2, null, null, this, 24, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderSearchBar$7$9$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
