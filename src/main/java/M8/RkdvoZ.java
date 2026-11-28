package M8;

import androidx.compose.ui.platform.ComposeView;
import com.paytmbank.ppssdk.model.BankPPSBalanceState;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.view.fragments.BankPPSMinimalisticBottomSheetDialogFragment;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RkdvoZ implements Function2 {
    public final /* synthetic */ BankPPSMinimalisticBottomSheetDialogFragment njNibPNp;
    public final /* synthetic */ ComposeView vo5p9AUA;

    public RkdvoZ(BankPPSMinimalisticBottomSheetDialogFragment bankPPSMinimalisticBottomSheetDialogFragment, ComposeView composeView) {
        this.njNibPNp = bankPPSMinimalisticBottomSheetDialogFragment;
        this.vo5p9AUA = composeView;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.SFMiYa sFMiYa = (androidx.compose.runtime.SFMiYa) obj;
        int iIntValue = ((Number) obj2).intValue();
        if ((iIntValue & 3) == 2 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1933093165, iIntValue, -1, "com.paytmbank.ppssdk.view.fragments.BankPPSMinimalisticBottomSheetDialogFragment.onCreateView.<anonymous>.<anonymous> (BankPPSMinimalisticBottomSheetDialogFragment.kt:131)");
            }
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.njNibPNp.eventViewModel;
            if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
                BankPPSMinimalisticBottomSheetDialogFragment bankPPSMinimalisticBottomSheetDialogFragment = this.njNibPNp;
                ComposeView composeView = this.vo5p9AUA;
                sFMiYa.rJCQt16(-1550617788);
                Object objSgXstV = sFMiYa.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = bankPPSPostTxnEventSharedViewModelBankPPS.getBankPPSBalanceState();
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.runtime.QwG7ExJ qwG7ExJEszJ2B0a = androidx.compose.runtime.SvaBAkIt.eszJ2B0a((kotlinx.coroutines.flow.Qq2TyU2J) objSgXstV, BankPPSBalanceState.EmptyStateBankPPS.INSTANCE, null, sFMiYa, 48, 2);
                BankPPSTxnMeta bankPPSTxnMeta = bankPPSMinimalisticBottomSheetDialogFragment.bankPPSTxnMetaData;
                sFMiYa.rJCQt16(-1859685247);
                if (bankPPSTxnMeta != null) {
                    String str = bankPPSMinimalisticBottomSheetDialogFragment.formatedDate;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("formatedDate");
                        str = null;
                    }
                    BankPPSBalanceState bankPPSBalanceState = (BankPPSBalanceState) qwG7ExJEszJ2B0a.getValue();
                    BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = bankPPSMinimalisticBottomSheetDialogFragment.postUiModel;
                    QLaNltKD.aXYSYCVY(bankPPSTxnMeta, str, bankPPSBalanceState, bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getIntTxnDetails() : null, new Jg4Z0Io9(bankPPSMinimalisticBottomSheetDialogFragment, composeView, bankPPSPostTxnEventSharedViewModelBankPPS), sFMiYa, 0, 0);
                    sFMiYa = sFMiYa;
                }
                sFMiYa.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        return Unit.INSTANCE;
    }
}
