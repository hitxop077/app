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
public final class ECK8f extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VxC6IxVA f284b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECK8f(VxC6IxVA vxC6IxVA, Continuation continuation) {
        super(2, continuation);
        this.f284b = vxC6IxVA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ECK8f(this.f284b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new ECK8f(this.f284b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f283a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.f284b.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS = null;
            }
            kotlinx.coroutines.flow.Qq2TyU2J cashBackStripClicked = bankPPSPostTxnEventSharedViewModelBankPPS.getCashBackStripClicked();
            YcaGN ycaGN = new YcaGN(this.f284b);
            this.f283a = 1;
            if (cashBackStripClicked.collect(ycaGN, this) == coroutine_suspended) {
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
