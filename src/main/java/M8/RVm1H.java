package M8;

import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RVm1H implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView njNibPNp;

    public RVm1H(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView) {
        this.njNibPNp = bankPPSMTPpsPrimaryCardView;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public final Object emit(Object obj, Continuation continuation) {
        if (((Boolean) obj).booleanValue()) {
            BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = this.njNibPNp;
            int i10 = BankPPSMTPpsPrimaryCardView.lw3QOa;
            bankPPSMTPpsPrimaryCardView.fk0tr();
        }
        return Unit.INSTANCE;
    }
}
