package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.paytm.android.ebd.view.Ctz0A;
import com.paytm.android.ebd.viewmodel.EBDViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class LayoutEbdCopiedTextBinding extends androidx.databinding.VI3TfJlk {
    public final ConstraintLayout clCopyPasteAnim;
    public final Barrier ctaBarrier;
    public final FrameLayout flShowCopiedText;
    protected Ctz0A mFragment;
    protected EBDViewModel mViewModel;
    public final NestedScrollView svShowCopiedText;
    public final TextView tvClear;
    public final TextView tvShowCopiedText;

    public LayoutEbdCopiedTextBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, Barrier barrier, FrameLayout frameLayout, NestedScrollView nestedScrollView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.clCopyPasteAnim = constraintLayout;
        this.ctaBarrier = barrier;
        this.flShowCopiedText = frameLayout;
        this.svShowCopiedText = nestedScrollView;
        this.tvClear = textView;
        this.tvShowCopiedText = textView2;
    }

    public static LayoutEbdCopiedTextBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutEbdCopiedTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static LayoutEbdCopiedTextBinding bind(View view, Object obj) {
        return (LayoutEbdCopiedTextBinding) androidx.databinding.VI3TfJlk.bind(obj, view, p760z3.VVpVRy.layout_ebd_copied_text);
    }

    @Deprecated
    public static LayoutEbdCopiedTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutEbdCopiedTextBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.layout_ebd_copied_text, viewGroup, z10, obj);
    }

    public static LayoutEbdCopiedTextBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutEbdCopiedTextBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutEbdCopiedTextBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.layout_ebd_copied_text, null, false, obj);
    }
}
