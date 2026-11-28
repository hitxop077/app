package M8;

import android.view.View;
import android.widget.FrameLayout;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsMandatePrimaryCardView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Db8eU7XV implements qxqs40.MY3jR {
    public final FrameLayout njNibPNp;
    public final BankPPSMTPpsMandatePrimaryCardView vo5p9AUA;

    public Db8eU7XV(FrameLayout frameLayout, BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = bankPPSMTPpsMandatePrimaryCardView;
    }

    @Override // qxqs40.MY3jR
    public final View getRoot() {
        return this.njNibPNp;
    }
}
