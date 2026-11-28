package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class FragmentEasFailureBottomsheetBinding extends androidx.databinding.VI3TfJlk {
    public final LinearLayout buttonContainer;
    public final ConstraintLayout contentHolder;
    public final TextView message;
    public final TextView redStripTitle;
    public final TextView title;

    public FragmentEasFailureBottomsheetBinding(Object obj, View view, int i10, LinearLayout linearLayout, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.buttonContainer = linearLayout;
        this.contentHolder = constraintLayout;
        this.message = textView;
        this.redStripTitle = textView2;
        this.title = textView3;
    }

    public static FragmentEasFailureBottomsheetBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentEasFailureBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentEasFailureBottomsheetBinding bind(View view, Object obj) {
        return (FragmentEasFailureBottomsheetBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.fragment_eas_failure_bottomsheet);
    }

    @Deprecated
    public static FragmentEasFailureBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentEasFailureBottomsheetBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.fragment_eas_failure_bottomsheet, viewGroup, z10, obj);
    }

    public static FragmentEasFailureBottomsheetBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentEasFailureBottomsheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentEasFailureBottomsheetBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.fragment_eas_failure_bottomsheet, null, false, obj);
    }
}
