package R8;

import android.animation.ValueAnimator;
import com.paytmbank.ppssdk.widget.BankPPSCircularProgressBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class IMpOqqn implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ BankPPSCircularProgressBar eszJ2B0a;

    public IMpOqqn(BankPPSCircularProgressBar bankPPSCircularProgressBar) {
        this.eszJ2B0a = bankPPSCircularProgressBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.eszJ2B0a.ca3iT = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.eszJ2B0a.invalidate();
    }
}
