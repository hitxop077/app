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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PreTIrctcLoadingProgressBottomsheetLayoutBinding extends VI3TfJlk {
    public final Button btnRetry;
    public final ImageView ivHorizontalBar;
    public final ImageView ivProgress;
    public final TextView tvMessage;
    public final TextView tvTitle;

    public PreTIrctcLoadingProgressBottomsheetLayoutBinding(Object obj, View view, int i10, Button button, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.btnRetry = button;
        this.ivHorizontalBar = imageView;
        this.ivProgress = imageView2;
        this.tvMessage = textView;
        this.tvTitle = textView2;
    }

    public static PreTIrctcLoadingProgressBottomsheetLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTIrctcLoadingProgressBottomsheetLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTIrctcLoadingProgressBottomsheetLayoutBinding bind(View view, Object obj) {
        return (PreTIrctcLoadingProgressBottomsheetLayoutBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_irctc_loading_progress_bottomsheet_layout);
    }

    @Deprecated
    public static PreTIrctcLoadingProgressBottomsheetLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTIrctcLoadingProgressBottomsheetLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_irctc_loading_progress_bottomsheet_layout, viewGroup, z10, obj);
    }

    public static PreTIrctcLoadingProgressBottomsheetLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTIrctcLoadingProgressBottomsheetLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTIrctcLoadingProgressBottomsheetLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_irctc_loading_progress_bottomsheet_layout, null, false, obj);
    }
}
