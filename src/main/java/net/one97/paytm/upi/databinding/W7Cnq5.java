package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class W7Cnq5 implements qxqs40.MY3jR {
    public final ConstraintLayout njNibPNp;
    public final LottieAnimationView vo5p9AUA;

    public W7Cnq5(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = lottieAnimationView;
    }

    public static W7Cnq5 eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static W7Cnq5 eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.lottieLoader;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (lottieAnimationView != null) {
            return new W7Cnq5((ConstraintLayout) view, lottieAnimationView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static W7Cnq5 zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.activity_set_mpin_v1, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
