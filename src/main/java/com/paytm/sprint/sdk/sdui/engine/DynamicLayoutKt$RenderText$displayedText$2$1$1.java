package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderText$displayedText$2$1$1", f = "DynamicLayout.kt", i = {}, l = {2118}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderText$displayedText$2$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $contentDurationMs;
    final /* synthetic */ androidx.compose.animation.core.MY3jR $counter;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $settled$delegate;
    final /* synthetic */ double $target;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderText$displayedText$2$1$1(androidx.compose.animation.core.MY3jR mY3jR, double d10, int i10, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super DynamicLayoutKt$RenderText$displayedText$2$1$1> continuation) {
        super(2, continuation);
        this.$counter = mY3jR;
        this.$target = d10;
        this.$contentDurationMs = i10;
        this.$settled$delegate = fjjWA4N;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderText$displayedText$2$1$1(this.$counter, this.$target, this.$contentDurationMs, this.$settled$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DynamicLayoutKt$RenderText$displayedText$2$1$1 dynamicLayoutKt$RenderText$displayedText$2$1$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            DynamicLayoutKt$RenderText$displayedText$2.invoke$lambda$5(this.$settled$delegate, false);
            androidx.compose.animation.core.MY3jR mY3jR = this.$counter;
            Float fBoxFloat = Boxing.boxFloat((float) this.$target);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(this.$contentDurationMs, 0, androidx.compose.animation.core.ZKBAd.osx7Pl0E(), 2, null);
            this.label = 1;
            dynamicLayoutKt$RenderText$displayedText$2$1$1 = this;
            if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, ajKBkUYRSwDm, null, null, dynamicLayoutKt$RenderText$displayedText$2$1$1, 12, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            dynamicLayoutKt$RenderText$displayedText$2$1$1 = this;
        }
        DynamicLayoutKt$RenderText$displayedText$2.invoke$lambda$5(dynamicLayoutKt$RenderText$displayedText$2$1$1.$settled$delegate, true);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderText$displayedText$2$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
