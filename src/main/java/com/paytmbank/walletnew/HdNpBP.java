package com.paytmbank.walletnew;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class HdNpBP {
    public final TextView aXYSYCVY;
    public final Context eszJ2B0a;

    public HdNpBP(Context context, TextView textView) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = textView;
    }

    public void eszJ2B0a(String str) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.eszJ2B0a, W4ATocO.wallet_pass_text_scroll_up);
        this.aXYSYCVY.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new MY3jR(str));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Animation.AnimationListener {
        public final /* synthetic */ String njNibPNp;

        public MY3jR(String str) {
            this.njNibPNp = str;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            HdNpBP.this.aXYSYCVY.setText(this.njNibPNp);
            HdNpBP.this.aXYSYCVY.startAnimation(AnimationUtils.loadAnimation(HdNpBP.this.eszJ2B0a, W4ATocO.wallet_pass_text_scroll_bottom_to_up));
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
