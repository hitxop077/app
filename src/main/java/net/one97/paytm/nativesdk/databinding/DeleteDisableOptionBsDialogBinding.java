package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class DeleteDisableOptionBsDialogBinding extends VI3TfJlk {
    public final ImageView deleteIcon;
    public final RelativeLayout rlDelete;
    public final TextView txvDelete;

    public DeleteDisableOptionBsDialogBinding(Object obj, View view, int i10, ImageView imageView, RelativeLayout relativeLayout, TextView textView) {
        super(obj, view, i10);
        this.deleteIcon = imageView;
        this.rlDelete = relativeLayout;
        this.txvDelete = textView;
    }

    public static DeleteDisableOptionBsDialogBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static DeleteDisableOptionBsDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static DeleteDisableOptionBsDialogBinding bind(View view, Object obj) {
        return (DeleteDisableOptionBsDialogBinding) VI3TfJlk.bind(obj, view, R.layout.delete_disable_option_bs_dialog);
    }

    @Deprecated
    public static DeleteDisableOptionBsDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (DeleteDisableOptionBsDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.delete_disable_option_bs_dialog, viewGroup, z10, obj);
    }

    public static DeleteDisableOptionBsDialogBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static DeleteDisableOptionBsDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DeleteDisableOptionBsDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.delete_disable_option_bs_dialog, null, false, obj);
    }
}
