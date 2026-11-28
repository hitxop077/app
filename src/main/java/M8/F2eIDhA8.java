package M8;

import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class F2eIDhA8 implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ VxC6IxVA njNibPNp;

    public F2eIDhA8(VxC6IxVA vxC6IxVA) {
        this.njNibPNp = vxC6IxVA;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public final Object emit(Object obj, Continuation continuation) {
        if (((IGmZk) obj) != null) {
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.njNibPNp.xINpNt2d;
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = null;
            if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS = null;
            }
            if (bankPPSPostTxnEventSharedViewModelBankPPS.shouldShowSuccessAnimation(this.njNibPNp.gmzPK)) {
                BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.njNibPNp.xINpNt2d;
                if (bankPPSPostTxnEventSharedViewModelBankPPS3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                } else {
                    bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSPostTxnEventSharedViewModelBankPPS3;
                }
                bankPPSPostTxnEventSharedViewModelBankPPS2.updateSuccessAnimationStatus(true);
            }
        }
        return Unit.INSTANCE;
    }
}
