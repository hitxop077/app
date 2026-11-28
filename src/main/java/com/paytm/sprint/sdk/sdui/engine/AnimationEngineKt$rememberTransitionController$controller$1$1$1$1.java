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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$rememberTransitionController$controller$1$1$1$1", f = "AnimationEngine.kt", i = {}, l = {348}, m = "invokeSuspend", n = {}, s = {})
public final class AnimationEngineKt$rememberTransitionController$controller$1$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ androidx.compose.animation.core.MY3jR $anim;
    final /* synthetic */ androidx.compose.ui.graphics.ANa7XE $initialBackgroundColor;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimationEngineKt$rememberTransitionController$controller$1$1$1$1(androidx.compose.animation.core.MY3jR mY3jR, androidx.compose.ui.graphics.ANa7XE aNa7XE, Continuation<? super AnimationEngineKt$rememberTransitionController$controller$1$1$1$1> continuation) {
        super(2, continuation);
        this.$anim = mY3jR;
        this.$initialBackgroundColor = aNa7XE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnimationEngineKt$rememberTransitionController$controller$1$1$1$1(this.$anim, this.$initialBackgroundColor, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            androidx.compose.animation.core.MY3jR mY3jR = this.$anim;
            androidx.compose.ui.graphics.ANa7XE aNa7XE = this.$initialBackgroundColor;
            this.label = 1;
            if (mY3jR.n84TFkA9(aNa7XE, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((AnimationEngineKt$rememberTransitionController$controller$1$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
