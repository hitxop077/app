package net.one97.paytm.nativesdk.Utils;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class AnimationUtils {
    public static void slideUp(final View view) {
        view.post(new Runnable() { // from class: net.one97.paytm.nativesdk.Utils.AnimationUtils.1
            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getHeight(), 0);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.nativesdk.Utils.AnimationUtils.1.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        if (iIntValue <= 0) {
                            view.setVisibility(8);
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.height = iIntValue;
                        view.setLayoutParams(layoutParams);
                    }
                });
                valueAnimatorOfInt.start();
            }
        });
    }
}
