package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import com.paytm.sprint.sdk.sdui.actions.SprintEventSink;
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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderVisibleComponent$1$1", f = "DynamicLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderVisibleComponent$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ kotlinx.coroutines.QLaNltKD $coroutineScope;
    final /* synthetic */ Map<ActionEvent, List<Action>> $eventActions;
    final /* synthetic */ SprintEventSink $eventSink;
    int label;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderVisibleComponent$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderVisibleComponent$1$1$1", f = "DynamicLayout.kt", i = {}, l = {1019, 1029}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ ActionDispatcher $actionDispatcher;
        final /* synthetic */ AnalyticsEngine $analyticsEngine;
        final /* synthetic */ BindsValue $bindValue;
        final /* synthetic */ LayoutComponent $component;
        final /* synthetic */ String $componentPath;
        final /* synthetic */ Map<ActionEvent, List<Action>> $eventActions;
        final /* synthetic */ SprintEventSink $eventSink;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(LayoutComponent layoutComponent, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, Map<ActionEvent, ? extends List<? extends Action>> map, ActionDispatcher actionDispatcher, SprintEventSink sprintEventSink, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$component = layoutComponent;
            this.$componentPath = str;
            this.$analyticsEngine = analyticsEngine;
            this.$bindValue = bindsValue;
            this.$eventActions = map;
            this.$actionDispatcher = actionDispatcher;
            this.$eventSink = sprintEventSink;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$component, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$eventActions, this.$actionDispatcher, this.$eventSink, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
        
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
                goto L77
            L14:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1c:
                kotlin.ResultKt.throwOnFailure(r20)
                goto L43
            L20:
                kotlin.ResultKt.throwOnFailure(r20)
                com.paytm.sprint.sdk.sdui.actions.ActionEvent r0 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_LOAD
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
                if (r0 != r11) goto L43
                goto L76
            L43:
                java.util.Map<com.paytm.sprint.sdk.sdui.actions.ActionEvent, java.util.List<com.paytm.sprint.sdk.sdui.actions.Action>> r0 = r5.$eventActions
                com.paytm.sprint.sdk.sdui.actions.ActionEvent r13 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_LOAD
                java.lang.Object r0 = r0.get(r13)
                r1 = r0
                java.util.List r1 = (java.util.List) r1
                if (r1 == 0) goto L77
                com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r0 = r5.$actionDispatcher
                com.paytm.sprint.sdk.sdui.engine.BindsValue r2 = r5.$bindValue
                com.paytm.sprint.sdk.sdui.engine.LayoutComponent r14 = r5.$component
                com.paytm.sprint.sdk.sdui.actions.SprintEventSink r4 = r5.$eventSink
                r3 = r1
                java.util.Collection r3 = (java.util.Collection) r3
                boolean r3 = r3.isEmpty()
                if (r3 != 0) goto L77
                if (r0 == 0) goto L77
                r17 = 12
                r18 = 0
                r15 = 0
                r16 = 0
                com.paytm.sprint.sdk.sdui.engine.SprintEventPayload r3 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.eventPayload$default(r13, r14, r15, r16, r17, r18)
                r5.label = r12
                java.lang.Object r0 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$dispatchForEvent(r0, r1, r2, r3, r4, r5)
                if (r0 != r11) goto L77
            L76:
                return r11
            L77:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderVisibleComponent$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderVisibleComponent$1$1(kotlinx.coroutines.QLaNltKD qLaNltKD, LayoutComponent layoutComponent, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, Map<ActionEvent, ? extends List<? extends Action>> map, ActionDispatcher actionDispatcher, SprintEventSink sprintEventSink, Continuation<? super DynamicLayoutKt$RenderVisibleComponent$1$1> continuation) {
        super(2, continuation);
        this.$coroutineScope = qLaNltKD;
        this.$component = layoutComponent;
        this.$componentPath = str;
        this.$analyticsEngine = analyticsEngine;
        this.$bindValue = bindsValue;
        this.$eventActions = map;
        this.$actionDispatcher = actionDispatcher;
        this.$eventSink = sprintEventSink;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderVisibleComponent$1$1(this.$coroutineScope, this.$component, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$eventActions, this.$actionDispatcher, this.$eventSink, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$coroutineScope, null, null, new AnonymousClass1(this.$component, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$eventActions, this.$actionDispatcher, this.$eventSink, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderVisibleComponent$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
