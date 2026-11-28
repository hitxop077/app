package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class DialogPaymentWebProgressNativeBinding extends VI3TfJlk {
    public final FrameLayout cvProgressView;
    public final LottieAnimationView ltvLoading;
    public final LinearLayout lytBottomLines;
    public final RoboTextView tvDoNotPressBack;
    public final RoboTextView tvPleaseWait;

    public DialogPaymentWebProgressNativeBinding(Object obj, View view, int i10, FrameLayout frameLayout, LottieAnimationView lottieAnimationView, LinearLayout linearLayout, RoboTextView roboTextView, RoboTextView roboTextView2) {
        super(obj, view, i10);
        this.cvProgressView = frameLayout;
        this.ltvLoading = lottieAnimationView;
        this.lytBottomLines = linearLayout;
        this.tvDoNotPressBack = roboTextView;
        this.tvPleaseWait = roboTextView2;
    }

    public static DialogPaymentWebProgressNativeBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static DialogPaymentWebProgressNativeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static DialogPaymentWebProgressNativeBinding bind(View view, Object obj) {
        return (DialogPaymentWebProgressNativeBinding) VI3TfJlk.bind(obj, view, R.layout.dialog_payment_web_progress_native);
    }

    @Deprecated
    public static DialogPaymentWebProgressNativeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (DialogPaymentWebProgressNativeBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.dialog_payment_web_progress_native, viewGroup, z10, obj);
    }

    public static DialogPaymentWebProgressNativeBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static DialogPaymentWebProgressNativeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DialogPaymentWebProgressNativeBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.dialog_payment_web_progress_native, null, false, obj);
    }
}
