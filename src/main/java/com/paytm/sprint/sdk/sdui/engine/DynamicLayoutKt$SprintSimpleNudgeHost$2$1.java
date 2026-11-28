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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintSimpleNudgeHost$2$1", f = "DynamicLayout.kt", i = {}, l = {1444}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$SprintSimpleNudgeHost$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $afterMs;
    final /* synthetic */ androidx.compose.material3.HTDmd $tooltipState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$SprintSimpleNudgeHost$2$1(Integer num, androidx.compose.material3.HTDmd hTDmd, Continuation<? super DynamicLayoutKt$SprintSimpleNudgeHost$2$1> continuation) {
        super(2, continuation);
        this.$afterMs = num;
        this.$tooltipState = hTDmd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$SprintSimpleNudgeHost$2$1(this.$afterMs, this.$tooltipState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Integer num = this.$afterMs;
            if (num == null) {
                return Unit.INSTANCE;
            }
            int iIntValue = num.intValue();
            if (iIntValue <= 0) {
                return Unit.INSTANCE;
            }
            if (this.$tooltipState.isVisible()) {
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(iIntValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$tooltipState.isVisible()) {
            this.$tooltipState.dismiss();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$SprintSimpleNudgeHost$2$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
