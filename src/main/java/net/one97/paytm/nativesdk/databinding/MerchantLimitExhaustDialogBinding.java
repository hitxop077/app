package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class MerchantLimitExhaustDialogBinding extends VI3TfJlk {
    public final AppCompatImageView ivMerchantLimitExhaust;
    public final TextView tvMerchantLimitExhaustDetail;
    public final TextView tvMerchantLimitExhaustHeadline;
    public final TextView tvOkGotIt;

    public MerchantLimitExhaustDialogBinding(Object obj, View view, int i10, AppCompatImageView appCompatImageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.ivMerchantLimitExhaust = appCompatImageView;
        this.tvMerchantLimitExhaustDetail = textView;
        this.tvMerchantLimitExhaustHeadline = textView2;
        this.tvOkGotIt = textView3;
    }

    public static MerchantLimitExhaustDialogBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static MerchantLimitExhaustDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static MerchantLimitExhaustDialogBinding bind(View view, Object obj) {
        return (MerchantLimitExhaustDialogBinding) VI3TfJlk.bind(obj, view, R.layout.merchant_limit_exhaust_dialog);
    }

    @Deprecated
    public static MerchantLimitExhaustDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (MerchantLimitExhaustDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.merchant_limit_exhaust_dialog, viewGroup, z10, obj);
    }

    public static MerchantLimitExhaustDialogBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static MerchantLimitExhaustDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (MerchantLimitExhaustDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.merchant_limit_exhaust_dialog, null, false, obj);
    }
}
