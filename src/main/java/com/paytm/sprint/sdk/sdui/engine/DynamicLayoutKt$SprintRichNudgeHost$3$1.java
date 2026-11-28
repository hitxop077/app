package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintRichNudgeHost$3$1", f = "DynamicLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$SprintRichNudgeHost$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ LayoutComponent $anchorComponent;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ kotlinx.coroutines.QLaNltKD $coroutineScope;
    final /* synthetic */ androidx.compose.runtime.QwG7ExJ $latestNudgeEvents;
    final /* synthetic */ NudgeConfig.Rich $nudge;
    final /* synthetic */ androidx.compose.material3.HTDmd $tooltipState;
    int label;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintRichNudgeHost$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintRichNudgeHost$3$1$1", f = "DynamicLayout.kt", i = {}, l = {1306, 1317}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ ActionDispatcher $actionDispatcher;
        final /* synthetic */ AnalyticsEngine $analyticsEngine;
        final /* synthetic */ LayoutComponent $anchorComponent;
        final /* synthetic */ BindsValue $bindValue;
        final /* synthetic */ String $componentPath;
        final /* synthetic */ androidx.compose.runtime.QwG7ExJ $latestNudgeEvents;
        final /* synthetic */ NudgeConfig.Rich $nudge;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LayoutComponent layoutComponent, NudgeConfig.Rich rich, AnalyticsEngine analyticsEngine, BindsValue bindsValue, String str, androidx.compose.runtime.QwG7ExJ qwG7ExJ, ActionDispatcher actionDispatcher, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$anchorComponent = layoutComponent;
            this.$nudge = rich;
            this.$analyticsEngine = analyticsEngine;
            this.$bindValue = bindsValue;
            this.$componentPath = str;
            this.$latestNudgeEvents = qwG7ExJ;
            this.$actionDispatcher = actionDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$anchorComponent, this.$nudge, this.$analyticsEngine, this.$bindValue, this.$componentPath, this.$latestNudgeEvents, this.$actionDispatcher, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0099  */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0060, code lost:
        
            if (r15 == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00b1, code lost:
        
            if (com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.dispatchResolved$default(r3, r4, r5, null, null, r8, 12, null) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00b3, code lost:
        
            return r0;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00b1 -> B:26:0x00b4). Please report as a decompilation issue!!! */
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
                if (r1 == 0) goto L2e
                if (r1 == r3) goto L29
                if (r1 != r2) goto L21
                java.lang.Object r1 = r14.L$2
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r14.L$1
                com.paytm.sprint.sdk.sdui.engine.BindsValue r3 = (com.paytm.sprint.sdk.sdui.engine.BindsValue) r3
                java.lang.Object r4 = r14.L$0
                com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r4 = (com.paytm.sprint.sdk.sdui.actions.ActionDispatcher) r4
                kotlin.ResultKt.throwOnFailure(r15)
                r5 = r3
                r3 = r4
                goto Lb4
            L21:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L29:
                kotlin.ResultKt.throwOnFailure(r15)
                r8 = r14
                goto L63
            L2e:
                kotlin.ResultKt.throwOnFailure(r15)
                r15 = r3
                com.paytm.sprint.sdk.sdui.actions.ActionEvent r3 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_APPEAR
                com.paytm.sprint.sdk.sdui.engine.LayoutComponent r4 = r14.$anchorComponent
                com.paytm.sprint.sdk.sdui.engine.NudgeConfig$Rich r1 = r14.$nudge
                com.paytm.sprint.sdk.analytics.AnalyticsConfig r5 = r1.getAnalytics()
                com.paytm.sprint.sdk.analytics.AnalyticsEngine r6 = r14.$analyticsEngine
                com.paytm.sprint.sdk.sdui.engine.BindsValue r7 = r14.$bindValue
                java.lang.String r1 = r14.$componentPath
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                r8.append(r1)
                java.lang.String r1 = "/nudge"
                r8.append(r1)
                java.lang.String r8 = r8.toString()
                r14.label = r15
                r9 = 0
                r10 = 0
                r12 = 192(0xc0, float:2.69E-43)
                r13 = 0
                r11 = r14
                java.lang.Object r15 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.emitNudgeAnalytics$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                r8 = r11
                if (r15 != r0) goto L63
                goto Lb3
            L63:
                androidx.compose.runtime.QwG7ExJ r15 = r8.$latestNudgeEvents
                java.lang.Object r15 = r15.getValue()
                java.util.Map r15 = (java.util.Map) r15
                com.paytm.sprint.sdk.sdui.actions.ActionEvent r1 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_APPEAR
                java.lang.Object r15 = r15.get(r1)
                java.util.List r15 = (java.util.List) r15
                if (r15 != 0) goto L79
                java.util.List r15 = kotlin.collections.CollectionsKt.emptyList()
            L79:
                com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r1 = r8.$actionDispatcher
                if (r1 == 0) goto Lb6
                r1 = r15
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto Lb6
                java.lang.Iterable r15 = (java.lang.Iterable) r15
                com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r1 = r8.$actionDispatcher
                com.paytm.sprint.sdk.sdui.engine.BindsValue r3 = r8.$bindValue
                java.util.Iterator r15 = r15.iterator()
                r5 = r3
                r3 = r1
                r1 = r15
            L93:
                boolean r15 = r1.hasNext()
                if (r15 == 0) goto Lb6
                java.lang.Object r15 = r1.next()
                r4 = r15
                com.paytm.sprint.sdk.sdui.actions.Action r4 = (com.paytm.sprint.sdk.sdui.actions.Action) r4
                r8.L$0 = r3
                r8.L$1 = r5
                r8.L$2 = r1
                r8.label = r2
                r6 = 0
                r7 = 0
                r9 = 12
                r10 = 0
                java.lang.Object r15 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.dispatchResolved$default(r3, r4, r5, r6, r7, r8, r9, r10)
                if (r15 != r0) goto Lb4
            Lb3:
                return r0
            Lb4:
                r8 = r14
                goto L93
            Lb6:
                kotlin.Unit r15 = kotlin.Unit.INSTANCE
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintRichNudgeHost$3$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$SprintRichNudgeHost$3$1(androidx.compose.material3.HTDmd hTDmd, kotlinx.coroutines.QLaNltKD qLaNltKD, LayoutComponent layoutComponent, NudgeConfig.Rich rich, AnalyticsEngine analyticsEngine, BindsValue bindsValue, String str, androidx.compose.runtime.QwG7ExJ qwG7ExJ, ActionDispatcher actionDispatcher, Continuation<? super DynamicLayoutKt$SprintRichNudgeHost$3$1> continuation) {
        super(2, continuation);
        this.$tooltipState = hTDmd;
        this.$coroutineScope = qLaNltKD;
        this.$anchorComponent = layoutComponent;
        this.$nudge = rich;
        this.$analyticsEngine = analyticsEngine;
        this.$bindValue = bindsValue;
        this.$componentPath = str;
        this.$latestNudgeEvents = qwG7ExJ;
        this.$actionDispatcher = actionDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$SprintRichNudgeHost$3$1(this.$tooltipState, this.$coroutineScope, this.$anchorComponent, this.$nudge, this.$analyticsEngine, this.$bindValue, this.$componentPath, this.$latestNudgeEvents, this.$actionDispatcher, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$tooltipState.isVisible()) {
            return Unit.INSTANCE;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$coroutineScope, null, null, new AnonymousClass1(this.$anchorComponent, this.$nudge, this.$analyticsEngine, this.$bindValue, this.$componentPath, this.$latestNudgeEvents, this.$actionDispatcher, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$SprintRichNudgeHost$3$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
