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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderTextField$focusModifier$1$1$2", f = "DynamicLayout.kt", i = {}, l = {5635, 5644}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderTextField$focusModifier$1$1$2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.TextField $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ ActionEvent $event;
    final /* synthetic */ Map<ActionEvent, List<Action>> $eventActions;
    final /* synthetic */ SprintEventSink $eventSink;
    final /* synthetic */ String $text;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderTextField$focusModifier$1$1$2(ActionEvent actionEvent, LayoutComponent.TextField textField, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, String str2, ActionDispatcher actionDispatcher, Map<ActionEvent, ? extends List<? extends Action>> map, SprintEventSink sprintEventSink, Continuation<? super DynamicLayoutKt$RenderTextField$focusModifier$1$1$2> continuation) {
        super(2, continuation);
        this.$event = actionEvent;
        this.$component = textField;
        this.$componentPath = str;
        this.$analyticsEngine = analyticsEngine;
        this.$bindValue = bindsValue;
        this.$text = str2;
        this.$actionDispatcher = actionDispatcher;
        this.$eventActions = map;
        this.$eventSink = sprintEventSink;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderTextField$focusModifier$1$1$2(this.$event, this.$component, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$text, this.$actionDispatcher, this.$eventActions, this.$eventSink, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0073, code lost:
    
        if (com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.dispatchForEvent(r0, r1, r2, r3, r4, r5) == r11) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r5 = r19
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r12 = 2
            r1 = 1
            if (r0 == 0) goto L20
            if (r0 == r1) goto L1c
            if (r0 != r12) goto L14
            kotlin.ResultKt.throwOnFailure(r20)
            goto L76
        L14:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1c:
            kotlin.ResultKt.throwOnFailure(r20)
            goto L45
        L20:
            kotlin.ResultKt.throwOnFailure(r20)
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r0 = r5.$event
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent$TextField r2 = r5.$component
            r3 = r2
            java.lang.String r2 = r5.$componentPath
            r4 = r3
            com.paytm.sprint.sdk.analytics.AnalyticsEngine r3 = r5.$analyticsEngine
            r6 = r4
            com.paytm.sprint.sdk.sdui.engine.BindsValue r4 = r5.$bindValue
            java.lang.String r7 = r5.$text
            r5.label = r1
            r1 = r6
            r6 = 0
            r5 = r7
            r7 = 0
            r9 = 192(0xc0, float:2.69E-43)
            r10 = 0
            r8 = r19
            java.lang.Object r0 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.emitAnalyticsState$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r5 = r8
            if (r0 != r11) goto L45
            goto L75
        L45:
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r0 = r5.$actionDispatcher
            if (r0 == 0) goto L76
            java.util.Map<com.paytm.sprint.sdk.sdui.actions.ActionEvent, java.util.List<com.paytm.sprint.sdk.sdui.actions.Action>> r1 = r5.$eventActions
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r2 = r5.$event
            java.lang.Object r1 = r1.get(r2)
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L59
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L59:
            com.paytm.sprint.sdk.sdui.engine.BindsValue r2 = r5.$bindValue
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r13 = r5.$event
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent$TextField r14 = r5.$component
            java.lang.String r15 = r5.$text
            r17 = 8
            r18 = 0
            r16 = 0
            com.paytm.sprint.sdk.sdui.engine.SprintEventPayload r3 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.eventPayload$default(r13, r14, r15, r16, r17, r18)
            com.paytm.sprint.sdk.sdui.actions.SprintEventSink r4 = r5.$eventSink
            r5.label = r12
            java.lang.Object r0 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$dispatchForEvent(r0, r1, r2, r3, r4, r5)
            if (r0 != r11) goto L76
        L75:
            return r11
        L76:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderTextField$focusModifier$1$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderTextField$focusModifier$1$1$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
