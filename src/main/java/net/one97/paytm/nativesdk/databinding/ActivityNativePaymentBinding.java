package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.transcation.OtpEditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ActivityNativePaymentBinding extends VI3TfJlk {
    public final FrameLayout disableClickView;
    public final FrameLayout easypayBrowserFragment;
    public final TextView footerSeparator;
    public final FrameLayout fragmentContainer;
    public final LinearLayout guideline;
    public final View guidelineFooter;
    public final ImageView ivBack;
    public final ImageView ivBankLogo;
    public final ImageView ivFooterLogo;
    public final ImageView ivHeaderLogo;
    public final RelativeLayout llFooterLayout;
    public final LinearLayout llOtpErrorView;
    public final LinearLayout llResendOtp;
    public final LottieAnimationView ltvLoading;
    public final LottieAnimationView ltvLoading1;
    public final OtpEditText otpEditText;
    public final RelativeLayout payButton;
    public final RelativeLayout rlFooter;
    public final LinearLayout rlResendOtpSuccess;
    public final ScrollView scrollView2;
    public final View separator;
    public final TextView tvBanksiteText;
    public final TextView tvFooterText;
    public final TextView tvGoToBankWebSite;
    public final TextView tvInvalidOtpText;
    public final TextView tvOtpErrorMsg;
    public final TextView tvOtpMsg;
    public final TextView tvPaySecurely;
    public final TextView tvPaymentAmount;
    public final TextView tvResendOtp;
    public final TextView tvResendOtpSuccess;
    public final TextView tvSubmitOtpTime;
    public final TextView tvTapToPause;

    public ActivityNativePaymentBinding(Object obj, View view, int i10, FrameLayout frameLayout, FrameLayout frameLayout2, TextView textView, FrameLayout frameLayout3, LinearLayout linearLayout, View view2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, RelativeLayout relativeLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, OtpEditText otpEditText, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, LinearLayout linearLayout4, ScrollView scrollView, View view3, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13) {
        super(obj, view, i10);
        this.disableClickView = frameLayout;
        this.easypayBrowserFragment = frameLayout2;
        this.footerSeparator = textView;
        this.fragmentContainer = frameLayout3;
        this.guideline = linearLayout;
        this.guidelineFooter = view2;
        this.ivBack = imageView;
        this.ivBankLogo = imageView2;
        this.ivFooterLogo = imageView3;
        this.ivHeaderLogo = imageView4;
        this.llFooterLayout = relativeLayout;
        this.llOtpErrorView = linearLayout2;
        this.llResendOtp = linearLayout3;
        this.ltvLoading = lottieAnimationView;
        this.ltvLoading1 = lottieAnimationView2;
        this.otpEditText = otpEditText;
        this.payButton = relativeLayout2;
        this.rlFooter = relativeLayout3;
        this.rlResendOtpSuccess = linearLayout4;
        this.scrollView2 = scrollView;
        this.separator = view3;
        this.tvBanksiteText = textView2;
        this.tvFooterText = textView3;
        this.tvGoToBankWebSite = textView4;
        this.tvInvalidOtpText = textView5;
        this.tvOtpErrorMsg = textView6;
        this.tvOtpMsg = textView7;
        this.tvPaySecurely = textView8;
        this.tvPaymentAmount = textView9;
        this.tvResendOtp = textView10;
        this.tvResendOtpSuccess = textView11;
        this.tvSubmitOtpTime = textView12;
        this.tvTapToPause = textView13;
    }

    public static ActivityNativePaymentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivityNativePaymentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivityNativePaymentBinding bind(View view, Object obj) {
        return (ActivityNativePaymentBinding) VI3TfJlk.bind(obj, view, R.layout.activity_native_payment);
    }

    @Deprecated
    public static ActivityNativePaymentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivityNativePaymentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_native_payment, viewGroup, z10, obj);
    }

    public static ActivityNativePaymentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivityNativePaymentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityNativePaymentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_native_payment, null, false, obj);
    }
}
