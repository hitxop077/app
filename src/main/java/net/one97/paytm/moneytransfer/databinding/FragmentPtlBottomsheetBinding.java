package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class FragmentPtlBottomsheetBinding extends androidx.databinding.VI3TfJlk {
    public final LinearLayout buttonContainer;
    public final ConstraintLayout contentHolder;
    public final ImageView icon;
    public final TextView message;
    public final ImageView notch;
    public final TextView title;

    public FragmentPtlBottomsheetBinding(Object obj, View view, int i10, LinearLayout linearLayout, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2) {
        super(obj, view, i10);
        this.buttonContainer = linearLayout;
        this.contentHolder = constraintLayout;
        this.icon = imageView;
        this.message = textView;
        this.notch = imageView2;
        this.title = textView2;
    }

    public static FragmentPtlBottomsheetBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentPtlBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentPtlBottomsheetBinding bind(View view, Object obj) {
        return (FragmentPtlBottomsheetBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.fragment_ptl_bottomsheet);
    }

    @Deprecated
    public static FragmentPtlBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentPtlBottomsheetBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.fragment_ptl_bottomsheet, viewGroup, z10, obj);
    }

    public static FragmentPtlBottomsheetBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentPtlBottomsheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentPtlBottomsheetBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.fragment_ptl_bottomsheet, null, false, obj);
    }
}
