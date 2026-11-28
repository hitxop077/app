package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class PromoNbRetryViewBinding extends VI3TfJlk {
    public final ImageView ivBankLogo;
    public final LinearLayout llRetryOptions;
    public final TextView tvRetry;
    public final TextView tvTitle;

    public PromoNbRetryViewBinding(Object obj, View view, int i10, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.ivBankLogo = imageView;
        this.llRetryOptions = linearLayout;
        this.tvRetry = textView;
        this.tvTitle = textView2;
    }

    public static PromoNbRetryViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PromoNbRetryViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PromoNbRetryViewBinding bind(View view, Object obj) {
        return (PromoNbRetryViewBinding) VI3TfJlk.bind(obj, view, R.layout.promo_nb_retry_view);
    }

    @Deprecated
    public static PromoNbRetryViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PromoNbRetryViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.promo_nb_retry_view, viewGroup, z10, obj);
    }

    public static PromoNbRetryViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PromoNbRetryViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PromoNbRetryViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.promo_nb_retry_view, null, false, obj);
    }
}
