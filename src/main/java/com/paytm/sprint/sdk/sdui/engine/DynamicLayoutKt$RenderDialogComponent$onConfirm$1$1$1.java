package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderDialogComponent$onConfirm$1$1$1", f = "DynamicLayout.kt", i = {}, l = {6773, 6784}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderDialogComponent$onConfirm$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.Dialog $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ Map<ActionEvent, List<Action>> $eventActions;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderDialogComponent$onConfirm$1$1$1(LayoutComponent.Dialog dialog, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, ActionDispatcher actionDispatcher, Map<ActionEvent, ? extends List<? extends Action>> map, Continuation<? super DynamicLayoutKt$RenderDialogComponent$onConfirm$1$1$1> continuation) {
        super(2, continuation);
        this.$component = dialog;
        this.$componentPath = str;
        this.$analyticsEngine = analyticsEngine;
        this.$bindValue = bindsValue;
        this.$actionDispatcher = actionDispatcher;
        this.$eventActions = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderDialogComponent$onConfirm$1$1$1(this.$component, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$actionDispatcher, this.$eventActions, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0077  */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004f, code lost:
    
        if (com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.emitAnalyticsState$default(r3, r4, r5, r6, r7, null, null, null, r14, 224, null) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
    
        if (com.paytm.sprint.sdk.sdui.actions.ActionDispatcher.dispatch$default(r3, r4, null, r6, null, null, r9, 24, null) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009b, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0099 -> B:23:0x009c). Please report as a decompilation issue!!! */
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
            if (r1 == 0) goto L33
            if (r1 == r3) goto L2e
            if (r1 != r2) goto L26
            java.lang.Object r1 = r14.L$3
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r14.L$2
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent$Dialog r3 = (com.paytm.sprint.sdk.sdui.engine.LayoutComponent.Dialog) r3
            java.lang.Object r4 = r14.L$1
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r4 = (com.paytm.sprint.sdk.sdui.actions.ActionDispatcher) r4
            java.lang.Object r5 = r14.L$0
            com.paytm.sprint.sdk.sdui.engine.BindsValue r5 = (com.paytm.sprint.sdk.sdui.engine.BindsValue) r5
            kotlin.ResultKt.throwOnFailure(r15)
            r15 = r3
            r3 = r4
            r12 = r5
            goto L9c
        L26:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L2e:
            kotlin.ResultKt.throwOnFailure(r15)
            r9 = r14
            goto L52
        L33:
            kotlin.ResultKt.throwOnFailure(r15)
            r15 = r3
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r3 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_SUBMIT
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent$Dialog r4 = r14.$component
            java.lang.String r5 = r14.$componentPath
            com.paytm.sprint.sdk.analytics.AnalyticsEngine r6 = r14.$analyticsEngine
            com.paytm.sprint.sdk.sdui.engine.BindsValue r7 = r14.$bindValue
            r14.label = r15
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 224(0xe0, float:3.14E-43)
            r13 = 0
            r11 = r14
            java.lang.Object r15 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.emitAnalyticsState$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r9 = r11
            if (r15 != r0) goto L52
            goto L9b
        L52:
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r15 = r9.$actionDispatcher
            if (r15 == 0) goto L9e
            java.util.Map<com.paytm.sprint.sdk.sdui.actions.ActionEvent, java.util.List<com.paytm.sprint.sdk.sdui.actions.Action>> r15 = r9.$eventActions
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r1 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_SUBMIT
            java.lang.Object r15 = r15.get(r1)
            java.util.List r15 = (java.util.List) r15
            if (r15 == 0) goto L9e
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            com.paytm.sprint.sdk.sdui.engine.BindsValue r1 = r9.$bindValue
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r3 = r9.$actionDispatcher
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent$Dialog r4 = r9.$component
            java.util.Iterator r15 = r15.iterator()
            r12 = r1
            r1 = r15
            r15 = r4
        L71:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L9e
            java.lang.Object r4 = r1.next()
            com.paytm.sprint.sdk.sdui.actions.Action r4 = (com.paytm.sprint.sdk.sdui.actions.Action) r4
            com.paytm.sprint.sdk.sdui.actions.Action r4 = com.paytm.sprint.sdk.sdui.actions.ActionParamResolverKt.resolveActionParams(r4, r12)
            java.lang.String r6 = r15.getId()
            r9.L$0 = r12
            r9.L$1 = r3
            r9.L$2 = r15
            r9.L$3 = r1
            r9.label = r2
            r5 = 0
            r7 = 0
            r8 = 0
            r10 = 24
            r11 = 0
            java.lang.Object r4 = com.paytm.sprint.sdk.sdui.actions.ActionDispatcher.dispatch$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r4 != r0) goto L9c
        L9b:
            return r0
        L9c:
            r9 = r14
            goto L71
        L9e:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderDialogComponent$onConfirm$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderDialogComponent$onConfirm$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
