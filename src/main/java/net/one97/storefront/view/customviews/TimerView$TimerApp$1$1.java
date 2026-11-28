package net.one97.storefront.view.customviews;

import androidx.compose.runtime.FjjWA4N;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import net.one97.storefront.view.util.TimerUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.customviews.TimerView$TimerApp$1$1", f = "TimerView.kt", i = {}, l = {Constants.ACTION_INCORRECT_OTP, 166}, m = "invokeSuspend", n = {}, s = {})
public final class TimerView$TimerApp$1$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $holdAtZero;
    final /* synthetic */ Function0<Unit> $onExpired;
    final /* synthetic */ FjjWA4N $timeInSeconds$delegate;
    int label;
    final /* synthetic */ TimerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimerView$TimerApp$1$1(TimerView timerView, boolean z10, Function0<Unit> function0, FjjWA4N fjjWA4N, Continuation<? super TimerView$TimerApp$1$1> continuation) {
        super(2, continuation);
        this.this$0 = timerView;
        this.$holdAtZero = z10;
        this.$onExpired = function0;
        this.$timeInSeconds$delegate = fjjWA4N;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimerView$TimerApp$1$1(this.this$0, this.$holdAtZero, this.$onExpired, this.$timeInSeconds$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.isRunning()) {
                TimerUtils timerUtils = TimerUtils.INSTANCE;
                String str = this.this$0.expiryDate;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                    str = null;
                }
                long timeDifference = timerUtils.getTimeDifference(str) / ((long) 1000);
                FjjWA4N fjjWA4N = this.$timeInSeconds$delegate;
                if (this.$holdAtZero) {
                    timeDifference = Math.max(0L, timeDifference);
                }
                TimerView.TimerApp$lambda$2(fjjWA4N, timeDifference);
            }
            this.this$0.setVisible$storefront_release(true);
            TimerUtils.INSTANCE.timerLogs$storefront_release("TimerVisibility ", "isVisible " + this.this$0.isVisible$storefront_release() + " and isRunning " + this.this$0.isRunning());
        } else if (i10 == 1) {
            ResultKt.throwOnFailure(obj);
            FjjWA4N fjjWA4N2 = this.$timeInSeconds$delegate;
            TimerView.TimerApp$lambda$2(fjjWA4N2, TimerView.TimerApp$lambda$1(fjjWA4N2) - 1);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        while (this.this$0.isRunning() && this.this$0.isVisible$storefront_release()) {
            if (TimerView.TimerApp$lambda$1(this.$timeInSeconds$delegate) >= 0) {
                TimerUtils.timerLogs$storefront_release$default(TimerUtils.INSTANCE, null, String.valueOf(TimerView.TimerApp$lambda$1(this.$timeInSeconds$delegate)), 1, null);
                this.label = 1;
                if (VX4rr.aXYSYCVY(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                FjjWA4N fjjWA4N3 = this.$timeInSeconds$delegate;
                TimerView.TimerApp$lambda$2(fjjWA4N3, TimerView.TimerApp$lambda$1(fjjWA4N3) - 1);
            } else if (this.$holdAtZero) {
                TimerView.TimerApp$lambda$2(this.$timeInSeconds$delegate, 0L);
                this.label = 2;
                if (VX4rr.aXYSYCVY(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.this$0.setVisible$storefront_release(false);
                Function0<Unit> function0 = this.$onExpired;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((TimerView$TimerApp$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
