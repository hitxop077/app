package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class UpiDetailBottomsheetBinding extends VI3TfJlk {
    public UpiDetailBottomsheetBinding(Object obj, View view, int i10) {
        super(obj, view, i10);
    }

    public static UpiDetailBottomsheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UpiDetailBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static UpiDetailBottomsheetBinding bind(View view, Object obj) {
        return (UpiDetailBottomsheetBinding) VI3TfJlk.bind(obj, view, R.layout.upi_detail_bottomsheet);
    }

    @Deprecated
    public static UpiDetailBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UpiDetailBottomsheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_detail_bottomsheet, viewGroup, z10, obj);
    }

    public static UpiDetailBottomsheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UpiDetailBottomsheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UpiDetailBottomsheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_detail_bottomsheet, null, false, obj);
    }
}
