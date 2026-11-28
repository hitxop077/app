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
public abstract class DisclaimerMessageViewBinding extends VI3TfJlk {
    public final ImageView ivCloseMessage;
    public final ImageView ivShield;
    public final TextView tvDisclaimerMessage;
    public final TextView tvSafetyTip;

    public DisclaimerMessageViewBinding(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.ivCloseMessage = imageView;
        this.ivShield = imageView2;
        this.tvDisclaimerMessage = textView;
        this.tvSafetyTip = textView2;
    }

    public static DisclaimerMessageViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static DisclaimerMessageViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static DisclaimerMessageViewBinding bind(View view, Object obj) {
        return (DisclaimerMessageViewBinding) VI3TfJlk.bind(obj, view, R.layout.disclaimer_message_view);
    }

    @Deprecated
    public static DisclaimerMessageViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (DisclaimerMessageViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.disclaimer_message_view, viewGroup, z10, obj);
    }

    public static DisclaimerMessageViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static DisclaimerMessageViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DisclaimerMessageViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.disclaimer_message_view, null, false, obj);
    }
}
