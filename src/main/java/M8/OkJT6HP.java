package M8;

import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class OkJT6HP extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView f341b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkJT6HP(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, Continuation continuation) {
        super(2, continuation);
        this.f341b = bankPPSMTPpsPrimaryCardView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OkJT6HP(this.f341b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new OkJT6HP(this.f341b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.CWlPQz9u successLvAnimationStatus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f340a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.f341b.i2VlO;
            if (bankPPSPostTxnEventSharedViewModelBankPPS == null || (successLvAnimationStatus = bankPPSPostTxnEventSharedViewModelBankPPS.getSuccessLvAnimationStatus()) == null) {
                return Unit.INSTANCE;
            }
            RVm1H rVm1H = new RVm1H(this.f341b);
            this.f340a = 1;
            if (successLvAnimationStatus.collect(rVm1H, this) == coroutine_suspended) {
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
