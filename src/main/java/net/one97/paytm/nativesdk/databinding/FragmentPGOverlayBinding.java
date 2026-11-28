package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.paymethods.views.fragments.DigitCounter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentPGOverlayBinding extends VI3TfJlk {
    public final InstrumentProceedButton ProceedPayButton;
    public final ConstraintLayout bottomSheet;
    public final LinearLayout bottomll;
    public final Button btnProceedOfferList;
    public final ComposeView clBankOffers;
    public final CoordinatorLayout clParentContainer;
    public final FrameLayout flGridBottomsheetOverlay;
    public final FrameLayout fragmentContainerCashier;
    public final ImageView ivBackButton;
    public final ImageView ivMerchantLogo;
    public final View ivStrikeLine;
    public final LottieAnimationView lavLoader;
    public final LinearLayout llFinalAmount;
    public final LottieAnimationView ltvLoading;
    public final RelativeLayout rlOfferStrip;
    public final TextView tvEditAmount;
    public final DigitCounter tvFinalAmount;
    public final TextView tvInitialAmount;
    public final TextView tvMerchantName;
    public final TextView tvRupeeSymbol;
    public final TextView tvStorecashRedeemText;

    public FragmentPGOverlayBinding(Object obj, View view, int i10, InstrumentProceedButton instrumentProceedButton, ConstraintLayout constraintLayout, LinearLayout linearLayout, Button button, ComposeView composeView, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, View view2, LottieAnimationView lottieAnimationView, LinearLayout linearLayout2, LottieAnimationView lottieAnimationView2, RelativeLayout relativeLayout, TextView textView, DigitCounter digitCounter, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.ProceedPayButton = instrumentProceedButton;
        this.bottomSheet = constraintLayout;
        this.bottomll = linearLayout;
        this.btnProceedOfferList = button;
        this.clBankOffers = composeView;
        this.clParentContainer = coordinatorLayout;
        this.flGridBottomsheetOverlay = frameLayout;
        this.fragmentContainerCashier = frameLayout2;
        this.ivBackButton = imageView;
        this.ivMerchantLogo = imageView2;
        this.ivStrikeLine = view2;
        this.lavLoader = lottieAnimationView;
        this.llFinalAmount = linearLayout2;
        this.ltvLoading = lottieAnimationView2;
        this.rlOfferStrip = relativeLayout;
        this.tvEditAmount = textView;
        this.tvFinalAmount = digitCounter;
        this.tvInitialAmount = textView2;
        this.tvMerchantName = textView3;
        this.tvRupeeSymbol = textView4;
        this.tvStorecashRedeemText = textView5;
    }

    public static FragmentPGOverlayBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentPGOverlayBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentPGOverlayBinding bind(View view, Object obj) {
        return (FragmentPGOverlayBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_p_g_overlay);
    }

    @Deprecated
    public static FragmentPGOverlayBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentPGOverlayBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_p_g_overlay, viewGroup, z10, obj);
    }

    public static FragmentPGOverlayBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentPGOverlayBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentPGOverlayBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_p_g_overlay, null, false, obj);
    }
}
