package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiProceedButton;
import net.one97.paytm.nativesdk.instruments.emi.view.LoanBreakupView;
import net.one97.paytm.nativesdk.instruments.savedCard.view.CvvLessKnowMoreView;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutEmiSavedCardList2Binding extends VI3TfJlk {
    public final FrameLayout bankLogoContainer;
    public final TextView cardNumber;
    public final ConstraintLayout clSavedCardDetail;
    public final CvvLessKnowMoreView cvvLessKnowMore;
    public final EmiProceedButton emiProceedButton;
    public final ImageView ivArrowIcon;
    public final ImageView ivBankLogo;
    public final ImageView ivSavedCardLogo;
    public final LottieAnimationView lesclProgress;
    public final FrameLayout loaderContainer;
    public final LoanBreakupView loanBreakupView;
    public final TextView tvBankName;
    public final TextView tvConvFeeApplyLabel;
    public final RoboTextView tvCvvLessText;
    public final TextView tvKfsText2;
    public final TextView tvTnc;
    public final View view;

    public LayoutEmiSavedCardList2Binding(Object obj, View view, int i10, FrameLayout frameLayout, TextView textView, ConstraintLayout constraintLayout, CvvLessKnowMoreView cvvLessKnowMoreView, EmiProceedButton emiProceedButton, ImageView imageView, ImageView imageView2, ImageView imageView3, LottieAnimationView lottieAnimationView, FrameLayout frameLayout2, LoanBreakupView loanBreakupView, TextView textView2, TextView textView3, RoboTextView roboTextView, TextView textView4, TextView textView5, View view2) {
        super(obj, view, i10);
        this.bankLogoContainer = frameLayout;
        this.cardNumber = textView;
        this.clSavedCardDetail = constraintLayout;
        this.cvvLessKnowMore = cvvLessKnowMoreView;
        this.emiProceedButton = emiProceedButton;
        this.ivArrowIcon = imageView;
        this.ivBankLogo = imageView2;
        this.ivSavedCardLogo = imageView3;
        this.lesclProgress = lottieAnimationView;
        this.loaderContainer = frameLayout2;
        this.loanBreakupView = loanBreakupView;
        this.tvBankName = textView2;
        this.tvConvFeeApplyLabel = textView3;
        this.tvCvvLessText = roboTextView;
        this.tvKfsText2 = textView4;
        this.tvTnc = textView5;
        this.view = view2;
    }

    public static LayoutEmiSavedCardList2Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutEmiSavedCardList2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutEmiSavedCardList2Binding bind(View view, Object obj) {
        return (LayoutEmiSavedCardList2Binding) VI3TfJlk.bind(obj, view, R.layout.layout_emi_saved_card_list_2);
    }

    @Deprecated
    public static LayoutEmiSavedCardList2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutEmiSavedCardList2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_emi_saved_card_list_2, viewGroup, z10, obj);
    }

    public static LayoutEmiSavedCardList2Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutEmiSavedCardList2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutEmiSavedCardList2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_emi_saved_card_list_2, null, false, obj);
    }
}
