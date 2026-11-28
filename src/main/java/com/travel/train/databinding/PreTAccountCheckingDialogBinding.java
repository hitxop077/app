package com.travel.train.databinding;

import F9.XbU7b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PreTAccountCheckingDialogBinding extends VI3TfJlk {
    public final LottieAnimationView lavAccountCheckingLoader;
    public final TextView tvAccountCheckingMessage;

    public PreTAccountCheckingDialogBinding(Object obj, View view, int i10, LottieAnimationView lottieAnimationView, TextView textView) {
        super(obj, view, i10);
        this.lavAccountCheckingLoader = lottieAnimationView;
        this.tvAccountCheckingMessage = textView;
    }

    public static PreTAccountCheckingDialogBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTAccountCheckingDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTAccountCheckingDialogBinding bind(View view, Object obj) {
        return (PreTAccountCheckingDialogBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_account_checking_dialog);
    }

    @Deprecated
    public static PreTAccountCheckingDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTAccountCheckingDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_account_checking_dialog, viewGroup, z10, obj);
    }

    public static PreTAccountCheckingDialogBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTAccountCheckingDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTAccountCheckingDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_account_checking_dialog, null, false, obj);
    }
}
