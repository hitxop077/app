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
public abstract class PreTIrctcLoginToolbarBinding extends VI3TfJlk {
    public final ImageView ivBack;
    public final TextView tvHeaderTitle;
    public final TextView tvHelp;
    public final TextView tvReload;

    public PreTIrctcLoginToolbarBinding(Object obj, View view, int i10, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.ivBack = imageView;
        this.tvHeaderTitle = textView;
        this.tvHelp = textView2;
        this.tvReload = textView3;
    }

    public static PreTIrctcLoginToolbarBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTIrctcLoginToolbarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTIrctcLoginToolbarBinding bind(View view, Object obj) {
        return (PreTIrctcLoginToolbarBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_irctc_login_toolbar);
    }

    @Deprecated
    public static PreTIrctcLoginToolbarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTIrctcLoginToolbarBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_irctc_login_toolbar, viewGroup, z10, obj);
    }

    public static PreTIrctcLoginToolbarBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTIrctcLoginToolbarBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTIrctcLoginToolbarBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_irctc_login_toolbar, null, false, obj);
    }
}
