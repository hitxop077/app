package M8;

import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XxnYoM8 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BankPPSPostTxnEventSharedViewModelBankPPS f426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankPPSPostTransactionUIDataModel f429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BankPPSPostTxnEventSharedViewModelBankPPS f430e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XxnYoM8(BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS, Continuation continuation) {
        super(2, continuation);
        this.f429d = bankPPSPostTransactionUIDataModel;
        this.f430e = bankPPSPostTxnEventSharedViewModelBankPPS;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        XxnYoM8 xxnYoM8 = new XxnYoM8(this.f429d, this.f430e, continuation);
        xxnYoM8.f428c = obj;
        return xxnYoM8;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((XxnYoM8) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM429constructorimpl;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel;
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f427b;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                bankPPSPostTransactionUIDataModel = this.f429d;
                BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = this.f430e;
                Result.Companion companion = Result.INSTANCE;
                S2Bdu.aXYSYCVY(bankPPSPostTransactionUIDataModel);
                kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = bankPPSPostTxnEventSharedViewModelBankPPS2._postTxnUIData;
                IoNC2g6m ioNC2g6m = new IoNC2g6m(bankPPSPostTransactionUIDataModel);
                this.f428c = bankPPSPostTransactionUIDataModel;
                this.f426a = bankPPSPostTxnEventSharedViewModelBankPPS2;
                this.f427b = 1;
                if (itX6BnZf.emit(ioNC2g6m, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSPostTxnEventSharedViewModelBankPPS2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bankPPSPostTxnEventSharedViewModelBankPPS = this.f426a;
                bankPPSPostTransactionUIDataModel = (BankPPSPostTransactionUIDataModel) this.f428c;
                ResultKt.throwOnFailure(obj);
            }
            HashMap<String, String> extraInfo = bankPPSPostTransactionUIDataModel.getExtraInfo();
            if (extraInfo != null && (str = extraInfo.get("profile_bg_color")) != null) {
                bankPPSPostTxnEventSharedViewModelBankPPS.setBgColor(str);
            }
            if (bankPPSPostTxnEventSharedViewModelBankPPS.shouldShowSuccessAnimation(bankPPSPostTransactionUIDataModel) && !bankPPSPostTxnEventSharedViewModelBankPPS.getHasSuccessActionPlayed()) {
                bankPPSPostTxnEventSharedViewModelBankPPS.updateSuccessAnimationStatus(true);
            }
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.f430e;
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS3._toast.eLbhX59K("Make sure data is valid and try again");
        }
        return Unit.INSTANCE;
    }
}
