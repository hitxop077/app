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
public abstract class PromoDialogNetworkErrorBinding extends VI3TfJlk {
    public final TextView tvMsg;
    public final TextView tvOk;
    public final TextView tvTitle;

    public PromoDialogNetworkErrorBinding(Object obj, View view, int i10, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.tvMsg = textView;
        this.tvOk = textView2;
        this.tvTitle = textView3;
    }

    public static PromoDialogNetworkErrorBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PromoDialogNetworkErrorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PromoDialogNetworkErrorBinding bind(View view, Object obj) {
        return (PromoDialogNetworkErrorBinding) VI3TfJlk.bind(obj, view, R.layout.promo_dialog_network_error);
    }

    @Deprecated
    public static PromoDialogNetworkErrorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PromoDialogNetworkErrorBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.promo_dialog_network_error, viewGroup, z10, obj);
    }

    public static PromoDialogNetworkErrorBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PromoDialogNetworkErrorBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PromoDialogNetworkErrorBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.promo_dialog_network_error, null, false, obj);
    }
}
