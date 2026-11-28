package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentPayLayoutBinding extends VI3TfJlk {
    public final DialogPaymentWebProgressNativeBinding dialogWebProgressFragmentPay;
    public final RelativeLayout parentLayout;
    public final ProgressBar paymentLoadIndicator;
    public final WebView wvPayment;

    public FragmentPayLayoutBinding(Object obj, View view, int i10, DialogPaymentWebProgressNativeBinding dialogPaymentWebProgressNativeBinding, RelativeLayout relativeLayout, ProgressBar progressBar, WebView webView) {
        super(obj, view, i10);
        this.dialogWebProgressFragmentPay = dialogPaymentWebProgressNativeBinding;
        this.parentLayout = relativeLayout;
        this.paymentLoadIndicator = progressBar;
        this.wvPayment = webView;
    }

    public static FragmentPayLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentPayLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentPayLayoutBinding bind(View view, Object obj) {
        return (FragmentPayLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_pay_layout);
    }

    @Deprecated
    public static FragmentPayLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentPayLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_pay_layout, viewGroup, z10, obj);
    }

    public static FragmentPayLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentPayLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentPayLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_pay_layout, null, false, obj);
    }
}
