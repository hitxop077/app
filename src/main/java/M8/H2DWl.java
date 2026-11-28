package M8;

import android.graphics.drawable.Drawable;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsMandatePrimaryCardView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class H2DWl implements B7.RFQ3AA8 {
    public final /* synthetic */ BankPPSMTPpsMandatePrimaryCardView eszJ2B0a;

    public H2DWl(BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView) {
        this.eszJ2B0a = bankPPSMTPpsMandatePrimaryCardView;
    }

    @Override // B7.RFQ3AA8
    public final void onSuccess(Object obj, B7.LNd998w lNd998w) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS;
        Drawable drawable = (Drawable) obj;
        if (drawable == null || (bankPPSPostTxnEventSharedViewModelBankPPS = this.eszJ2B0a.i2VlO) == null) {
            return;
        }
        bankPPSPostTxnEventSharedViewModelBankPPS.savepcLogoDrawable(drawable);
    }

    @Override // B7.RFQ3AA8
    public final void onError(Exception exc) {
    }
}
