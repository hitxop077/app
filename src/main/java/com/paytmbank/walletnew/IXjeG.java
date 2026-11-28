package com.paytmbank.walletnew;

import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IXjeG {
    public static final IXjeG eszJ2B0a = new IXjeG();

    public final void aXYSYCVY(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.playAnimation();
        }
    }

    public final void eLbhX59K(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("payments_loader.json");
            lottieAnimationView.setAnimation(IoNC2g6m.wallet_payments_loader);
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
    }

    public final void eszJ2B0a(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
    }

    public final void ivfTYNl(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setVisibility(8);
        }
    }

    public final void zDWsfFRp(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setVisibility(8);
        }
    }
}
