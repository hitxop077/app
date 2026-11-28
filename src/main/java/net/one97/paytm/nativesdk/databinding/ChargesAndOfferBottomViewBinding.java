package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.BreakLineTextView;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ChargesAndOfferBottomViewBinding extends VI3TfJlk {
    public final ConstraintLayout cfAndDiscountRootView;
    public final Guideline guideline1;
    public final AppCompatImageView ivConvenienceFeeInfo;
    public final AppCompatImageView ivFeeMightAppliedInfo;
    public final AppCompatImageView ivPlatformFeeInfo;
    public final LottieAnimationView lavLoaderFees;
    public final LinearLayout llLoader;
    public final RoboTextView tvConvenienceFee;
    public final BreakLineTextView tvConvenienceFeeText;
    public final RoboTextView tvDiscount;
    public final BreakLineTextView tvDiscountText;
    public final BreakLineTextView tvFeeMightAppliedText;
    public final TextView tvLoader;
    public final RoboTextView tvPlatformFee;
    public final BreakLineTextView tvPlatformFeeText;

    public ChargesAndOfferBottomViewBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, Guideline guideline, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, LottieAnimationView lottieAnimationView, LinearLayout linearLayout, RoboTextView roboTextView, BreakLineTextView breakLineTextView, RoboTextView roboTextView2, BreakLineTextView breakLineTextView2, BreakLineTextView breakLineTextView3, TextView textView, RoboTextView roboTextView3, BreakLineTextView breakLineTextView4) {
        super(obj, view, i10);
        this.cfAndDiscountRootView = constraintLayout;
        this.guideline1 = guideline;
        this.ivConvenienceFeeInfo = appCompatImageView;
        this.ivFeeMightAppliedInfo = appCompatImageView2;
        this.ivPlatformFeeInfo = appCompatImageView3;
        this.lavLoaderFees = lottieAnimationView;
        this.llLoader = linearLayout;
        this.tvConvenienceFee = roboTextView;
        this.tvConvenienceFeeText = breakLineTextView;
        this.tvDiscount = roboTextView2;
        this.tvDiscountText = breakLineTextView2;
        this.tvFeeMightAppliedText = breakLineTextView3;
        this.tvLoader = textView;
        this.tvPlatformFee = roboTextView3;
        this.tvPlatformFeeText = breakLineTextView4;
    }

    public static ChargesAndOfferBottomViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ChargesAndOfferBottomViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ChargesAndOfferBottomViewBinding bind(View view, Object obj) {
        return (ChargesAndOfferBottomViewBinding) VI3TfJlk.bind(obj, view, R.layout.charges_and_offer_bottom_view);
    }

    @Deprecated
    public static ChargesAndOfferBottomViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ChargesAndOfferBottomViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.charges_and_offer_bottom_view, viewGroup, z10, obj);
    }

    public static ChargesAndOfferBottomViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ChargesAndOfferBottomViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ChargesAndOfferBottomViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.charges_and_offer_bottom_view, null, false, obj);
    }
}
