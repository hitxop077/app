package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.transcation.OtpEditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class WltOtpViewBinding extends VI3TfJlk {
    public final RelativeLayout llResendOtp;
    public final LottieAnimationView ltvLoading;
    public final OtpEditText otpEditText;
    public final RelativeLayout payButton;
    public final TextView tvInvalidOtpText;
    public final TextView tvPaySecurely;
    public final TextView tvResendOtp;
    public final TextView tvWalletOtpLabel;
    public final TextView tvWalletOtpTc;

    public WltOtpViewBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, LottieAnimationView lottieAnimationView, OtpEditText otpEditText, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.llResendOtp = relativeLayout;
        this.ltvLoading = lottieAnimationView;
        this.otpEditText = otpEditText;
        this.payButton = relativeLayout2;
        this.tvInvalidOtpText = textView;
        this.tvPaySecurely = textView2;
        this.tvResendOtp = textView3;
        this.tvWalletOtpLabel = textView4;
        this.tvWalletOtpTc = textView5;
    }

    public static WltOtpViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static WltOtpViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static WltOtpViewBinding bind(View view, Object obj) {
        return (WltOtpViewBinding) VI3TfJlk.bind(obj, view, R.layout.wlt_otp_view);
    }

    @Deprecated
    public static WltOtpViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (WltOtpViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.wlt_otp_view, viewGroup, z10, obj);
    }

    public static WltOtpViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static WltOtpViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WltOtpViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.wlt_otp_view, null, false, obj);
    }
}
