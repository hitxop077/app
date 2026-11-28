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
public abstract class UpiLimitExhaustLayoutBinding extends VI3TfJlk {
    public final ImageView ivUpiLimitInformation;
    protected String mUpiLimitExhaustMessage;
    public final TextView tvUpiLimitErrorMessage;
    public final TextView tvUpiLimitHeader;

    public UpiLimitExhaustLayoutBinding(Object obj, View view, int i10, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.ivUpiLimitInformation = imageView;
        this.tvUpiLimitErrorMessage = textView;
        this.tvUpiLimitHeader = textView2;
    }

    public static UpiLimitExhaustLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UpiLimitExhaustLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public String getUpiLimitExhaustMessage() {
        return this.mUpiLimitExhaustMessage;
    }

    public abstract void setUpiLimitExhaustMessage(String str);

    @Deprecated
    public static UpiLimitExhaustLayoutBinding bind(View view, Object obj) {
        return (UpiLimitExhaustLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.upi_limit_exhaust_layout);
    }

    @Deprecated
    public static UpiLimitExhaustLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UpiLimitExhaustLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_limit_exhaust_layout, viewGroup, z10, obj);
    }

    public static UpiLimitExhaustLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UpiLimitExhaustLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UpiLimitExhaustLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_limit_exhaust_layout, null, false, obj);
    }
}
