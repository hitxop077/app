package M8;

import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.SanitizedResponseModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class WK4bFH implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ VxC6IxVA njNibPNp;

    public WK4bFH(VxC6IxVA vxC6IxVA) {
        this.njNibPNp = vxC6IxVA;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return eszJ2B0a((SanitizedResponseModel) obj);
    }

    public final Unit eszJ2B0a(SanitizedResponseModel sanitizedResponseModel) {
        sanitizedResponseModel.getRvWidgets().size();
        VxC6IxVA vxC6IxVA = this.njNibPNp;
        vxC6IxVA.pz7TsV = sanitizedResponseModel;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = vxC6IxVA.gmzPK;
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = null;
        if ((bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() : null) == BankPPSTxnStatus.PROCESSING) {
            sanitizedResponseModel.getRvWidgets().size();
            this.njNibPNp.f();
        } else {
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = this.njNibPNp.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS2 = null;
            }
            if (bankPPSPostTxnEventSharedViewModelBankPPS2.getHasUpdateUiMethodCalledFromEndAnim()) {
                this.njNibPNp.f();
                BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.njNibPNp.xINpNt2d;
                if (bankPPSPostTxnEventSharedViewModelBankPPS3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                } else {
                    bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSPostTxnEventSharedViewModelBankPPS3;
                }
                bankPPSPostTxnEventSharedViewModelBankPPS.updateHasUpdateUiMethodCalledFromEndAnim(true);
            }
        }
        return Unit.INSTANCE;
    }
}
