package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyListItemBody$onItemLongPress$1$1$1", f = "DynamicLayout.kt", i = {0, 1, 1}, l = {3018, 3030}, m = "invokeSuspend", n = {"bound", "bound", "disp"}, s = {"L$0", "L$0", "L$1"})
public final class DynamicLayoutKt$RenderLazyListItemBody$onItemLongPress$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ LayoutComponent.LazyList $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ int $index;
    final /* synthetic */ JsonElement $itemData;
    final /* synthetic */ androidx.compose.runtime.QwG7ExJ $latestActions;
    final /* synthetic */ androidx.compose.runtime.QwG7ExJ $latestDispatcher;
    final /* synthetic */ androidx.compose.runtime.QwG7ExJ $latestItemBind;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderLazyListItemBody$onItemLongPress$1$1$1(androidx.compose.runtime.QwG7ExJ qwG7ExJ, JsonElement jsonElement, LayoutComponent.LazyList lazyList, String str, AnalyticsEngine analyticsEngine, int i10, androidx.compose.runtime.QwG7ExJ qwG7ExJ2, androidx.compose.runtime.QwG7ExJ qwG7ExJ3, Continuation<? super DynamicLayoutKt$RenderLazyListItemBody$onItemLongPress$1$1$1> continuation) {
        super(2, continuation);
        this.$latestItemBind = qwG7ExJ;
        this.$itemData = jsonElement;
        this.$component = lazyList;
        this.$componentPath = str;
        this.$analyticsEngine = analyticsEngine;
        this.$index = i10;
        this.$latestDispatcher = qwG7ExJ2;
        this.$latestActions = qwG7ExJ3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderLazyListItemBody$onItemLongPress$1$1$1(this.$latestItemBind, this.$itemData, this.$component, this.$componentPath, this.$analyticsEngine, this.$index, this.$latestDispatcher, this.$latestActions, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0096  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00bd -> B:29:0x00c0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyListItemBody$onItemLongPress$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderLazyListItemBody$onItemLongPress$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
