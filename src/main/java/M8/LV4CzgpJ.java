package M8;

import android.view.View;
import com.paytmbank.ppssdk.helper.BankPPSLottieAnimationPlayer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LV4CzgpJ implements View.OnLayoutChangeListener {
    public final /* synthetic */ BankPPSLottieAnimationPlayer njNibPNp;

    public LV4CzgpJ(BankPPSLottieAnimationPlayer bankPPSLottieAnimationPlayer) {
        this.njNibPNp = bankPPSLottieAnimationPlayer;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        this.njNibPNp.setLottieWidth(view.getWidth());
        this.njNibPNp.setLottieHeight(view.getHeight());
    }
}
