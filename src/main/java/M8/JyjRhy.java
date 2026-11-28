package M8;

import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JyjRhy extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VxC6IxVA f327b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JyjRhy(VxC6IxVA vxC6IxVA, Continuation continuation) {
        super(2, continuation);
        this.f327b = vxC6IxVA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JyjRhy(this.f327b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JyjRhy(this.f327b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f326a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.f327b.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS = null;
            }
            kotlinx.coroutines.flow.CWlPQz9u timerAndProgressBarFlow = bankPPSPostTxnEventSharedViewModelBankPPS.getTimerAndProgressBarFlow();
            IWF8xU2q iWF8xU2q = new IWF8xU2q(this.f327b);
            this.f326a = 1;
            if (timerAndProgressBarFlow.collect(iWF8xU2q, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
