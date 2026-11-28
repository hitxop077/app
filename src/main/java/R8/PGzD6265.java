package R8;

import android.animation.Animator;
import com.paytmbank.ppssdk.widget.BankPPSCircularProgressBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PGzD6265 implements Animator.AnimatorListener {
    public final /* synthetic */ BankPPSCircularProgressBar aXYSYCVY;
    public boolean eszJ2B0a;

    public PGzD6265(BankPPSCircularProgressBar bankPPSCircularProgressBar) {
        this.aXYSYCVY = bankPPSCircularProgressBar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.eszJ2B0a = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.eszJ2B0a) {
            return;
        }
        BankPPSCircularProgressBar bankPPSCircularProgressBar = this.aXYSYCVY;
        bankPPSCircularProgressBar.post(bankPPSCircularProgressBar.njNibPNp);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.eszJ2B0a = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
