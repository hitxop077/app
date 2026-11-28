package net.one97.paytm.nativesdk.instruments;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.VaiTyLF;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.LocationUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.Utils.UILoggerUtils;
import net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.AddNPayConsentAvailability;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonState;
import net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonViewModel;
import net.one97.paytm.nativesdk.flux.PGWalletReactivationEventFluxSubscriber;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.GridSelectedBottomSheet;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.paytm.nativesdk.instruments.upipush.view.PPBLUpiPushView;
import net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView;
import net.one97.paytm.nativesdk.linkPayments.LocationEventsListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnDeviceBindingInternalListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener;
import net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsBottomsheet;
import net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.view.TransactionProcessingBottomSheet;
import net.one97.paytm.nativesdk.upiaddnpay.AddnPayConsentView;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002\u0083\u0001\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0013\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0017\u0010\u000eJ\u000f\u0010\u0018\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010\u0016J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u000eJ!\u0010*\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J!\u00100\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0004¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\fH\u0004¢\u0006\u0004\b2\u0010\u000eJ\u0011\u00103\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b3\u00104J9\u0010<\u001a\u00020\f2\u0006\u00106\u001a\u0002052\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\b\b\u0002\u0010;\u001a\u00020\u0013H\u0005¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\f2\u0006\u0010>\u001a\u00020\u0013H\u0016¢\u0006\u0004\b?\u0010\u0016J\u000f\u0010@\u001a\u00020\fH\u0016¢\u0006\u0004\b@\u0010\u000eJ\u0017\u0010A\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bA\u0010\u0016J\u000f\u0010B\u001a\u00020\fH\u0016¢\u0006\u0004\bB\u0010\u000eJ\u0019\u0010E\u001a\u00020\f2\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\fH\u0016¢\u0006\u0004\bG\u0010\u000eJ\u000f\u0010H\u001a\u00020\fH\u0016¢\u0006\u0004\bH\u0010\u000eJ\u0017\u0010K\u001a\u00020\f2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\f2\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\f2\u0006\u0010Q\u001a\u00020\u0013H\u0016¢\u0006\u0004\bR\u0010\u0016J\u000f\u0010S\u001a\u00020\u0013H\u0016¢\u0006\u0004\bS\u0010%J\u000f\u0010T\u001a\u00020\fH\u0016¢\u0006\u0004\bT\u0010\u000eJ\u000f\u0010U\u001a\u00020\fH\u0016¢\u0006\u0004\bU\u0010\u000eJ\u0017\u0010W\u001a\u00020\u00132\u0006\u0010V\u001a\u00020\u0013H\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\fH\u0016¢\u0006\u0004\bY\u0010\u000eJ\u0017\u0010[\u001a\u00020\f2\u0006\u0010Z\u001a\u00020\u0013H\u0004¢\u0006\u0004\b[\u0010\u0016R\u0014\u0010]\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u001e\u0010c\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010hR\u0018\u0010i\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010k\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\"\u0010m\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bm\u0010%\"\u0004\bo\u0010\u0016R$\u0010q\u001a\u0004\u0018\u00010p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR$\u0010x\u001a\u0004\u0018\u00010w8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u001a\u0010\u007f\u001a\u00020~8\u0006¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0086\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008a\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/PGBaseView;", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "Landroidx/lifecycle/LksRT6;", "Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;", "Lnet/one97/paytm/nativesdk/linkPayments/LocationEventsListener;", "Lnet/one97/paytm/nativesdk/instruments/Instruments;", "instrument", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/Instruments;)V", "Landroid/content/Context;", "context", "(Lnet/one97/paytm/nativesdk/instruments/Instruments;Landroid/content/Context;)V", "", "bringPgPageToFrontInternal", "()V", "handleAddNPayKnowMoreClickedEvent", "getBottomSheetTitle", "initialize", "onDestroyView", "", SDKConstants.SELECTED, "setWalletFocus", "(Z)V", "onPauseView", "onResumeView", "onDestroy", "Lnet/one97/paytm/nativesdk/instruments/ProceedButtonInfo;", "proceedButtonInfo", "onProceedButtonClicked", "(Lnet/one97/paytm/nativesdk/instruments/ProceedButtonInfo;)V", "cancelAndDeselectWallet", "proceedButtonClicked", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationInternalListener;", "onWalletReactivationInternalListener", "registerWalletEventFlux", "(Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationInternalListener;)V", "isWalletReactivateFlowForAddNPay", "()Z", "openWallReactivationFlow", "mContext", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnDeviceBindingInternalListener;", "onDeviceBindingInternalListener", "isDeviceBindingRequiredForAddNPay", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/paymethods/listeners/OnDeviceBindingInternalListener;)V", "Lnet/one97/paytm/nativesdk/common/model/AddNPayConsentAvailability;", "addNPayConsentAvailability", "Lnet/one97/paytm/nativesdk/upiaddnpay/AddnPayConsentView;", "upiAddNPayConsentView", "setUpiAddNPayConsentView", "(Lnet/one97/paytm/nativesdk/common/model/AddNPayConsentAvailability;Lnet/one97/paytm/nativesdk/upiaddnpay/AddnPayConsentView;)V", "toggleUpiAddNPayConsentViewVisibility", "getAddNPayConsentData", "()Lnet/one97/paytm/nativesdk/common/model/AddNPayConsentAvailability;", "Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView;", SFConstants.VIEW, "Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;", "listener", "Lnet/one97/paytm/nativesdk/common/listeners/ChargesAndOfferBottomListener;", "cfListener", "positionToStart", "initializeChargesAndOfferDetailView", "(Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView;Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;Lnet/one97/paytm/nativesdk/common/listeners/ChargesAndOfferBottomListener;Z)V", "visibility", "setProceedButtonVisibility", "refreshLayout", "setSelected", "hidePaymentsLoader", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/InstrumentProceedButton;", "ProceedButton", "setProceedButton", "(Lnet/one97/paytm/nativesdk/common/view/proceedButton/InstrumentProceedButton;)V", "onProgressStart", "onProgressStop", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "processor", "callPayButtonEvent", "(Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;)V", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonState;", "state", "updateProceedButtonState", "(Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonState;)V", "isSelected", "isViewSelected", "getViewSelected", "fetchChargesAndOffer", "clearChargesAndOffer", "isPromoCheckNeeded", "checkValidatePromoText", "(Z)Z", "updateBottomSheetHeader", "enableView", "updateProceedButtonBackground", "Lkotlinx/coroutines/IMpOqqn;", "job", "Lkotlinx/coroutines/IMpOqqn;", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonViewModel;", "viewModel", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonViewModel;", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "proceedButtonConfig", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "Landroidx/lifecycle/VaiTyLF;", "viewModelStoreOwner", "Landroidx/lifecycle/VaiTyLF;", "Lnet/one97/paytm/nativesdk/upiaddnpay/AddnPayConsentView;", "proceedButtonVisibility", "Ljava/lang/Boolean;", "chargesAndOfferDetailView", "Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView;", "isEventReceived", "Z", "setEventReceived", "Lkotlinx/coroutines/IDClkQ0;", "subscribeJob", "Lkotlinx/coroutines/IDClkQ0;", "getSubscribeJob", "()Lkotlinx/coroutines/IDClkQ0;", "setSubscribeJob", "(Lkotlinx/coroutines/IDClkQ0;)V", "Lnet/one97/paytm/nativesdk/transcation/view/TransactionProcessingBottomSheet;", "transactionProcessingBottomSheetFragment", "Lnet/one97/paytm/nativesdk/transcation/view/TransactionProcessingBottomSheet;", "getTransactionProcessingBottomSheetFragment", "()Lnet/one97/paytm/nativesdk/transcation/view/TransactionProcessingBottomSheet;", "setTransactionProcessingBottomSheetFragment", "(Lnet/one97/paytm/nativesdk/transcation/view/TransactionProcessingBottomSheet;)V", "Lkotlinx/coroutines/QChIE25g;", "handler", "Lkotlinx/coroutines/QChIE25g;", "getHandler", "()Lkotlinx/coroutines/QChIE25g;", "net/one97/paytm/nativesdk/instruments/PGBaseView$walletCheckChange$1", "walletCheckChange", "Lnet/one97/paytm/nativesdk/instruments/PGBaseView$walletCheckChange$1;", "Lkotlinx/coroutines/QLaNltKD;", "getBaseViewScope", "()Lkotlinx/coroutines/QLaNltKD;", "baseViewScope", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PGBaseView extends PaytmBaseView implements LksRT6, TransactionListener, LocationEventsListener {
    public static final int $stable = 8;
    private ChargesAndOfferDetailView chargesAndOfferDetailView;
    private final QChIE25g handler;
    private boolean isEventReceived;
    private final IMpOqqn job;
    private Qq2TyU2J proceedButtonConfig;
    private Boolean proceedButtonVisibility;
    private IDClkQ0 subscribeJob;
    private TransactionProcessingBottomSheet transactionProcessingBottomSheetFragment;
    private AddnPayConsentView upiAddNPayConsentView;
    private ProceedButtonViewModel viewModel;
    private VaiTyLF viewModelStoreOwner;
    private final PGBaseView$walletCheckChange$1 walletCheckChange;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.PGBaseView$initialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.instruments.PGBaseView$initialize$1", f = "PGBaseView.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PGBaseView.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PGBaseView pGBaseView = PGBaseView.this;
                ProceedButtonViewModel proceedButtonViewModel = pGBaseView.viewModel;
                if (proceedButtonViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    proceedButtonViewModel = null;
                }
                pGBaseView.proceedButtonConfig = proceedButtonViewModel.registerProceedButton();
                Qq2TyU2J qq2TyU2J = PGBaseView.this.proceedButtonConfig;
                if (qq2TyU2J == null) {
                    return Unit.INSTANCE;
                }
                final PGBaseView pGBaseView2 = PGBaseView.this;
                kotlinx.coroutines.flow.JQAVH jqavh = new kotlinx.coroutines.flow.JQAVH() { // from class: net.one97.paytm.nativesdk.instruments.PGBaseView.initialize.1.1
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z10, Continuation<? super Unit> continuation) {
                        pGBaseView2.proceedButtonClicked(z10);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (qq2TyU2J.collect(jqavh, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public PGBaseView() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bringPgPageToFrontInternal() {
        if (MerchantBL.getMerchantInstance().isTransparentAppInvoke()) {
            return;
        }
        SDKUtility.bringPgPageToFront(this.context);
    }

    private final QLaNltKD getBaseViewScope() {
        return YcaGN.eszJ2B0a(Q5YIo.eLbhX59K().plus(this.job).plus(this.handler));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAddNPayKnowMoreClickedEvent() {
        String str;
        if (this instanceof UpiPushView) {
            str = SDKConstants.GA_U2W_PUSH_KNOW_MORE_CLICK;
        } else {
            str = this instanceof UpiCollectViewNew ? SDKConstants.GA_U2W_INTENT_KNOW_MORE_CLICK : "";
        }
        if (!SDKUtility.isAppInvokeFlow() || str.length() <= 0) {
            return;
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(str, "", DirectPaymentBL.getInstance().getCustomerId()));
    }

    public static /* synthetic */ void initializeChargesAndOfferDetailView$default(PGBaseView pGBaseView, ChargesAndOfferDetailView chargesAndOfferDetailView, ChargesAndOfferDetailView.ChargesAndOfferDataListener chargesAndOfferDataListener, ChargesAndOfferBottomListener chargesAndOfferBottomListener, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initializeChargesAndOfferDetailView");
        }
        if ((i10 & 2) != 0) {
            chargesAndOfferDataListener = null;
        }
        if ((i10 & 4) != 0) {
            chargesAndOfferBottomListener = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        pGBaseView.initializeChargesAndOfferDetailView(chargesAndOfferDetailView, chargesAndOfferDataListener, chargesAndOfferBottomListener, z10);
    }

    @Override // net.one97.paytm.nativesdk.linkPayments.LocationEventsListener
    public void callPayButtonEvent(TransactionProcessor processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        onProceedButtonClicked(new ProceedButtonInfo(processor));
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public boolean checkValidatePromoText(boolean isPromoCheckNeeded) {
        ChargesAndOfferDetailView chargesAndOfferDetailView = this.chargesAndOfferDetailView;
        if (chargesAndOfferDetailView != null) {
            return chargesAndOfferDetailView.checkValidatePromoText(isPromoCheckNeeded);
        }
        return false;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void clearChargesAndOffer() {
        ChargesAndOfferDetailView chargesAndOfferDetailView = this.chargesAndOfferDetailView;
        if (chargesAndOfferDetailView != null) {
            chargesAndOfferDetailView.clear();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void fetchChargesAndOffer() {
        ChargesAndOfferDetailView chargesAndOfferDetailView = this.chargesAndOfferDetailView;
        if (chargesAndOfferDetailView != null) {
            chargesAndOfferDetailView.refresh();
        }
    }

    public AddNPayConsentAvailability getAddNPayConsentData() {
        return null;
    }

    public final QChIE25g getHandler() {
        return this.handler;
    }

    public final IDClkQ0 getSubscribeJob() {
        return this.subscribeJob;
    }

    public final TransactionProcessingBottomSheet getTransactionProcessingBottomSheetFragment() {
        return this.transactionProcessingBottomSheetFragment;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public boolean getViewSelected() {
        return isSelected();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void hidePaymentsLoader() {
        onProgressStop();
    }

    public final void initialize() {
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ExtensionsKt.attachToLifecycleOwner(this, context);
        VaiTyLF vaiTyLF = this.viewModelStoreOwner;
        if (vaiTyLF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelStoreOwner");
            vaiTyLF = null;
        }
        this.viewModel = (ProceedButtonViewModel) new KpPYc30(vaiTyLF).eszJ2B0a(ProceedButtonViewModel.class);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(getBaseViewScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void initializeChargesAndOfferDetailView(ChargesAndOfferDetailView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        initializeChargesAndOfferDetailView$default(this, view, null, null, false, 14, null);
    }

    public void isDeviceBindingRequiredForAddNPay(final Context mContext, final OnDeviceBindingInternalListener onDeviceBindingInternalListener) {
        Intrinsics.checkNotNullParameter(onDeviceBindingInternalListener, "onDeviceBindingInternalListener");
        PayUtility.checkIfDeviceBindingExist((Activity) mContext, new BankAuthFlowCallbackListener.DeviceBindingListener() { // from class: net.one97.paytm.nativesdk.instruments.PGBaseView.isDeviceBindingRequiredForAddNPay.1
            @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener.DeviceBindingListener
            public void deviceBindingFailure(boolean doesUserInterrupt) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                if (doesUserInterrupt) {
                    UILoggerUtils.sendDeviceBindingUILoggerEvent(mContext, 3, PayMethodType.BALANCE.toString());
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_BACK_BUTTON));
                } else {
                    UILoggerUtils.sendDeviceBindingUILoggerEvent(mContext, 2, PayMethodType.BALANCE.toString());
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_FAILURE));
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
            }

            @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener.DeviceBindingListener
            public void deviceBindingSuccess(boolean isDeviceBindingInitiated) {
                if (isDeviceBindingInitiated) {
                    UILoggerUtils.sendDeviceBindingUILoggerEvent(mContext, 1, PayMethodType.BALANCE.toString());
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_SUCCESS));
                    DirectPaymentBL.getInstance().setDeviceBindingInitiated(true);
                } else {
                    UILoggerUtils.sendDeviceBindingUILoggerEvent(mContext, 0, PayMethodType.BALANCE.toString());
                }
                onDeviceBindingInternalListener.onStatusReceived(true);
            }
        });
    }

    /* JADX INFO: renamed from: isEventReceived, reason: from getter */
    public final boolean getIsEventReceived() {
        return this.isEventReceived;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void isViewSelected(boolean isSelected) {
        setSelected(isSelected);
    }

    public boolean isWalletReactivateFlowForAddNPay() {
        return DirectPaymentBL.getInstance().isWalletChecked() && DirectPaymentBL.getInstance().isReactivationFlow() && !DirectPaymentBL.getInstance().isReactivated() && DirectPaymentBL.getInstance().isShouldContinueReactivation() && StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable(), true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onDestroy() {
        Context context = this.context;
        if (context != null) {
            aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).osx7Pl0E(this.walletCheckChange);
        }
        super.onDestroy();
        onDestroyView();
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_DESTROY)
    public final void onDestroyView() {
        try {
            IDClkQ0.MY3jR.eszJ2B0a(this.job, null, 1, null);
        } catch (Exception e10) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().logException("BaseNativeViewModel", "Coroutine clear exception caught", e10);
            }
        } catch (Throwable th2) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().logException("BaseNativeViewModel", "Coroutine verify exception caught", th2);
            }
        }
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_PAUSE)
    public final void onPauseView() {
        Context context = this.context;
        if (context != null) {
            aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).osx7Pl0E(this.walletCheckChange);
        }
    }

    public abstract void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo);

    @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStart() {
        if (!(this.context instanceof AppCompatActivity)) {
            showPaymentProgressbar(this.instrumentProceedButton);
            ProceedButtonViewModel proceedButtonViewModel = this.viewModel;
            if (proceedButtonViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                proceedButtonViewModel = null;
            }
            proceedButtonViewModel.startLoading();
            return;
        }
        DirectPaymentBL.getInstance().setTransactionProcessing(true);
        TransactionProcessingBottomSheet transactionProcessingBottomSheet = new TransactionProcessingBottomSheet();
        this.transactionProcessingBottomSheetFragment = transactionProcessingBottomSheet;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        transactionProcessingBottomSheet.show(supportFragmentManager, TransactionProcessingBottomSheet.class.getSimpleName());
        Context context2 = this.context;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Fragment fragmentIQPti = ((AppCompatActivity) context2).getSupportFragmentManager().iQPti(GridSelectedBottomSheet.class.getSimpleName());
        if (fragmentIQPti instanceof GridSelectedBottomSheet) {
            ((GridSelectedBottomSheet) fragmentIQPti).onTransactionStart();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStop() {
        FragmentManager supportFragmentManager;
        TransactionProcessingBottomSheet transactionProcessingBottomSheet = this.transactionProcessingBottomSheetFragment;
        ProceedButtonViewModel proceedButtonViewModel = null;
        fragmentIQPti = null;
        Fragment fragmentIQPti = null;
        if (transactionProcessingBottomSheet == null) {
            hidePaymentProgressbar(this.instrumentProceedButton);
            ProceedButtonViewModel proceedButtonViewModel2 = this.viewModel;
            if (proceedButtonViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                proceedButtonViewModel = proceedButtonViewModel2;
            }
            proceedButtonViewModel.stopLoading();
            return;
        }
        if (transactionProcessingBottomSheet != null) {
            transactionProcessingBottomSheet.dismissAllowingStateLoss();
        }
        Context context = this.context;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null && (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) != null) {
            fragmentIQPti = supportFragmentManager.iQPti(GridSelectedBottomSheet.class.getSimpleName());
        }
        if (fragmentIQPti instanceof GridSelectedBottomSheet) {
            ((GridSelectedBottomSheet) fragmentIQPti).onTransactionStop();
        }
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_RESUME)
    public final void onResumeView() {
        if (this.context != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(SDKConstants.EMI_REFRESH_FILTER);
            aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).eLbhX59K(this.walletCheckChange, intentFilter);
        }
    }

    public void openWallReactivationFlow() {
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
        PaytmSDK.getCallbackListener().openScreenViaDeeplink(this.context, string);
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_ACTIVATE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
    }

    public final void proceedButtonClicked(boolean cancelAndDeselectWallet) {
        isSelected();
        TransactionProcessor transactionProcessor = new TransactionProcessor(this.context, this);
        transactionProcessor.setSetCancelAndDeselectWallet(!cancelAndDeselectWallet);
        if (!isSelected() || isDisabled()) {
            return;
        }
        if (DirectPaymentBL.getInstance().isLinkPaymentFlow()) {
            InstrumentActivityViewModel.Companion companion = InstrumentActivityViewModel.INSTANCE;
            if (!companion.getInstance().getIsPermissionAsked() && ((!LocationUtils.isGPSLocationEnabled(this.context) || !LocationUtils.isLocationPermissionGranted(this.context)) && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() != null)) {
                DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().isLocationPopUpDisabled();
                if (!DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().isLocationPopUpDisabled()) {
                    DirectPaymentBL.getInstance().setmLocationEventsListener(this);
                    if (!LocationUtils.isLocationPermissionGranted(this.context)) {
                        companion.getInstance().askForLocationPermission(SDKConstants.PermissionType.LOCATION, transactionProcessor);
                        return;
                    } else {
                        if (LocationUtils.isGPSLocationEnabled(this.context)) {
                            return;
                        }
                        companion.getInstance().askForLocationPermission(SDKConstants.PermissionType.GPS, transactionProcessor);
                        return;
                    }
                }
            }
        }
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, SDKConstants.HE_PAY_CLICKED, SDKConstants.EventType.LocalLog);
        onProceedButtonClicked(new ProceedButtonInfo(transactionProcessor));
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        super.refreshLayout();
        toggleUpiAddNPayConsentViewVisibility();
        fetchChargesAndOffer();
    }

    public void registerWalletEventFlux(OnWalletReactivationInternalListener onWalletReactivationInternalListener) {
        Intrinsics.checkNotNullParameter(onWalletReactivationInternalListener, "onWalletReactivationInternalListener");
        this.isEventReceived = false;
        try {
            this.subscribeJob = new PGWalletReactivationEventFluxSubscriber(new PGBaseView$registerWalletEventFlux$subscriber$1(this, onWalletReactivationInternalListener)).subscribe();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void setEventReceived(boolean z10) {
        this.isEventReceived = z10;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void setProceedButton(InstrumentProceedButton ProceedButton) {
        if (this.instrumentProceedButton == null) {
            this.instrumentProceedButton = ProceedButton;
        }
    }

    public void setProceedButtonVisibility(boolean visibility) {
        if (visibility) {
            Intent intent = new Intent();
            intent.setAction(SDKConstants.ENABLE_PAY_BOTTOMSHEET);
            aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
        } else {
            Intent intent2 = new Intent();
            intent2.setAction(SDKConstants.DISABLE_PAY_BOTTOMSHEET);
            aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent2);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void setSelected(boolean selected) {
        super.setSelected(selected);
        toggleUpiAddNPayConsentViewVisibility();
        fetchChargesAndOffer();
    }

    public final void setSubscribeJob(IDClkQ0 iDClkQ0) {
        this.subscribeJob = iDClkQ0;
    }

    public final void setTransactionProcessingBottomSheetFragment(TransactionProcessingBottomSheet transactionProcessingBottomSheet) {
        this.transactionProcessingBottomSheetFragment = transactionProcessingBottomSheet;
    }

    public final void setUpiAddNPayConsentView(AddNPayConsentAvailability addNPayConsentAvailability, AddnPayConsentView upiAddNPayConsentView) {
        AddnPayConsentView addnPayConsentView;
        Intrinsics.checkNotNullParameter(upiAddNPayConsentView, "upiAddNPayConsentView");
        if (addNPayConsentAvailability == null || !addNPayConsentAvailability.isAvailable()) {
            upiAddNPayConsentView.setVisibility(8);
            return;
        }
        this.upiAddNPayConsentView = upiAddNPayConsentView;
        if (upiAddNPayConsentView != null) {
            upiAddNPayConsentView.checkConsentCheckBox(addNPayConsentAvailability.getDefaultCheckValue());
        }
        AddnPayConsentView addnPayConsentView2 = this.upiAddNPayConsentView;
        if (addnPayConsentView2 != null) {
            addnPayConsentView2.setConsentText(addNPayConsentAvailability.getConsentText());
        }
        AddnPayConsentView addnPayConsentView3 = this.upiAddNPayConsentView;
        if (addnPayConsentView3 != null) {
            addnPayConsentView3.setKnowMoreClickListener(new AddnPayConsentView.KnowMoreClickListener() { // from class: net.one97.paytm.nativesdk.instruments.PGBaseView.setUpiAddNPayConsentView.1
                @Override // net.one97.paytm.nativesdk.upiaddnpay.AddnPayConsentView.KnowMoreClickListener
                public void onKnowMoreClicked() {
                    PGBaseView.this.handleAddNPayKnowMoreClickedEvent();
                }
            });
        }
        Context context = this.context;
        if ((context instanceof AppCompatActivity) && (addnPayConsentView = this.upiAddNPayConsentView) != null) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            addnPayConsentView.setFragmentManager(((AppCompatActivity) context).getSupportFragmentManager());
        }
        toggleUpiAddNPayConsentViewVisibility();
    }

    public void setWalletFocus(boolean selected) {
        if (this.view == null || !this.getFocus) {
            return;
        }
        ViewParent parent = getView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        if (selected) {
            this.view.setBackgroundResource(R.drawable.rounded_corner_ux_bg);
        } else {
            this.view.setBackground(null);
        }
    }

    public final void toggleUpiAddNPayConsentViewVisibility() {
        if (this.upiAddNPayConsentView == null) {
            return;
        }
        if (DirectPaymentBL.getInstance().isPaytmWalletChecked() || !isSelected()) {
            AddnPayConsentView addnPayConsentView = this.upiAddNPayConsentView;
            if (addnPayConsentView != null) {
                addnPayConsentView.setVisibility(8);
                return;
            }
            return;
        }
        AddnPayConsentView addnPayConsentView2 = this.upiAddNPayConsentView;
        if (addnPayConsentView2 != null) {
            addnPayConsentView2.setVisibility(0);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void updateBottomSheetHeader() {
        getBottomSheetTitle();
    }

    public final void updateProceedButtonBackground(boolean enableView) {
        PGOverlay pGOverlay;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Fragment fragmentIQPti = supportFragmentManager.iQPti(InstrumentsBottomsheet.TAG);
        if (fragmentIQPti == null) {
            fragmentIQPti = supportFragmentManager.iQPti(PGOverlay.TAG);
        }
        if (fragmentIQPti != null) {
            if (enableView) {
                InstrumentsBottomsheet instrumentsBottomsheet = fragmentIQPti instanceof InstrumentsBottomsheet ? (InstrumentsBottomsheet) fragmentIQPti : null;
                if (instrumentsBottomsheet != null) {
                    instrumentsBottomsheet.enableProceedButtonBackground();
                }
                pGOverlay = fragmentIQPti instanceof PGOverlay ? (PGOverlay) fragmentIQPti : null;
                if (pGOverlay != null) {
                    pGOverlay.enableProceedButtonBackground();
                    return;
                }
                return;
            }
            InstrumentsBottomsheet instrumentsBottomsheet2 = fragmentIQPti instanceof InstrumentsBottomsheet ? (InstrumentsBottomsheet) fragmentIQPti : null;
            if (instrumentsBottomsheet2 != null) {
                instrumentsBottomsheet2.greyProceedButtonForDowntime();
            }
            pGOverlay = fragmentIQPti instanceof PGOverlay ? (PGOverlay) fragmentIQPti : null;
            if (pGOverlay != null) {
                pGOverlay.greyProceedButtonForDowntime();
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void updateProceedButtonState(ProceedButtonState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(DirectPaymentBL.getInstance().getPaytmBaseView(), this) || isSelected()) {
            ProceedButtonViewModel proceedButtonViewModel = this.viewModel;
            if (proceedButtonViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                proceedButtonViewModel = null;
            }
            proceedButtonViewModel.updateProceedButtonState(state);
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [net.one97.paytm.nativesdk.instruments.PGBaseView$walletCheckChange$1] */
    public PGBaseView(Instruments instruments) {
        super(instruments);
        this.job = S104V.aXYSYCVY(null, 1, null);
        this.handler = new PGBaseView$special$$inlined$CoroutineExceptionHandler$1(QChIE25g.mK94T, this);
        this.walletCheckChange = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.PGBaseView$walletCheckChange$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                String action = intent.getAction();
                Intrinsics.checkNotNull(action);
                if (StringsKt.equals(SDKConstants.EMI_REFRESH_FILTER, action, true)) {
                    PGBaseView pGBaseView = this.this$0;
                    if (pGBaseView instanceof PPBLUpiPushView) {
                        ((PPBLUpiPushView) pGBaseView).updateCheckBalanceLayout();
                    }
                    this.this$0.toggleUpiAddNPayConsentViewVisibility();
                }
            }
        };
    }

    public final void initializeChargesAndOfferDetailView(ChargesAndOfferDetailView view, ChargesAndOfferDetailView.ChargesAndOfferDataListener chargesAndOfferDataListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        initializeChargesAndOfferDetailView$default(this, view, chargesAndOfferDataListener, null, false, 12, null);
    }

    public final void initializeChargesAndOfferDetailView(ChargesAndOfferDetailView view, ChargesAndOfferDetailView.ChargesAndOfferDataListener chargesAndOfferDataListener, ChargesAndOfferBottomListener chargesAndOfferBottomListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        initializeChargesAndOfferDetailView$default(this, view, chargesAndOfferDataListener, chargesAndOfferBottomListener, false, 8, null);
    }

    public final void initializeChargesAndOfferDetailView(ChargesAndOfferDetailView view, ChargesAndOfferDetailView.ChargesAndOfferDataListener listener, ChargesAndOfferBottomListener cfListener, boolean positionToStart) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (listener == null) {
            view.setVisibility(8);
            return;
        }
        this.chargesAndOfferDetailView = view;
        if (view != null) {
            view.initialize(listener, cfListener);
        }
    }

    public /* synthetic */ PGBaseView(Instruments instruments, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : instruments);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PGBaseView(Instruments instruments, Context context) {
        this(instruments);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.viewModelStoreOwner = (VaiTyLF) context;
        initialize();
    }

    public void getBottomSheetTitle() {
    }
}
