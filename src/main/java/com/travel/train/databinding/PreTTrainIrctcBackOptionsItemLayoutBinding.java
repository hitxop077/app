package com.travel.train.databinding;

import F9.XbU7b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PreTTrainIrctcBackOptionsItemLayoutBinding extends VI3TfJlk {
    public final ImageView ivArrow;
    public final ImageView ivOptions;
    public final TextView tvOption;
    public final View vwOption;

    public PreTTrainIrctcBackOptionsItemLayoutBinding(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, TextView textView, View view2) {
        super(obj, view, i10);
        this.ivArrow = imageView;
        this.ivOptions = imageView2;
        this.tvOption = textView;
        this.vwOption = view2;
    }

    public static PreTTrainIrctcBackOptionsItemLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTTrainIrctcBackOptionsItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTTrainIrctcBackOptionsItemLayoutBinding bind(View view, Object obj) {
        return (PreTTrainIrctcBackOptionsItemLayoutBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_train_irctc_back_options_item_layout);
    }

    @Deprecated
    public static PreTTrainIrctcBackOptionsItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTTrainIrctcBackOptionsItemLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_train_irctc_back_options_item_layout, viewGroup, z10, obj);
    }

    public static PreTTrainIrctcBackOptionsItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTTrainIrctcBackOptionsItemLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTTrainIrctcBackOptionsItemLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_train_irctc_back_options_item_layout, null, false, obj);
    }
}
