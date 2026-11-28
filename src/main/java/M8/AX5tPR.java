package M8;

import com.paytmbank.ppssdk.C2;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AX5tPR extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankPPSPostTxnViewModelBankPPS f243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2 f244c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AX5tPR(BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS, C2 c10, Continuation continuation) {
        super(2, continuation);
        this.f243b = bankPPSPostTxnViewModelBankPPS;
        this.f244c = c10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AX5tPR(this.f243b, this.f244c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new AX5tPR(this.f243b, this.f244c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f242a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS = this.f243b;
            C2 c10 = this.f244c;
            this.f242a = 1;
            if (bankPPSPostTxnViewModelBankPPS.callCheckUserRegisteredOnWhatsAppApi(c10, this) == coroutine_suspended) {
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
}
