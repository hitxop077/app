package M8;

import android.graphics.drawable.Drawable;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import com.paytmbank.ppssdk.widget.BankPPSShimmerTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class W5mV2ako implements B7.RFQ3AA8 {
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView eszJ2B0a;

    public W5mV2ako(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView) {
        this.eszJ2B0a = bankPPSMTPpsPrimaryCardView;
    }

    @Override // B7.RFQ3AA8
    public final void onSuccess(Object obj, B7.LNd998w lNd998w) {
        Drawable drawable = (Drawable) obj;
        if (drawable != null) {
            BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = this.eszJ2B0a;
            BankPPSShimmerTextView receiverInstrumentDescTv = bankPPSMTPpsPrimaryCardView.getBinding().qLTwSRg;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
            bankPPSMTPpsPrimaryCardView.uTIfLNK0(drawable, receiverInstrumentDescTv);
        }
    }

    @Override // B7.RFQ3AA8
    public final void onError(Exception exc) {
    }
}
