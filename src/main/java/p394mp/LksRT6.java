package p394mp;

import android.view.View;
import android.widget.RelativeLayout;
import com.airbnb.lottie.LottieAnimationView;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LksRT6 implements MY3jR {
    public final LottieAnimationView gmzPK;
    public final RelativeLayout njNibPNp;
    public final RelativeLayout vo5p9AUA;

    public LksRT6(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, LottieAnimationView lottieAnimationView) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = relativeLayout2;
        this.gmzPK = lottieAnimationView;
    }

    public static LksRT6 eszJ2B0a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i10 = N1vNRFSd.lottieLoader;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
        if (lottieAnimationView != null) {
            return new LksRT6(relativeLayout, relativeLayout, lottieAnimationView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
