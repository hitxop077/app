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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$job$1", f = "DynamicLayout.kt", i = {}, l = {7125}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$job$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $current;
    final /* synthetic */ androidx.compose.runtime.BcXKTU $heightPxState;
    final /* synthetic */ float $target;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$job$1(float f10, float f11, androidx.compose.runtime.BcXKTU bcXKTU, Continuation<? super DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$job$1> continuation) {
        super(2, continuation);
        this.$current = f10;
        this.$target = f11;
        this.$heightPxState = bcXKTU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(androidx.compose.runtime.BcXKTU bcXKTU, float f10, float f11) {
        bcXKTU.mTWLV(f10);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$job$1(this.$current, this.$target, this.$heightPxState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            float f10 = this.$current;
            float f11 = this.$target;
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(240, 0, null, 6, null);
            final androidx.compose.runtime.BcXKTU bcXKTU = this.$heightPxState;
            Function2 function2 = new Function2() { // from class: com.paytm.sprint.sdk.sdui.engine.XDcqeica
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$job$1.invokeSuspend$lambda$0(bcXKTU, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                }
            };
            this.label = 1;
            if (androidx.compose.animation.core.PNhZ1c.ivfTYNl(f10, f11, 0.0f, ajKBkUYRSwDm, function2, this, 4, null) == coroutine_suspended) {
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
        return ((DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$job$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
