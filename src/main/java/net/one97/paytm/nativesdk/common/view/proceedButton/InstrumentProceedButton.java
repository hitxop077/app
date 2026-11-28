package net.one97.paytm.nativesdk.common.view.proceedButton;

import android.animation.Animator;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VaiTyLF;
import com.airbnb.lottie.AXWzg4r;
import com.airbnb.lottie.HicDZW;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.QChIE25g;
import com.airbnb.lottie.YcaGN;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.eventflux.model.KYCDataUpdateModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.Utils.UILoggerUtils;
import net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener;
import net.one97.paytm.nativesdk.bank_mandate.view.SavedBankMandateView;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.PgProceedButtonViewBinding;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView;
import net.one97.paytm.nativesdk.instruments.wallet.view.WalletView;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationListener;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.widget.OnDelayClickListener;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 m2\u00020\u0001:\u0002mnB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\fJ\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\fJ\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\fJ\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J'\u0010+\u001a\u00020\n2\u0006\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010\fJ\u000f\u0010.\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010\fJ\r\u00100\u001a\u00020/¢\u0006\u0004\b0\u00101J\u0015\u00104\u001a\u00020\n2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\n2\b\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\n2\u0006\u0010:\u001a\u00020\u000e¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\n¢\u0006\u0004\b=\u0010\fJ\r\u0010>\u001a\u00020\n¢\u0006\u0004\b>\u0010\fJ\r\u0010?\u001a\u00020\n¢\u0006\u0004\b?\u0010\fJ;\u0010F\u001a\u00020\n2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020@2\u0006\u0010C\u001a\u00020@2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010@2\b\b\u0002\u0010E\u001a\u00020\u000e¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\n¢\u0006\u0004\bH\u0010\fJ\u0017\u0010I\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\bI\u0010'R\u0017\u0010K\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\"\u0010O\u001a\u00020J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010L\u001a\u0004\bP\u0010N\"\u0004\bQ\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010YR\u0016\u0010[\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010YR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010f\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u001d\u0010i\u001a\b\u0012\u0004\u0012\u00020\u001a0h8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l¨\u0006o"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/proceedButton/InstrumentProceedButton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initializeBioAuthResources", "()V", "handleDeviceBindingAndProceedClick", "", "isDeviceBindingCheckRequired", "()Z", "subscribeWalletReactivation", "bringPgPageToFrontInternal", "openWallReactivationFlow", "showSnackBarErrorMessage", "cont", "Landroid/app/Activity;", "scanForActivity", "(Landroid/content/Context;)Landroid/app/Activity;", "isWalletReactivateFlow", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonEvent;", GAUtil.EVENT, "handleButtonEvent", "(Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonEvent;)V", "setupBioAuthDrawable", "attachBioAuthDrawableToTextView", "startOverlayAnimation", "cleanupBioAuthUI", "resetOverlayState", "startFingerprintAnimation", "", "text", "updateSecondaryText", "(Ljava/lang/String;)V", "buttonText", "leftLockDrawable", "showReactivateIcon", "updateProceedButtonText", "(Ljava/lang/String;ZZ)V", "startButtonAnimation", "stopButtonAnimation", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonViewModel;", "getProceedButtonViewModel", "()Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonViewModel;", "Landroidx/lifecycle/RkdvoZ;", "lifecycle", "registerProceedButtonLifecycle", "(Landroidx/lifecycle/RkdvoZ;)V", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonState;", "state", "handleAmountButtonUI", "(Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonState;)V", "enable", "updateUIForBioAuth", "(Z)V", "enableProceedButton", "disableProceedButton", "enableProceedButtonBackground", "", "convFee", "instantDiscount", "platformFee", "emiAmount", "showBioAuthDrawable", "updateAmountToPay", "(DDDLjava/lang/Double;Z)V", "greyProceedButtonBackground", "setProceedButtonTopText", "Landroid/view/View;", SFConstants.VIEW, "Landroid/view/View;", "getView", "()Landroid/view/View;", "proceedButtonView", "getProceedButtonView", "setProceedButtonView", "(Landroid/view/View;)V", "Lnet/one97/paytm/nativesdk/databinding/PgProceedButtonViewBinding;", "binding", "Lnet/one97/paytm/nativesdk/databinding/PgProceedButtonViewBinding;", "proceedButtonViewModel", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonViewModel;", "isProceedButtonVisible", "Z", "isEventReceived", "hasBioAuthOverlayPlayed", "Lcom/airbnb/lottie/QChIE25g;", "bioAuthLottieDrawable", "Lcom/airbnb/lottie/QChIE25g;", "overlayRepeatCounter", "I", "isOverlayAnimationComplete", "", "cornerRadius", "F", "Landroid/view/ViewOutlineProvider;", "roundedOutlineProvider", "Landroid/view/ViewOutlineProvider;", "Landroidx/lifecycle/RNKsLmd;", "observer", "Landroidx/lifecycle/RNKsLmd;", "getObserver", "()Landroidx/lifecycle/RNKsLmd;", "Companion", "OverlayAnimationListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InstrumentProceedButton extends LinearLayout {
    private static final float DRAWABLE_PADDING_MULTIPLIER = 0.2f;
    private static final float DRAWABLE_SIZE_MULTIPLIER = 1.2f;
    private static final int OVERLAY_REPEAT_COUNT = 3;
    private PgProceedButtonViewBinding binding;
    private QChIE25g bioAuthLottieDrawable;
    private float cornerRadius;
    private boolean hasBioAuthOverlayPlayed;
    private boolean isEventReceived;
    private boolean isOverlayAnimationComplete;
    private boolean isProceedButtonVisible;
    private final RNKsLmd observer;
    private int overlayRepeatCounter;
    private View proceedButtonView;
    private ProceedButtonViewModel proceedButtonViewModel;
    private ViewOutlineProvider roundedOutlineProvider;
    private final View view;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/proceedButton/InstrumentProceedButton$OverlayAnimationListener;", "Landroid/animation/Animator$AnimatorListener;", "<init>", "(Lnet/one97/paytm/nativesdk/common/view/proceedButton/InstrumentProceedButton;)V", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "onAnimationCancel", "onAnimationRepeat", "onAnimationEnd", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class OverlayAnimationListener implements Animator.AnimatorListener {
        public OverlayAnimationListener() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (InstrumentProceedButton.this.isOverlayAnimationComplete && InstrumentProceedButton.this.overlayRepeatCounter >= 3) {
                InstrumentProceedButton.this.hasBioAuthOverlayPlayed = true;
                Handler handler = new Handler(Looper.getMainLooper());
                final InstrumentProceedButton instrumentProceedButton = InstrumentProceedButton.this;
                handler.post(new Runnable() { // from class: net.one97.paytm.nativesdk.common.view.proceedButton.N1vNRFSd
                    @Override // java.lang.Runnable
                    public final void run() {
                        InstrumentProceedButton.access$startFingerprintAnimation(instrumentProceedButton);
                    }
                });
            }
            PgProceedButtonViewBinding pgProceedButtonViewBinding = InstrumentProceedButton.this.binding;
            if (pgProceedButtonViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pgProceedButtonViewBinding = null;
            }
            LottieAnimationView lottieAnimationView = pgProceedButtonViewBinding.ltvBioAuthOverlay;
            if (lottieAnimationView != null) {
                ExtensionsKt.gone(lottieAnimationView);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            InstrumentProceedButton.this.overlayRepeatCounter++;
            if (InstrumentProceedButton.this.overlayRepeatCounter >= 3) {
                InstrumentProceedButton.this.isOverlayAnimationComplete = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            InstrumentProceedButton.this.overlayRepeatCounter = 0;
            InstrumentProceedButton.this.isOverlayAnimationComplete = false;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton$subscribeWalletReactivation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/one97/paytm/nativesdk/common/view/proceedButton/InstrumentProceedButton$subscribeWalletReactivation$1", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationListener;", "onStatusReceived", "", "payload", "Lnet/one97/paytm/eventflux/model/KYCDataUpdateModel;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C26161 implements OnWalletReactivationListener {
        public C26161() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onStatusReceived$lambda$0(KYCDataUpdateModel kYCDataUpdateModel, InstrumentProceedButton instrumentProceedButton) {
            if (kYCDataUpdateModel.getStatus()) {
                DirectPaymentBL.getInstance().setIsReactivated(true);
                instrumentProceedButton.bringPgPageToFrontInternal();
                Intent intent = new Intent();
                intent.setAction(SDKConstants.ACTIVATE_WALLET_H5_SUCCESS);
                aedbszp.MY3jR.aXYSYCVY(instrumentProceedButton.getContext()).ivfTYNl(intent);
                instrumentProceedButton.handleDeviceBindingAndProceedClick();
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_SUCCESS, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
                return;
            }
            if (!PaymentModeUtils.is_NONE_FLOW() || !DirectPaymentBL.getInstance().isWalletOnly()) {
                DirectPaymentBL.getInstance().setIsReactivated(false);
                instrumentProceedButton.bringPgPageToFrontInternal();
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_FAILURE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
                DirectPaymentBL.getInstance().setShouldContinueReactivation(false);
                instrumentProceedButton.proceedButtonViewModel.onProceedButtonClicked(false);
                return;
            }
            instrumentProceedButton.bringPgPageToFrontInternal();
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_FAILURE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable() + " isWalletOnly"));
        }

        @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationListener
        public void onStatusReceived(final KYCDataUpdateModel payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            payload.getStatus();
            InstrumentProceedButton.this.proceedButtonViewModel.cancelSubscription();
            if (InstrumentProceedButton.this.isEventReceived) {
                return;
            }
            InstrumentProceedButton.this.isEventReceived = true;
            Handler handler = new Handler(Looper.getMainLooper());
            final InstrumentProceedButton instrumentProceedButton = InstrumentProceedButton.this;
            handler.post(new Runnable() { // from class: net.one97.paytm.nativesdk.common.view.proceedButton.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    InstrumentProceedButton.C26161.onStatusReceived$lambda$0(payload, instrumentProceedButton);
                }
            });
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InstrumentProceedButton(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final /* synthetic */ void access$startFingerprintAnimation(InstrumentProceedButton instrumentProceedButton) {
        instrumentProceedButton.startFingerprintAnimation();
    }

    private final void attachBioAuthDrawableToTextView() {
        QChIE25g qChIE25g = this.bioAuthLottieDrawable;
        if (qChIE25g == null || qChIE25g.fIz14cTt() == null) {
            return;
        }
        qChIE25g.o2Yc6s8(0);
        qChIE25g.wzitIAJ8(0);
        qChIE25g.iQPti();
        qChIE25g.eImdmIyv();
        PgProceedButtonViewBinding pgProceedButtonViewBinding = this.binding;
        if (pgProceedButtonViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding = null;
        }
        float textSize = pgProceedButtonViewBinding.paysecurely.getTextSize();
        int i10 = (int) (DRAWABLE_SIZE_MULTIPLIER * textSize);
        qChIE25g.setBounds(0, 0, i10, i10);
        PgProceedButtonViewBinding pgProceedButtonViewBinding2 = this.binding;
        if (pgProceedButtonViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding2 = null;
        }
        pgProceedButtonViewBinding2.paysecurely.setCompoundDrawablePadding((int) (textSize * DRAWABLE_PADDING_MULTIPLIER));
        PgProceedButtonViewBinding pgProceedButtonViewBinding3 = this.binding;
        if (pgProceedButtonViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding3 = null;
        }
        pgProceedButtonViewBinding3.paysecurely.setCompoundDrawables(qChIE25g, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bringPgPageToFrontInternal() {
        if (MerchantBL.getMerchantInstance().isTransparentAppInvoke()) {
            return;
        }
        SDKUtility.bringPgPageToFront(getContext());
    }

    private final void cleanupBioAuthUI() {
        QChIE25g qChIE25g = this.bioAuthLottieDrawable;
        if (qChIE25g != null) {
            qChIE25g.eImdmIyv();
            qChIE25g.iQPti();
        }
        PgProceedButtonViewBinding pgProceedButtonViewBinding = this.binding;
        PgProceedButtonViewBinding pgProceedButtonViewBinding2 = null;
        if (pgProceedButtonViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding = null;
        }
        pgProceedButtonViewBinding.paysecurely.setCompoundDrawables(null, null, null, null);
        PgProceedButtonViewBinding pgProceedButtonViewBinding3 = this.binding;
        if (pgProceedButtonViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            pgProceedButtonViewBinding2 = pgProceedButtonViewBinding3;
        }
        LottieAnimationView lottieAnimationView = pgProceedButtonViewBinding2.ltvBioAuthOverlay;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            ExtensionsKt.gone(lottieAnimationView);
        }
        resetOverlayState();
    }

    private final void handleButtonEvent(ProceedButtonEvent event) {
        if (event instanceof ProceedButtonEvent.StartProceedProgress) {
            startButtonAnimation();
        } else {
            if (!(event instanceof ProceedButtonEvent.HideProceedProgress)) {
                throw new NoWhenBranchMatchedException();
            }
            stopButtonAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleDeviceBindingAndProceedClick() {
        if (isDeviceBindingCheckRequired()) {
            PayUtility.checkIfDeviceBindingExist((Activity) getContext(), new BankAuthFlowCallbackListener.DeviceBindingListener() { // from class: net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton.handleDeviceBindingAndProceedClick.1
                @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener.DeviceBindingListener
                public void deviceBindingFailure(boolean doesUserInterrupt) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                    if (doesUserInterrupt) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_BACK_BUTTON));
                        UILoggerUtils.sendDeviceBindingUILoggerEvent(InstrumentProceedButton.this.getContext(), 3, PayMethodType.BALANCE.toString());
                    } else {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_FAILURE));
                        UILoggerUtils.sendDeviceBindingUILoggerEvent(InstrumentProceedButton.this.getContext(), 2, PayMethodType.BALANCE.toString());
                    }
                }

                @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener.DeviceBindingListener
                public void deviceBindingSuccess(boolean isDeviceBindingInitiated) {
                    if (isDeviceBindingInitiated) {
                        UILoggerUtils.sendDeviceBindingUILoggerEvent(InstrumentProceedButton.this.getContext(), 1, PayMethodType.BALANCE.toString());
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_SUCCESS));
                        DirectPaymentBL.getInstance().setDeviceBindingInitiated(true);
                    } else {
                        UILoggerUtils.sendDeviceBindingUILoggerEvent(InstrumentProceedButton.this.getContext(), 0, PayMethodType.BALANCE.toString());
                    }
                    ProceedButtonViewModel proceedButtonViewModel = InstrumentProceedButton.this.proceedButtonViewModel;
                    if (proceedButtonViewModel != null) {
                        proceedButtonViewModel.onProceedButtonClicked(true);
                    }
                }
            });
            return;
        }
        ProceedButtonViewModel proceedButtonViewModel = this.proceedButtonViewModel;
        if (proceedButtonViewModel != null) {
            proceedButtonViewModel.onProceedButtonClicked(true);
        }
    }

    private final void initializeBioAuthResources() {
        this.cornerRadius = getContext().getResources().getDimensionPixelSize(R.dimen.dimen_100dp);
        this.roundedOutlineProvider = new ViewOutlineProvider() { // from class: net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton.initializeBioAuthResources.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), InstrumentProceedButton.this.cornerRadius);
            }
        };
    }

    private final boolean isDeviceBindingCheckRequired() {
        if (!DirectPaymentBL.getInstance().isWalletChecked()) {
            return false;
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            return !DirectPaymentBL.getInstance().isPaytmOtpValidated();
        }
        return !StringsKt.equals("NONE", PaymentCalcUtils.getFlowTypeWallet(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isWalletReactivateFlow() {
        return DirectPaymentBL.getInstance().isWalletChecked() && DirectPaymentBL.getInstance().isReactivationFlow() && !DirectPaymentBL.getInstance().isReactivated() && DirectPaymentBL.getInstance().isShouldContinueReactivation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$0(InstrumentProceedButton instrumentProceedButton, ProceedButtonEvent it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        instrumentProceedButton.handleButtonEvent(it2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openWallReactivationFlow() {
        String string;
        if (DirectPaymentBL.getInstance().getServer() == Server.PRODUCTION) {
            string = GTMLoader.getString("JRWalletReactivationDeeplink");
            if (TextUtils.isEmpty(string)) {
                string = SDKConstants.WALLET_REACTIVATION_PROD_DEEPLINK;
            }
        } else {
            string = GTMLoader.getString("JRWalletReactivationDeeplink");
            if (TextUtils.isEmpty(string)) {
                string = SDKConstants.WALLET_REACTIVATION_STAG_DEEPLINK;
            }
        }
        PaytmSDK.getCallbackListener().openScreenViaDeeplink(getContext(), string);
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_ACTIVATE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerProceedButtonLifecycle$lambda$1(InstrumentProceedButton instrumentProceedButton, ProceedButtonState proceedButtonState) {
        instrumentProceedButton.handleAmountButtonUI(proceedButtonState);
        return Unit.INSTANCE;
    }

    private final void resetOverlayState() {
        this.overlayRepeatCounter = 0;
        this.isOverlayAnimationComplete = false;
    }

    private final Activity scanForActivity(Context cont) {
        if (cont == null) {
            return null;
        }
        if (cont instanceof Activity) {
            return (Activity) cont;
        }
        if (cont instanceof ContextWrapper) {
            return scanForActivity(((ContextWrapper) cont).getBaseContext());
        }
        return null;
    }

    private final void setupBioAuthDrawable() {
        if (this.bioAuthLottieDrawable != null) {
            attachBioAuthDrawableToTextView();
        } else {
            this.bioAuthLottieDrawable = new QChIE25g();
            AXWzg4r.uYRSwDm(getContext(), "pg_bio_auth_fingerprint.json").zDWsfFRp(new YcaGN() { // from class: net.one97.paytm.nativesdk.common.view.proceedButton.AAnYcst
                @Override // com.airbnb.lottie.YcaGN
                public final void onResult(Object obj) {
                    InstrumentProceedButton.setupBioAuthDrawable$lambda$6(this.njNibPNp, (HicDZW) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupBioAuthDrawable$lambda$6(final InstrumentProceedButton instrumentProceedButton, final HicDZW hicDZW) {
        if (hicDZW != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.nativesdk.common.view.proceedButton.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    InstrumentProceedButton.setupBioAuthDrawable$lambda$6$lambda$5$lambda$4(this.njNibPNp, hicDZW);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupBioAuthDrawable$lambda$6$lambda$5$lambda$4(InstrumentProceedButton instrumentProceedButton, HicDZW hicDZW) {
        QChIE25g qChIE25g = instrumentProceedButton.bioAuthLottieDrawable;
        if (qChIE25g != null) {
            qChIE25g.gGesuy64(hicDZW);
        }
        instrumentProceedButton.attachBioAuthDrawableToTextView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSnackBarErrorMessage() {
        String string = getContext().getString(R.string.pg_please_select_an_option_to_pay);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getContext().getString(R.string.pg_no_option_selected);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Context context = getContext();
        InstrumentActivity instrumentActivity = context instanceof InstrumentActivity ? (InstrumentActivity) context : null;
        if (instrumentActivity != null) {
            instrumentActivity.showErrorMsg(string, string2, null, false);
        }
    }

    private final void startButtonAnimation() {
        PgProceedButtonViewBinding pgProceedButtonViewBinding = this.binding;
        PgProceedButtonViewBinding pgProceedButtonViewBinding2 = null;
        if (pgProceedButtonViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding = null;
        }
        LottieAnimationView ltvLoading = pgProceedButtonViewBinding.ltvLoading;
        Intrinsics.checkNotNullExpressionValue(ltvLoading, "ltvLoading");
        ExtensionsKt.startAnimation(ltvLoading);
        this.proceedButtonView.setBackgroundResource(R.drawable.native_button_onloading);
        if (this.isProceedButtonVisible) {
            PgProceedButtonViewBinding pgProceedButtonViewBinding3 = this.binding;
            if (pgProceedButtonViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                pgProceedButtonViewBinding2 = pgProceedButtonViewBinding3;
            }
            TextView textView = pgProceedButtonViewBinding2.proceedText;
            if (textView != null) {
                ExtensionsKt.invisible(textView);
            }
        } else {
            PgProceedButtonViewBinding pgProceedButtonViewBinding4 = this.binding;
            if (pgProceedButtonViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pgProceedButtonViewBinding4 = null;
            }
            TextView textView2 = pgProceedButtonViewBinding4.paysecurely;
            if (textView2 != null) {
                ExtensionsKt.invisible(textView2);
            }
            PgProceedButtonViewBinding pgProceedButtonViewBinding5 = this.binding;
            if (pgProceedButtonViewBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pgProceedButtonViewBinding5 = null;
            }
            TextView textView3 = pgProceedButtonViewBinding5.txtSecondaryInfo;
            if (textView3 != null && textView3.getVisibility() == 0) {
                PgProceedButtonViewBinding pgProceedButtonViewBinding6 = this.binding;
                if (pgProceedButtonViewBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    pgProceedButtonViewBinding2 = pgProceedButtonViewBinding6;
                }
                TextView textView4 = pgProceedButtonViewBinding2.txtSecondaryInfo;
                if (textView4 != null) {
                    ExtensionsKt.invisible(textView4);
                }
            }
        }
        disableProceedButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startFingerprintAnimation() {
        QChIE25g qChIE25g = this.bioAuthLottieDrawable;
        if (qChIE25g != null) {
            if (qChIE25g.fIz14cTt() == null) {
                qChIE25g = null;
            }
            if (qChIE25g != null) {
                qChIE25g.wzitIAJ8(-1);
                qChIE25g.rCZ0V();
            }
        }
    }

    private final void startOverlayAnimation() {
        PgProceedButtonViewBinding pgProceedButtonViewBinding = this.binding;
        if (pgProceedButtonViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding = null;
        }
        LottieAnimationView lottieAnimationView = pgProceedButtonViewBinding.ltvBioAuthOverlay;
        if (lottieAnimationView != null) {
            this.overlayRepeatCounter = 0;
            this.isOverlayAnimationComplete = false;
            lottieAnimationView.setAnimation("pg_bio_auth_fingerprint_bg.json");
            lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_XY);
            lottieAnimationView.setClipToOutline(true);
            ViewOutlineProvider viewOutlineProvider = this.roundedOutlineProvider;
            if (viewOutlineProvider != null) {
                lottieAnimationView.setOutlineProvider(viewOutlineProvider);
            }
            ExtensionsKt.visible(lottieAnimationView);
            lottieAnimationView.setRepeatCount(3);
            lottieAnimationView.addAnimatorListener(new OverlayAnimationListener());
            lottieAnimationView.playAnimation();
        }
    }

    private final void stopButtonAnimation() {
        PgProceedButtonViewBinding pgProceedButtonViewBinding = this.binding;
        PgProceedButtonViewBinding pgProceedButtonViewBinding2 = null;
        if (pgProceedButtonViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding = null;
        }
        LottieAnimationView ltvLoading = pgProceedButtonViewBinding.ltvLoading;
        Intrinsics.checkNotNullExpressionValue(ltvLoading, "ltvLoading");
        ExtensionsKt.stopAnimation(ltvLoading);
        this.proceedButtonView.setBackgroundResource(R.drawable.nativesdk_button_click);
        if (this.isProceedButtonVisible) {
            PgProceedButtonViewBinding pgProceedButtonViewBinding3 = this.binding;
            if (pgProceedButtonViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                pgProceedButtonViewBinding2 = pgProceedButtonViewBinding3;
            }
            TextView textView = pgProceedButtonViewBinding2.proceedText;
            if (textView != null) {
                ExtensionsKt.visible(textView);
            }
        } else {
            PgProceedButtonViewBinding pgProceedButtonViewBinding4 = this.binding;
            if (pgProceedButtonViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pgProceedButtonViewBinding4 = null;
            }
            TextView textView2 = pgProceedButtonViewBinding4.paysecurely;
            if (textView2 != null) {
                ExtensionsKt.visible(textView2);
            }
            PgProceedButtonViewBinding pgProceedButtonViewBinding5 = this.binding;
            if (pgProceedButtonViewBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pgProceedButtonViewBinding5 = null;
            }
            TextView textView3 = pgProceedButtonViewBinding5.txtSecondaryInfo;
            if (textView3 != null && textView3.getVisibility() == 4) {
                PgProceedButtonViewBinding pgProceedButtonViewBinding6 = this.binding;
                if (pgProceedButtonViewBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    pgProceedButtonViewBinding2 = pgProceedButtonViewBinding6;
                }
                TextView textView4 = pgProceedButtonViewBinding2.txtSecondaryInfo;
                if (textView4 != null) {
                    ExtensionsKt.visible(textView4);
                }
            }
        }
        enableProceedButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void subscribeWalletReactivation() {
        this.isEventReceived = false;
        this.proceedButtonViewModel.subscribeWalletReactivation(new C26161());
    }

    public static /* synthetic */ void updateAmountToPay$default(InstrumentProceedButton instrumentProceedButton, double d10, double d11, double d12, Double d13, boolean z10, int i10, Object obj) {
        instrumentProceedButton.updateAmountToPay(d10, d11, d12, (i10 & 8) != 0 ? null : d13, (i10 & 16) != 0 ? true : z10);
    }

    private final void updateProceedButtonText(String buttonText, boolean leftLockDrawable, boolean showReactivateIcon) {
        Context context;
        int i10;
        if (showReactivateIcon) {
            context = getContext();
            i10 = R.drawable.pg_verify_activate;
        } else {
            context = getContext();
            i10 = R.drawable.ic_security_paytm;
        }
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
        PgProceedButtonViewBinding pgProceedButtonViewBinding = this.binding;
        PgProceedButtonViewBinding pgProceedButtonViewBinding2 = null;
        if (pgProceedButtonViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding = null;
        }
        TextView textView = pgProceedButtonViewBinding.proceedText;
        textView.setText(buttonText);
        if (leftLockDrawable) {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawableOsx7Pl0E, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        Intrinsics.checkNotNull(textView);
        ExtensionsKt.visible(textView);
        PgProceedButtonViewBinding pgProceedButtonViewBinding3 = this.binding;
        if (pgProceedButtonViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding3 = null;
        }
        TextView paysecurely = pgProceedButtonViewBinding3.paysecurely;
        Intrinsics.checkNotNullExpressionValue(paysecurely, "paysecurely");
        ExtensionsKt.invisible(paysecurely);
        PgProceedButtonViewBinding pgProceedButtonViewBinding4 = this.binding;
        if (pgProceedButtonViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            pgProceedButtonViewBinding2 = pgProceedButtonViewBinding4;
        }
        TextView txtSecondaryInfo = pgProceedButtonViewBinding2.txtSecondaryInfo;
        Intrinsics.checkNotNullExpressionValue(txtSecondaryInfo, "txtSecondaryInfo");
        ExtensionsKt.gone(txtSecondaryInfo);
        this.proceedButtonView.setContentDescription(SDKUtility.wordInAString(buttonText, "EMI"));
        this.isProceedButtonVisible = true;
    }

    private final void updateSecondaryText(String text) {
        PgProceedButtonViewBinding pgProceedButtonViewBinding = this.binding;
        PgProceedButtonViewBinding pgProceedButtonViewBinding2 = null;
        if (pgProceedButtonViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding = null;
        }
        TextView txtSecondaryInfo = pgProceedButtonViewBinding.txtSecondaryInfo;
        Intrinsics.checkNotNullExpressionValue(txtSecondaryInfo, "txtSecondaryInfo");
        ExtensionsKt.visible(txtSecondaryInfo);
        PgProceedButtonViewBinding pgProceedButtonViewBinding3 = this.binding;
        if (pgProceedButtonViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            pgProceedButtonViewBinding2 = pgProceedButtonViewBinding3;
        }
        pgProceedButtonViewBinding2.txtSecondaryInfo.setText(text);
    }

    public final void disableProceedButton() {
        View view = this.proceedButtonView;
        if (view != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ExtensionsKt.disableButton(view, context);
        }
    }

    public final void enableProceedButton() {
        View view = this.proceedButtonView;
        if (view != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ExtensionsKt.enableButton(view, context);
        }
    }

    public final void enableProceedButtonBackground() {
        PgProceedButtonViewBinding pgProceedButtonViewBinding = this.binding;
        PgProceedButtonViewBinding pgProceedButtonViewBinding2 = null;
        if (pgProceedButtonViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding = null;
        }
        View view = pgProceedButtonViewBinding.proceedButtonContainer;
        if (view != null) {
            view.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.nativesdk_button_click));
        }
        PgProceedButtonViewBinding pgProceedButtonViewBinding3 = this.binding;
        if (pgProceedButtonViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding3 = null;
        }
        TextView textView = pgProceedButtonViewBinding3.paysecurely;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(SafeColors.color(context, Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light));
        PgProceedButtonViewBinding pgProceedButtonViewBinding4 = this.binding;
        if (pgProceedButtonViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            pgProceedButtonViewBinding2 = pgProceedButtonViewBinding4;
        }
        pgProceedButtonViewBinding2.paysecurely.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_security_paytm, 0, 0, 0);
    }

    public final RNKsLmd getObserver() {
        return this.observer;
    }

    public final View getProceedButtonView() {
        return this.proceedButtonView;
    }

    public final ProceedButtonViewModel getProceedButtonViewModel() {
        return this.proceedButtonViewModel;
    }

    public final View getView() {
        return this.view;
    }

    public final void greyProceedButtonBackground() {
        PgProceedButtonViewBinding pgProceedButtonViewBinding = this.binding;
        PgProceedButtonViewBinding pgProceedButtonViewBinding2 = null;
        if (pgProceedButtonViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding = null;
        }
        pgProceedButtonViewBinding.proceedButtonContainer.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.disable_button_drawable));
        PgProceedButtonViewBinding pgProceedButtonViewBinding3 = this.binding;
        if (pgProceedButtonViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding3 = null;
        }
        Drawable background = pgProceedButtonViewBinding3.proceedButtonContainer.getBackground();
        if (background != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            background.setTint(SafeColors.color(context, Kc.AAnYcst.backgroundNeutralMedium, R.color.pg_background_neutral_medium));
        }
        PgProceedButtonViewBinding pgProceedButtonViewBinding4 = this.binding;
        if (pgProceedButtonViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding4 = null;
        }
        TextView textView = pgProceedButtonViewBinding4.paysecurely;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setTextColor(SafeColors.color(context2, Kc.AAnYcst.textNeutralWeak, R.color.pg_text_neutral_weak));
        PgProceedButtonViewBinding pgProceedButtonViewBinding5 = this.binding;
        if (pgProceedButtonViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            pgProceedButtonViewBinding2 = pgProceedButtonViewBinding5;
        }
        pgProceedButtonViewBinding2.paysecurely.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_security_paytm_grey, 0, 0, 0);
    }

    public final void handleAmountButtonUI(ProceedButtonState state) {
        if (state != null) {
            if (state.getIsDisabled()) {
                disableProceedButton();
            } else {
                enableProceedButton();
            }
            Boolean showBioAuthUI = state.getShowBioAuthUI();
            if (showBioAuthUI != null) {
                updateUIForBioAuth(showBioAuthUI.booleanValue());
            }
            PgProceedButtonViewBinding pgProceedButtonViewBinding = null;
            if (ExtensionsKt.isNotNullNotBlank(state.getBottomText())) {
                String bottomText = state.getBottomText();
                Intrinsics.checkNotNull(bottomText);
                updateSecondaryText(bottomText);
            } else {
                PgProceedButtonViewBinding pgProceedButtonViewBinding2 = this.binding;
                if (pgProceedButtonViewBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    pgProceedButtonViewBinding2 = null;
                }
                TextView textView = pgProceedButtonViewBinding2.txtSecondaryInfo;
                if (textView != null) {
                    ExtensionsKt.gone(textView);
                }
            }
            boolean z10 = state.getEnableLockDrawable() && !Intrinsics.areEqual(state.getShowBioAuthUI(), Boolean.TRUE);
            if (!ExtensionsKt.isNotNullNotBlank(state.getProceedButtonText())) {
                PgProceedButtonViewBinding pgProceedButtonViewBinding3 = this.binding;
                if (pgProceedButtonViewBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    pgProceedButtonViewBinding = pgProceedButtonViewBinding3;
                }
                TextView textView2 = pgProceedButtonViewBinding.proceedText;
                if (textView2 != null) {
                    ExtensionsKt.gone(textView2);
                }
                updateAmountToPay(state.getConvFee(), state.getInstantDiscount(), state.getPlatformFee(), state.getEmiAmount(), Intrinsics.areEqual(state.getShowBioAuthUI(), Boolean.TRUE));
                return;
            }
            if (isWalletReactivateFlow()) {
                String string = getContext().getString(R.string.pg_activate_wallet);
                String proceedButtonText = state.getProceedButtonText();
                Intrinsics.checkNotNull(proceedButtonText);
                updateProceedButtonText(string + " " + proceedButtonText, z10, true);
            } else {
                String proceedButtonText2 = state.getProceedButtonText();
                Intrinsics.checkNotNull(proceedButtonText2);
                updateProceedButtonText(proceedButtonText2, z10, false);
            }
            View view = this.proceedButtonView;
            String proceedButtonText3 = state.getProceedButtonText();
            view.setContentDescription((proceedButtonText3 == null || !StringsKt.contains$default((CharSequence) proceedButtonText3, (CharSequence) "EMI", false, 2, (Object) null)) ? state.getProceedButtonText() : SDKUtility.wordInAString(state.getProceedButtonText(), "EMI"));
        }
    }

    public final void registerProceedButtonLifecycle(RkdvoZ lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.proceedButtonViewModel.getEventLiveData().observe(lifecycle, this.observer);
        this.proceedButtonViewModel.getEventStateData().observe(lifecycle, new InstrumentProceedButton$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.paytm.nativesdk.common.view.proceedButton.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InstrumentProceedButton.registerProceedButtonLifecycle$lambda$1(this.njNibPNp, (ProceedButtonState) obj);
            }
        }));
    }

    public final void setProceedButtonTopText(String text) {
        if (text != null) {
            PgProceedButtonViewBinding pgProceedButtonViewBinding = this.binding;
            PgProceedButtonViewBinding pgProceedButtonViewBinding2 = null;
            if (pgProceedButtonViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pgProceedButtonViewBinding = null;
            }
            pgProceedButtonViewBinding.tvProceedButtonTopText.setText(text);
            PgProceedButtonViewBinding pgProceedButtonViewBinding3 = this.binding;
            if (pgProceedButtonViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                pgProceedButtonViewBinding2 = pgProceedButtonViewBinding3;
            }
            TextView tvProceedButtonTopText = pgProceedButtonViewBinding2.tvProceedButtonTopText;
            Intrinsics.checkNotNullExpressionValue(tvProceedButtonTopText, "tvProceedButtonTopText");
            ExtensionsKt.visible(tvProceedButtonTopText);
        }
    }

    public final void setProceedButtonView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.proceedButtonView = view;
    }

    public final void updateAmountToPay(double convFee, double instantDiscount, double platformFee, Double emiAmount, boolean showBioAuthDrawable) {
        StringBuilder sb2;
        StringBuilder sb3;
        if (MerchantBL.getMerchantInstance().isZeroSubscriptionFlow && (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof SavedBankMandateView)) {
            return;
        }
        boolean zIsSubsCriptionFlow = DirectPaymentBL.getInstance().isSubsCriptionFlow();
        PgProceedButtonViewBinding pgProceedButtonViewBinding = this.binding;
        if (pgProceedButtonViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding = null;
        }
        TextView textView = pgProceedButtonViewBinding.paysecurely;
        if (textView != null) {
            ExtensionsKt.visible(textView);
        }
        PgProceedButtonViewBinding pgProceedButtonViewBinding2 = this.binding;
        if (pgProceedButtonViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding2 = null;
        }
        TextView textView2 = pgProceedButtonViewBinding2.proceedText;
        if (textView2 != null) {
            ExtensionsKt.gone(textView2);
        }
        if (emiAmount == null) {
            if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof UpiPushView)) {
                DirectPaymentBL.getInstance().setFromSubscriptionBottomSheet(true);
            }
            if (isWalletReactivateFlow()) {
                String string = getContext().getString(R.string.pg_activate_wallet);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (zIsSubsCriptionFlow) {
                    sb2 = new StringBuilder();
                    sb2.append(string);
                    sb2.append("\n ");
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(string);
                    sb2.append(" ");
                }
                String string2 = sb2.toString();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String str = string2 + PaymentCalcUtils.getPaySecurelyText(context, instantDiscount, convFee, platformFee, true);
                PgProceedButtonViewBinding pgProceedButtonViewBinding3 = this.binding;
                if (pgProceedButtonViewBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    pgProceedButtonViewBinding3 = null;
                }
                TextView textView3 = pgProceedButtonViewBinding3.paysecurely;
                if (textView3 != null) {
                    textView3.setText(AmountFormatUtils.createSmallDecimalSpannable(str));
                }
            } else {
                PgProceedButtonViewBinding pgProceedButtonViewBinding4 = this.binding;
                if (pgProceedButtonViewBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    pgProceedButtonViewBinding4 = null;
                }
                TextView textView4 = pgProceedButtonViewBinding4.paysecurely;
                if (textView4 != null) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    textView4.setText(AmountFormatUtils.createSmallDecimalSpannable(PaymentCalcUtils.getPaySecurelyText(context2, instantDiscount, convFee, platformFee, true)));
                }
            }
        } else if (isWalletReactivateFlow()) {
            String string3 = getContext().getString(R.string.pg_activate_wallet);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            if (zIsSubsCriptionFlow) {
                sb3 = new StringBuilder();
                sb3.append(string3);
                sb3.append("\n ");
            } else {
                sb3 = new StringBuilder();
                sb3.append(string3);
                sb3.append(" ");
            }
            String string4 = sb3.toString();
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            String str2 = string4 + PaymentCalcUtils.getNetEmiPaySecurelyText(context3, emiAmount.doubleValue(), convFee);
            PgProceedButtonViewBinding pgProceedButtonViewBinding5 = this.binding;
            if (pgProceedButtonViewBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pgProceedButtonViewBinding5 = null;
            }
            TextView textView5 = pgProceedButtonViewBinding5.paysecurely;
            if (textView5 != null) {
                textView5.setText(AmountFormatUtils.createSmallDecimalSpannable(str2));
            }
        } else {
            PgProceedButtonViewBinding pgProceedButtonViewBinding6 = this.binding;
            if (pgProceedButtonViewBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pgProceedButtonViewBinding6 = null;
            }
            TextView textView6 = pgProceedButtonViewBinding6.paysecurely;
            if (textView6 != null) {
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                textView6.setText(AmountFormatUtils.createSmallDecimalSpannable(PaymentCalcUtils.getNetEmiPaySecurelyText(context4, emiAmount.doubleValue(), convFee)));
            }
        }
        PgProceedButtonViewBinding pgProceedButtonViewBinding7 = this.binding;
        if (pgProceedButtonViewBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBinding7 = null;
        }
        if (pgProceedButtonViewBinding7.txtSecondaryInfo.getVisibility() == 0) {
            View view = this.proceedButtonView;
            PgProceedButtonViewBinding pgProceedButtonViewBinding8 = this.binding;
            if (pgProceedButtonViewBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pgProceedButtonViewBinding8 = null;
            }
            TextView textView7 = pgProceedButtonViewBinding8.paysecurely;
            String strValueOf = String.valueOf(textView7 != null ? textView7.getText() : null);
            String string5 = getContext().getString(R.string.pg_rupee_symbol);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            String string6 = getContext().getString(R.string.pg_rupees);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            String strReplace$default = StringsKt.replace$default(strValueOf, string5, string6, false, 4, (Object) null);
            PgProceedButtonViewBinding pgProceedButtonViewBinding9 = this.binding;
            if (pgProceedButtonViewBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pgProceedButtonViewBinding9 = null;
            }
            TextView textView8 = pgProceedButtonViewBinding9.txtSecondaryInfo;
            view.setContentDescription(SDKUtility.wordInAString(strReplace$default + ((Object) (textView8 != null ? textView8.getText() : null)), "EMI"));
        } else {
            View view2 = this.proceedButtonView;
            PgProceedButtonViewBinding pgProceedButtonViewBinding10 = this.binding;
            if (pgProceedButtonViewBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pgProceedButtonViewBinding10 = null;
            }
            TextView textView9 = pgProceedButtonViewBinding10.paysecurely;
            String strValueOf2 = String.valueOf(textView9 != null ? textView9.getText() : null);
            String string7 = getContext().getString(R.string.pg_rupee_symbol);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            String string8 = getContext().getString(R.string.pg_rupees);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            view2.setContentDescription(SDKUtility.wordInAString(StringsKt.replace$default(strValueOf2, string7, string8, false, 4, (Object) null), "EMI"));
        }
        Drawable drawableOsx7Pl0E = isWalletReactivateFlow() ? fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.pg_verify_activate) : fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.ic_security_paytm);
        if (!showBioAuthDrawable) {
            PgProceedButtonViewBinding pgProceedButtonViewBinding11 = this.binding;
            if (pgProceedButtonViewBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pgProceedButtonViewBinding11 = null;
            }
            pgProceedButtonViewBinding11.paysecurely.setCompoundDrawablesWithIntrinsicBounds(drawableOsx7Pl0E, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        this.isProceedButtonVisible = false;
    }

    public final void updateUIForBioAuth(boolean enable) {
        if (!enable) {
            cleanupBioAuthUI();
            return;
        }
        setupBioAuthDrawable();
        if (this.hasBioAuthOverlayPlayed) {
            startFingerprintAnimation();
        } else {
            startOverlayAnimation();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InstrumentProceedButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ InstrumentProceedButton(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentProceedButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.observer = new RNKsLmd() { // from class: net.one97.paytm.nativesdk.common.view.proceedButton.MY3jR
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                InstrumentProceedButton.observer$lambda$0(this.njNibPNp, (ProceedButtonEvent) obj);
            }
        };
        PgProceedButtonViewBinding pgProceedButtonViewBindingInflate = PgProceedButtonViewBinding.inflate(LayoutInflater.from(context), this, true);
        this.binding = pgProceedButtonViewBindingInflate;
        if (pgProceedButtonViewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pgProceedButtonViewBindingInflate = null;
        }
        View root = pgProceedButtonViewBindingInflate.getRoot();
        this.view = root;
        this.proceedButtonView = root.findViewById(R.id.proceed_button_container);
        ComponentCallbacks2 componentCallbacks2ScanForActivity = scanForActivity(context);
        Intrinsics.checkNotNull(componentCallbacks2ScanForActivity, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
        this.proceedButtonViewModel = (ProceedButtonViewModel) new KpPYc30((VaiTyLF) componentCallbacks2ScanForActivity).eszJ2B0a(ProceedButtonViewModel.class);
        this.proceedButtonView.setOnClickListener(new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton.1
            {
                super(1000L);
            }

            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View v10) {
                if ((DirectPaymentBL.getInstance().getPaytmBaseView() == null || !DirectPaymentBL.getInstance().getPaytmBaseView().isSelected() || DirectPaymentBL.getInstance().getPaytmBaseView().isDisabled()) && !DirectPaymentBL.getInstance().isWalletChecked()) {
                    InstrumentProceedButton.this.showSnackBarErrorMessage();
                    return;
                }
                if (PaymentCalcUtils.isHybridCase() && !DirectPaymentBL.getInstance().isPaytmWalletChecked() && (DirectPaymentBL.getInstance().getPaytmBaseView() == null || !DirectPaymentBL.getInstance().getPaytmBaseView().isSelected() || DirectPaymentBL.getInstance().getPaytmBaseView().isDisabled() || (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof WalletView))) {
                    InstrumentProceedButton.this.showSnackBarErrorMessage();
                    return;
                }
                PayUtility.sendDefaultPaymodeGAEvent();
                if (!InstrumentProceedButton.this.isWalletReactivateFlow()) {
                    InstrumentProceedButton.this.handleDeviceBindingAndProceedClick();
                    return;
                }
                if (PaymentModeUtils.is_NONE_FLOW() || DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                    InstrumentProceedButton.this.subscribeWalletReactivation();
                    InstrumentProceedButton.this.openWallReactivationFlow();
                } else {
                    ProceedButtonViewModel proceedButtonViewModel = InstrumentProceedButton.this.proceedButtonViewModel;
                    if (proceedButtonViewModel != null) {
                        proceedButtonViewModel.onProceedButtonClicked(true);
                    }
                }
            }
        });
        updateAmountToPay$default(this, 0.0d, 0.0d, 0.0d, null, false, 24, null);
        initializeBioAuthResources();
    }
}
