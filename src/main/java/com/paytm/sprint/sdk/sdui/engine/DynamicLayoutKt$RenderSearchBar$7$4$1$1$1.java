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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderSearchBar$7$4$1$1$1", f = "DynamicLayout.kt", i = {}, l = {6191, 6193}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderSearchBar$7$4$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.SearchBar $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ Map<ActionEvent, List<Action>> $eventActions;
    final /* synthetic */ SprintEventSink $eventSink;
    final /* synthetic */ String $text;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderSearchBar$7$4$1$1$1(ActionDispatcher actionDispatcher, Map<ActionEvent, ? extends List<? extends Action>> map, BindsValue bindsValue, LayoutComponent.SearchBar searchBar, String str, SprintEventSink sprintEventSink, String str2, AnalyticsEngine analyticsEngine, Continuation<? super DynamicLayoutKt$RenderSearchBar$7$4$1$1$1> continuation) {
        super(2, continuation);
        this.$actionDispatcher = actionDispatcher;
        this.$eventActions = map;
        this.$bindValue = bindsValue;
        this.$component = searchBar;
        this.$text = str;
        this.$eventSink = sprintEventSink;
        this.$componentPath = str2;
        this.$analyticsEngine = analyticsEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderSearchBar$7$4$1$1$1(this.$actionDispatcher, this.$eventActions, this.$bindValue, this.$component, this.$text, this.$eventSink, this.$componentPath, this.$analyticsEngine, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
    
        if (com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.emitAnalyticsState$default(r3, r4, r5, r6, r7, r8, null, null, r11, 192, null) == r0) goto L21;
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
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r15)
            goto L6e
        L12:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1a:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L52
        L1e:
            kotlin.ResultKt.throwOnFailure(r15)
            r15 = r3
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r3 = r14.$actionDispatcher
            if (r3 == 0) goto L52
            java.util.Map<com.paytm.sprint.sdk.sdui.actions.ActionEvent, java.util.List<com.paytm.sprint.sdk.sdui.actions.Action>> r1 = r14.$eventActions
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r4 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_SUBMIT
            java.lang.Object r1 = r1.get(r4)
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L36
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L36:
            com.paytm.sprint.sdk.sdui.engine.BindsValue r10 = r14.$bindValue
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent$SearchBar r5 = r14.$component
            java.lang.String r6 = r14.$text
            r8 = 8
            r9 = 0
            r7 = 0
            com.paytm.sprint.sdk.sdui.engine.SprintEventPayload r6 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.eventPayload$default(r4, r5, r6, r7, r8, r9)
            com.paytm.sprint.sdk.sdui.actions.SprintEventSink r7 = r14.$eventSink
            r14.label = r15
            r8 = r14
            r4 = r1
            r5 = r10
            java.lang.Object r15 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$dispatchForEvent(r3, r4, r5, r6, r7, r8)
            if (r15 != r0) goto L53
            goto L6d
        L52:
            r8 = r14
        L53:
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r3 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_SUBMIT
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent$SearchBar r4 = r8.$component
            java.lang.String r5 = r8.$componentPath
            com.paytm.sprint.sdk.analytics.AnalyticsEngine r6 = r8.$analyticsEngine
            com.paytm.sprint.sdk.sdui.engine.BindsValue r7 = r8.$bindValue
            r11 = r8
            java.lang.String r8 = r11.$text
            r11.label = r2
            r9 = 0
            r10 = 0
            r12 = 192(0xc0, float:2.69E-43)
            r13 = 0
            java.lang.Object r15 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.emitAnalyticsState$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L6e
        L6d:
            return r0
        L6e:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderSearchBar$7$4$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderSearchBar$7$4$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
