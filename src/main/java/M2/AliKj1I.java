package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.utility.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AliKj1I implements qxqs40.MY3jR {
    public final RoboTextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final LottieAnimationView vo5p9AUA;
    public final ConstraintLayout xINpNt2d;
    public final ImageView zYD7SXW6;

    public AliKj1I(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, RoboTextView roboTextView, ImageView imageView, ConstraintLayout constraintLayout2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = lottieAnimationView;
        this.gmzPK = roboTextView;
        this.zYD7SXW6 = imageView;
        this.xINpNt2d = constraintLayout2;
    }

    public static AliKj1I eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_view_pay_button_with_loader, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static AliKj1I eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.buttonLoader;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (lottieAnimationView != null) {
            i10 = com.paytm.android.chat.JmXmcSi.buttonText;
            RoboTextView roboTextView = (RoboTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (roboTextView != null) {
                i10 = com.paytm.android.chat.JmXmcSi.ctaIcon;
                ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    return new AliKj1I(constraintLayout, lottieAnimationView, roboTextView, imageView, constraintLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
