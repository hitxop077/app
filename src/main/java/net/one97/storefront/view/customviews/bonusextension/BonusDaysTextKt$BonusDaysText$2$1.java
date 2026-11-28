package net.one97.storefront.view.customviews.bonusextension;

import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$2$1", f = "BonusDaysText.kt", i = {0, 1}, l = {p497q7.SFMiYa.PP_SAVED_CARD_REQUEST_CODE, 202}, m = "invokeSuspend", n = {"stepDelays", "index$iv"}, s = {"L$0", "I$0"})
public final class BonusDaysTextKt$BonusDaysText$2$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ FjjWA4N $currentDigit$delegate;
    final /* synthetic */ QwG7ExJ $onRollCompleteState;
    final /* synthetic */ int $targetDays;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BonusDaysTextKt$BonusDaysText$2$1(int i10, QwG7ExJ qwG7ExJ, FjjWA4N fjjWA4N, Continuation<? super BonusDaysTextKt$BonusDaysText$2$1> continuation) {
        super(2, continuation);
        this.$targetDays = i10;
        this.$onRollCompleteState = qwG7ExJ;
        this.$currentDigit$delegate = fjjWA4N;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BonusDaysTextKt$BonusDaysText$2$1(this.$targetDays, this.$onRollCompleteState, this.$currentDigit$delegate, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0018, B:21:0x0057, B:23:0x005d, B:25:0x0065, B:26:0x0068, B:14:0x002c, B:20:0x004b, B:17:0x0038), top: B:34:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0065 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0018, B:21:0x0057, B:23:0x005d, B:25:0x0065, B:26:0x0068, B:14:0x002c, B:20:0x004b, B:17:0x0038), top: B:34:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0082 A[LOOP:0: B:21:0x0057->B:29:0x0082, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0081 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<Long> listBonusRollStepDelaysMs;
        FjjWA4N fjjWA4N;
        int i10;
        Iterator it2;
        int i11;
        long jLongValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = this.label;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(obj);
                BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$5(this.$currentDigit$delegate, 1);
                listBonusRollStepDelaysMs = BonusDaysTextKt.bonusRollStepDelaysMs(this.$targetDays);
                this.L$0 = listBonusRollStepDelaysMs;
                this.label = 1;
                if (VX4rr.aXYSYCVY(800L, this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i12 == 1) {
                listBonusRollStepDelaysMs = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i13 = this.I$0;
                it2 = (Iterator) this.L$1;
                fjjWA4N = (FjjWA4N) this.L$0;
                ResultKt.throwOnFailure(obj);
                i10 = i13;
            }
            while (it2.hasNext()) {
                Object next = it2.next();
                i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                jLongValue = ((Number) next).longValue();
                BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$5(fjjWA4N, i10 + 2);
                this.L$0 = fjjWA4N;
                this.L$1 = it2;
                this.I$0 = i11;
                this.label = 2;
                if (VX4rr.aXYSYCVY(jLongValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i10 = i11;
            }
            ((Function0) this.$onRollCompleteState.getValue()).invoke();
            return Unit.INSTANCE;
            fjjWA4N = this.$currentDigit$delegate;
            i10 = 0;
            it2 = listBonusRollStepDelaysMs.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                jLongValue = ((Number) next2).longValue();
                BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$5(fjjWA4N, i10 + 2);
                this.L$0 = fjjWA4N;
                this.L$1 = it2;
                this.I$0 = i11;
                this.label = 2;
                if (VX4rr.aXYSYCVY(jLongValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i10 = i11;
            }
            ((Function0) this.$onRollCompleteState.getValue()).invoke();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            ((Function0) this.$onRollCompleteState.getValue()).invoke();
            throw th2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((BonusDaysTextKt$BonusDaysText$2$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
