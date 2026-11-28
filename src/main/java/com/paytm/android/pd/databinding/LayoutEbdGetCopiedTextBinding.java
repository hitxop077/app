package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.paytm.android.ebd.view.Ctz0A;
import com.paytm.android.ebd.viewmodel.EBDViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class LayoutEbdGetCopiedTextBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView imageOne;
    public final ImageView imageRightArrow;
    public final ImageView ivCopyPasteNewBanner;
    protected Ctz0A mFragment;
    protected EBDViewModel mViewModel;
    public final FrameLayout root;
    public final AppCompatTextView tvCopyMessage;
    public final AppCompatTextView tvReceived;

    public LayoutEbdGetCopiedTextBinding(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, ImageView imageView3, FrameLayout frameLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i10);
        this.imageOne = imageView;
        this.imageRightArrow = imageView2;
        this.ivCopyPasteNewBanner = imageView3;
        this.root = frameLayout;
        this.tvCopyMessage = appCompatTextView;
        this.tvReceived = appCompatTextView2;
    }

    public static LayoutEbdGetCopiedTextBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutEbdGetCopiedTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static LayoutEbdGetCopiedTextBinding bind(View view, Object obj) {
        return (LayoutEbdGetCopiedTextBinding) androidx.databinding.VI3TfJlk.bind(obj, view, p760z3.VVpVRy.layout_ebd_get_copied_text);
    }

    @Deprecated
    public static LayoutEbdGetCopiedTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutEbdGetCopiedTextBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.layout_ebd_get_copied_text, viewGroup, z10, obj);
    }

    public static LayoutEbdGetCopiedTextBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutEbdGetCopiedTextBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutEbdGetCopiedTextBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.layout_ebd_get_copied_text, null, false, obj);
    }
}
