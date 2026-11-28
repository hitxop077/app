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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$TransitionsWrapper$12$1", f = "DynamicLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$TransitionsWrapper$12$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ TransitionController $controller;
    final /* synthetic */ Float $resolvedShadowElevationDp;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$TransitionsWrapper$12$1(Float f10, TransitionController transitionController, Continuation<? super DynamicLayoutKt$TransitionsWrapper$12$1> continuation) {
        super(2, continuation);
        this.$resolvedShadowElevationDp = f10;
        this.$controller = transitionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$TransitionsWrapper$12$1(this.$resolvedShadowElevationDp, this.$controller, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TransitionController transitionController;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Float f10 = this.$resolvedShadowElevationDp;
        if (f10 != null && (transitionController = this.$controller) != null) {
            transitionController.handleBindingChangeFloat(AnimatableProperty.ShadowElevation, f10.floatValue());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$TransitionsWrapper$12$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
