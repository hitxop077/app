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
public abstract class PreTIrctcPasswordBottomSheetBinding extends VI3TfJlk {
    public final Button btnAutofillPassword;
    public final ImageView ivClose;
    public final LottieAnimationView ivPassword;
    public final TextView tvDescription;
    public final TextView tvTitle;

    public PreTIrctcPasswordBottomSheetBinding(Object obj, View view, int i10, Button button, ImageView imageView, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.btnAutofillPassword = button;
        this.ivClose = imageView;
        this.ivPassword = lottieAnimationView;
        this.tvDescription = textView;
        this.tvTitle = textView2;
    }

    public static PreTIrctcPasswordBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTIrctcPasswordBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTIrctcPasswordBottomSheetBinding bind(View view, Object obj) {
        return (PreTIrctcPasswordBottomSheetBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_irctc_password_bottom_sheet);
    }

    @Deprecated
    public static PreTIrctcPasswordBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTIrctcPasswordBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_irctc_password_bottom_sheet, viewGroup, z10, obj);
    }

    public static PreTIrctcPasswordBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTIrctcPasswordBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTIrctcPasswordBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_irctc_password_bottom_sheet, null, false, obj);
    }
}
