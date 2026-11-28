package M8;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.paytmbank.ppssdk.model.BankMTPPSMandateInfoDataModel;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsMandatePrimaryCardView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Kzoay5 implements B7.RFQ3AA8 {
    public final /* synthetic */ BankPPSMTPpsMandatePrimaryCardView aXYSYCVY;
    public final /* synthetic */ BankPPSPostTransactionUIDataModel eszJ2B0a;

    public Kzoay5(BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView) {
        this.eszJ2B0a = bankPPSPostTransactionUIDataModel;
        this.aXYSYCVY = bankPPSMTPpsMandatePrimaryCardView;
    }

    @Override // B7.RFQ3AA8
    public final void onSuccess(Object obj, B7.LNd998w lNd998w) {
        String header;
        Drawable drawable = (Drawable) obj;
        BankMTPPSMandateInfoDataModel mandateInfo = this.eszJ2B0a.getMandateInfo();
        if (mandateInfo == null || (header = mandateInfo.getHeader()) == null) {
            return;
        }
        TextView tvMandateStatusTitle = this.aXYSYCVY.getBinding().pz7TsV;
        Intrinsics.checkNotNullExpressionValue(tvMandateStatusTitle, "tvMandateStatusTitle");
        BankPPSMTPpsMandatePrimaryCardView.oZ7qYn(drawable, tvMandateStatusTitle, header);
    }

    @Override // B7.RFQ3AA8
    public final void onError(Exception exc) {
    }
}
