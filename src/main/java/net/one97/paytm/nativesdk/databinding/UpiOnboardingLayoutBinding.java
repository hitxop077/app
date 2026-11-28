package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.upionboarding.UpiOnboardingViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class UpiOnboardingLayoutBinding extends VI3TfJlk {
    protected UpiOnboardingViewModel mModel;
    protected View mView;
    public final ConstraintLayout newUpiOnboardingView;
    public final AppCompatImageView newupiOnboardingIcon;
    public final TextView newupiOnboardingTextView;
    public final LinearLayout parentLayout;
    public final RadioButton rbCheck;
    public final ImageView singleUpiOnboardingIcon;
    public final TextView singleUpiOnboardingMainText;
    public final TextView singleUpiOnboardingSubText;
    public final ConstraintLayout singleUpiOnboardingView;
    public final RoboTextView tvOfferText;

    public UpiOnboardingLayoutBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, TextView textView, LinearLayout linearLayout, RadioButton radioButton, ImageView imageView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout2, RoboTextView roboTextView) {
        super(obj, view, i10);
        this.newUpiOnboardingView = constraintLayout;
        this.newupiOnboardingIcon = appCompatImageView;
        this.newupiOnboardingTextView = textView;
        this.parentLayout = linearLayout;
        this.rbCheck = radioButton;
        this.singleUpiOnboardingIcon = imageView;
        this.singleUpiOnboardingMainText = textView2;
        this.singleUpiOnboardingSubText = textView3;
        this.singleUpiOnboardingView = constraintLayout2;
        this.tvOfferText = roboTextView;
    }

    public static UpiOnboardingLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UpiOnboardingLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public UpiOnboardingViewModel getModel() {
        return this.mModel;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setModel(UpiOnboardingViewModel upiOnboardingViewModel);

    public abstract void setView(View view);

    @Deprecated
    public static UpiOnboardingLayoutBinding bind(View view, Object obj) {
        return (UpiOnboardingLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.upi_onboarding_layout);
    }

    @Deprecated
    public static UpiOnboardingLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UpiOnboardingLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_onboarding_layout, viewGroup, z10, obj);
    }

    public static UpiOnboardingLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UpiOnboardingLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UpiOnboardingLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_onboarding_layout, null, false, obj);
    }
}
