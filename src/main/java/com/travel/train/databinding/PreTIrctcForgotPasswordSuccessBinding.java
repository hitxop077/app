package com.travel.train.databinding;

import F9.XbU7b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PreTIrctcForgotPasswordSuccessBinding extends VI3TfJlk {
    public final Button btnContinue;
    public final ConstraintLayout clWarningBox;
    public final ImageView ivClose;
    public final ImageView ivForgotPasswordSuccess;
    public final ImageView ivIrctcLogo;
    public final TextView tvMessage;
    public final TextView tvSubtitle;
    public final TextView tvTitle;

    public PreTIrctcForgotPasswordSuccessBinding(Object obj, View view, int i10, Button button, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.btnContinue = button;
        this.clWarningBox = constraintLayout;
        this.ivClose = imageView;
        this.ivForgotPasswordSuccess = imageView2;
        this.ivIrctcLogo = imageView3;
        this.tvMessage = textView;
        this.tvSubtitle = textView2;
        this.tvTitle = textView3;
    }

    public static PreTIrctcForgotPasswordSuccessBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTIrctcForgotPasswordSuccessBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTIrctcForgotPasswordSuccessBinding bind(View view, Object obj) {
        return (PreTIrctcForgotPasswordSuccessBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_irctc_forgot_password_success);
    }

    @Deprecated
    public static PreTIrctcForgotPasswordSuccessBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTIrctcForgotPasswordSuccessBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_irctc_forgot_password_success, viewGroup, z10, obj);
    }

    public static PreTIrctcForgotPasswordSuccessBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTIrctcForgotPasswordSuccessBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTIrctcForgotPasswordSuccessBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_irctc_forgot_password_success, null, false, obj);
    }
}
