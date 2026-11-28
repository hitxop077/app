package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.scannpay.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class PermissionLayoutBinding implements MY3jR {
    public final PaytmTextView cameraAccess;
    public final PaytmButton captureEnableCameraButton;
    public final ConstraintLayout capturePermissionDeniedLayout;
    public final PaytmTextView empty;
    public final AppCompatImageView image;
    public final AppCompatImageView ivNpGrowthWidget;
    public final AppCompatImageView lytCameraPermissionClose;
    public final ConstraintLayout njNibPNp;

    public PermissionLayoutBinding(ConstraintLayout constraintLayout, PaytmTextView paytmTextView, PaytmButton paytmButton, ConstraintLayout constraintLayout2, PaytmTextView paytmTextView2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3) {
        this.njNibPNp = constraintLayout;
        this.cameraAccess = paytmTextView;
        this.captureEnableCameraButton = paytmButton;
        this.capturePermissionDeniedLayout = constraintLayout2;
        this.empty = paytmTextView2;
        this.image = appCompatImageView;
        this.ivNpGrowthWidget = appCompatImageView2;
        this.lytCameraPermissionClose = appCompatImageView3;
    }

    public static PermissionLayoutBinding bind(View view) {
        int i10 = R.id.camera_access;
        PaytmTextView paytmTextView = (PaytmTextView) AAnYcst.eszJ2B0a(view, i10);
        if (paytmTextView != null) {
            i10 = R.id.captureEnableCameraButton;
            PaytmButton paytmButton = (PaytmButton) AAnYcst.eszJ2B0a(view, i10);
            if (paytmButton != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = R.id.empty;
                PaytmTextView paytmTextView2 = (PaytmTextView) AAnYcst.eszJ2B0a(view, i10);
                if (paytmTextView2 != null) {
                    i10 = R.id.image;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatImageView != null) {
                        i10 = R.id.iv_np_growth_widget;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatImageView2 != null) {
                            i10 = R.id.lyt_camera_permission_close;
                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatImageView3 != null) {
                                return new PermissionLayoutBinding(constraintLayout, paytmTextView, paytmButton, constraintLayout, paytmTextView2, appCompatImageView, appCompatImageView2, appCompatImageView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static PermissionLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PermissionLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.permission_layout, viewGroup, false);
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
