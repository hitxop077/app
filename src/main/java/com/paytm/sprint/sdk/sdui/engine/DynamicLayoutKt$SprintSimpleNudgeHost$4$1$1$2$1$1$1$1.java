package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintSimpleNudgeHost$4$1$1$2$1$1$1$1", f = "DynamicLayout.kt", i = {}, l = {1556, 1565}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$SprintSimpleNudgeHost$4$1$1$2$1$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ SimpleNudgeActionSpec $action;
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ LayoutComponent $anchorComponent;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ SimpleNudgeSpec $spec;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$SprintSimpleNudgeHost$4$1$1$2$1$1$1$1(LayoutComponent layoutComponent, BindsValue bindsValue, AnalyticsEngine analyticsEngine, SimpleNudgeSpec simpleNudgeSpec, String str, SimpleNudgeActionSpec simpleNudgeActionSpec, ActionDispatcher actionDispatcher, Continuation<? super DynamicLayoutKt$SprintSimpleNudgeHost$4$1$1$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.$anchorComponent = layoutComponent;
        this.$bindValue = bindsValue;
        this.$analyticsEngine = analyticsEngine;
        this.$spec = simpleNudgeSpec;
        this.$componentPath = str;
        this.$action = simpleNudgeActionSpec;
        this.$actionDispatcher = actionDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$SprintSimpleNudgeHost$4$1$1$2$1$1$1$1(this.$anchorComponent, this.$bindValue, this.$analyticsEngine, this.$spec, this.$componentPath, this.$action, this.$actionDispatcher, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0081, code lost:
    
        if (com.paytm.sprint.sdk.sdui.engine.SimpleNudgeActionDispatchKt.dispatchSimpleNudgeActionDeeplinkIfPresent(r13, r1, r4, r2, r12) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            java.lang.String r2 = "/nudge"
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            kotlin.ResultKt.throwOnFailure(r13)
            r11 = r12
            goto L84
        L16:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1e:
            kotlin.ResultKt.throwOnFailure(r13)
            r11 = r12
            goto L60
        L23:
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r4
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent r4 = r12.$anchorComponent
            com.paytm.sprint.sdk.sdui.engine.BindsValue r5 = r12.$bindValue
            com.paytm.sprint.sdk.analytics.AnalyticsEngine r6 = r12.$analyticsEngine
            com.paytm.sprint.sdk.sdui.engine.SimpleNudgeSpec r1 = r12.$spec
            com.paytm.sprint.sdk.sdui.engine.SimpleNudgeAnalyticsConfig r1 = r1.getAnalytics()
            if (r1 == 0) goto L3b
            java.lang.String r1 = r1.getActionEvent()
        L39:
            r7 = r1
            goto L3d
        L3b:
            r1 = 0
            goto L39
        L3d:
            java.lang.String r1 = r12.$componentPath
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r1)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r9 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_CLICK
            com.paytm.sprint.sdk.sdui.engine.SimpleNudgeActionSpec r1 = r12.$action
            java.lang.String r10 = r1.getId()
            r12.label = r13
            r11 = r12
            java.lang.Object r13 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$emitSimpleNudgeNamedAnalytics(r4, r5, r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L60
            goto L83
        L60:
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r13 = r11.$actionDispatcher
            com.paytm.sprint.sdk.sdui.engine.BindsValue r1 = r11.$bindValue
            com.paytm.sprint.sdk.sdui.engine.SimpleNudgeActionSpec r4 = r11.$action
            java.lang.String r4 = r4.getDeeplinkUrl()
            java.lang.String r5 = r11.$componentPath
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r5)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            r11.label = r3
            java.lang.Object r13 = com.paytm.sprint.sdk.sdui.engine.SimpleNudgeActionDispatchKt.dispatchSimpleNudgeActionDeeplinkIfPresent(r13, r1, r4, r2, r12)
            if (r13 != r0) goto L84
        L83:
            return r0
        L84:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintSimpleNudgeHost$4$1$1$2$1$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$SprintSimpleNudgeHost$4$1$1$2$1$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
