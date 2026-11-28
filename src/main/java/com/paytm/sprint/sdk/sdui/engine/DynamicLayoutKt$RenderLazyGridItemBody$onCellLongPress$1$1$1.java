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
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyGridItemBody$onCellLongPress$1$1$1", f = "DynamicLayout.kt", i = {}, l = {5219, 5230}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderLazyGridItemBody$onCellLongPress$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ LayoutComponent.LazyGrid $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ int $index;
    final /* synthetic */ BindsValue $itemBindValue;
    final /* synthetic */ JsonElement $itemData;
    final /* synthetic */ Map<ActionEvent, List<Action>> $listEventActions;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderLazyGridItemBody$onCellLongPress$1$1$1(JsonElement jsonElement, LayoutComponent.LazyGrid lazyGrid, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, int i10, Map<ActionEvent, ? extends List<? extends Action>> map, ActionDispatcher actionDispatcher, Continuation<? super DynamicLayoutKt$RenderLazyGridItemBody$onCellLongPress$1$1$1> continuation) {
        super(2, continuation);
        this.$itemData = jsonElement;
        this.$component = lazyGrid;
        this.$componentPath = str;
        this.$analyticsEngine = analyticsEngine;
        this.$itemBindValue = bindsValue;
        this.$index = i10;
        this.$listEventActions = map;
        this.$actionDispatcher = actionDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderLazyGridItemBody$onCellLongPress$1$1$1(this.$itemData, this.$component, this.$componentPath, this.$analyticsEngine, this.$itemBindValue, this.$index, this.$listEventActions, this.$actionDispatcher, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00af A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a6 -> B:28:0x00a9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r12 = 2
            r1 = 1
            if (r0 == 0) goto L2f
            if (r0 == r1) goto L2b
            if (r0 != r12) goto L23
            int r0 = r13.I$0
            java.lang.Object r1 = r13.L$2
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r2 = r13.L$1
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r2 = (com.paytm.sprint.sdk.sdui.actions.ActionDispatcher) r2
            java.lang.Object r3 = r13.L$0
            com.paytm.sprint.sdk.sdui.engine.BindsValue r3 = (com.paytm.sprint.sdk.sdui.engine.BindsValue) r3
            kotlin.ResultKt.throwOnFailure(r14)
            r10 = r1
            r1 = r14
            goto La9
        L23:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2b:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L5d
        L2f:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlinx.serialization.json.JsonElement r0 = r13.$itemData
            if (r0 == 0) goto L38
        L36:
            r5 = r0
            goto L3a
        L38:
            r0 = 0
            goto L36
        L3a:
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r0 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_LONG_PRESS
            com.paytm.sprint.sdk.sdui.engine.LayoutComponent$LazyGrid r2 = r13.$component
            r3 = r2
            java.lang.String r2 = r13.$componentPath
            r4 = r3
            com.paytm.sprint.sdk.analytics.AnalyticsEngine r3 = r13.$analyticsEngine
            r7 = r4
            com.paytm.sprint.sdk.sdui.engine.BindsValue r4 = r13.$itemBindValue
            int r8 = r13.$index
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            r13.label = r1
            r1 = r7
            r7 = 0
            r9 = 128(0x80, float:1.8E-43)
            r10 = 0
            r6 = r8
            r8 = r13
            java.lang.Object r0 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.emitAnalyticsState$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 != r11) goto L5d
            goto La5
        L5d:
            java.util.Map<com.paytm.sprint.sdk.sdui.actions.ActionEvent, java.util.List<com.paytm.sprint.sdk.sdui.actions.Action>> r0 = r13.$listEventActions
            com.paytm.sprint.sdk.sdui.actions.ActionEvent r1 = com.paytm.sprint.sdk.sdui.actions.ActionEvent.ON_ITEM_LONG_PRESS
            java.lang.Object r0 = r0.get(r1)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Laf
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            com.paytm.sprint.sdk.sdui.engine.BindsValue r1 = r13.$itemBindValue
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r2 = r13.$actionDispatcher
            int r3 = r13.$index
            java.util.Iterator r0 = r0.iterator()
            r10 = r0
            r5 = r1
            r0 = r2
            r9 = r3
        L79:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto Laf
            java.lang.Object r1 = r10.next()
            com.paytm.sprint.sdk.sdui.actions.Action r1 = (com.paytm.sprint.sdk.sdui.actions.Action) r1
            com.paytm.sprint.sdk.sdui.actions.Action r1 = com.paytm.sprint.sdk.sdui.actions.ActionParamResolverKt.resolveActionParams(r1, r5)
            if (r0 == 0) goto L79
            java.lang.String r2 = java.lang.String.valueOf(r9)
            r13.L$0 = r5
            r13.L$1 = r0
            r13.L$2 = r10
            r13.I$0 = r9
            r13.label = r12
            r3 = 0
            r4 = 0
            r7 = 12
            r8 = 0
            r6 = r13
            java.lang.Object r1 = com.paytm.sprint.sdk.sdui.actions.ActionDispatcher.dispatch$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r1 != r11) goto La6
        La5:
            return r11
        La6:
            r2 = r0
            r3 = r5
            r0 = r9
        La9:
            com.paytm.sprint.sdk.sdui.actions.ActionResult r1 = (com.paytm.sprint.sdk.sdui.actions.ActionResult) r1
            r9 = r0
            r0 = r2
            r5 = r3
            goto L79
        Laf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyGridItemBody$onCellLongPress$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderLazyGridItemBody$onCellLongPress$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
