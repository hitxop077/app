package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentTransactionErrorBinding extends VI3TfJlk {
    public final FrameLayout disableClickView;
    public final ImageView ivClose;
    public final ImageView ivErrorIcon;
    public final ImageView ivRightArrow;
    public final LinearLayout llRetryOptions;
    public final LottieAnimationView ltvLoading;
    public final LottieAnimationView ltvLoading1;
    public final LottieAnimationView ltvLoadingAnotherOffer;
    public final ConstraintLayout otherPayModes;
    public final TextView paysecurely;
    public final RelativeLayout rlAnotherOffer;
    public final RelativeLayout rlRetryPayment;
    public final View separator;
    public final TextView tvApplyOtherOffer;
    public final TextView tvErrorMsg;
    public final TextView tvErrorTitle;
    public final TextView tvPayOtherModeSubText;
    public final TextView tvPayOtherModeText;
    public final TextView tvPromoError;

    public FragmentTransactionErrorBinding(Object obj, View view, int i10, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, LottieAnimationView lottieAnimationView3, ConstraintLayout constraintLayout, TextView textView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, View view2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i10);
        this.disableClickView = frameLayout;
        this.ivClose = imageView;
        this.ivErrorIcon = imageView2;
        this.ivRightArrow = imageView3;
        this.llRetryOptions = linearLayout;
        this.ltvLoading = lottieAnimationView;
        this.ltvLoading1 = lottieAnimationView2;
        this.ltvLoadingAnotherOffer = lottieAnimationView3;
        this.otherPayModes = constraintLayout;
        this.paysecurely = textView;
        this.rlAnotherOffer = relativeLayout;
        this.rlRetryPayment = relativeLayout2;
        this.separator = view2;
        this.tvApplyOtherOffer = textView2;
        this.tvErrorMsg = textView3;
        this.tvErrorTitle = textView4;
        this.tvPayOtherModeSubText = textView5;
        this.tvPayOtherModeText = textView6;
        this.tvPromoError = textView7;
    }

    public static FragmentTransactionErrorBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentTransactionErrorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentTransactionErrorBinding bind(View view, Object obj) {
        return (FragmentTransactionErrorBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_transaction_error);
    }

    @Deprecated
    public static FragmentTransactionErrorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentTransactionErrorBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_transaction_error, viewGroup, z10, obj);
    }

    public static FragmentTransactionErrorBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentTransactionErrorBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentTransactionErrorBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_transaction_error, null, false, obj);
    }
}
