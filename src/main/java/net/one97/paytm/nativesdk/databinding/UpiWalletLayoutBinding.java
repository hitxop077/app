package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.upi_wallet.viewmodel.UpiWalletViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class UpiWalletLayoutBinding extends VI3TfJlk {
    public final ImageView ivBhimUpiIcon;
    public final ImageView ivUpiInstrumentIcon;
    public final LottieAnimationView lavBalanceLoader;
    public final ChargesAndOfferDetailView llChangesAndOfferDetail;
    public final LinearLayout llFetchBalance;
    public final LinearLayout llTopLayout;
    public final FrameLayout logoContainerUpiWallet;
    protected View mView;
    protected UpiWalletViewModel mViewModel;
    public final RadioButton rbCheck;
    public final RoboTextView tvBalanceError;
    public final RoboTextView tvBalanceInfo;
    public final RoboTextView tvFetchingBalance;
    public final TextView tvLastUsedTag;
    public final RoboTextView tvPromotion;
    public final RoboTextView txtBankInfo;
    public final RoboTextView txtPrimaryInfo;
    public final ConstraintLayout upiWalletLayout;

    public UpiWalletLayoutBinding(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, LottieAnimationView lottieAnimationView, ChargesAndOfferDetailView chargesAndOfferDetailView, LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout, RadioButton radioButton, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3, TextView textView, RoboTextView roboTextView4, RoboTextView roboTextView5, RoboTextView roboTextView6, ConstraintLayout constraintLayout) {
        super(obj, view, i10);
        this.ivBhimUpiIcon = imageView;
        this.ivUpiInstrumentIcon = imageView2;
        this.lavBalanceLoader = lottieAnimationView;
        this.llChangesAndOfferDetail = chargesAndOfferDetailView;
        this.llFetchBalance = linearLayout;
        this.llTopLayout = linearLayout2;
        this.logoContainerUpiWallet = frameLayout;
        this.rbCheck = radioButton;
        this.tvBalanceError = roboTextView;
        this.tvBalanceInfo = roboTextView2;
        this.tvFetchingBalance = roboTextView3;
        this.tvLastUsedTag = textView;
        this.tvPromotion = roboTextView4;
        this.txtBankInfo = roboTextView5;
        this.txtPrimaryInfo = roboTextView6;
        this.upiWalletLayout = constraintLayout;
    }

    public static UpiWalletLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UpiWalletLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getView() {
        return this.mView;
    }

    public UpiWalletViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setView(View view);

    public abstract void setViewModel(UpiWalletViewModel upiWalletViewModel);

    @Deprecated
    public static UpiWalletLayoutBinding bind(View view, Object obj) {
        return (UpiWalletLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.upi_wallet_layout);
    }

    @Deprecated
    public static UpiWalletLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UpiWalletLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_wallet_layout, viewGroup, z10, obj);
    }

    public static UpiWalletLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UpiWalletLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UpiWalletLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_wallet_layout, null, false, obj);
    }
}
