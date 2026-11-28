package M8;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.paytmbank.ppssdk.widget.BankPPSMinimalisticPrimaryCardView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Kuh1mAB7 implements B7.RFQ3AA8 {
    public final /* synthetic */ BankPPSMinimalisticPrimaryCardView aXYSYCVY;
    public final /* synthetic */ TextView eszJ2B0a;

    public Kuh1mAB7(TextView textView, BankPPSMinimalisticPrimaryCardView bankPPSMinimalisticPrimaryCardView) {
        this.eszJ2B0a = textView;
        this.aXYSYCVY = bankPPSMinimalisticPrimaryCardView;
    }

    @Override // B7.RFQ3AA8
    public final void onSuccess(Object obj, B7.LNd998w lNd998w) {
        Drawable drawable = (Drawable) obj;
        if (drawable != null && this.eszJ2B0a.isAttachedToWindow()) {
            this.aXYSYCVY.oZ7qYn(drawable, this.eszJ2B0a);
        }
    }

    @Override // B7.RFQ3AA8
    public final void onError(Exception exc) {
    }
}
