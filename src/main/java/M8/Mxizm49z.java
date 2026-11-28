package M8;

import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsMandatePrimaryCardView;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Mxizm49z extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankPPSMTPpsMandatePrimaryCardView f333b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mxizm49z(BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView, Continuation continuation) {
        super(2, continuation);
        this.f333b = bankPPSMTPpsMandatePrimaryCardView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Mxizm49z(this.f333b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Mxizm49z(this.f333b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.CWlPQz9u successLvAnimationStatus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f332a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.f333b.i2VlO;
            if (bankPPSPostTxnEventSharedViewModelBankPPS == null || (successLvAnimationStatus = bankPPSPostTxnEventSharedViewModelBankPPS.getSuccessLvAnimationStatus()) == null) {
                return Unit.INSTANCE;
            }
            SUkpKn2 sUkpKn2 = new SUkpKn2(this.f333b);
            this.f332a = 1;
            if (successLvAnimationStatus.collect(sUkpKn2, this) == coroutine_suspended) {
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
