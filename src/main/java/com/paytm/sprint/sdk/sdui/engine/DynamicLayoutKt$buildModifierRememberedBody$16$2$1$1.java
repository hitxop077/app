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
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$buildModifierRememberedBody$16$2$1$1", f = "DynamicLayout.kt", i = {}, l = {8355, 8367}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$buildModifierRememberedBody$16$2$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ String $direction;
    final /* synthetic */ Map<ActionEvent, List<Action>> $eventActions;
    final /* synthetic */ SprintEventSink $eventSink;
    final /* synthetic */ boolean $hasSwipeActions;
    final /* synthetic */ Ref.FloatRef $totalDragX;
    final /* synthetic */ Ref.FloatRef $totalDragY;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$buildModifierRememberedBody$16$2$1$1(LayoutComponent layoutComponent, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, String str2, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, boolean z10, ActionDispatcher actionDispatcher, Map<ActionEvent, ? extends List<? extends Action>> map, SprintEventSink sprintEventSink, Continuation<? super DynamicLayoutKt$buildModifierRememberedBody$16$2$1$1> continuation) {
        super(2, continuation);
        this.$component = layoutComponent;
        this.$componentPath = str;
        this.$analyticsEngine = analyticsEngine;
        this.$bindValue = bindsValue;
        this.$direction = str2;
        this.$totalDragX = floatRef;
        this.$totalDragY = floatRef2;
        this.$hasSwipeActions = z10;
        this.$actionDispatcher = actionDispatcher;
        this.$eventActions = map;
        this.$eventSink = sprintEventSink;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$buildModifierRememberedBody$16$2$1$1(this.$component, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$direction, this.$totalDragX, this.$totalDragY, this.$hasSwipeActions, this.$actionDispatcher, this.$eventActions, this.$eventSink, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a8, code lost:
    
        if (com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.dispatchForEvent(r0, r1, r3, r2, r4, r14) == r11) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            java.lang.String r12 = "direction"
            r13 = 2
            r1 = 1
            if (r0 == 0) goto L21
            if (r0 == r1) goto L1d
            if (r0 != r13) goto L15
            kotlin.ResultKt.throwOnFailure(r15)
            goto Lab
        L15:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1d:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L6e
        L21:
            kotlin.ResultKt.throwOnFailure(r15)
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent r0 = r14.$component
            if (r0 == 0) goto L6e
            r2 = r0
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r0 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_SWIPE
            r3 = r2
            java.lang.String r2 = r14.$componentPath
            r4 = r3
            com.paytm.sprint.sdk.analytics.AnalyticsEngine r3 = r14.$analyticsEngine
            r6 = r4
            com.paytm.sprint.sdk.sdui.engine.BindsValue r4 = r14.$bindValue
            java.lang.String r7 = r14.$direction
            kotlin.Pair r7 = kotlin.TuplesKt.to(r12, r7)
            kotlin.jvm.internal.Ref$FloatRef r8 = r14.$totalDragX
            float r8 = r8.element
            float r8 = java.lang.Math.abs(r8)
            kotlin.jvm.internal.Ref$FloatRef r9 = r14.$totalDragY
            float r9 = r9.element
            float r9 = java.lang.Math.abs(r9)
            float r8 = r8 + r9
            java.lang.Float r8 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r8)
            java.lang.String r9 = "distance"
            kotlin.Pair r8 = kotlin.TuplesKt.to(r9, r8)
            kotlin.Pair[] r7 = new kotlin.Pair[]{r7, r8}
            java.util.Map r7 = kotlin.collections.MapsKt.mapOf(r7)
            r14.label = r1
            r1 = r6
            r6 = 0
            r5 = r7
            r7 = 0
            r9 = 192(0xc0, float:2.69E-43)
            r10 = 0
            r8 = r14
            java.lang.Object r0 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.emitAnalyticsState$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 != r11) goto L6e
            goto Laa
        L6e:
            boolean r0 = r14.$hasSwipeActions
            if (r0 == 0) goto Lab
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r0 = r14.$actionDispatcher
            if (r0 == 0) goto Lab
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent r1 = r14.$component
            if (r1 == 0) goto Lab
            java.util.Map<com.paytm.sprint.sdk.sdui.actions.ActionEvent, java.util.List<com.paytm.sprint.sdk.sdui.actions.Action>> r1 = r14.$eventActions
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r2 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_SWIPE
            java.lang.Object r1 = r1.get(r2)
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L8a
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L8a:
            com.paytm.sprint.sdk.sdui.engine.BindsValue r3 = r14.$bindValue
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent r4 = r14.$component
            java.lang.String r6 = r14.$direction
            kotlin.Pair r7 = kotlin.TuplesKt.to(r12, r6)
            java.util.Map r7 = kotlin.collections.MapsKt.mapOf(r7)
            com.paytm.sprint.sdk.sdui.engine.SprintEventPayload r2 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$eventPayload(r2, r4, r6, r7)
            com.paytm.sprint.sdk.sdui.actions.SprintEventSink r4 = r14.$eventSink
            r14.label = r13
            r5 = r3
            r3 = r2
            r2 = r5
            r5 = r14
            java.lang.Object r0 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$dispatchForEvent(r0, r1, r2, r3, r4, r5)
            if (r0 != r11) goto Lab
        Laa:
            return r11
        Lab:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$buildModifierRememberedBody$16$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$buildModifierRememberedBody$16$2$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
