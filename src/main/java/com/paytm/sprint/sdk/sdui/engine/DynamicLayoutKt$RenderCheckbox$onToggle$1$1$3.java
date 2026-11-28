package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import com.paytm.sprint.sdk.sdui.actions.SprintEventSink;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderCheckbox$onToggle$1$1$3", f = "DynamicLayout.kt", i = {2}, l = {6479, 6489, 6500, 6501}, m = "invokeSuspend", n = {"checkedFields"}, s = {"L$0"})
public final class DynamicLayoutKt$RenderCheckbox$onToggle$1$1$3 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.Checkbox $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ Map<ActionEvent, List<Action>> $eventActions;
    final /* synthetic */ SprintEventSink $eventSink;
    final /* synthetic */ boolean $newValue;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderCheckbox$onToggle$1$1$3(LayoutComponent.Checkbox checkbox, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, boolean z10, ActionDispatcher actionDispatcher, Map<ActionEvent, ? extends List<? extends Action>> map, SprintEventSink sprintEventSink, Continuation<? super DynamicLayoutKt$RenderCheckbox$onToggle$1$1$3> continuation) {
        super(2, continuation);
        this.$component = checkbox;
        this.$componentPath = str;
        this.$analyticsEngine = analyticsEngine;
        this.$bindValue = bindsValue;
        this.$newValue = z10;
        this.$actionDispatcher = actionDispatcher;
        this.$eventActions = map;
        this.$eventSink = sprintEventSink;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderCheckbox$onToggle$1$1$3(this.$component, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$newValue, this.$actionDispatcher, this.$eventActions, this.$eventSink, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d4  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f4, code lost:
    
        if (com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.dispatchForEvent(r1, r2, r4, r3, r4, r5) == r11) goto L34;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderCheckbox$onToggle$1$1$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderCheckbox$onToggle$1$1$3) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
