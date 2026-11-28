package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.SprintEventSink;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$sprintClickable$onClick$1$1", f = "DynamicLayout.kt", i = {}, l = {7695, 7704}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$sprintClickable$onClick$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ List<Action> $clickActions;
    final /* synthetic */ String $clickId;
    final /* synthetic */ LayoutComponent $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ SprintEventSink $eventSink;
    final /* synthetic */ boolean $hasClickActions;
    final /* synthetic */ boolean $hasClickAnalytics;
    final /* synthetic */ Function0<Unit> $nudgeBubbleParent;
    final /* synthetic */ Function1<String, Unit> $onClickHandler;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$sprintClickable$onClick$1$1(boolean z10, LayoutComponent layoutComponent, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, boolean z11, ActionDispatcher actionDispatcher, List<? extends Action> list, SprintEventSink sprintEventSink, String str2, Function0<Unit> function0, Function1<? super String, Unit> function1, Continuation<? super DynamicLayoutKt$sprintClickable$onClick$1$1> continuation) {
        super(2, continuation);
        this.$hasClickAnalytics = z10;
        this.$component = layoutComponent;
        this.$componentPath = str;
        this.$analyticsEngine = analyticsEngine;
        this.$bindValue = bindsValue;
        this.$hasClickActions = z11;
        this.$actionDispatcher = actionDispatcher;
        this.$clickActions = list;
        this.$eventSink = sprintEventSink;
        this.$clickId = str2;
        this.$nudgeBubbleParent = function0;
        this.$onClickHandler = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$sprintClickable$onClick$1$1(this.$hasClickAnalytics, this.$component, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$hasClickActions, this.$actionDispatcher, this.$clickActions, this.$eventSink, this.$clickId, this.$nudgeBubbleParent, this.$onClickHandler, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.dispatchForEvent(r0, r1, r2, r3, r4, r5) == r11) goto L21;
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
            goto L6d
        L14:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1c:
            kotlin.ResultKt.throwOnFailure(r20)
            goto L47
        L20:
            kotlin.ResultKt.throwOnFailure(r20)
            boolean r0 = r5.$hasClickAnalytics
            if (r0 == 0) goto L47
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r0 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_CLICK
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent r2 = r5.$component
            r3 = r2
            java.lang.String r2 = r5.$componentPath
            r4 = r3
            com.paytm.sprint.sdk.analytics.AnalyticsEngine r3 = r5.$analyticsEngine
            r6 = r4
            com.paytm.sprint.sdk.sdui.engine.BindsValue r4 = r5.$bindValue
            r5.label = r1
            r5 = 0
            r1 = r6
            r6 = 0
            r7 = 0
            r9 = 224(0xe0, float:3.14E-43)
            r10 = 0
            r8 = r19
            java.lang.Object r0 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.emitAnalyticsState$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r5 = r8
            if (r0 != r11) goto L47
            goto L6c
        L47:
            boolean r0 = r5.$hasClickActions
            if (r0 == 0) goto L6d
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r0 = r5.$actionDispatcher
            if (r0 == 0) goto L6d
            java.util.List<com.paytm.sprint.sdk.sdui.actions.Action> r1 = r5.$clickActions
            com.paytm.sprint.sdk.sdui.engine.BindsValue r2 = r5.$bindValue
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r13 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_CLICK
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent r14 = r5.$component
            r17 = 12
            r18 = 0
            r15 = 0
            r16 = 0
            com.paytm.sprint.sdk.sdui.engine.SprintEventPayload r3 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.eventPayload$default(r13, r14, r15, r16, r17, r18)
            com.paytm.sprint.sdk.sdui.actions.SprintEventSink r4 = r5.$eventSink
            r5.label = r12
            java.lang.Object r0 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$dispatchForEvent(r0, r1, r2, r3, r4, r5)
            if (r0 != r11) goto L6d
        L6c:
            return r11
        L6d:
            java.lang.String r0 = r5.$clickId
            if (r0 == 0) goto L76
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r1 = r5.$onClickHandler
            r1.invoke(r0)
        L76:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r5.$nudgeBubbleParent
            if (r0 == 0) goto L7d
            r0.invoke()
        L7d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$sprintClickable$onClick$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$sprintClickable$onClick$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
