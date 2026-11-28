package M8;

import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS;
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
public final class Wl27nX2 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VxC6IxVA f415b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Wl27nX2(VxC6IxVA vxC6IxVA, Continuation continuation) {
        super(2, continuation);
        this.f415b = vxC6IxVA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Wl27nX2(this.f415b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Wl27nX2(this.f415b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f414a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS = this.f415b.zYD7SXW6;
            if (bankPPSPostTxnViewModelBankPPS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bankPPSPostTxnViewModelBankPPS = null;
            }
            kotlinx.coroutines.flow.Qq2TyU2J bankPPSFileDownloadHelper = bankPPSPostTxnViewModelBankPPS.getBankPPSFileDownloadHelper();
            F2eIDhA8 f2eIDhA8 = new F2eIDhA8(this.f415b);
            this.f414a = 1;
            if (bankPPSFileDownloadHelper.collect(f2eIDhA8, this) == coroutine_suspended) {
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
