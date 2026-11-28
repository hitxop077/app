package R8;

import android.animation.ValueAnimator;
import com.paytmbank.ppssdk.widget.BankPPSCircularProgressBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RkdvoZ implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ BankPPSCircularProgressBar eszJ2B0a;

    public RkdvoZ(BankPPSCircularProgressBar bankPPSCircularProgressBar) {
        this.eszJ2B0a = bankPPSCircularProgressBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.eszJ2B0a.setProgressInternal(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
