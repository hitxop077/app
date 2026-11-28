package com.travel.train.databinding;

import F9.XbU7b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PreTIrctcGeneratePasswordBottomSheetBinding extends VI3TfJlk {
    public final Button btnGetPassword;
    public final PreTIrctcUserIdEditTextLayoutBinding includeMobileEmailEditTextLayout;
    public final ImageView ivClose;
    public final LottieAnimationView lottieLoader;
    public final TextView tvSubTitle;
    public final TextView tvTitle;
    public final TextView tvTryWithEmailMobile;
    public final View vwHorizontal;

    public PreTIrctcGeneratePasswordBottomSheetBinding(Object obj, View view, int i10, Button button, PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding, ImageView imageView, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2, TextView textView3, View view2) {
        super(obj, view, i10);
        this.btnGetPassword = button;
        this.includeMobileEmailEditTextLayout = preTIrctcUserIdEditTextLayoutBinding;
        this.ivClose = imageView;
        this.lottieLoader = lottieAnimationView;
        this.tvSubTitle = textView;
        this.tvTitle = textView2;
        this.tvTryWithEmailMobile = textView3;
        this.vwHorizontal = view2;
    }

    public static PreTIrctcGeneratePasswordBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTIrctcGeneratePasswordBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTIrctcGeneratePasswordBottomSheetBinding bind(View view, Object obj) {
        return (PreTIrctcGeneratePasswordBottomSheetBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_irctc_generate_password_bottom_sheet);
    }

    @Deprecated
    public static PreTIrctcGeneratePasswordBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTIrctcGeneratePasswordBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_irctc_generate_password_bottom_sheet, viewGroup, z10, obj);
    }

    public static PreTIrctcGeneratePasswordBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTIrctcGeneratePasswordBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTIrctcGeneratePasswordBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_irctc_generate_password_bottom_sheet, null, false, obj);
    }
}
