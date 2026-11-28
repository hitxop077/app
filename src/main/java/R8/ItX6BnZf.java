package R8;

import android.animation.ValueAnimator;
import com.paytmbank.ppssdk.widget.BankPPSCircularProgressBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ItX6BnZf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ BankPPSCircularProgressBar eszJ2B0a;

    public ItX6BnZf(BankPPSCircularProgressBar bankPPSCircularProgressBar) {
        this.eszJ2B0a = bankPPSCircularProgressBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.eszJ2B0a.bBHqyf = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }
}
