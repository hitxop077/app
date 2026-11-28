package com.paytmbank.walletnew;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class HlXaNTZF {
    public final LinearLayout aXYSYCVY;
    public final LinearLayout eLbhX59K;
    public final Context eszJ2B0a;
    public Animation ivfTYNl;
    public Animation zDWsfFRp;
    public boolean osx7Pl0E = false;
    public boolean dUI84 = false;

    public HlXaNTZF(Context context, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = linearLayout;
        this.eLbhX59K = linearLayout2;
        this.zDWsfFRp = AnimationUtils.loadAnimation(context, W4ATocO.wallet_pass_text_scroll_bottom_to_up);
        this.ivfTYNl = AnimationUtils.loadAnimation(context, W4ATocO.wallet_pass_text_scroll_top_to_bottom);
    }

    public void aXYSYCVY() {
        if (!this.dUI84) {
            this.eLbhX59K.startAnimation(this.ivfTYNl);
        }
        this.ivfTYNl.setAnimationListener(new AAnYcst());
    }

    public void eLbhX59K() {
        this.zDWsfFRp.cancel();
        this.aXYSYCVY.clearAnimation();
    }

    public void eszJ2B0a() {
        if (!this.osx7Pl0E) {
            this.aXYSYCVY.startAnimation(this.zDWsfFRp);
        }
        this.zDWsfFRp.setAnimationListener(new MY3jR());
    }

    public void zDWsfFRp() {
        this.ivfTYNl.cancel();
        this.eLbhX59K.clearAnimation();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Animation.AnimationListener {
        public AAnYcst() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            HlXaNTZF.this.dUI84 = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Animation.AnimationListener {
        public MY3jR() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            HlXaNTZF.this.osx7Pl0E = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            HlXaNTZF.this.osx7Pl0E = true;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }
}
