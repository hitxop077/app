package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.SprintScreenStateHolder;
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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$1$1", f = "DynamicLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderLazyList$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ LayoutComponent.LazyList $component;
    final /* synthetic */ String $componentId;
    final /* synthetic */ boolean $isVerticalLazy;
    final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $listState;
    final /* synthetic */ SprintScreenStateHolder $stateHolder;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderLazyList$1$1(LayoutComponent.LazyList lazyList, SprintScreenStateHolder sprintScreenStateHolder, String str, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, boolean z10, Continuation<? super DynamicLayoutKt$RenderLazyList$1$1> continuation) {
        super(2, continuation);
        this.$component = lazyList;
        this.$stateHolder = sprintScreenStateHolder;
        this.$componentId = str;
        this.$listState = pGzD6265;
        this.$isVerticalLazy = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderLazyList$1$1(this.$component, this.$stateHolder, this.$componentId, this.$listState, this.$isVerticalLazy, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SprintScreenStateHolder sprintScreenStateHolder;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$component.getUseLazy() && (sprintScreenStateHolder = this.$stateHolder) != null) {
            sprintScreenStateHolder.registerScrollState(this.$componentId, this.$listState, this.$isVerticalLazy);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderLazyList$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
