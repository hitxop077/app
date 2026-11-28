package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.scannpay.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class ActivityLoaderScreenBinding implements MY3jR {
    public final LottieAnimationView loader;
    public final ConstraintLayout njNibPNp;

    public ActivityLoaderScreenBinding(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView) {
        this.njNibPNp = constraintLayout;
        this.loader = lottieAnimationView;
    }

    public static ActivityLoaderScreenBinding bind(View view) {
        int i10 = R.id.loader;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
        if (lottieAnimationView != null) {
            return new ActivityLoaderScreenBinding((ConstraintLayout) view, lottieAnimationView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static ActivityLoaderScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityLoaderScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_loader_screen, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // qxqs40.MY3jR
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
