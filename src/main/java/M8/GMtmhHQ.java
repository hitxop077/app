package M8;

import com.paytmbank.ppssdk.model.BankPPSBalanceState;
import com.paytmbank.ppssdk.view.fragments.BankPPSMinimalisticBottomSheetDialogFragment;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class GMtmhHQ implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ BankPPSMinimalisticBottomSheetDialogFragment njNibPNp;

    public GMtmhHQ(BankPPSMinimalisticBottomSheetDialogFragment bankPPSMinimalisticBottomSheetDialogFragment) {
        this.njNibPNp = bankPPSMinimalisticBottomSheetDialogFragment;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public final Object emit(Object obj, Continuation continuation) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS;
        if ((((BankPPSBalanceState) obj) instanceof BankPPSBalanceState.ShowLoader) && (bankPPSPostTxnEventSharedViewModelBankPPS = this.njNibPNp.eventViewModel) != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS.changeBalanceState(BankPPSBalanceState.EmptyStateBankPPS.INSTANCE);
        }
        return Unit.INSTANCE;
    }
}
