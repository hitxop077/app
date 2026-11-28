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
public abstract class InfoBottomSheetDialogBinding extends VI3TfJlk {
    public final TextView tvInfoMessage;
    public final TextView tvOkGotIt;

    public InfoBottomSheetDialogBinding(Object obj, View view, int i10, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.tvInfoMessage = textView;
        this.tvOkGotIt = textView2;
    }

    public static InfoBottomSheetDialogBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static InfoBottomSheetDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static InfoBottomSheetDialogBinding bind(View view, Object obj) {
        return (InfoBottomSheetDialogBinding) VI3TfJlk.bind(obj, view, R.layout.info_bottom_sheet_dialog);
    }

    @Deprecated
    public static InfoBottomSheetDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (InfoBottomSheetDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.info_bottom_sheet_dialog, viewGroup, z10, obj);
    }

    public static InfoBottomSheetDialogBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static InfoBottomSheetDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (InfoBottomSheetDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.info_bottom_sheet_dialog, null, false, obj);
    }
}
