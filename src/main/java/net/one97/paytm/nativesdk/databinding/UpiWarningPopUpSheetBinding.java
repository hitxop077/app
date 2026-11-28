package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class UpiWarningPopUpSheetBinding extends VI3TfJlk {
    public final TextView btCancel;
    public final TextView btProceed;
    public final ImageView ivWarningIcon;
    public final TextView tvUpiWarningTitle;

    public UpiWarningPopUpSheetBinding(Object obj, View view, int i10, TextView textView, TextView textView2, ImageView imageView, TextView textView3) {
        super(obj, view, i10);
        this.btCancel = textView;
        this.btProceed = textView2;
        this.ivWarningIcon = imageView;
        this.tvUpiWarningTitle = textView3;
    }

    public static UpiWarningPopUpSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UpiWarningPopUpSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static UpiWarningPopUpSheetBinding bind(View view, Object obj) {
        return (UpiWarningPopUpSheetBinding) VI3TfJlk.bind(obj, view, R.layout.upi_warning_pop_up_sheet);
    }

    @Deprecated
    public static UpiWarningPopUpSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UpiWarningPopUpSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_warning_pop_up_sheet, viewGroup, z10, obj);
    }

    public static UpiWarningPopUpSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UpiWarningPopUpSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UpiWarningPopUpSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_warning_pop_up_sheet, null, false, obj);
    }
}
