package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ActivityPayLayoutNewBinding extends VI3TfJlk {
    public final DialogPaymentWebProgressNativeBinding dialogWebProgressActivityPay;
    public final FrameLayout easypayBrowserFragment;
    public final FrameLayout fragmentContainer;
    public final RelativeLayout parentPayActivityNew;
    public final ProgressBar paymentLoadIndicator;

    public ActivityPayLayoutNewBinding(Object obj, View view, int i10, DialogPaymentWebProgressNativeBinding dialogPaymentWebProgressNativeBinding, FrameLayout frameLayout, FrameLayout frameLayout2, RelativeLayout relativeLayout, ProgressBar progressBar) {
        super(obj, view, i10);
        this.dialogWebProgressActivityPay = dialogPaymentWebProgressNativeBinding;
        this.easypayBrowserFragment = frameLayout;
        this.fragmentContainer = frameLayout2;
        this.parentPayActivityNew = relativeLayout;
        this.paymentLoadIndicator = progressBar;
    }

    public static ActivityPayLayoutNewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivityPayLayoutNewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivityPayLayoutNewBinding bind(View view, Object obj) {
        return (ActivityPayLayoutNewBinding) VI3TfJlk.bind(obj, view, R.layout.activity_pay_layout_new);
    }

    @Deprecated
    public static ActivityPayLayoutNewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivityPayLayoutNewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_pay_layout_new, viewGroup, z10, obj);
    }

    public static ActivityPayLayoutNewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivityPayLayoutNewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityPayLayoutNewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_pay_layout_new, null, false, obj);
    }
}
