package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.scannpay.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class UltraEnableCameraLayoutBinding implements MY3jR {
    public final LottieAnimationView animationView;
    public final ImageView bottomAnchor;
    public final View bottomGradientLine;
    public final TextView buttonEnableCamera;
    public final ConstraintLayout cameraEnableConstraintLayout;
    public final ConstraintLayout njNibPNp;

    public UltraEnableCameraLayoutBinding(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, ImageView imageView, View view, TextView textView, ConstraintLayout constraintLayout2) {
        this.njNibPNp = constraintLayout;
        this.animationView = lottieAnimationView;
        this.bottomAnchor = imageView;
        this.bottomGradientLine = view;
        this.buttonEnableCamera = textView;
        this.cameraEnableConstraintLayout = constraintLayout2;
    }

    public static UltraEnableCameraLayoutBinding bind(View view) {
        View viewEszJ2B0a;
        int i10 = R.id.animationView;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
        if (lottieAnimationView != null) {
            i10 = R.id.bottom_anchor;
            ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = R.id.bottomGradientLine))) != null) {
                i10 = R.id.buttonEnableCamera;
                TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    return new UltraEnableCameraLayoutBinding(constraintLayout, lottieAnimationView, imageView, viewEszJ2B0a, textView, constraintLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static UltraEnableCameraLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UltraEnableCameraLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.ultra_enable_camera_layout, viewGroup, false);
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
