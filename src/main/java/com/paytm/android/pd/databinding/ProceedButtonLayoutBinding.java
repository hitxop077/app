package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.android.ebd.view.Ctz0A;
import com.paytm.android.ebd.viewmodel.EBDViewModel;
import net.one97.paytm.design.v3.components.PaytmButtonV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ProceedButtonLayoutBinding extends androidx.databinding.VI3TfJlk {
    public final LottieAnimationView lottieAnimationView;
    protected Ctz0A mFragment;
    protected EBDViewModel mViewModel;
    public final PaytmButtonV3 proceedButton;
    public final View viewLoaderBackground;

    public ProceedButtonLayoutBinding(Object obj, View view, int i10, LottieAnimationView lottieAnimationView, PaytmButtonV3 paytmButtonV3, View view2) {
        super(obj, view, i10);
        this.lottieAnimationView = lottieAnimationView;
        this.proceedButton = paytmButtonV3;
        this.viewLoaderBackground = view2;
    }

    public static ProceedButtonLayoutBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ProceedButtonLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Ctz0A getFragment() {
        return this.mFragment;
    }

    public EBDViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setFragment(Ctz0A ctz0A);

    public abstract void setViewModel(EBDViewModel eBDViewModel);

    @Deprecated
    public static ProceedButtonLayoutBinding bind(View view, Object obj) {
        return (ProceedButtonLayoutBinding) androidx.databinding.VI3TfJlk.bind(obj, view, p760z3.VVpVRy.proceed_button_layout);
    }

    @Deprecated
    public static ProceedButtonLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ProceedButtonLayoutBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.proceed_button_layout, viewGroup, z10, obj);
    }

    public static ProceedButtonLayoutBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ProceedButtonLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ProceedButtonLayoutBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.proceed_button_layout, null, false, obj);
    }
}
