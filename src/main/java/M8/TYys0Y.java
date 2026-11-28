package M8;

import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class TYys0Y extends SFBaseViewHolder {
    public final Qq2TyU2J njNibPNp;
    public final /* synthetic */ NkLCk vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TYys0Y(NkLCk nkLCk, Qq2TyU2J binding) {
        super(binding.njNibPNp);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.vo5p9AUA = nkLCk;
        this.njNibPNp = binding;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public final void doBinding(View view) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.vo5p9AUA.zYD7SXW6;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
            this.njNibPNp.vo5p9AUA.setEventViewModel(bankPPSPostTxnEventSharedViewModelBankPPS);
        }
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.vo5p9AUA.vskcqLTQ;
        if (bankPPSPostTransactionUIDataModel != null) {
            this.njNibPNp.vo5p9AUA.setData(bankPPSPostTransactionUIDataModel);
        }
    }
}
