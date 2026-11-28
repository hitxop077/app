package net.one97.paytm.nativesdk.paymethods.views.fragments;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.math.BigDecimal;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.compose.BankOfferStripKt;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.PGOverlayPromoFlow;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.BankOffersBottomSheet;
import net.one97.paytm.nativesdk.common.view.fragment.PGOverlayDealsBankOfferListFragment;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.databinding.FragmentPGOverlayBinding;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.paymethods.listeners.FetchMerchantConfigListener;
import net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 E2\u00020\u0001:\u0003EFGB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J+\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u0003J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010\u0003J\r\u0010*\u001a\u00020\u0004¢\u0006\u0004\b*\u0010\u0003R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R*\u00108\u001a\n\u0012\u0004\u0012\u00020%\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0014\u0010>\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010?R\u0016\u0010A\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006H"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/PGOverlay;", "Lsd/HicDZW;", "<init>", "()V", "", "setupUI", "Lnet/one97/paytm/nativesdk/paymethods/views/fragments/DigitCounter;", "counter", "", "finalAmountWithDecimal", "startAnimation", "(Lnet/one97/paytm/nativesdk/paymethods/views/fragments/DigitCounter;D)V", "(Lnet/one97/paytm/nativesdk/paymethods/views/fragments/DigitCounter;)V", "Lnet/one97/paytm/nativesdk/paymethods/viewmodel/LoadingInstrumentSheetViewModel;", "getLoadingInstrumentSheetViewModel", "()Lnet/one97/paytm/nativesdk/paymethods/viewmodel/LoadingInstrumentSheetViewModel;", "addInstrumentSheet", "", "visibility", "updatePayButtonVisibility", "(Z)V", "addPGOverlayBankOfferListSheet", "setActivityToFullScreen", "addBottomSheetBehavior", "expandBottomSheet", "collapseBottomSheet", "", "getNavigationBarHeight", "()I", "setupComposeBankOffer", "showBankOffersBottomSheet", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "greyProceedButtonForDowntime", "enableProceedButtonBackground", "Lnet/one97/paytm/nativesdk/databinding/FragmentPGOverlayBinding;", "mPGOverlayBinding", "Lnet/one97/paytm/nativesdk/databinding/FragmentPGOverlayBinding;", "mLoadingInstrumentSheetViewModel", "Lnet/one97/paytm/nativesdk/paymethods/viewmodel/LoadingInstrumentSheetViewModel;", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "Lcom/airbnb/lottie/LottieAnimationView;", "promoOfferAmount", "Ljava/lang/Double;", "bottomSheetHeight", "I", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "getBottomSheetBehavior", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "setBottomSheetBehavior", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "isShowPayOnOverlay", "Z", "isMLPAnimationComplete", "isInstrumentSheetAdded", "Landroid/view/View$OnLayoutChangeListener;", "bottomLayoutChangeListener", "Landroid/view/View$OnLayoutChangeListener;", "Companion", "PGOverlayCallback", "InstrumentsSheetCallback", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PGOverlay extends p562sd.HicDZW {
    private static final String LOG_TAG = "PGOverlay";
    public static final String TAG = "SlidingPGFragment";
    private BottomSheetBehavior<View> bottomSheetBehavior;
    private int bottomSheetHeight;
    private boolean isInstrumentSheetAdded;
    private boolean isMLPAnimationComplete;
    private LottieAnimationView lottieAnimationView;
    private LoadingInstrumentSheetViewModel mLoadingInstrumentSheetViewModel;
    private FragmentPGOverlayBinding mPGOverlayBinding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private Double promoOfferAmount = Double.valueOf(0.0d);
    private final boolean isShowPayOnOverlay = GTMLoader.getBoolean(SDKConstants.PG_KEY_SHOW_PAY_BUTTON_OVERLAY, false);
    private final View.OnLayoutChangeListener bottomLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.UvR31Td
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            PGOverlay.bottomLayoutChangeListener$lambda$0(this.njNibPNp, view, i10, i11, i12, i13, i14, i15, i16, i17);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/PGOverlay$Companion;", "", "<init>", "()V", "LOG_TAG", "", "getInstance", "Lnet/one97/paytm/nativesdk/paymethods/views/fragments/PGOverlay;", RkpDetection.RKP_TAG, "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final PGOverlay getInstance() {
            return new PGOverlay();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/PGOverlay$InstrumentsSheetCallback;", "", "toggleProceedButtonOnView", "", "visibility", "", "showOffers", "updateScreenSize", "fullScreen", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface InstrumentsSheetCallback {
        static /* synthetic */ void updateScreenSize$default(InstrumentsSheetCallback instrumentsSheetCallback, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateScreenSize");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            instrumentsSheetCallback.updateScreenSize(z10);
        }

        void showOffers();

        void toggleProceedButtonOnView(boolean visibility);

        void updateScreenSize(boolean fullScreen);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/PGOverlay$PGOverlayCallback;", "", "onAmountChange", "", "finalAmount", "", "discount", "onExpandBottomSheet", "onCollapseBottomSheet", "addPGOverlayDealsOfferListSheet", "onDismissPGOverlayDealsOfferListSheet", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PGOverlayCallback {
        void addPGOverlayDealsOfferListSheet();

        void onAmountChange(double finalAmount, double discount);

        void onCollapseBottomSheet();

        void onDismissPGOverlayDealsOfferListSheet();

        void onExpandBottomSheet();
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay$setupComposeBankOffer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C27011 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
        public C27011() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(PGOverlay pGOverlay) {
            pGOverlay.showBankOffersBottomSheet();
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1430792935, i10, -1, "net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.setupComposeBankOffer.<anonymous> (PGOverlay.kt:357)");
            }
            sFMiYa.rJCQt16(1667278840);
            boolean zANB31q = sFMiYa.aNB31q(PGOverlay.this);
            final PGOverlay pGOverlay = PGOverlay.this;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.YcaGN
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PGOverlay.C27011.invoke$lambda$1$lambda$0(pGOverlay);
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

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay$startAnimation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay$startAnimation$1", f = "PGOverlay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27021 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ DigitCounter $counter;
        final /* synthetic */ int $finalAmount;
        final /* synthetic */ double $finalAmountWithDecimal;
        final /* synthetic */ Ref.BooleanRef $useDot;
        int label;
        final /* synthetic */ PGOverlay this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27021(DigitCounter digitCounter, int i10, Ref.BooleanRef booleanRef, PGOverlay pGOverlay, double d10, Continuation<? super C27021> continuation) {
            super(2, continuation);
            this.$counter = digitCounter;
            this.$finalAmount = i10;
            this.$useDot = booleanRef;
            this.this$0 = pGOverlay;
            this.$finalAmountWithDecimal = d10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27021(this.$counter, this.$finalAmount, this.$useDot, this.this$0, this.$finalAmountWithDecimal, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$counter.set(this.$finalAmount, 0, true, this.$useDot.element);
            LottieAnimationView lottieAnimationView = this.this$0.lottieAnimationView;
            if (lottieAnimationView != null) {
                ExtensionsKt.startAnimationForMLP(lottieAnimationView);
            }
            LottieAnimationView lottieAnimationView2 = this.this$0.lottieAnimationView;
            if (lottieAnimationView2 != null) {
                final PGOverlay pGOverlay = this.this$0;
                lottieAnimationView2.addAnimatorListener(new Animator.AnimatorListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.startAnimation.1.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        pGOverlay.isMLPAnimationComplete = true;
                        if (pGOverlay.isInstrumentSheetAdded) {
                            pGOverlay.addInstrumentSheet();
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }
                });
            }
            this.$counter.setText(AmountFormatUtils.priceWithDecimal(String.valueOf(this.$finalAmountWithDecimal)));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27021) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void addBottomSheetBehavior() {
        Resources resources;
        FragmentPGOverlayBinding fragmentPGOverlayBinding = this.mPGOverlayBinding;
        Integer numValueOf = null;
        if (fragmentPGOverlayBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding = null;
        }
        BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(fragmentPGOverlayBinding.bottomSheet);
        this.bottomSheetBehavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setHideable(false);
        }
        BottomSheetBehavior<View> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setDraggable(true);
        }
        BottomSheetBehavior<View> bottomSheetBehavior2 = this.bottomSheetBehavior;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.setState(4);
        }
        int iLeZeY = p497q7.Lx1jI.leZeY(getActivity());
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            numValueOf = Integer.valueOf((int) resources.getDimension(R.dimen.dimen_200dp));
        }
        Intrinsics.checkNotNull(numValueOf);
        int iIntValue = (iLeZeY - numValueOf.intValue()) - getNavigationBarHeight();
        this.bottomSheetHeight = iIntValue;
        BottomSheetBehavior<View> bottomSheetBehavior3 = this.bottomSheetBehavior;
        if (bottomSheetBehavior3 != null) {
            bottomSheetBehavior3.setPeekHeight(iIntValue);
        }
        BottomSheetBehavior<View> bottomSheetBehavior4 = this.bottomSheetBehavior;
        if (bottomSheetBehavior4 != null) {
            bottomSheetBehavior4.addBottomSheetCallback(new BottomSheetBehavior.W7Cnq5() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.addBottomSheetBehavior.1
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
                public void onSlide(View bottomSheet, float slideOffset) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
                public void onStateChanged(View bottomSheet, int newState) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    FragmentPGOverlayBinding fragmentPGOverlayBinding2 = null;
                    if (newState == 3) {
                        FragmentPGOverlayBinding fragmentPGOverlayBinding3 = PGOverlay.this.mPGOverlayBinding;
                        if (fragmentPGOverlayBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                        } else {
                            fragmentPGOverlayBinding2 = fragmentPGOverlayBinding3;
                        }
                        fragmentPGOverlayBinding2.llFinalAmount.setVisibility(4);
                        return;
                    }
                    FragmentPGOverlayBinding fragmentPGOverlayBinding4 = PGOverlay.this.mPGOverlayBinding;
                    if (fragmentPGOverlayBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                    } else {
                        fragmentPGOverlayBinding2 = fragmentPGOverlayBinding4;
                    }
                    fragmentPGOverlayBinding2.llFinalAmount.setVisibility(0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addInstrumentSheet() {
        FragmentManager supportFragmentManager;
        androidx.fragment.app.UvR31Td uvR31TdRtsRj;
        androidx.fragment.app.UvR31Td uvR31TdELbhX59K;
        androidx.fragment.app.UvR31Td uvR31TdYxejkub;
        androidx.fragment.app.UvR31Td uvR31TdWtGiK9b;
        InstrumentsSheet instrumentsSheet = new InstrumentsSheet();
        instrumentsSheet.setOverlayPayButtonListener(new InstrumentsSheetCallback() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.addInstrumentSheet.1
            @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.InstrumentsSheetCallback
            public void showOffers() {
                PGOverlay.this.setupComposeBankOffer();
            }

            @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.InstrumentsSheetCallback
            public void toggleProceedButtonOnView(boolean visibility) {
                PGOverlay.this.updatePayButtonVisibility(visibility);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.InstrumentsSheetCallback
            public void updateScreenSize(boolean fullScreen) {
            }
        });
        FragmentPGOverlayBinding fragmentPGOverlayBinding = null;
        try {
            FragmentActivity activity = getActivity();
            if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (uvR31TdRtsRj = supportFragmentManager.rtsRj()) != null && (uvR31TdELbhX59K = uvR31TdRtsRj.eLbhX59K(R.id.fragment_container_cashier, instrumentsSheet, InstrumentsSheet.TAG)) != null && (uvR31TdYxejkub = uvR31TdELbhX59K.yxejkub()) != null && (uvR31TdWtGiK9b = uvR31TdYxejkub.wtGiK9b(instrumentsSheet)) != null) {
                uvR31TdWtGiK9b.qLLw0g();
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(LOG_TAG, e10);
        } finally {
            FragmentPGOverlayBinding fragmentPGOverlayBinding2 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            } else {
                fragmentPGOverlayBinding = fragmentPGOverlayBinding2;
            }
            ViewKeyboardUtils.stopAnimation(fragmentPGOverlayBinding.lavLoader);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPGOverlayBankOfferListSheet() {
        FragmentManager supportFragmentManager;
        androidx.fragment.app.UvR31Td uvR31TdRtsRj;
        androidx.fragment.app.UvR31Td uvR31TdELbhX59K;
        androidx.fragment.app.UvR31Td uvR31TdOZ7qYn;
        androidx.fragment.app.UvR31Td uvR31TdWtGiK9b;
        final PGOverlayDealsBankOfferListFragment companion = PGOverlayDealsBankOfferListFragment.INSTANCE.getInstance();
        FragmentPGOverlayBinding fragmentPGOverlayBinding = this.mPGOverlayBinding;
        FragmentPGOverlayBinding fragmentPGOverlayBinding2 = null;
        if (fragmentPGOverlayBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding = null;
        }
        fragmentPGOverlayBinding.btnProceedOfferList.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.QChIE25g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                companion.onBackPressed();
            }
        });
        try {
            FragmentActivity activity = getActivity();
            if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (uvR31TdRtsRj = supportFragmentManager.rtsRj()) != null && (uvR31TdELbhX59K = uvR31TdRtsRj.eLbhX59K(R.id.fragment_container_cashier, companion, PGOverlayDealsBankOfferListFragment.TAG)) != null && (uvR31TdOZ7qYn = uvR31TdELbhX59K.oZ7qYn(PGOverlayDealsBankOfferListFragment.TAG)) != null && (uvR31TdWtGiK9b = uvR31TdOZ7qYn.wtGiK9b(companion)) != null) {
                uvR31TdWtGiK9b.qLLw0g();
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(LOG_TAG, e10);
        }
        FragmentPGOverlayBinding fragmentPGOverlayBinding3 = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding3 = null;
        }
        fragmentPGOverlayBinding3.btnProceedOfferList.setVisibility(0);
        updatePayButtonVisibility(false);
        if (DirectPaymentBL.getInstance().getPgDealsOverlayFlowOfferSelected() != null) {
            FragmentPGOverlayBinding fragmentPGOverlayBinding4 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            } else {
                fragmentPGOverlayBinding2 = fragmentPGOverlayBinding4;
            }
            fragmentPGOverlayBinding2.btnProceedOfferList.setText(getString(R.string.proceed));
            return;
        }
        FragmentPGOverlayBinding fragmentPGOverlayBinding5 = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
        } else {
            fragmentPGOverlayBinding2 = fragmentPGOverlayBinding5;
        }
        fragmentPGOverlayBinding2.btnProceedOfferList.setText(getString(R.string.pg_proceed_without_bank_offer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bottomLayoutChangeListener$lambda$0(PGOverlay pGOverlay, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        FragmentPGOverlayBinding fragmentPGOverlayBinding = pGOverlay.mPGOverlayBinding;
        if (fragmentPGOverlayBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding = null;
        }
        directPaymentBL.setProceedButtonTopY(fragmentPGOverlayBinding.bottomll.getTop());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void collapseBottomSheet() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void expandBottomSheet() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
    }

    @JvmStatic
    public static final PGOverlay getInstance() {
        return INSTANCE.getInstance();
    }

    private final LoadingInstrumentSheetViewModel getLoadingInstrumentSheetViewModel() {
        return new LoadingInstrumentSheetViewModel(getActivity(), new FetchMerchantConfigListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.getLoadingInstrumentSheetViewModel.1
            @Override // net.one97.paytm.nativesdk.paymethods.listeners.FetchMerchantConfigListener
            public void onResponseReceived() {
                BottomSheetBehavior<View> bottomSheetBehavior;
                if (PGOverlay.this.isShowPayOnOverlay && (bottomSheetBehavior = PGOverlay.this.getBottomSheetBehavior()) != null) {
                    int i10 = PGOverlay.this.bottomSheetHeight;
                    FragmentPGOverlayBinding fragmentPGOverlayBinding = PGOverlay.this.mPGOverlayBinding;
                    if (fragmentPGOverlayBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                        fragmentPGOverlayBinding = null;
                    }
                    bottomSheetBehavior.setPeekHeight(i10 - fragmentPGOverlayBinding.bottomll.getHeight());
                }
                PGOverlay.this.isInstrumentSheetAdded = true;
                if (PGOverlay.this.isMLPAnimationComplete) {
                    PGOverlay.this.addInstrumentSheet();
                }
            }
        });
    }

    private final int getNavigationBarHeight() {
        try {
            FragmentActivity activity = getActivity();
            Resources resources = activity != null ? activity.getResources() : null;
            Integer numValueOf = resources != null ? Integer.valueOf(resources.getIdentifier("navigation_bar_height", "dimen", "android")) : null;
            if (numValueOf != null && numValueOf.intValue() > 0) {
                return resources.getDimensionPixelSize(numValueOf.intValue());
            }
        } catch (Exception unused) {
        }
        return (int) getResources().getDimension(R.dimen.dimen_48dp);
    }

    private final void setActivityToFullScreen() {
        Window window;
        Window window2;
        View decorView;
        Window window3;
        FragmentActivity activity = getActivity();
        if (activity != null && (window3 = activity.getWindow()) != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            window3.setStatusBarColor(SafeColors.color(contextRequireContext, Kc.AAnYcst.backgroundPrimaryStrong, R.color.pg_background_primary_strong));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (window2 = activity2.getWindow()) != null && (decorView = window2.getDecorView()) != null) {
            decorView.setSystemUiVisibility(0);
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 == null || (window = activity3.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupComposeBankOffer() {
        FragmentPGOverlayBinding fragmentPGOverlayBinding = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding = null;
        }
        fragmentPGOverlayBinding.clBankOffers.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1430792935, true, new C27011()));
    }

    private final void setupUI() {
        FragmentPGOverlayBinding fragmentPGOverlayBinding = null;
        if (this.isShowPayOnOverlay) {
            FragmentPGOverlayBinding fragmentPGOverlayBinding2 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                fragmentPGOverlayBinding2 = null;
            }
            InstrumentProceedButton instrumentProceedButton = fragmentPGOverlayBinding2.ProceedPayButton;
            Object context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            instrumentProceedButton.registerProceedButtonLifecycle((androidx.lifecycle.RkdvoZ) context);
        } else {
            updatePayButtonVisibility(false);
        }
        FragmentPGOverlayBinding fragmentPGOverlayBinding3 = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding3 = null;
        }
        ViewKeyboardUtils.startAnimation(fragmentPGOverlayBinding3.lavLoader);
        if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getMerchantLogoUrl())) {
            FragmentPGOverlayBinding fragmentPGOverlayBinding4 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                fragmentPGOverlayBinding4 = null;
            }
            fragmentPGOverlayBinding4.ivMerchantLogo.setVisibility(8);
        } else {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(activity), MerchantBL.getMerchantInstance().getMerchantLogoUrl(), null, 2, null);
                FragmentPGOverlayBinding fragmentPGOverlayBinding5 = this.mPGOverlayBinding;
                if (fragmentPGOverlayBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                    fragmentPGOverlayBinding5 = null;
                }
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, fragmentPGOverlayBinding5.ivMerchantLogo, null, 2, null);
            }
        }
        FragmentPGOverlayBinding fragmentPGOverlayBinding6 = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding6 = null;
        }
        this.lottieAnimationView = fragmentPGOverlayBinding6.ltvLoading;
        FragmentPGOverlayBinding fragmentPGOverlayBinding7 = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding7 = null;
        }
        TextView textView = fragmentPGOverlayBinding7.tvEditAmount;
        Context context2 = getContext();
        textView.setText(context2 != null ? context2.getString(R.string.pg_edit_amount) : null);
        FragmentPGOverlayBinding fragmentPGOverlayBinding8 = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding8 = null;
        }
        fragmentPGOverlayBinding8.tvMerchantName.setText(ExtensionsKt.getSafeString(DirectPaymentBL.getInstance().getUltimateBenificiaryName(), MerchantBL.getMerchantInstance().getMerchantName()));
        FragmentPGOverlayBinding fragmentPGOverlayBinding9 = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding9 = null;
        }
        DigitCounter tvFinalAmount = fragmentPGOverlayBinding9.tvFinalAmount;
        Intrinsics.checkNotNullExpressionValue(tvFinalAmount, "tvFinalAmount");
        if (MerchantBL.getMerchantInstance().getPgOverlayPromoFlow() != null) {
            DirectPaymentBL.getInstance().setPGOverlayCallback(new PGOverlayCallback() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.setupUI.2
                @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.PGOverlayCallback
                public void addPGOverlayDealsOfferListSheet() {
                    PGOverlay.this.addPGOverlayBankOfferListSheet();
                }

                @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.PGOverlayCallback
                public void onAmountChange(double finalAmount, double discount) {
                    FragmentPGOverlayBinding fragmentPGOverlayBinding10 = PGOverlay.this.mPGOverlayBinding;
                    FragmentPGOverlayBinding fragmentPGOverlayBinding11 = null;
                    if (fragmentPGOverlayBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                        fragmentPGOverlayBinding10 = null;
                    }
                    fragmentPGOverlayBinding10.tvFinalAmount.setText(AmountFormatUtils.priceWithDecimal(finalAmount));
                    if (PGOverlay.this.promoOfferAmount != null) {
                        Double d10 = PGOverlay.this.promoOfferAmount;
                        Intrinsics.checkNotNull(d10);
                        discount += d10.doubleValue();
                    }
                    FragmentPGOverlayBinding fragmentPGOverlayBinding12 = PGOverlay.this.mPGOverlayBinding;
                    if (fragmentPGOverlayBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                        fragmentPGOverlayBinding12 = null;
                    }
                    TextView textView2 = fragmentPGOverlayBinding12.tvStorecashRedeemText;
                    Context context3 = PGOverlay.this.getContext();
                    textView2.setText(context3 != null ? context3.getString(R.string.pg_deals_saving_text, AmountFormatUtils.priceWithDecimal(discount)) : null);
                    FragmentPGOverlayBinding fragmentPGOverlayBinding13 = PGOverlay.this.mPGOverlayBinding;
                    if (fragmentPGOverlayBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                    } else {
                        fragmentPGOverlayBinding11 = fragmentPGOverlayBinding13;
                    }
                    fragmentPGOverlayBinding11.rlOfferStrip.setVisibility(discount == 0.0d ? 8 : 0);
                }

                @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.PGOverlayCallback
                public void onCollapseBottomSheet() {
                    PGOverlay.this.collapseBottomSheet();
                }

                @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.PGOverlayCallback
                public void onDismissPGOverlayDealsOfferListSheet() {
                    FragmentPGOverlayBinding fragmentPGOverlayBinding10 = PGOverlay.this.mPGOverlayBinding;
                    if (fragmentPGOverlayBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                        fragmentPGOverlayBinding10 = null;
                    }
                    fragmentPGOverlayBinding10.btnProceedOfferList.setVisibility(8);
                    PGOverlay.this.updatePayButtonVisibility(true);
                }

                @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay.PGOverlayCallback
                public void onExpandBottomSheet() {
                    PGOverlay.this.expandBottomSheet();
                }
            });
            PGOverlayPromoFlow pgOverlayPromoFlow = MerchantBL.getMerchantInstance().getPgOverlayPromoFlow();
            FragmentPGOverlayBinding fragmentPGOverlayBinding10 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                fragmentPGOverlayBinding10 = null;
            }
            TextView textView2 = fragmentPGOverlayBinding10.tvInitialAmount;
            Context context3 = getContext();
            textView2.setText(context3 != null ? context3.getString(R.string.pg_amount, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getAmount())) : null);
            if (pgOverlayPromoFlow.getOfferDisplayText() == null || pgOverlayPromoFlow.getOfferAmount() == null || pgOverlayPromoFlow.getOfferAmount().doubleValue() <= 0.0d) {
                FragmentPGOverlayBinding fragmentPGOverlayBinding11 = this.mPGOverlayBinding;
                if (fragmentPGOverlayBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                    fragmentPGOverlayBinding11 = null;
                }
                fragmentPGOverlayBinding11.rlOfferStrip.setVisibility(8);
            } else {
                this.promoOfferAmount = pgOverlayPromoFlow.getOfferAmount();
                FragmentPGOverlayBinding fragmentPGOverlayBinding12 = this.mPGOverlayBinding;
                if (fragmentPGOverlayBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                    fragmentPGOverlayBinding12 = null;
                }
                TextView textView3 = fragmentPGOverlayBinding12.tvStorecashRedeemText;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String offerDisplayText = pgOverlayPromoFlow.getOfferDisplayText();
                if (offerDisplayText == null) {
                    offerDisplayText = "";
                }
                String str = String.format(offerDisplayText, Arrays.copyOf(new Object[]{pgOverlayPromoFlow.getOfferAmount()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView3.setText(str);
                FragmentPGOverlayBinding fragmentPGOverlayBinding13 = this.mPGOverlayBinding;
                if (fragmentPGOverlayBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                    fragmentPGOverlayBinding13 = null;
                }
                fragmentPGOverlayBinding13.rlOfferStrip.setVisibility(0);
            }
            if (pgOverlayPromoFlow.getStrikeThroughDisplayAmount() != null) {
                FragmentPGOverlayBinding fragmentPGOverlayBinding14 = this.mPGOverlayBinding;
                if (fragmentPGOverlayBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                    fragmentPGOverlayBinding14 = null;
                }
                fragmentPGOverlayBinding14.tvInitialAmount.setVisibility(0);
                FragmentPGOverlayBinding fragmentPGOverlayBinding15 = this.mPGOverlayBinding;
                if (fragmentPGOverlayBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                    fragmentPGOverlayBinding15 = null;
                }
                fragmentPGOverlayBinding15.ivStrikeLine.setVisibility(0);
                FragmentPGOverlayBinding fragmentPGOverlayBinding16 = this.mPGOverlayBinding;
                if (fragmentPGOverlayBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                    fragmentPGOverlayBinding16 = null;
                }
                TextView textView4 = fragmentPGOverlayBinding16.tvInitialAmount;
                Context context4 = getContext();
                textView4.setText(context4 != null ? context4.getString(R.string.pg_amount, AmountFormatUtils.priceWithDecimal(pgOverlayPromoFlow.getStrikeThroughDisplayAmount().doubleValue())) : null);
            } else {
                FragmentPGOverlayBinding fragmentPGOverlayBinding17 = this.mPGOverlayBinding;
                if (fragmentPGOverlayBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                    fragmentPGOverlayBinding17 = null;
                }
                fragmentPGOverlayBinding17.tvInitialAmount.setVisibility(8);
                FragmentPGOverlayBinding fragmentPGOverlayBinding18 = this.mPGOverlayBinding;
                if (fragmentPGOverlayBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                    fragmentPGOverlayBinding18 = null;
                }
                fragmentPGOverlayBinding18.ivStrikeLine.setVisibility(8);
            }
            Double strikeThroughDisplayAmount = pgOverlayPromoFlow.getStrikeThroughDisplayAmount();
            double dDoubleValue = strikeThroughDisplayAmount != null ? strikeThroughDisplayAmount.doubleValue() : 0.0d;
            Double offerAmount = pgOverlayPromoFlow.getOfferAmount();
            double dDoubleValue2 = dDoubleValue - (offerAmount != null ? offerAmount.doubleValue() : 0.0d);
            FragmentPGOverlayBinding fragmentPGOverlayBinding19 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                fragmentPGOverlayBinding19 = null;
            }
            DigitCounter tvFinalAmount2 = fragmentPGOverlayBinding19.tvFinalAmount;
            Intrinsics.checkNotNullExpressionValue(tvFinalAmount2, "tvFinalAmount");
            startAnimation(tvFinalAmount2, dDoubleValue2);
        } else if (DirectPaymentBL.getInstance().storeCashRedeemPointsAvailable()) {
            FragmentPGOverlayBinding fragmentPGOverlayBinding20 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                fragmentPGOverlayBinding20 = null;
            }
            TextView textView5 = fragmentPGOverlayBinding20.tvInitialAmount;
            Context context5 = getContext();
            textView5.setText(context5 != null ? context5.getString(R.string.pg_amount, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getAmount())) : null);
            FragmentPGOverlayBinding fragmentPGOverlayBinding21 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                fragmentPGOverlayBinding21 = null;
            }
            TextView textView6 = fragmentPGOverlayBinding21.tvStorecashRedeemText;
            Context context6 = getContext();
            textView6.setText(context6 != null ? context6.getString(R.string.pg_store_cash_redeem_text, AmountFormatUtils.priceWithDecimal(DirectPaymentBL.getInstance().getStoreCashRedeemPoints())) : null);
            FragmentPGOverlayBinding fragmentPGOverlayBinding22 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                fragmentPGOverlayBinding22 = null;
            }
            fragmentPGOverlayBinding22.tvInitialAmount.setVisibility(0);
            FragmentPGOverlayBinding fragmentPGOverlayBinding23 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                fragmentPGOverlayBinding23 = null;
            }
            fragmentPGOverlayBinding23.ivStrikeLine.setVisibility(0);
            FragmentPGOverlayBinding fragmentPGOverlayBinding24 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                fragmentPGOverlayBinding24 = null;
            }
            fragmentPGOverlayBinding24.rlOfferStrip.setVisibility(0);
            startAnimation(tvFinalAmount);
        }
        FragmentPGOverlayBinding fragmentPGOverlayBinding25 = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding25 = null;
        }
        fragmentPGOverlayBinding25.tvEditAmount.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.O0DWnU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PGOverlay.setupUI$lambda$2(this.njNibPNp, view);
            }
        });
        FragmentPGOverlayBinding fragmentPGOverlayBinding26 = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
        } else {
            fragmentPGOverlayBinding = fragmentPGOverlayBinding26;
        }
        fragmentPGOverlayBinding.ivBackButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.QLaNltKD
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PGOverlay.setupUI$lambda$3(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupUI$lambda$2(PGOverlay pGOverlay, View view) {
        InstrumentActivity instrumentActivity = (InstrumentActivity) pGOverlay.getActivity();
        if (instrumentActivity != null) {
            instrumentActivity.callCloseOrder();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupUI$lambda$3(PGOverlay pGOverlay, View view) {
        InstrumentActivity instrumentActivity = (InstrumentActivity) pGOverlay.getActivity();
        if (instrumentActivity != null) {
            instrumentActivity.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBankOffersBottomSheet() {
        new BankOffersBottomSheet().show(getChildFragmentManager(), "BankOffersSheet");
    }

    private final void startAnimation(DigitCounter counter, double finalAmountWithDecimal) {
        int iIntValue;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (AmountFormatUtils.checkIfDecimalValue(finalAmountWithDecimal)) {
            iIntValue = (int) finalAmountWithDecimal;
        } else {
            booleanRef.element = true;
            iIntValue = BigDecimal.valueOf(finalAmountWithDecimal).multiply(BigDecimal.valueOf(100.0d)).intValue();
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), Q5YIo.eLbhX59K(), null, new C27021(counter, iIntValue, booleanRef, this, finalAmountWithDecimal, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePayButtonVisibility(boolean visibility) {
        FragmentPGOverlayBinding fragmentPGOverlayBinding = null;
        if (visibility && this.isShowPayOnOverlay) {
            FragmentPGOverlayBinding fragmentPGOverlayBinding2 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
                fragmentPGOverlayBinding2 = null;
            }
            fragmentPGOverlayBinding2.bottomll.setPadding(0, (int) getResources().getDimension(R.dimen.dimen_8dp), 0, 0);
            FragmentPGOverlayBinding fragmentPGOverlayBinding3 = this.mPGOverlayBinding;
            if (fragmentPGOverlayBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            } else {
                fragmentPGOverlayBinding = fragmentPGOverlayBinding3;
            }
            fragmentPGOverlayBinding.ProceedPayButton.setVisibility(0);
            return;
        }
        FragmentPGOverlayBinding fragmentPGOverlayBinding4 = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding4 = null;
        }
        LinearLayout bottomll = fragmentPGOverlayBinding4.bottomll;
        Intrinsics.checkNotNullExpressionValue(bottomll, "bottomll");
        bottomll.setPadding(0, 0, 0, 0);
        FragmentPGOverlayBinding fragmentPGOverlayBinding5 = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
        } else {
            fragmentPGOverlayBinding = fragmentPGOverlayBinding5;
        }
        fragmentPGOverlayBinding.ProceedPayButton.setVisibility(8);
    }

    public final void enableProceedButtonBackground() {
        FragmentPGOverlayBinding fragmentPGOverlayBinding = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding = null;
        }
        fragmentPGOverlayBinding.ProceedPayButton.enableProceedButtonBackground();
    }

    public final BottomSheetBehavior<View> getBottomSheetBehavior() {
        return this.bottomSheetBehavior;
    }

    public final void greyProceedButtonForDowntime() {
        FragmentPGOverlayBinding fragmentPGOverlayBinding = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding = null;
        }
        fragmentPGOverlayBinding.ProceedPayButton.greyProceedButtonBackground();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mPGOverlayBinding = (FragmentPGOverlayBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.fragment_p_g_overlay, container, false);
        this.mLoadingInstrumentSheetViewModel = getLoadingInstrumentSheetViewModel();
        setupUI();
        setActivityToFullScreen();
        addBottomSheetBehavior();
        FragmentPGOverlayBinding fragmentPGOverlayBinding = this.mPGOverlayBinding;
        FragmentPGOverlayBinding fragmentPGOverlayBinding2 = null;
        if (fragmentPGOverlayBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding = null;
        }
        fragmentPGOverlayBinding.bottomll.addOnLayoutChangeListener(this.bottomLayoutChangeListener);
        FragmentPGOverlayBinding fragmentPGOverlayBinding3 = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
        } else {
            fragmentPGOverlayBinding2 = fragmentPGOverlayBinding3;
        }
        View root = fragmentPGOverlayBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        FragmentPGOverlayBinding fragmentPGOverlayBinding = this.mPGOverlayBinding;
        if (fragmentPGOverlayBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPGOverlayBinding");
            fragmentPGOverlayBinding = null;
        }
        fragmentPGOverlayBinding.bottomll.removeOnLayoutChangeListener(this.bottomLayoutChangeListener);
        super.onDestroyView();
    }

    public final void setBottomSheetBehavior(BottomSheetBehavior<View> bottomSheetBehavior) {
        this.bottomSheetBehavior = bottomSheetBehavior;
    }

    private final void startAnimation(DigitCounter counter) {
        startAnimation(counter, BigDecimal.valueOf(AmountFormatUtils.parseDouble(AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getAmount()))).subtract(BigDecimal.valueOf(DirectPaymentBL.getInstance().getStoreCashRedeemPoints())).doubleValue());
    }
}
