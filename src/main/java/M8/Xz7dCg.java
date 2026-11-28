package M8;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsMandatePrimaryCardView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Xz7dCg implements B7.RFQ3AA8 {
    public final /* synthetic */ TextView aXYSYCVY;
    public final /* synthetic */ String eLbhX59K;
    public final /* synthetic */ BankPPSMTPpsMandatePrimaryCardView eszJ2B0a;

    public Xz7dCg(BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView, TextView textView, String str) {
        this.eszJ2B0a = bankPPSMTPpsMandatePrimaryCardView;
        this.aXYSYCVY = textView;
        this.eLbhX59K = str;
    }

    @Override // B7.RFQ3AA8
    public final void onSuccess(Object obj, B7.LNd998w lNd998w) {
        BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView = this.eszJ2B0a;
        TextView textView = this.aXYSYCVY;
        String str = this.eLbhX59K;
        bankPPSMTPpsMandatePrimaryCardView.getClass();
        BankPPSMTPpsMandatePrimaryCardView.oZ7qYn((Drawable) obj, textView, str);
    }

    @Override // B7.RFQ3AA8
    public final void onError(Exception exc) {
    }
}
