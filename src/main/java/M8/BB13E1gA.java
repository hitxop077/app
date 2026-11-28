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
public final class BB13E1gA extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VxC6IxVA f254b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BB13E1gA(VxC6IxVA vxC6IxVA, Continuation continuation) {
        super(2, continuation);
        this.f254b = vxC6IxVA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BB13E1gA(this.f254b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new BB13E1gA(this.f254b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f253a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.f254b.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS = null;
            }
            kotlinx.coroutines.flow.AliKj1I showBottomLogosLayout = bankPPSPostTxnEventSharedViewModelBankPPS.getShowBottomLogosLayout();
            SSStvurU sSStvurU = new SSStvurU(this.f254b);
            this.f253a = 1;
            if (showBottomLogosLayout.collect(sSStvurU, this) == coroutine_suspended) {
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
