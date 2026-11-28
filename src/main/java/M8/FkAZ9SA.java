package M8;

import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import net.one97.storefront.modal.SanitizedResponseModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FkAZ9SA extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankPPSPostTxnViewModelBankPPS f295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SanitizedResponseModel f296c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FkAZ9SA(BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS, SanitizedResponseModel sanitizedResponseModel, Continuation continuation) {
        super(2, continuation);
        this.f295b = bankPPSPostTxnViewModelBankPPS;
        this.f296c = sanitizedResponseModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FkAZ9SA(this.f295b, this.f296c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new FkAZ9SA(this.f295b, this.f296c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f294a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.AliKj1I aliKj1I = this.f295b._storeFrontResponse;
            SanitizedResponseModel sanitizedResponseModel = this.f296c;
            this.f294a = 1;
            if (aliKj1I.emit(sanitizedResponseModel, this) == coroutine_suspended) {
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
