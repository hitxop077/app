package com.travel.train.databinding;

import F9.XbU7b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PreTToolbarTravelLayoutBinding extends VI3TfJlk {
    public final AppCompatImageView ivArrow;
    public final AppCompatTextView tvTitle;

    public PreTToolbarTravelLayoutBinding(Object obj, View view, int i10, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView) {
        super(obj, view, i10);
        this.ivArrow = appCompatImageView;
        this.tvTitle = appCompatTextView;
    }

    public static PreTToolbarTravelLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTToolbarTravelLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTToolbarTravelLayoutBinding bind(View view, Object obj) {
        return (PreTToolbarTravelLayoutBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_toolbar_travel_layout);
    }

    @Deprecated
    public static PreTToolbarTravelLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTToolbarTravelLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_toolbar_travel_layout, viewGroup, z10, obj);
    }

    public static PreTToolbarTravelLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTToolbarTravelLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTToolbarTravelLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_toolbar_travel_layout, null, false, obj);
    }
}
