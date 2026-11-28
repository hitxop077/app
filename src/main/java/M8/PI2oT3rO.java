package M8;

import android.view.View;
import android.widget.FrameLayout;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PI2oT3rO implements qxqs40.MY3jR {
    public final FrameLayout njNibPNp;
    public final BankPPSMTPpsPrimaryCardView vo5p9AUA;

    public PI2oT3rO(FrameLayout frameLayout, BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = bankPPSMTPpsPrimaryCardView;
    }

    @Override // qxqs40.MY3jR
    public final View getRoot() {
        return this.njNibPNp;
    }
}
