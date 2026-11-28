package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class NativesdkVpaChipItemBinding extends VI3TfJlk {
    public final TextView vpaNameTextview;

    public NativesdkVpaChipItemBinding(Object obj, View view, int i10, TextView textView) {
        super(obj, view, i10);
        this.vpaNameTextview = textView;
    }

    public static NativesdkVpaChipItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static NativesdkVpaChipItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static NativesdkVpaChipItemBinding bind(View view, Object obj) {
        return (NativesdkVpaChipItemBinding) VI3TfJlk.bind(obj, view, R.layout.nativesdk_vpa_chip_item);
    }

    @Deprecated
    public static NativesdkVpaChipItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (NativesdkVpaChipItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.nativesdk_vpa_chip_item, viewGroup, z10, obj);
    }

    public static NativesdkVpaChipItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static NativesdkVpaChipItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NativesdkVpaChipItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.nativesdk_vpa_chip_item, null, false, obj);
    }
}
