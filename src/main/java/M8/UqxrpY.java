package M8;

import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.RequestType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class UqxrpY extends SFDataObserver {
    public final /* synthetic */ VxC6IxVA njNibPNp;

    public UqxrpY(VxC6IxVA vxC6IxVA) {
        this.njNibPNp = vxC6IxVA;
    }

    @Override // net.one97.storefront.client.SFDataObserver
    public final boolean isAutoRenderEnabled() {
        return false;
    }

    @Override // net.one97.storefront.client.SFDataObserver
    public final void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // net.one97.storefront.client.SFDataObserver
    public final void onSanitizationFailure(RequestType requestType, Throwable th2) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        String str = this.njNibPNp.vskcqLTQ;
        Objects.toString(requestType);
        NkLCk nkLCk = this.njNibPNp.njNibPNp;
        BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS = null;
        if (nkLCk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            nkLCk = null;
        }
        VxC6IxVA vxC6IxVA = this.njNibPNp;
        nkLCk.vskcqLTQ = vxC6IxVA.gmzPK;
        NkLCk nkLCk2 = vxC6IxVA.njNibPNp;
        if (nkLCk2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            nkLCk2 = null;
        }
        BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS2 = this.njNibPNp.zYD7SXW6;
        if (bankPPSPostTxnViewModelBankPPS2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            bankPPSPostTxnViewModelBankPPS = bankPPSPostTxnViewModelBankPPS2;
        }
        nkLCk2.mK94T(bankPPSPostTxnViewModelBankPPS.getBaseVCCustomViewListV2(this.njNibPNp.gmzPK));
    }

    @Override // net.one97.storefront.client.SFDataObserver
    public final void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel sanitizedResponseModel) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(sanitizedResponseModel, "sanitizedResponseModel");
        super.onSanitizationSuccess(requestType, sanitizedResponseModel);
        sanitizedResponseModel.getRvWidgets().size();
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.njNibPNp.gmzPK;
        BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS = null;
        Objects.toString(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() : null);
        VxC6IxVA vxC6IxVA = this.njNibPNp;
        vxC6IxVA.pz7TsV = sanitizedResponseModel;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = vxC6IxVA.gmzPK;
        if (bankPPSPostTransactionUIDataModel2 == null || !bankPPSPostTransactionUIDataModel2.getShowFullSuccessAnimation()) {
            sanitizedResponseModel.getRvWidgets().size();
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = this.njNibPNp.gmzPK;
            Objects.toString(bankPPSPostTransactionUIDataModel3 != null ? bankPPSPostTransactionUIDataModel3.getBankPPSTxnStatus() : null);
            return;
        }
        sanitizedResponseModel.getRvWidgets().size();
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel4 = this.njNibPNp.gmzPK;
        Objects.toString(bankPPSPostTransactionUIDataModel4 != null ? bankPPSPostTransactionUIDataModel4.getBankPPSTxnStatus() : null);
        BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS2 = this.njNibPNp.zYD7SXW6;
        if (bankPPSPostTxnViewModelBankPPS2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            bankPPSPostTxnViewModelBankPPS = bankPPSPostTxnViewModelBankPPS2;
        }
        bankPPSPostTxnViewModelBankPPS.updateStoreFrontResponse(sanitizedResponseModel);
    }
}
