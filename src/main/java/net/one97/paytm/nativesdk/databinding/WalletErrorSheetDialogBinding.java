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
public abstract class WalletErrorSheetDialogBinding extends VI3TfJlk {
    public final ImageView ivClose;
    public final TextView tvOkGotIt;
    public final TextView tvWalletErrorDetail;
    public final TextView tvWalletErrorHeadline;

    public WalletErrorSheetDialogBinding(Object obj, View view, int i10, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.ivClose = imageView;
        this.tvOkGotIt = textView;
        this.tvWalletErrorDetail = textView2;
        this.tvWalletErrorHeadline = textView3;
    }

    public static WalletErrorSheetDialogBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static WalletErrorSheetDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static WalletErrorSheetDialogBinding bind(View view, Object obj) {
        return (WalletErrorSheetDialogBinding) VI3TfJlk.bind(obj, view, R.layout.wallet_error_sheet_dialog);
    }

    @Deprecated
    public static WalletErrorSheetDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (WalletErrorSheetDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.wallet_error_sheet_dialog, viewGroup, z10, obj);
    }

    public static WalletErrorSheetDialogBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static WalletErrorSheetDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WalletErrorSheetDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.wallet_error_sheet_dialog, null, false, obj);
    }
}
