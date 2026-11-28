package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class EY5bX implements qxqs40.MY3jR {
    public final RelativeLayout njNibPNp;
    public final LottieAnimationView vo5p9AUA;

    public EY5bX(RelativeLayout relativeLayout, LottieAnimationView lottieAnimationView) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = lottieAnimationView;
    }

    public static EY5bX eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.upi_loader;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (lottieAnimationView != null) {
            return new EY5bX((RelativeLayout) view, lottieAnimationView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
