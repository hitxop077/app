package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.shimmer.ShimmerFrameLayout;
import net.one97.paytm.moneytransfer.eas.util.ProceedPaymentButton;
import net.one97.paytm.upi.databinding.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MtAccountsBottomsheetFragmentBinding extends androidx.databinding.VI3TfJlk {
    public final ConstraintLayout accountContainerLayoutV3;
    public final RecyclerView accountsRecyclerViewV3;
    public final View background;
    public final Bv3FS bankHealthBanner;
    public final Barrier barrierPayFrom;
    public final ConstraintLayout bottomLayout;
    public final CheckBox cbDebConsent;
    public final ConstraintLayout clConvFee;
    public final ImageView conFeeSeparator;
    public final ImageView cross;
    public final ImageView grabber;
    public final TextView initials;
    public final O0DWnU logoContainer;
    public final ConstraintLayout logoContainerCl;
    protected net.one97.paytm.moneytransfer.eas.helper.Bv3FS mListener;
    public final AppCompatImageView paytmBrandingLogo;
    public final ProceedPaymentButton proceed;
    public final LottieAnimationView progress;
    public final FrameLayout progressContainer;
    public final TextView receiverBankingName;
    public final AppCompatImageView receiverImageView;
    public final ConstraintLayout receiverInfoLayout;
    public final TextView receiverName;
    public final ConstraintLayout rootContainerCl;
    public final ShimmerFrameLayout shimmerFl;
    public final TextView tempConFeeBaseTitle;
    public final ImageView tempConFeeSeparator;
    public final TextView tempConFeeTitle;
    public final LinearLayout tempView;
    public final TextView transferFromAmount;
    public final TextView transferFromV3;
    public final TextView tvConFeeAmount;
    public final TextView tvConFeeBaseAmount;
    public final TextView tvConFeeBaseTitle;
    public final TextView tvConFeeTitle;
    public final TextView tvFrom;

    public MtAccountsBottomsheetFragmentBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, View view2, Bv3FS bv3FS, Barrier barrier, ConstraintLayout constraintLayout2, CheckBox checkBox, ConstraintLayout constraintLayout3, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, O0DWnU o0DWnU, ConstraintLayout constraintLayout4, AppCompatImageView appCompatImageView, ProceedPaymentButton proceedPaymentButton, LottieAnimationView lottieAnimationView, FrameLayout frameLayout, TextView textView2, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout5, TextView textView3, ConstraintLayout constraintLayout6, ShimmerFrameLayout shimmerFrameLayout, TextView textView4, ImageView imageView4, TextView textView5, LinearLayout linearLayout, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12) {
        super(obj, view, i10);
        this.accountContainerLayoutV3 = constraintLayout;
        this.accountsRecyclerViewV3 = recyclerView;
        this.background = view2;
        this.bankHealthBanner = bv3FS;
        this.barrierPayFrom = barrier;
        this.bottomLayout = constraintLayout2;
        this.cbDebConsent = checkBox;
        this.clConvFee = constraintLayout3;
        this.conFeeSeparator = imageView;
        this.cross = imageView2;
        this.grabber = imageView3;
        this.initials = textView;
        this.logoContainer = o0DWnU;
        this.logoContainerCl = constraintLayout4;
        this.paytmBrandingLogo = appCompatImageView;
        this.proceed = proceedPaymentButton;
        this.progress = lottieAnimationView;
        this.progressContainer = frameLayout;
        this.receiverBankingName = textView2;
        this.receiverImageView = appCompatImageView2;
        this.receiverInfoLayout = constraintLayout5;
        this.receiverName = textView3;
        this.rootContainerCl = constraintLayout6;
        this.shimmerFl = shimmerFrameLayout;
        this.tempConFeeBaseTitle = textView4;
        this.tempConFeeSeparator = imageView4;
        this.tempConFeeTitle = textView5;
        this.tempView = linearLayout;
        this.transferFromAmount = textView6;
        this.transferFromV3 = textView7;
        this.tvConFeeAmount = textView8;
        this.tvConFeeBaseAmount = textView9;
        this.tvConFeeBaseTitle = textView10;
        this.tvConFeeTitle = textView11;
        this.tvFrom = textView12;
    }

    public static MtAccountsBottomsheetFragmentBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static MtAccountsBottomsheetFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public net.one97.paytm.moneytransfer.eas.helper.Bv3FS getListener() {
        return this.mListener;
    }

    public abstract void setListener(net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS);

    @Deprecated
    public static MtAccountsBottomsheetFragmentBinding bind(View view, Object obj) {
        return (MtAccountsBottomsheetFragmentBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.mt_accounts_bottomsheet_fragment);
    }

    @Deprecated
    public static MtAccountsBottomsheetFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (MtAccountsBottomsheetFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.mt_accounts_bottomsheet_fragment, viewGroup, z10, obj);
    }

    public static MtAccountsBottomsheetFragmentBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static MtAccountsBottomsheetFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (MtAccountsBottomsheetFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.mt_accounts_bottomsheet_fragment, null, false, obj);
    }
}
