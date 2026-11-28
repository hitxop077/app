package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LayoutHeaderWithSwitchBinding extends androidx.databinding.VI3TfJlk {
    public final TextView savedAccountsTV;
    public final TextView showDetailsTextView;

    public LayoutHeaderWithSwitchBinding(Object obj, View view, int i10, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.savedAccountsTV = textView;
        this.showDetailsTextView = textView2;
    }

    public static LayoutHeaderWithSwitchBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutHeaderWithSwitchBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutHeaderWithSwitchBinding bind(View view, Object obj) {
        return (LayoutHeaderWithSwitchBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.layout_header_with_switch);
    }

    @Deprecated
    public static LayoutHeaderWithSwitchBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutHeaderWithSwitchBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.layout_header_with_switch, viewGroup, z10, obj);
    }

    public static LayoutHeaderWithSwitchBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutHeaderWithSwitchBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutHeaderWithSwitchBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.layout_header_with_switch, null, false, obj);
    }
}
