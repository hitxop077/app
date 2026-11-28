package M8;

import com.paytmbank.ppssdk.widget.BankPPSMTPpsMandatePrimaryCardView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class SUkpKn2 implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ BankPPSMTPpsMandatePrimaryCardView njNibPNp;

    public SUkpKn2(BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView) {
        this.njNibPNp = bankPPSMTPpsMandatePrimaryCardView;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public final Object emit(Object obj, Continuation continuation) {
        if (((Boolean) obj).booleanValue()) {
            BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView = this.njNibPNp;
            int i10 = BankPPSMTPpsMandatePrimaryCardView.xnFvJEz;
            bankPPSMTPpsMandatePrimaryCardView.dUI84();
        }
        return Unit.INSTANCE;
    }
}
