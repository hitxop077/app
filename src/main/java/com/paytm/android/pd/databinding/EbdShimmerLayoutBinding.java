package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class EbdShimmerLayoutBinding extends androidx.databinding.VI3TfJlk {
    public final View dummyView1;
    public final View dummyView2;
    public final View dummyView3;
    public final View dummyView4;
    public final View dummyView5;

    public EbdShimmerLayoutBinding(Object obj, View view, int i10, View view2, View view3, View view4, View view5, View view6) {
        super(obj, view, i10);
        this.dummyView1 = view2;
        this.dummyView2 = view3;
        this.dummyView3 = view4;
        this.dummyView4 = view5;
        this.dummyView5 = view6;
    }

    public static EbdShimmerLayoutBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static EbdShimmerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static EbdShimmerLayoutBinding bind(View view, Object obj) {
        return (EbdShimmerLayoutBinding) androidx.databinding.VI3TfJlk.bind(obj, view, p760z3.VVpVRy.ebd_shimmer_layout);
    }

    @Deprecated
    public static EbdShimmerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (EbdShimmerLayoutBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.ebd_shimmer_layout, viewGroup, z10, obj);
    }

    public static EbdShimmerLayoutBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static EbdShimmerLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EbdShimmerLayoutBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.ebd_shimmer_layout, null, false, obj);
    }
}
