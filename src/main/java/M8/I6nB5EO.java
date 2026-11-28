package M8;

import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class I6nB5EO extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BankPPSPostTxnViewModelBankPPS f311a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I6nB5EO(BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS, Continuation continuation) {
        super(2, continuation);
        this.f311a = bankPPSPostTxnViewModelBankPPS;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new I6nB5EO(this.f311a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new I6nB5EO(this.f311a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.f311a._BankPPS_shareMediaFlowHelper.postValue(new PH21eun(this.f311a.getBankPPSShareMediaFlowModel()));
        return Unit.INSTANCE;
    }
}
