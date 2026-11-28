package com.paytm.sprint.sdk.sdui.engine;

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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderButton$1$1", f = "DynamicLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderButton$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ TransitionController $animController;
    final /* synthetic */ androidx.compose.ui.graphics.ANa7XE $contentColor;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderButton$1$1(TransitionController transitionController, androidx.compose.ui.graphics.ANa7XE aNa7XE, Continuation<? super DynamicLayoutKt$RenderButton$1$1> continuation) {
        super(2, continuation);
        this.$animController = transitionController;
        this.$contentColor = aNa7XE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderButton$1$1(this.$animController, this.$contentColor, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.compose.ui.graphics.ANa7XE aNa7XE;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TransitionController transitionController = this.$animController;
        if (transitionController != null && (aNa7XE = this.$contentColor) != null) {
            transitionController.m378handleBindingChangeColor4WTKRHQ(AnimatableProperty.Color, aNa7XE.sMxPLer());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderButton$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
