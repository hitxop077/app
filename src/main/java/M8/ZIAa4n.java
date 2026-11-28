package M8;

import android.animation.Animator;
import com.paytmbank.ppssdk.widget.BankPPSShimmerTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ZIAa4n implements Animator.AnimatorListener {
    public final /* synthetic */ BankPPSShimmerTextView eszJ2B0a;

    public ZIAa4n(BankPPSShimmerTextView bankPPSShimmerTextView) {
        this.eszJ2B0a = bankPPSShimmerTextView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        BankPPSShimmerTextView bankPPSShimmerTextView = this.eszJ2B0a;
        bankPPSShimmerTextView.pz7TsV = false;
        bankPPSShimmerTextView.postInvalidateOnAnimation();
        this.eszJ2B0a.i2VlO = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }
}
