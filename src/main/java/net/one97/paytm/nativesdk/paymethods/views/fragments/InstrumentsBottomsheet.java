package net.one97.paytm.nativesdk.paymethods.views.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.common.compose.BankOfferStripKt;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.view.BankOffersBottomSheet;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.databinding.FragmentInstrumentsBottomsheetBinding;
import net.one97.paytm.nativesdk.paymethods.listeners.FetchPayInstrumentsListener;
import net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel;
import net.one97.paytm.nativesdk.util.ShimmerFrameLayout;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001=B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\r\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u0004J\r\u0010\"\u001a\u00020\u0005¢\u0006\u0004\b\"\u0010\u0004J\u0019\u0010%\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R*\u0010.\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00104\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00105R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/InstrumentsBottomsheet;", "Lsd/HicDZW;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/FetchPayInstrumentsListener;", "<init>", "()V", "", "setupUI", "setupComposeBankOffer", "showBankOffersBottomSheet", "", "expansionMethod", "sendBottomSheetExpansionGAEvent", "(Ljava/lang/String;)V", "", "visibility", "updatePayButtonVisibility", "(Z)V", "addInstrumentSheet", "addLoadingInstrumentViewModel", "addInstrumentsSheetFragment", "addBottomSheetBehavior", "startShimmerAnimation", "stopShimmerAnimation", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "greyProceedButtonForDowntime", "enableProceedButtonBackground", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "payMethodResponse", "onResponseReceived", "(Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;)V", "Lnet/one97/paytm/nativesdk/databinding/FragmentInstrumentsBottomsheetBinding;", "mInstrumentsBottomsheetBinding", "Lnet/one97/paytm/nativesdk/databinding/FragmentInstrumentsBottomsheetBinding;", "", "bottomSheetHeight", "I", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "getBottomSheetBehavior", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "setBottomSheetBehavior", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "isDefaultFullscreenCheckoutEnabled", "Z", "Lnet/one97/paytm/nativesdk/util/ShimmerFrameLayout;", "mShimmerLayout", "Lnet/one97/paytm/nativesdk/util/ShimmerFrameLayout;", "isExpansionTracked", "Landroid/view/View$OnLayoutChangeListener;", "bottomLayoutChangeListener", "Landroid/view/View$OnLayoutChangeListener;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InstrumentsBottomsheet extends p562sd.HicDZW implements FetchPayInstrumentsListener {
    private static final String LOG_TAG = "InstrumentsBottomsheet";
    public static final String TAG = "InstrumentsBottomsheet";
    private final View.OnLayoutChangeListener bottomLayoutChangeListener;
    private BottomSheetBehavior<View> bottomSheetBehavior;
    private int bottomSheetHeight;
    private final boolean isDefaultFullscreenCheckoutEnabled;
    private boolean isExpansionTracked;
    private FragmentInstrumentsBottomsheetBinding mInstrumentsBottomsheetBinding;
    private ShimmerFrameLayout mShimmerLayout;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/InstrumentsBottomsheet$Companion;", "", "<init>", "()V", "LOG_TAG", "", "getInstance", "Lnet/one97/paytm/nativesdk/paymethods/views/fragments/InstrumentsBottomsheet;", RkpDetection.RKP_TAG, "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final InstrumentsBottomsheet getInstance() {
            return new InstrumentsBottomsheet();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsBottomsheet$setupComposeBankOffer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C26961 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
        public C26961() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InstrumentsBottomsheet instrumentsBottomsheet) {
            instrumentsBottomsheet.showBankOffersBottomSheet();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
            invoke(sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2018702161, i10, -1, "net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsBottomsheet.setupComposeBankOffer.<anonymous> (InstrumentsBottomsheet.kt:73)");
            }
            sFMiYa.rJCQt16(520276191);
            boolean zANB31q = sFMiYa.aNB31q(InstrumentsBottomsheet.this);
            final InstrumentsBottomsheet instrumentsBottomsheet = InstrumentsBottomsheet.this;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.AXWzg4r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InstrumentsBottomsheet.C26961.invoke$lambda$1$lambda$0(instrumentsBottomsheet);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            BankOfferStripKt.OfferSection((Function0) objSgXstV, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public InstrumentsBottomsheet() {
        boolean z10;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 != 26 && i10 != 27) {
            z10 = GTMLoader.getBoolean(SDKConstants.KEY_GTM_PG_DEFAULT_FULLSCREEN_CHECKOUT, false);
        }
        this.isDefaultFullscreenCheckoutEnabled = z10;
        this.bottomLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.O5Z56VT6
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                InstrumentsBottomsheet.bottomLayoutChangeListener$lambda$0(this.njNibPNp, view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        };
    }

    private final void addBottomSheetBehavior() {
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding = this.mInstrumentsBottomsheetBinding;
        if (fragmentInstrumentsBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
            fragmentInstrumentsBottomsheetBinding = null;
        }
        BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(fragmentInstrumentsBottomsheetBinding.bottomSheet);
        this.bottomSheetBehavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setHideable(false);
        }
        BottomSheetBehavior<View> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setDraggable(true);
        }
        if (this.isDefaultFullscreenCheckoutEnabled) {
            BottomSheetBehavior<View> bottomSheetBehavior2 = this.bottomSheetBehavior;
            if (bottomSheetBehavior2 != null) {
                bottomSheetBehavior2.setState(3);
            }
            BottomSheetBehavior<View> bottomSheetBehavior3 = this.bottomSheetBehavior;
            if (bottomSheetBehavior3 != null) {
                bottomSheetBehavior3.setDraggable(false);
            }
        } else {
            BottomSheetBehavior<View> bottomSheetBehavior4 = this.bottomSheetBehavior;
            if (bottomSheetBehavior4 != null) {
                bottomSheetBehavior4.setState(4);
            }
            BottomSheetBehavior<View> bottomSheetBehavior5 = this.bottomSheetBehavior;
            if (bottomSheetBehavior5 != null) {
                bottomSheetBehavior5.setDraggable(true);
            }
        }
        int i10 = Resources.getSystem().getDisplayMetrics().heightPixels;
        int i11 = (i10 * 3) / 5;
        this.bottomSheetHeight = i11;
        BottomSheetBehavior<View> bottomSheetBehavior6 = this.bottomSheetBehavior;
        if (bottomSheetBehavior6 != null) {
            bottomSheetBehavior6.setPeekHeight(i11);
        }
        BottomSheetBehavior<View> bottomSheetBehavior7 = this.bottomSheetBehavior;
        if (bottomSheetBehavior7 != null) {
            bottomSheetBehavior7.setMaxHeight(i10);
        }
        BottomSheetBehavior<View> bottomSheetBehavior8 = this.bottomSheetBehavior;
        if (bottomSheetBehavior8 != null) {
            bottomSheetBehavior8.addBottomSheetCallback(new BottomSheetBehavior.W7Cnq5() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsBottomsheet.addBottomSheetBehavior.1
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
                public void onSlide(View bottomSheet, float slideOffset) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
                public void onStateChanged(View bottomSheet, int newState) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (newState != 3) {
                        if (newState != 4) {
                            return;
                        }
                        BottomSheetBehavior<View> bottomSheetBehavior9 = InstrumentsBottomsheet.this.getBottomSheetBehavior();
                        if (bottomSheetBehavior9 != null) {
                            bottomSheetBehavior9.setDraggable(true);
                        }
                        InstrumentsBottomsheet.this.isExpansionTracked = false;
                        return;
                    }
                    BottomSheetBehavior<View> bottomSheetBehavior10 = InstrumentsBottomsheet.this.getBottomSheetBehavior();
                    if (bottomSheetBehavior10 != null) {
                        bottomSheetBehavior10.setDraggable(false);
                    }
                    if (InstrumentsBottomsheet.this.isExpansionTracked) {
                        return;
                    }
                    InstrumentsBottomsheet.this.sendBottomSheetExpansionGAEvent("Dragged");
                    InstrumentsBottomsheet.this.isExpansionTracked = true;
                }
            });
        }
    }

    private final void addInstrumentSheet() {
        if (!MerchantBL.getMerchantInstance().isTransparentAppInvoke() || !DirectPaymentBL.getInstance().isFetchPayCallRequired()) {
            addInstrumentsSheetFragment();
        } else {
            startShimmerAnimation();
            addLoadingInstrumentViewModel();
        }
    }

    private final void addInstrumentsSheetFragment() {
        FragmentManager supportFragmentManager;
        androidx.fragment.app.UvR31Td uvR31TdRtsRj;
        androidx.fragment.app.UvR31Td uvR31TdELbhX59K;
        androidx.fragment.app.UvR31Td uvR31TdYxejkub;
        androidx.fragment.app.UvR31Td uvR31TdWtGiK9b;
        InstrumentsSheet instrumentsSheet = new InstrumentsSheet();
        instrumentsSheet.setOverlayPayButtonListener(new PGOverlay.InstrumentsSheetCallback() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsBottomsheet.addInstrumentsSheetFragment.1
            @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.InstrumentsSheetCallback
            public void showOffers() {
                InstrumentsBottomsheet.this.setupComposeBankOffer();
            }

            @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.InstrumentsSheetCallback
            public void toggleProceedButtonOnView(boolean visibility) {
                InstrumentsBottomsheet.this.updatePayButtonVisibility(visibility);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.InstrumentsSheetCallback
            public void updateScreenSize(boolean fullScreen) {
                if (fullScreen) {
                    BottomSheetBehavior<View> bottomSheetBehavior = InstrumentsBottomsheet.this.getBottomSheetBehavior();
                    if (bottomSheetBehavior != null) {
                        bottomSheetBehavior.setState(3);
                    }
                    BottomSheetBehavior<View> bottomSheetBehavior2 = InstrumentsBottomsheet.this.getBottomSheetBehavior();
                    if (bottomSheetBehavior2 != null) {
                        bottomSheetBehavior2.setDraggable(false);
                    }
                    InstrumentsBottomsheet.this.sendBottomSheetExpansionGAEvent("Merchant Config");
                }
            }
        });
        try {
            FragmentActivity activity = getActivity();
            if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (uvR31TdRtsRj = supportFragmentManager.rtsRj()) == null || (uvR31TdELbhX59K = uvR31TdRtsRj.eLbhX59K(R.id.bottom_sheet, instrumentsSheet, InstrumentsSheet.TAG)) == null || (uvR31TdYxejkub = uvR31TdELbhX59K.yxejkub()) == null || (uvR31TdWtGiK9b = uvR31TdYxejkub.wtGiK9b(instrumentsSheet)) == null) {
                return;
            }
            uvR31TdWtGiK9b.qLLw0g();
        } catch (Exception e10) {
            LogUtility.printStackTrace("InstrumentsBottomsheet", e10);
        }
    }

    private final void addLoadingInstrumentViewModel() {
        new LoadingInstrumentSheetViewModel(getActivity(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bottomLayoutChangeListener$lambda$0(InstrumentsBottomsheet instrumentsBottomsheet, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding = instrumentsBottomsheet.mInstrumentsBottomsheetBinding;
        if (fragmentInstrumentsBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
            fragmentInstrumentsBottomsheetBinding = null;
        }
        directPaymentBL.setProceedButtonTopY((int) fragmentInstrumentsBottomsheetBinding.bottomll.getY());
    }

    @JvmStatic
    public static final InstrumentsBottomsheet getInstance() {
        return INSTANCE.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendBottomSheetExpansionGAEvent(String expansionMethod) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "full_page_expansion", expansionMethod, "", "", "", "", MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupComposeBankOffer() {
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding = this.mInstrumentsBottomsheetBinding;
        if (fragmentInstrumentsBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
            fragmentInstrumentsBottomsheetBinding = null;
        }
        fragmentInstrumentsBottomsheetBinding.clBankOffers.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(2018702161, true, new C26961()));
    }

    private final void setupUI() {
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding = this.mInstrumentsBottomsheetBinding;
        if (fragmentInstrumentsBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
            fragmentInstrumentsBottomsheetBinding = null;
        }
        InstrumentProceedButton instrumentProceedButton = fragmentInstrumentsBottomsheetBinding.ProceedPayButton;
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        instrumentProceedButton.registerProceedButtonLifecycle((androidx.lifecycle.RkdvoZ) context);
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding2 = this.mInstrumentsBottomsheetBinding;
        if (fragmentInstrumentsBottomsheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
            fragmentInstrumentsBottomsheetBinding2 = null;
        }
        View view = fragmentInstrumentsBottomsheetBinding2.layoutInstrumentsShimmer;
        this.mShimmerLayout = view instanceof ShimmerFrameLayout ? (ShimmerFrameLayout) view : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBankOffersBottomSheet() {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_STRIP_CLICKED, ""));
        new BankOffersBottomSheet().show(getChildFragmentManager(), "BankOffersSheet");
    }

    private final void startShimmerAnimation() {
        ShimmerFrameLayout shimmerFrameLayout = this.mShimmerLayout;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.setVisibility(0);
            ExtensionsKt.startAnimation(shimmerFrameLayout);
        }
        BottomSheetBehavior<View> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setDraggable(false);
        }
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding = this.mInstrumentsBottomsheetBinding;
        if (fragmentInstrumentsBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
            fragmentInstrumentsBottomsheetBinding = null;
        }
        fragmentInstrumentsBottomsheetBinding.bottomSheet.setBackgroundTintList(null);
    }

    private final void stopShimmerAnimation() {
        BottomSheetBehavior<View> bottomSheetBehavior;
        ShimmerFrameLayout shimmerFrameLayout = this.mShimmerLayout;
        if (shimmerFrameLayout != null) {
            ExtensionsKt.stopAnimation(shimmerFrameLayout);
            shimmerFrameLayout.setVisibility(8);
        }
        if (this.isDefaultFullscreenCheckoutEnabled || (bottomSheetBehavior = this.bottomSheetBehavior) == null) {
            return;
        }
        bottomSheetBehavior.setDraggable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePayButtonVisibility(boolean visibility) {
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding = null;
        if (visibility) {
            FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding2 = this.mInstrumentsBottomsheetBinding;
            if (fragmentInstrumentsBottomsheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
                fragmentInstrumentsBottomsheetBinding2 = null;
            }
            fragmentInstrumentsBottomsheetBinding2.clBankOffers.setVisibility(0);
            FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding3 = this.mInstrumentsBottomsheetBinding;
            if (fragmentInstrumentsBottomsheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
            } else {
                fragmentInstrumentsBottomsheetBinding = fragmentInstrumentsBottomsheetBinding3;
            }
            fragmentInstrumentsBottomsheetBinding.ProceedPayButton.setVisibility(0);
            return;
        }
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding4 = this.mInstrumentsBottomsheetBinding;
        if (fragmentInstrumentsBottomsheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
            fragmentInstrumentsBottomsheetBinding4 = null;
        }
        fragmentInstrumentsBottomsheetBinding4.clBankOffers.setVisibility(8);
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding5 = this.mInstrumentsBottomsheetBinding;
        if (fragmentInstrumentsBottomsheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
        } else {
            fragmentInstrumentsBottomsheetBinding = fragmentInstrumentsBottomsheetBinding5;
        }
        fragmentInstrumentsBottomsheetBinding.ProceedPayButton.setVisibility(8);
    }

    public final void enableProceedButtonBackground() {
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding = this.mInstrumentsBottomsheetBinding;
        if (fragmentInstrumentsBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
            fragmentInstrumentsBottomsheetBinding = null;
        }
        fragmentInstrumentsBottomsheetBinding.ProceedPayButton.enableProceedButtonBackground();
    }

    public final BottomSheetBehavior<View> getBottomSheetBehavior() {
        return this.bottomSheetBehavior;
    }

    public final void greyProceedButtonForDowntime() {
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding = this.mInstrumentsBottomsheetBinding;
        if (fragmentInstrumentsBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
            fragmentInstrumentsBottomsheetBinding = null;
        }
        fragmentInstrumentsBottomsheetBinding.ProceedPayButton.greyProceedButtonBackground();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mInstrumentsBottomsheetBinding = (FragmentInstrumentsBottomsheetBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.fragment_instruments_bottomsheet, container, false);
        setupUI();
        addBottomSheetBehavior();
        addInstrumentSheet();
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding = this.mInstrumentsBottomsheetBinding;
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding2 = null;
        if (fragmentInstrumentsBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
            fragmentInstrumentsBottomsheetBinding = null;
        }
        fragmentInstrumentsBottomsheetBinding.bottomll.addOnLayoutChangeListener(this.bottomLayoutChangeListener);
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding3 = this.mInstrumentsBottomsheetBinding;
        if (fragmentInstrumentsBottomsheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
        } else {
            fragmentInstrumentsBottomsheetBinding2 = fragmentInstrumentsBottomsheetBinding3;
        }
        View root = fragmentInstrumentsBottomsheetBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        FragmentInstrumentsBottomsheetBinding fragmentInstrumentsBottomsheetBinding = this.mInstrumentsBottomsheetBinding;
        if (fragmentInstrumentsBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsBottomsheetBinding");
            fragmentInstrumentsBottomsheetBinding = null;
        }
        fragmentInstrumentsBottomsheetBinding.bottomll.removeOnLayoutChangeListener(this.bottomLayoutChangeListener);
        super.onDestroyView();
    }

    @Override // net.one97.paytm.nativesdk.paymethods.listeners.FetchPayInstrumentsListener
    public void onResponseReceived(CJPayMethodResponse payMethodResponse) {
        if (payMethodResponse != null && payMethodResponse.getBody() != null && payMethodResponse.getBody().getResultInfo() != null && payMethodResponse.getBody().getResultInfo().getResultStatus() != null && !StringsKt.equals(payMethodResponse.getBody().getResultInfo().getResultStatus(), "F", true) && payMethodResponse.getBody().getMerchantPayOption() != null && payMethodResponse.getBody().getMerchantPayOption().getPaymentModes() != null && payMethodResponse.getBody().getMerchantPayOption().getPaymentModes().size() > 0) {
            DirectPaymentBL.getInstance().setResponse(payMethodResponse);
            stopShimmerAnimation();
            addInstrumentsSheetFragment();
            return;
        }
        Intent intent = new Intent("kill");
        intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
        Context context = getContext();
        if (context != null) {
            aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).zDWsfFRp(intent);
        }
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onTransactionCancel("Failed to initiate Paytm SDK. Please check transaction JSON.");
        }
    }

    public final void setBottomSheetBehavior(BottomSheetBehavior<View> bottomSheetBehavior) {
        this.bottomSheetBehavior = bottomSheetBehavior;
    }
}
