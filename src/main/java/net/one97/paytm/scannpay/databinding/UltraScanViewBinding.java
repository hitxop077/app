package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.scanner.fastscan.ultra.custom.UpDownAnimatingImageView;
import net.one97.paytm.scannpay.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class UltraScanViewBinding implements MY3jR {
    public final UpDownAnimatingImageView animView;
    public final ImageView bottomAnchor;
    public final View bottomGradientLine;
    public final FrameLayout cameraPreview;
    public final ViewStub enableCameraLayoutStub;
    public final ImageView ivScanFromPhotos;
    public final ImageView ivTorch;
    public final ConstraintLayout njNibPNp;
    public final LottieAnimationView shutterAnimView;
    public final TextSwitcher textViewBottom;
    public final View topFadingGradientView;

    public UltraScanViewBinding(ConstraintLayout constraintLayout, UpDownAnimatingImageView upDownAnimatingImageView, ImageView imageView, View view, FrameLayout frameLayout, ViewStub viewStub, ImageView imageView2, ImageView imageView3, LottieAnimationView lottieAnimationView, TextSwitcher textSwitcher, View view2) {
        this.njNibPNp = constraintLayout;
        this.animView = upDownAnimatingImageView;
        this.bottomAnchor = imageView;
        this.bottomGradientLine = view;
        this.cameraPreview = frameLayout;
        this.enableCameraLayoutStub = viewStub;
        this.ivScanFromPhotos = imageView2;
        this.ivTorch = imageView3;
        this.shutterAnimView = lottieAnimationView;
        this.textViewBottom = textSwitcher;
        this.topFadingGradientView = view2;
    }

    public static UltraScanViewBinding bind(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        int i10 = R.id.animView;
        UpDownAnimatingImageView upDownAnimatingImageView = (UpDownAnimatingImageView) AAnYcst.eszJ2B0a(view, i10);
        if (upDownAnimatingImageView != null) {
            i10 = R.id.bottom_anchor;
            ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = R.id.bottomGradientLine))) != null) {
                i10 = R.id.cameraPreview;
                FrameLayout frameLayout = (FrameLayout) AAnYcst.eszJ2B0a(view, i10);
                if (frameLayout != null) {
                    i10 = R.id.enableCameraLayoutStub;
                    ViewStub viewStub = (ViewStub) AAnYcst.eszJ2B0a(view, i10);
                    if (viewStub != null) {
                        i10 = R.id.ivScanFromPhotos;
                        ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (imageView2 != null) {
                            i10 = R.id.ivTorch;
                            ImageView imageView3 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                            if (imageView3 != null) {
                                i10 = R.id.shutterAnimView;
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
                                if (lottieAnimationView != null) {
                                    i10 = R.id.textViewBottom;
                                    TextSwitcher textSwitcher = (TextSwitcher) AAnYcst.eszJ2B0a(view, i10);
                                    if (textSwitcher != null && (viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, (i10 = R.id.topFadingGradientView))) != null) {
                                        return new UltraScanViewBinding((ConstraintLayout) view, upDownAnimatingImageView, imageView, viewEszJ2B0a, frameLayout, viewStub, imageView2, imageView3, lottieAnimationView, textSwitcher, viewEszJ2B0a2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static UltraScanViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UltraScanViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.ultra_scan_view, viewGroup, false);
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
