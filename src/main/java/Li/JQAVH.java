package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.design.element.PaytmTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH implements qxqs40.MY3jR {
    public final RelativeLayout gmzPK;
    public final RelativeLayout njNibPNp;
    public final FrameLayout vo5p9AUA;
    public final PaytmTextView xINpNt2d;
    public final LottieAnimationView zYD7SXW6;

    public JQAVH(RelativeLayout relativeLayout, FrameLayout frameLayout, RelativeLayout relativeLayout2, LottieAnimationView lottieAnimationView, PaytmTextView paytmTextView) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = frameLayout;
        this.gmzPK = relativeLayout2;
        this.zYD7SXW6 = lottieAnimationView;
        this.xINpNt2d = paytmTextView;
    }

    public static JQAVH eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.ph5_lottie_animation_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static JQAVH eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.lottie_animation_background;
        FrameLayout frameLayout = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (frameLayout != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i10 = net.one97.paytm.phoenix.AXWzg4r.ph5_lottie_animation;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (lottieAnimationView != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.tvNativeLoaderLabel;
                PaytmTextView paytmTextView = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (paytmTextView != null) {
                    return new JQAVH(relativeLayout, frameLayout, relativeLayout, lottieAnimationView, paytmTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
