package M8;

import android.graphics.drawable.Drawable;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Htm2j0A implements B7.RFQ3AA8 {
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView eszJ2B0a;

    public Htm2j0A(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView) {
        this.eszJ2B0a = bankPPSMTPpsPrimaryCardView;
    }

    @Override // B7.RFQ3AA8
    public final void onSuccess(Object obj, B7.LNd998w lNd998w) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS;
        if (obj != null) {
            BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = this.eszJ2B0a;
            if (!(obj instanceof Drawable) || (bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSMTPpsPrimaryCardView.i2VlO) == null) {
                return;
            }
            bankPPSPostTxnEventSharedViewModelBankPPS.savePayeeDrawable((Drawable) obj);
        }
    }

    @Override // B7.RFQ3AA8
    public final void onError(Exception exc) {
    }
}
