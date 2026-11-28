package com.travel.train.databinding;

import F9.XbU7b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PreTTrainIrctcBackOptionsDialogBinding extends VI3TfJlk {
    public final Button btnReload;
    public final ImageView ivClose;
    public final LottieAnimationView lavProgressBar;
    public final LinearLayout llLottieProgressBar;
    public final RecyclerView rvOptions;
    public final TextView tvDescription;
    public final TextView tvGoToOrderSummary;
    public final TextView tvTitle;

    public PreTTrainIrctcBackOptionsDialogBinding(Object obj, View view, int i10, Button button, ImageView imageView, LottieAnimationView lottieAnimationView, LinearLayout linearLayout, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.btnReload = button;
        this.ivClose = imageView;
        this.lavProgressBar = lottieAnimationView;
        this.llLottieProgressBar = linearLayout;
        this.rvOptions = recyclerView;
        this.tvDescription = textView;
        this.tvGoToOrderSummary = textView2;
        this.tvTitle = textView3;
    }

    public static PreTTrainIrctcBackOptionsDialogBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTTrainIrctcBackOptionsDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTTrainIrctcBackOptionsDialogBinding bind(View view, Object obj) {
        return (PreTTrainIrctcBackOptionsDialogBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_train_irctc_back_options_dialog);
    }

    @Deprecated
    public static PreTTrainIrctcBackOptionsDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTTrainIrctcBackOptionsDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_train_irctc_back_options_dialog, viewGroup, z10, obj);
    }

    public static PreTTrainIrctcBackOptionsDialogBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTTrainIrctcBackOptionsDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTTrainIrctcBackOptionsDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_train_irctc_back_options_dialog, null, false, obj);
    }
}
