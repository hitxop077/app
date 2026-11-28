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
import net.one97.paytm.nativesdk.instruments.upipush.viewmodel.UpiPushViewModel;
import net.one97.paytm.nativesdk.upiaddnpay.AddnPayConsentView;
import net.one97.paytm.nativesdk.widget.CustomMultipleLineTextView;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class SingleVpaLayoutBinding extends VI3TfJlk {
    public final FrameLayout bankLogoContainerSavedVpa;
    public final ImageView ivBankIconSavedVpa;
    public final ImageView ivBhimUpiIcon;
    public final LinearLayout llAcNumberMultilineCaseContainer;
    public final ChargesAndOfferDetailView llChangesAndOfferDetail;
    public final LinearLayout llCheckBalanceContainer;
    public final LinearLayout llTopLayout;
    public final LottieAnimationView ltvLoadingCheckbalance;
    protected UpiPushViewModel mModel;
    protected View mView;
    public final CustomMultipleLineTextView rbBankName;
    public final RadioButton rbCheck;
    public final TextView tvAcNumberMultilineCase;
    public final CustomMultipleLineTextView tvBankNameLine2;
    public final RoboTextView tvCheckBalance;
    public final TextView tvFetchingBalance;
    public final RoboTextView tvInsufficientBalance;
    public final TextView tvLastUsedTag;
    public final TextView tvLenderName;
    public final TextView tvLimitExhaust;
    public final TextView tvProceedDeductInfo;
    public final RoboTextView tvSavedVpaAccountInfo;
    public final AddnPayConsentView upiAddNPayConsentBox;
    public final ConstraintLayout vpaTopLayout;

    public SingleVpaLayoutBinding(Object obj, View view, int i10, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, ChargesAndOfferDetailView chargesAndOfferDetailView, LinearLayout linearLayout2, LinearLayout linearLayout3, LottieAnimationView lottieAnimationView, CustomMultipleLineTextView customMultipleLineTextView, RadioButton radioButton, TextView textView, CustomMultipleLineTextView customMultipleLineTextView2, RoboTextView roboTextView, TextView textView2, RoboTextView roboTextView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, RoboTextView roboTextView3, AddnPayConsentView addnPayConsentView, ConstraintLayout constraintLayout) {
        super(obj, view, i10);
        this.bankLogoContainerSavedVpa = frameLayout;
        this.ivBankIconSavedVpa = imageView;
        this.ivBhimUpiIcon = imageView2;
        this.llAcNumberMultilineCaseContainer = linearLayout;
        this.llChangesAndOfferDetail = chargesAndOfferDetailView;
        this.llCheckBalanceContainer = linearLayout2;
        this.llTopLayout = linearLayout3;
        this.ltvLoadingCheckbalance = lottieAnimationView;
        this.rbBankName = customMultipleLineTextView;
        this.rbCheck = radioButton;
        this.tvAcNumberMultilineCase = textView;
        this.tvBankNameLine2 = customMultipleLineTextView2;
        this.tvCheckBalance = roboTextView;
        this.tvFetchingBalance = textView2;
        this.tvInsufficientBalance = roboTextView2;
        this.tvLastUsedTag = textView3;
        this.tvLenderName = textView4;
        this.tvLimitExhaust = textView5;
        this.tvProceedDeductInfo = textView6;
        this.tvSavedVpaAccountInfo = roboTextView3;
        this.upiAddNPayConsentBox = addnPayConsentView;
        this.vpaTopLayout = constraintLayout;
    }

    public static SingleVpaLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SingleVpaLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public UpiPushViewModel getModel() {
        return this.mModel;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setModel(UpiPushViewModel upiPushViewModel);

    public abstract void setView(View view);

    @Deprecated
    public static SingleVpaLayoutBinding bind(View view, Object obj) {
        return (SingleVpaLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.single_vpa_layout);
    }

    @Deprecated
    public static SingleVpaLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SingleVpaLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.single_vpa_layout, viewGroup, z10, obj);
    }

    public static SingleVpaLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SingleVpaLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SingleVpaLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.single_vpa_layout, null, false, obj);
    }
}
