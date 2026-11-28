package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.DisclaimerMessageView;
import net.one97.paytm.nativesdk.instruments.common.GridPaymentOptionView;
import net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentSheetViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class NativeInstrumentCashierSheetBinding extends VI3TfJlk {
    public final Barrier bToolbar;
    public final RelativeLayout bannerContainer;
    public final LayoutBankOfferCorousalBinding clBankOffersCorousal;
    public final ComposeView clBankOffersStrip;
    public final ComposeView customComposeHeaderToolbar;
    public final DisclaimerMessageView disclaimerMessageContainerInstrumentSheet;
    public final LottieAnimationView dotProgressBar;
    public final View dragHandle;
    public final Group gBottomLogo;
    public final Group gMainToolbar;
    public final GridPaymentOptionView gridPaymentOptionView;
    public final PostpaidVisibilityLayoutBinding includedPostpaidVisibility;
    public final View includedTpvFlowLayoutVisibility;
    public final UpiLimitExhaustLayoutBinding includedUpiLimitExhaustLayoutVisibility;
    public final ImageView ivFooterLogos;
    public final LinearLayout llPgDisableInstruments;
    public final LinearLayout llPgInstruments;
    public final LinearLayout llPgMorePaymentInstruments;
    protected InstrumentSheetViewModel mInstrumentSheetViewModel;
    public final FrameLayout orderDetails;
    public final NestedScrollView scrollView;
    public final UpiEncouragementStripBinding upiPayOption;
    public final WebView webLayout;

    public NativeInstrumentCashierSheetBinding(Object obj, View view, int i10, Barrier barrier, RelativeLayout relativeLayout, LayoutBankOfferCorousalBinding layoutBankOfferCorousalBinding, ComposeView composeView, ComposeView composeView2, DisclaimerMessageView disclaimerMessageView, LottieAnimationView lottieAnimationView, View view2, Group group, Group group2, GridPaymentOptionView gridPaymentOptionView, PostpaidVisibilityLayoutBinding postpaidVisibilityLayoutBinding, View view3, UpiLimitExhaustLayoutBinding upiLimitExhaustLayoutBinding, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, FrameLayout frameLayout, NestedScrollView nestedScrollView, UpiEncouragementStripBinding upiEncouragementStripBinding, WebView webView) {
        super(obj, view, i10);
        this.bToolbar = barrier;
        this.bannerContainer = relativeLayout;
        this.clBankOffersCorousal = layoutBankOfferCorousalBinding;
        this.clBankOffersStrip = composeView;
        this.customComposeHeaderToolbar = composeView2;
        this.disclaimerMessageContainerInstrumentSheet = disclaimerMessageView;
        this.dotProgressBar = lottieAnimationView;
        this.dragHandle = view2;
        this.gBottomLogo = group;
        this.gMainToolbar = group2;
        this.gridPaymentOptionView = gridPaymentOptionView;
        this.includedPostpaidVisibility = postpaidVisibilityLayoutBinding;
        this.includedTpvFlowLayoutVisibility = view3;
        this.includedUpiLimitExhaustLayoutVisibility = upiLimitExhaustLayoutBinding;
        this.ivFooterLogos = imageView;
        this.llPgDisableInstruments = linearLayout;
        this.llPgInstruments = linearLayout2;
        this.llPgMorePaymentInstruments = linearLayout3;
        this.orderDetails = frameLayout;
        this.scrollView = nestedScrollView;
        this.upiPayOption = upiEncouragementStripBinding;
        this.webLayout = webView;
    }

    public static NativeInstrumentCashierSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static NativeInstrumentCashierSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public InstrumentSheetViewModel getInstrumentSheetViewModel() {
        return this.mInstrumentSheetViewModel;
    }

    public abstract void setInstrumentSheetViewModel(InstrumentSheetViewModel instrumentSheetViewModel);

    @Deprecated
    public static NativeInstrumentCashierSheetBinding bind(View view, Object obj) {
        return (NativeInstrumentCashierSheetBinding) VI3TfJlk.bind(obj, view, R.layout.native_instrument_cashier_sheet);
    }

    @Deprecated
    public static NativeInstrumentCashierSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (NativeInstrumentCashierSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_instrument_cashier_sheet, viewGroup, z10, obj);
    }

    public static NativeInstrumentCashierSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static NativeInstrumentCashierSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NativeInstrumentCashierSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_instrument_cashier_sheet, null, false, obj);
    }
}
