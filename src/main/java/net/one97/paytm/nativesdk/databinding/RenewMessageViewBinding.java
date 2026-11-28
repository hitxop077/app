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
public abstract class RenewMessageViewBinding extends VI3TfJlk {
    public final TextView tvRenewMsg;

    public RenewMessageViewBinding(Object obj, View view, int i10, TextView textView) {
        super(obj, view, i10);
        this.tvRenewMsg = textView;
    }

    public static RenewMessageViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static RenewMessageViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static RenewMessageViewBinding bind(View view, Object obj) {
        return (RenewMessageViewBinding) VI3TfJlk.bind(obj, view, R.layout.renew_message_view);
    }

    @Deprecated
    public static RenewMessageViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (RenewMessageViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.renew_message_view, viewGroup, z10, obj);
    }

    public static RenewMessageViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static RenewMessageViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (RenewMessageViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.renew_message_view, null, false, obj);
    }
}
