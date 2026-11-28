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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderTabs$onTabSelected$1$1$2", f = "DynamicLayout.kt", i = {}, l = {6909, 6919}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderTabs$onTabSelected$1$1$2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.Tabs $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ Map<ActionEvent, List<Action>> $eventActions;
    final /* synthetic */ SprintEventSink $eventSink;
    final /* synthetic */ int $idx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderTabs$onTabSelected$1$1$2(LayoutComponent.Tabs tabs, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, int i10, ActionDispatcher actionDispatcher, Map<ActionEvent, ? extends List<? extends Action>> map, SprintEventSink sprintEventSink, Continuation<? super DynamicLayoutKt$RenderTabs$onTabSelected$1$1$2> continuation) {
        super(2, continuation);
        this.$component = tabs;
        this.$componentPath = str;
        this.$analyticsEngine = analyticsEngine;
        this.$bindValue = bindsValue;
        this.$idx = i10;
        this.$actionDispatcher = actionDispatcher;
        this.$eventActions = map;
        this.$eventSink = sprintEventSink;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderTabs$onTabSelected$1$1$2(this.$component, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$idx, this.$actionDispatcher, this.$eventActions, this.$eventSink, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
    
        if (com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.dispatchForEvent(r3, r4, r5, r6, r7, r8) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r15)
            goto L82
        L13:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1b:
            kotlin.ResultKt.throwOnFailure(r15)
            r8 = r14
            goto L44
        L20:
            kotlin.ResultKt.throwOnFailure(r15)
            r15 = r3
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r3 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_CHANGE
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent$Tabs r4 = r14.$component
            java.lang.String r5 = r14.$componentPath
            com.paytm.sprint.sdk.analytics.AnalyticsEngine r6 = r14.$analyticsEngine
            com.paytm.sprint.sdk.sdui.engine.BindsValue r7 = r14.$bindValue
            int r1 = r14.$idx
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            r14.label = r15
            r9 = 0
            r10 = 0
            r12 = 192(0xc0, float:2.69E-43)
            r13 = 0
            r11 = r14
            java.lang.Object r15 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.emitAnalyticsState$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r8 = r11
            if (r15 != r0) goto L44
            goto L81
        L44:
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r3 = r8.$actionDispatcher
            if (r3 == 0) goto L82
            java.util.Map<com.paytm.sprint.sdk.sdui.actions.ActionEvent, java.util.List<com.paytm.sprint.sdk.sdui.actions.Action>> r15 = r8.$eventActions
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r1 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_CHANGE
            java.lang.Object r15 = r15.get(r1)
            java.util.List r15 = (java.util.List) r15
            if (r15 != 0) goto L58
            java.util.List r15 = kotlin.collections.CollectionsKt.emptyList()
        L58:
            r4 = r15
            com.paytm.sprint.sdk.sdui.engine.BindsValue r5 = r8.$bindValue
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent$Tabs r15 = r8.$component
            int r6 = r8.$idx
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            int r7 = r8.$idx
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            java.lang.String r9 = "index"
            kotlin.Pair r7 = kotlin.TuplesKt.to(r9, r7)
            java.util.Map r7 = kotlin.collections.MapsKt.mapOf(r7)
            com.paytm.sprint.sdk.sdui.engine.SprintEventPayload r6 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$eventPayload(r1, r15, r6, r7)
            com.paytm.sprint.sdk.sdui.actions.SprintEventSink r7 = r8.$eventSink
            r8.label = r2
            java.lang.Object r15 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$dispatchForEvent(r3, r4, r5, r6, r7, r8)
            if (r15 != r0) goto L82
        L81:
            return r0
        L82:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderTabs$onTabSelected$1$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderTabs$onTabSelected$1$1$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
