package net.one97.paytm.nativesdk.paymethods.views.fragments;

import android.animation.LayoutTransition;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.QwG7ExJ;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Request;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.compose.BankOfferStripKt;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.GridPaymentOptionItem;
import net.one97.paytm.nativesdk.common.model.PGOverlayPromoFlow;
import net.one97.paytm.nativesdk.common.model.PaymentOffer;
import net.one97.paytm.nativesdk.common.model.VerticalAdditionalInfoModel;
import net.one97.paytm.nativesdk.common.model.simplifiedUnified.SimplifiedUnifiedOffers;
import net.one97.paytm.nativesdk.common.theme.PgItineraryWebViewTheme;
import net.one97.paytm.nativesdk.common.view.BankOffersBottomSheet;
import net.one97.paytm.nativesdk.common.view.DisclaimerMessageView;
import net.one97.paytm.nativesdk.databinding.NativeInstrumentCashierSheetBinding;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.common.HybridPaymentTextView;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.wallet.view.WalletView;
import net.one97.paytm.nativesdk.interfaces.CommonReviewViewListener;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.nativesdk.paymethods.factory.InstrumentViewModelFactory;
import net.one97.paytm.nativesdk.paymethods.listeners.CashierInstrumentListner;
import net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnPayMethodSelectedListener;
import net.one97.paytm.nativesdk.paymethods.listeners.SetOnCashierSheetListener;
import net.one97.paytm.nativesdk.paymethods.model.InstrumentsUIData;
import net.one97.paytm.nativesdk.paymethods.model.ToolbarUiState;
import net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentSheetViewModel;
import net.one97.paytm.nativesdk.paymethods.viewmodel.PaymentHeaderSummaryViewModel;
import net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentToolbarComposeKt;
import net.one97.paytm.nativesdk.trace.NativeSdkLoadTimeTrace;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u0000 \u0098\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0098\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0002J\u0010\u0010:\u001a\u0002012\u0006\u0010;\u001a\u00020<H\u0016J\b\u0010=\u001a\u000201H\u0016J\u0010\u0010:\u001a\u0002012\u0006\u0010>\u001a\u00020?H\u0016J\u0012\u0010@\u001a\u0002012\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J&\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010H2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J\b\u0010I\u001a\u000201H\u0016J\b\u0010J\u001a\u000201H\u0002J\b\u0010K\u001a\u00020\u0015H\u0002J\b\u0010L\u001a\u000201H\u0002J!\u0010M\u001a\u0004\u0018\u00010D2\u0006\u0010N\u001a\u00020D2\b\u0010O\u001a\u0004\u0018\u00010PH\u0016¢\u0006\u0002\u0010QJ\u0012\u0010R\u001a\u0004\u0018\u00010D2\u0006\u0010N\u001a\u00020DH\u0016J\u0012\u0010S\u001a\u0004\u0018\u00010D2\u0006\u0010N\u001a\u00020DH\u0016J\u001a\u0010T\u001a\u0002012\u0006\u0010N\u001a\u00020D2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J\b\u0010U\u001a\u000201H\u0003J\u0012\u0010V\u001a\u00020\u00152\b\u0010W\u001a\u0004\u0018\u00010$H\u0002J\u0010\u0010X\u001a\u0002012\u0006\u0010Y\u001a\u00020$H\u0002J\b\u0010Z\u001a\u000201H\u0002J\u0012\u0010[\u001a\u0002012\b\u0010\\\u001a\u0004\u0018\u00010]H\u0016J\b\u0010^\u001a\u000201H\u0002J\b\u0010_\u001a\u000201H\u0002J\b\u0010`\u001a\u000201H\u0016J\b\u0010a\u001a\u000201H\u0016J\b\u0010b\u001a\u000201H\u0002J.\u0010c\u001a\u0002012\u0006\u0010d\u001a\u00020\u00152\b\u0010e\u001a\u0004\u0018\u00010f2\b\u0010g\u001a\u0004\u0018\u00010$2\b\u0010h\u001a\u0004\u0018\u00010iH\u0016J\u0010\u0010j\u001a\u0002012\u0006\u0010k\u001a\u00020lH\u0016J\b\u0010m\u001a\u000201H\u0016J\u0010\u0010n\u001a\u0002012\u0006\u0010o\u001a\u00020PH\u0002J\u0006\u0010p\u001a\u000201J\"\u0010q\u001a\u0002012\u0006\u0010N\u001a\u00020D2\u0006\u0010r\u001a\u00020\u00152\b\u0010s\u001a\u0004\u0018\u00010HH\u0016J\u0012\u0010t\u001a\u00020P2\b\u0010s\u001a\u0004\u0018\u00010HH\u0002J\b\u0010u\u001a\u000201H\u0016J\b\u0010v\u001a\u000201H\u0016J\u0014\u0010w\u001a\u0002012\n\u0010x\u001a\u0006\u0012\u0002\b\u00030yH\u0016J\u0010\u0010z\u001a\u0002012\u0006\u0010{\u001a\u00020$H\u0016J\u0010\u0010|\u001a\u0002012\u0006\u0010}\u001a\u00020~H\u0016J\b\u0010\u007f\u001a\u000201H\u0016J\t\u0010\u0080\u0001\u001a\u000201H\u0002J\u0012\u0010\u0081\u0001\u001a\u0002012\u0007\u0010\u0082\u0001\u001a\u00020BH\u0016J\u0014\u0010\u0083\u0001\u001a\u0002012\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010$H\u0016J\b\u0010\u0014\u001a\u000201H\u0016J\u0012\u0010\u0085\u0001\u001a\u0002012\u0007\u0010\u0086\u0001\u001a\u00020\u0015H\u0016J\t\u0010\u0087\u0001\u001a\u00020 H\u0016J\t\u0010\u0088\u0001\u001a\u000201H\u0016J\u0012\u0010\u0089\u0001\u001a\u0002012\u0007\u0010\u008a\u0001\u001a\u00020\u0015H\u0016J\u000f\u0010\u008b\u0001\u001a\u0002012\u0006\u0010h\u001a\u00020\tJ\t\u0010\u008c\u0001\u001a\u000201H\u0016J\t\u0010\u008d\u0001\u001a\u000201H\u0016J\t\u0010\u008e\u0001\u001a\u000201H\u0016J;\u0010\u008f\u0001\u001a\u0002012\u0007\u0010\u008f\u0001\u001a\u00020\u00152\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010$2\u0007\u0010\u0091\u0001\u001a\u00020\u00152\u0007\u0010\u0092\u0001\u001a\u00020$2\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0016J\n\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0016J\t\u0010\u0097\u0001\u001a\u000201H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020$0/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0099\u0001²\u0006\f\u0010\u009a\u0001\u001a\u00030\u009b\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010\u009c\u0001\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/InstrumentsSheet;", "Lnet/one97/paytm/nativesdk/paymethods/views/fragments/BaseInstrumentSheet;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/CashierInstrumentListner;", "<init>", "()V", "mPayMethodSelectedListener", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnPayMethodSelectedListener;", "mInstrumentsSheetCallback", "Lnet/one97/paytm/nativesdk/paymethods/views/fragments/PGOverlay$InstrumentsSheetCallback;", "mCashierSheetBinding", "Lnet/one97/paytm/nativesdk/databinding/NativeInstrumentCashierSheetBinding;", "getMCashierSheetBinding$nativesdk_release", "()Lnet/one97/paytm/nativesdk/databinding/NativeInstrumentCashierSheetBinding;", "setMCashierSheetBinding$nativesdk_release", "(Lnet/one97/paytm/nativesdk/databinding/NativeInstrumentCashierSheetBinding;)V", "setOnCashierSheetListener", "Lnet/one97/paytm/nativesdk/paymethods/listeners/SetOnCashierSheetListener;", "bankOffersBottomSheet", "Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet;", "removeAllViews", "", "mInstrumentSheetViewModel", "Lnet/one97/paytm/nativesdk/paymethods/viewmodel/InstrumentSheetViewModel;", "upiLimitExhaustLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "tvUpiLimitExhaustMessage", "Landroid/widget/TextView;", "mTvShowOfferArrow", "mRvBankOffersCorousal", "Landroidx/recyclerview/widget/RecyclerView;", "mScrollView", "Landroidx/core/widget/NestedScrollView;", "mHybridPaymentTextView", "Lnet/one97/paytm/nativesdk/instruments/common/HybridPaymentTextView;", "warningMessage", "", "isFraudViewToBeShown", "nativeItineraryAttached", "isPayButtonOnOverlay", "fraudViewHandler", "Landroid/os/Handler;", "getFraudViewHandler", "()Landroid/os/Handler;", "fraudViewHandler$delegate", "Lkotlin/Lazy;", "disallowedItineraryWebViewSchemes", "", "applyItineraryWebViewFileAccessLocks", "", "settings", "Landroid/webkit/WebSettings;", "isOffersAvailable", "()Z", "toolbarViewModel", "Lnet/one97/paytm/nativesdk/paymethods/viewmodel/PaymentHeaderSummaryViewModel;", "headerToolbarLayoutChangeListener", "Landroid/view/View$OnLayoutChangeListener;", "onAttach", "context", "Landroid/content/Context;", "onDestroy", "activity", "Landroid/app/Activity;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "setupComposeToolbar", "shouldShowFraudView", "scheduleItineraryBannerIfNeeded", "addCategoryInstrumentView", SFConstants.VIEW, "index", "", "(Landroid/view/View;Ljava/lang/Integer;)Landroid/view/View;", "addDisableCategoryInstrumentView", "addMorePaymentInstrumentView", "onViewCreated", "showFraudView", "isAllowedItineraryWebViewUrl", "urlString", "displayItineraryURL", "url", "removePayOptionsMargin", "fetchAllPaymentOffers", "cjPayMethodResponse", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "showCorouselBankOfferLayout", "showListBankOfferLayout", "requestLayout", "hideBankOfferStrip", "openSubsDetailInfoBottomSheet", "openSubscriptionDetailsBsheet", "fromUpiPush", SDKConstants.UPI_LITE_VPA_DETAIL, "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "paySecurelyText", "listener", "Lnet/one97/paytm/nativesdk/paymethods/views/fragments/SubsCriptionDetailsBsheet$SubscriptionDetailsListener;", "inflatePaymentInstruments", "instrumentsUIData", "Lnet/one97/paytm/nativesdk/paymethods/model/InstrumentsUIData;", "showHiddenInstruments", "setScrollViewToolbarVisibility", "y", "refreshUpiView", "addViewInScrollView", "showSeparator", "parentView", "getSeparatorLayout", "hybridFlowInstrumentsUiRefresh", "onChangeBottomSheet", "onNetworkUnavailable", "request", "Lcom/android/volley/Request;", "onFetchBalance", "secondaryInfo", "onGridItemClick", "paymentOptionItem", "Lnet/one97/paytm/nativesdk/common/model/GridPaymentOptionItem;", "toggleHybridTextView", "dismiss", "onSaveInstanceState", "outState", "updateTotalAmount", "amount", "addPaymentInstruments", "addMoneyInstruments", "provideScrollView", "enableAccessibility", "toggleProceedButtonOnView", "visibility", "setOverlayPayButtonListener", "disableAccessibility", "showLoader", "hideLoader", "showUpiEncouragementStrip", "issuingBankRegional", "isOfferAvailable", "offertext", "upiEncouragementStripListener", "Lnet/one97/paytm/nativesdk/instruments/upipush/callbacks/UpiEncouragementStripListener;", "getParentView", "Landroid/widget/LinearLayout;", "handleBankOffersAndViews", "Companion", "nativesdk_release", "uiState", "Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarUiState;", "showDetails"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class InstrumentsSheet extends BaseInstrumentSheet implements OnBottomSheetChangeListener, CashierInstrumentListner {
    public static final String TAG = "InstrumentsSheet";
    private BankOffersBottomSheet bankOffersBottomSheet;
    private boolean isFraudViewToBeShown;
    public NativeInstrumentCashierSheetBinding mCashierSheetBinding;
    private HybridPaymentTextView mHybridPaymentTextView;
    private InstrumentSheetViewModel mInstrumentSheetViewModel;
    private PGOverlay.InstrumentsSheetCallback mInstrumentsSheetCallback;
    private OnPayMethodSelectedListener mPayMethodSelectedListener;
    private RecyclerView mRvBankOffersCorousal;
    private NestedScrollView mScrollView;
    private TextView mTvShowOfferArrow;
    private boolean nativeItineraryAttached;
    private boolean removeAllViews;
    private SetOnCashierSheetListener setOnCashierSheetListener;
    private PaymentHeaderSummaryViewModel toolbarViewModel;
    private TextView tvUpiLimitExhaustMessage;
    private ConstraintLayout upiLimitExhaustLayout;
    public static final int $stable = 8;
    private String warningMessage = "";
    private final boolean isPayButtonOnOverlay = GTMLoader.getBoolean(SDKConstants.PG_KEY_SHOW_PAY_BUTTON_OVERLAY, false);

    /* JADX INFO: renamed from: fraudViewHandler$delegate, reason: from kotlin metadata */
    private final Lazy fraudViewHandler = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.AliKj1I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InstrumentsSheet.fraudViewHandler_delegate$lambda$0();
        }
    });
    private final Set<String> disallowedItineraryWebViewSchemes = SetsKt.setOf((Object[]) new String[]{"file", "content", "javascript", "jar", "vbscript"});
    private final View.OnLayoutChangeListener headerToolbarLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.ItX6BnZf
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            InstrumentsSheet.headerToolbarLayoutChangeListener$lambda$1(this.njNibPNp, view, i10, i11, i12, i13, i14, i15, i16, i17);
        }
    };

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsSheet$displayItineraryURL$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"net/one97/paytm/nativesdk/paymethods/views/fragments/InstrumentsSheet$displayItineraryURL$1", "Landroid/webkit/WebViewClient;", "shouldOverrideUrlLoading", "", SFConstants.VIEW, "Landroid/webkit/WebView;", "request", "Landroid/webkit/WebResourceRequest;", "onPageFinished", "", "url", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 extends WebViewClient {
        public AnonymousClass1() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(final WebView view, String url) {
            if (view == null) {
                return;
            }
            final int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.dimen_140dp);
            view.post(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.ZKBAd
                @Override // java.lang.Runnable
                public final void run() {
                    PgItineraryWebViewTheme.applyContentHeight(view, dimensionPixelSize);
                }
            });
            view.postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.EY5bX
                @Override // java.lang.Runnable
                public final void run() {
                    PgItineraryWebViewTheme.applyContentHeight(view, dimensionPixelSize);
                }
            }, 100L);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Uri url;
            return !InstrumentsSheet.this.isAllowedItineraryWebViewUrl((request == null || (url = request.getUrl()) == null) ? null : url.toString());
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsSheet$setupComposeToolbar$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C26971 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
        public C26971() {
        }

        private static final ToolbarUiState invoke$lambda$0(QwG7ExJ qwG7ExJ) {
            return (ToolbarUiState) qwG7ExJ.getValue();
        }

        private static final boolean invoke$lambda$2(QwG7ExJ qwG7ExJ) {
            return ((Boolean) qwG7ExJ.getValue()).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(InstrumentsSheet instrumentsSheet, boolean z10) {
            PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel = instrumentsSheet.toolbarViewModel;
            if (paymentHeaderSummaryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarViewModel");
                paymentHeaderSummaryViewModel = null;
            }
            paymentHeaderSummaryViewModel.setShowDetails(z10);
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-1243130090, i10, -1, "net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsSheet.setupComposeToolbar.<anonymous> (InstrumentsSheet.kt:292)");
            }
            PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel = InstrumentsSheet.this.toolbarViewModel;
            PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel2 = null;
            if (paymentHeaderSummaryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarViewModel");
                paymentHeaderSummaryViewModel = null;
            }
            QwG7ExJ qwG7ExJEszJ2B0a = androidx.compose.runtime.livedata.AAnYcst.eszJ2B0a(paymentHeaderSummaryViewModel.getUiState(), new ToolbarUiState(null, null, null, null, 0.0d, 0.0d, null, null, null, null, false, null, false, false, false, 32767, null), sFMiYa, 0);
            Unit unit = Unit.INSTANCE;
            sFMiYa.rJCQt16(-1250137484);
            boolean zANB31q = sFMiYa.aNB31q(InstrumentsSheet.this);
            InstrumentsSheet instrumentsSheet = InstrumentsSheet.this;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new InstrumentsSheet$setupComposeToolbar$1$1$1(instrumentsSheet, null);
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV, sFMiYa, 6);
            PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel3 = InstrumentsSheet.this.toolbarViewModel;
            if (paymentHeaderSummaryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarViewModel");
                paymentHeaderSummaryViewModel3 = null;
            }
            QwG7ExJ qwG7ExJEszJ2B0a2 = androidx.compose.runtime.livedata.AAnYcst.eszJ2B0a(paymentHeaderSummaryViewModel3.getShowDetails(), Boolean.FALSE, sFMiYa, 48);
            ToolbarUiState toolbarUiStateInvoke$lambda$0 = invoke$lambda$0(qwG7ExJEszJ2B0a);
            PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel4 = InstrumentsSheet.this.toolbarViewModel;
            if (paymentHeaderSummaryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarViewModel");
            } else {
                paymentHeaderSummaryViewModel2 = paymentHeaderSummaryViewModel4;
            }
            sFMiYa.rJCQt16(-1250098461);
            boolean zANB31q2 = sFMiYa.aNB31q(paymentHeaderSummaryViewModel2);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new InstrumentsSheet$setupComposeToolbar$1$2$1(paymentHeaderSummaryViewModel2);
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            Function1 function1 = (Function1) ((KFunction) objSgXstV2);
            boolean zInvoke$lambda$2 = invoke$lambda$2(qwG7ExJEszJ2B0a2);
            sFMiYa.rJCQt16(-1250094707);
            boolean zANB31q3 = sFMiYa.aNB31q(InstrumentsSheet.this);
            final InstrumentsSheet instrumentsSheet2 = InstrumentsSheet.this;
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.Qq2TyU2J
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InstrumentsSheet.C26971.invoke$lambda$5$lambda$4(instrumentsSheet2, ((Boolean) obj).booleanValue());
                    }
                };
                sFMiYa.z3luKc(objSgXstV3);
            }
            sFMiYa.uYRSwDm();
            CustomInstrumentToolbarComposeKt.PaymentHeader(toolbarUiStateInvoke$lambda$0, function1, zInvoke$lambda$2, (Function1) objSgXstV3, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsSheet$showListBankOfferLayout$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C26981 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
        public C26981() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InstrumentsSheet instrumentsSheet) {
            TextView textView = instrumentsSheet.mTvShowOfferArrow;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvShowOfferArrow");
                textView = null;
            }
            textView.performClick();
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1198937677, i10, -1, "net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsSheet.showListBankOfferLayout.<anonymous> (InstrumentsSheet.kt:507)");
            }
            sFMiYa.rJCQt16(805246131);
            boolean zANB31q = sFMiYa.aNB31q(InstrumentsSheet.this);
            final InstrumentsSheet instrumentsSheet = InstrumentsSheet.this;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.RNKsLmd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InstrumentsSheet.C26981.invoke$lambda$1$lambda$0(instrumentsSheet);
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

    private final void applyItineraryWebViewFileAccessLocks(WebSettings settings) {
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        if (Build.VERSION.SDK_INT < 30) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
    }

    private final void displayItineraryURL(String url) {
        PgItineraryWebViewTheme.apply(getMCashierSheetBinding$nativesdk_release().webLayout, getMCashierSheetBinding$nativesdk_release().bannerContainer);
        getMCashierSheetBinding$nativesdk_release().webLayout.getSettings().setJavaScriptEnabled(true);
        WebSettings settings = getMCashierSheetBinding$nativesdk_release().webLayout.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        applyItineraryWebViewFileAccessLocks(settings);
        getMCashierSheetBinding$nativesdk_release().webLayout.setWebViewClient(new AnonymousClass1());
        removePayOptionsMargin();
        getMCashierSheetBinding$nativesdk_release().webLayout.setVisibility(0);
        getMCashierSheetBinding$nativesdk_release().webLayout.getSettings().setDomStorageEnabled(true);
        PgItineraryWebViewTheme.applyContentHeight(getMCashierSheetBinding$nativesdk_release().webLayout, getMCashierSheetBinding$nativesdk_release().webLayout.getResources().getDimensionPixelSize(R.dimen.dimen_140dp));
        if (isAllowedItineraryWebViewUrl(url)) {
            getMCashierSheetBinding$nativesdk_release().webLayout.loadUrl(url);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:16:0x0056  */
    public static final Unit fetchAllPaymentOffers$lambda$11(InstrumentsSheet instrumentsSheet, View it2) {
        BankOffersBottomSheet bankOffersBottomSheet;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (!instrumentsSheet.getChildFragmentManager().tV9jQB5() && !instrumentsSheet.getChildFragmentManager().ixFdeR()) {
            if (DirectPaymentBL.getInstance().getPGOverlayCallback() == null) {
                bankOffersBottomSheet = instrumentsSheet.bankOffersBottomSheet;
                if (bankOffersBottomSheet != null) {
                    bankOffersBottomSheet.show(instrumentsSheet.getChildFragmentManager(), "BankOffersSheet");
                }
            } else {
                PGOverlayPromoFlow pgOverlayPromoFlow = MerchantBL.getMerchantInstance().getPgOverlayPromoFlow();
                if (pgOverlayPromoFlow != null ? Intrinsics.areEqual(pgOverlayPromoFlow.isCarouselListViewDisable(), Boolean.TRUE) : false) {
                    DirectPaymentBL.getInstance().getPGOverlayCallback().onCollapseBottomSheet();
                    DirectPaymentBL.getInstance().getPGOverlayCallback().addPGOverlayDealsOfferListSheet();
                } else {
                    bankOffersBottomSheet = instrumentsSheet.bankOffersBottomSheet;
                    if (bankOffersBottomSheet != null) {
                        bankOffersBottomSheet.show(instrumentsSheet.getChildFragmentManager(), "BankOffersSheet");
                    }
                }
            }
        }
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_STRIP_CLICKED, ""));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler fraudViewHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    private final Handler getFraudViewHandler() {
        return (Handler) this.fraudViewHandler.getValue();
    }

    private final int getSeparatorLayout(ViewGroup parentView) {
        Object parent = parentView != null ? parentView.getParent() : null;
        View view = parent instanceof View ? (View) parent : null;
        Object tag = view != null ? view.getTag() : null;
        String str = tag instanceof String ? (String) tag : null;
        return (Intrinsics.areEqual(str, Constants.MORE_PAYMENT_OPTIONS) || Intrinsics.areEqual(str, Constants.KEY_DISABLED_PAYMENT_OPTION)) ? R.layout.line_xml : R.layout.line_xml_saved_instrument;
    }

    private final void handleBankOffersAndViews() {
        LottieAnimationView dotProgressBar = getMCashierSheetBinding$nativesdk_release().dotProgressBar;
        Intrinsics.checkNotNullExpressionValue(dotProgressBar, "dotProgressBar");
        ExtensionsKt.startLoaderAnimation(dotProgressBar);
        handleFPOResponseBankOffers(DirectPaymentBL.getInstance().getCjPayMethodResponse());
        InstrumentSheetViewModel instrumentSheetViewModel = this.mInstrumentSheetViewModel;
        if (instrumentSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentSheetViewModel");
            instrumentSheetViewModel = null;
        }
        instrumentSheetViewModel.addPaymentViews();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void headerToolbarLayoutChangeListener$lambda$1(InstrumentsSheet instrumentsSheet, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        DirectPaymentBL.getInstance().setHeaderBottomY((int) (instrumentsSheet.getMCashierSheetBinding$nativesdk_release().customComposeHeaderToolbar.getY() + instrumentsSheet.getMCashierSheetBinding$nativesdk_release().customComposeHeaderToolbar.getHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void inflatePaymentInstruments$lambda$17(InstrumentsSheet instrumentsSheet) {
        View view;
        if (DirectPaymentBL.getInstance().isPGOverlayFlow() && MerchantBL.getMerchantInstance().getPgOverlayPromoFlow() == null) {
            instrumentsSheet.setScrollViewToolbarVisibility(instrumentsSheet.getMCashierSheetBinding$nativesdk_release().disclaimerMessageContainerInstrumentSheet.getTop());
        } else {
            PaytmBaseView walletView = instrumentsSheet.getWalletView();
            instrumentsSheet.setScrollViewToolbarVisibility(((walletView == null || (view = walletView.getView()) == null) ? 0 : view.getTop()) + instrumentsSheet.getMCashierSheetBinding$nativesdk_release().bToolbar.getTop());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAllowedItineraryWebViewUrl(String urlString) {
        Uri uri;
        String scheme;
        String host;
        if (urlString != null && !StringsKt.isBlank(urlString) && (scheme = (uri = Uri.parse(StringsKt.trim((CharSequence) urlString).toString())).getScheme()) != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = scheme.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null || this.disallowedItineraryWebViewSchemes.contains(lowerCase)) {
                return false;
            }
            if (Intrinsics.areEqual(lowerCase, "about") && StringsKt.equals("blank", uri.getSchemeSpecificPart(), true)) {
                return true;
            }
            if ((Intrinsics.areEqual(lowerCase, "https") || Intrinsics.areEqual(lowerCase, "http")) && (host = uri.getHost()) != null) {
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase2 = host.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 != null && lowerCase2.length() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean isOffersAvailable() {
        return OfferPromoUtils.getSetBankOfferAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$4(InstrumentsSheet instrumentsSheet, InstrumentsUIData instrumentsUIData) {
        LogUtility.d("TestingDelay", "Instruments processed " + System.currentTimeMillis());
        if (instrumentsUIData != null) {
            if (instrumentsSheet.isFraudViewToBeShown) {
                instrumentsSheet.getFraudViewHandler().removeCallbacksAndMessages(null);
            }
            instrumentsSheet.inflatePaymentInstruments(instrumentsUIData);
            instrumentsSheet.scheduleItineraryBannerIfNeeded();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7(InstrumentsSheet instrumentsSheet) {
        DirectPaymentBL.getInstance().setHeaderBottomY(((int) instrumentsSheet.getMCashierSheetBinding$nativesdk_release().customComposeHeaderToolbar.getY()) + instrumentsSheet.getMCashierSheetBinding$nativesdk_release().customComposeHeaderToolbar.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openSubsDetailInfoBottomSheet() {
        SubsCriptionDetailsBsheet subsCriptionDetailsBsheet = new SubsCriptionDetailsBsheet();
        subsCriptionDetailsBsheet.setArguments(new Bundle());
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        subsCriptionDetailsBsheet.show(childFragmentManager, SubsCriptionDetailsBsheet.class.getSimpleName());
    }

    private final void removePayOptionsMargin() {
        ViewGroup.LayoutParams layoutParams = getMCashierSheetBinding$nativesdk_release().llPgInstruments.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(16, 0, 16, 0);
        getMCashierSheetBinding$nativesdk_release().llPgInstruments.setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLayout$lambda$13(InstrumentsSheet instrumentsSheet) {
        LinearLayout linearLayout = instrumentsSheet.getMCashierSheetBinding$nativesdk_release().llPgInstruments;
        if (linearLayout != null) {
            linearLayout.invalidate();
        }
        LinearLayout linearLayout2 = instrumentsSheet.getMCashierSheetBinding$nativesdk_release().llPgInstruments;
        if (linearLayout2 != null) {
            linearLayout2.requestLayout();
        }
    }

    private final void scheduleItineraryBannerIfNeeded() {
        if (this.nativeItineraryAttached) {
            return;
        }
        if (this.isFraudViewToBeShown || shouldShowFraudView()) {
            this.isFraudViewToBeShown = true;
            getFraudViewHandler().removeCallbacksAndMessages(null);
            getFraudViewHandler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.XR9Xco
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.showFraudView();
                }
            }, 350L);
        }
    }

    private final void setScrollViewToolbarVisibility(int y10) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        getMCashierSheetBinding$nativesdk_release().scrollView.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.IMpOqqn
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return InstrumentsSheet.setScrollViewToolbarVisibility$lambda$18(booleanRef, view, motionEvent);
            }
        });
        getMCashierSheetBinding$nativesdk_release().scrollView.setOnScrollChangeListener(new NestedScrollView.N1vNRFSd() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.PGzD6265
            @Override // androidx.core.widget.NestedScrollView.N1vNRFSd
            public final void eszJ2B0a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
                InstrumentsSheet.setScrollViewToolbarVisibility$lambda$19(booleanRef, this, nestedScrollView, i10, i11, i12, i13);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0011  */
    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    public static final boolean setScrollViewToolbarVisibility$lambda$18(Ref.BooleanRef booleanRef, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            booleanRef.element = true;
        } else if (actionMasked == 1) {
            booleanRef.element = false;
        } else if (actionMasked == 2) {
            booleanRef.element = true;
        } else if (actionMasked == 3) {
            booleanRef.element = false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setScrollViewToolbarVisibility$lambda$19(Ref.BooleanRef booleanRef, InstrumentsSheet instrumentsSheet, NestedScrollView v10, int i10, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if ((i13 - i11 > 12 || i11 - i13 > 12) && booleanRef.element) {
            PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel = instrumentsSheet.toolbarViewModel;
            if (paymentHeaderSummaryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarViewModel");
                paymentHeaderSummaryViewModel = null;
            }
            paymentHeaderSummaryViewModel.setShowDetails(false);
        }
    }

    private final void setupComposeToolbar() {
        getMCashierSheetBinding$nativesdk_release().customComposeHeaderToolbar.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1243130090, true, new C26971()));
    }

    private final boolean shouldShowFraudView() {
        return ((MerchantBL.getMerchantInstance().getVerticalAdditionalInfoModel() == null || TextUtils.isEmpty(MerchantBL.getMerchantInstance().getVerticalAdditionalInfoModel().getItineraryDisplayURL())) && DirectPaymentBL.getInstance().getItineraryDisplayURL() == null) ? false : true;
    }

    private final void showCorouselBankOfferLayout() {
        getMCashierSheetBinding$nativesdk_release().clBankOffersCorousal.getRoot().setVisibility(0);
        RecyclerView recyclerView = this.mRvBankOffersCorousal;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView recyclerView2 = this.mRvBankOffersCorousal;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(new BankOffersBottomSheet.BankOffersAdapter(true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFraudView() {
        String itineraryDisplayURL;
        String itineraryDisplayURL2 = DirectPaymentBL.getInstance().getItineraryDisplayURL();
        if (itineraryDisplayURL2 != null) {
            displayItineraryURL(itineraryDisplayURL2);
        }
        VerticalAdditionalInfoModel verticalAdditionalInfoModel = MerchantBL.getMerchantInstance().getVerticalAdditionalInfoModel();
        if (verticalAdditionalInfoModel != null && (itineraryDisplayURL = verticalAdditionalInfoModel.getItineraryDisplayURL()) != null) {
            displayItineraryURL(itineraryDisplayURL);
        }
        getMCashierSheetBinding$nativesdk_release().orderDetails.setVisibility(8);
    }

    private final void showListBankOfferLayout() {
        getMCashierSheetBinding$nativesdk_release().clBankOffersStrip.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1198937677, true, new C26981()));
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public View addCategoryInstrumentView(View view, Integer index) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (index == null) {
            getMCashierSheetBinding$nativesdk_release().llPgInstruments.addView(view);
            return view;
        }
        getMCashierSheetBinding$nativesdk_release().llPgInstruments.addView(view, index.intValue());
        return view;
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public View addDisableCategoryInstrumentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getMCashierSheetBinding$nativesdk_release().llPgDisableInstruments.addView(view);
        return view;
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public View addMorePaymentInstrumentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getMCashierSheetBinding$nativesdk_release().llPgMorePaymentInstruments.addView(view);
        return view;
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void addPaymentInstruments(boolean addMoneyInstruments) {
        InstrumentSheetViewModel instrumentSheetViewModel = this.mInstrumentSheetViewModel;
        if (instrumentSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentSheetViewModel");
            instrumentSheetViewModel = null;
        }
        instrumentSheetViewModel.addPaymentViews(addMoneyInstruments);
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void addViewInScrollView(View view, boolean showSeparator, ViewGroup parentView) {
        ViewGroup llPgInstruments;
        View viewById;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("layout_inflater") : null;
        LayoutInflater layoutInflater = systemService instanceof LayoutInflater ? (LayoutInflater) systemService : null;
        if (parentView == null) {
            llPgInstruments = getMCashierSheetBinding$nativesdk_release().llPgInstruments;
            Intrinsics.checkNotNullExpressionValue(llPgInstruments, "llPgInstruments");
        } else {
            llPgInstruments = parentView;
        }
        int separatorLayout = getSeparatorLayout(parentView);
        if (layoutInflater != null) {
            layoutInflater.inflate(separatorLayout, llPgInstruments, false);
        }
        View viewInflate = layoutInflater != null ? layoutInflater.inflate(R.layout.renew_message_view, llPgInstruments, false) : null;
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(view);
        }
        llPgInstruments.addView(view);
        try {
            viewById = ((ConstraintLayout) view).getViewById(R.id.cl_wallet_view);
        } catch (Exception e10) {
            LogUtility.e(TAG, "InstrumentsSheet java.lang.Exception: " + e10.getMessage());
            viewById = null;
        }
        if (!showSeparator && viewById == null) {
            llPgInstruments.addView(viewInflate);
        }
        if (showSeparator) {
            View viewInflate2 = layoutInflater != null ? layoutInflater.inflate(separatorLayout, llPgInstruments, false) : null;
            llPgInstruments.addView(layoutInflater != null ? layoutInflater.inflate(R.layout.renew_message_view, llPgInstruments, false) : null);
            llPgInstruments.addView(viewInflate2);
        }
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void disableAccessibility() {
        NestedScrollView nestedScrollView = this.mScrollView;
        if (nestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mScrollView");
            nestedScrollView = null;
        }
        nestedScrollView.setImportantForAccessibility(4);
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void enableAccessibility() {
        NestedScrollView nestedScrollView = this.mScrollView;
        if (nestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mScrollView");
            nestedScrollView = null;
        }
        nestedScrollView.setImportantForAccessibility(1);
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void fetchAllPaymentOffers(CJPayMethodResponse cjPayMethodResponse) {
        Body body;
        Body body2;
        Body body3;
        TextView textView = null;
        ArrayList<PaymentOffer> flattenUnifiedOffer = OfferPromoUtils.getFlattenUnifiedOffer((cjPayMethodResponse == null || (body3 = cjPayMethodResponse.getBody()) == null) ? null : body3.getUnifiedOffers());
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_STRIP_LOADED, String.valueOf(flattenUnifiedOffer != null ? Integer.valueOf(flattenUnifiedOffer.size()) : null)));
        }
        boolean z10 = false;
        if (flattenUnifiedOffer.isEmpty()) {
            if (!SDKUtility.isAppInvokeFlow()) {
                OfferPromoUtils.getSetBankOfferAvailable();
                return;
            }
            if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null) {
                return;
            }
            DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
            SimplifiedUnifiedOffers simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers();
            if ((simplifiedUnifiedOffers != null ? simplifiedUnifiedOffers.getPromoDetails() : null) != null && ExtensionsKt.isNotNullNotBlank(MerchantBL.getMerchantInstance().getToken())) {
                z10 = true;
            }
            directPaymentBL.setBankOffersAvailable(z10);
            return;
        }
        this.bankOffersBottomSheet = new BankOffersBottomSheet();
        if (!SDKUtility.isAppInvokeFlow()) {
            DirectPaymentBL.getInstance().setBankOffersAvailable(true);
        } else if (cjPayMethodResponse != null && (body2 = cjPayMethodResponse.getBody()) != null) {
            DirectPaymentBL directPaymentBL2 = DirectPaymentBL.getInstance();
            SimplifiedUnifiedOffers simplifiedUnifiedOffers2 = body2.getSimplifiedUnifiedOffers();
            if ((simplifiedUnifiedOffers2 != null ? simplifiedUnifiedOffers2.getPromoDetails() : null) != null && ExtensionsKt.isNotNullNotBlank(MerchantBL.getMerchantInstance().getToken())) {
                z10 = true;
            }
            directPaymentBL2.setBankOffersAvailable(z10);
        }
        TextView textView2 = this.mTvShowOfferArrow;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvShowOfferArrow");
            textView2 = null;
        }
        ExtensionsKt.setSafeOnClickListener(textView2, new Function1() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InstrumentsSheet.fetchAllPaymentOffers$lambda$11(this.njNibPNp, (View) obj);
            }
        });
        if (!DirectPaymentBL.getInstance().isPGOverlayFlow()) {
            showListBankOfferLayout();
            return;
        }
        PGOverlayPromoFlow pgOverlayPromoFlow = MerchantBL.getMerchantInstance().getPgOverlayPromoFlow();
        if (pgOverlayPromoFlow == null) {
            showCorouselBankOfferLayout();
            return;
        }
        Boolean boolIsCarouselListViewDisable = pgOverlayPromoFlow.isCarouselListViewDisable();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolIsCarouselListViewDisable, bool)) {
            showCorouselBankOfferLayout();
            return;
        }
        this.bankOffersBottomSheet = new BankOffersBottomSheet();
        showListBankOfferLayout();
        if (!Intrinsics.areEqual(pgOverlayPromoFlow.isPromoListingAutoPopup(), bool) || DirectPaymentBL.getInstance().isAutoPopUPForOfferListShown()) {
            return;
        }
        TextView textView3 = this.mTvShowOfferArrow;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvShowOfferArrow");
        } else {
            textView = textView3;
        }
        textView.performClick();
        DirectPaymentBL.getInstance().setAutoPopUPForOfferListShown(true);
    }

    public final NativeInstrumentCashierSheetBinding getMCashierSheetBinding$nativesdk_release() {
        NativeInstrumentCashierSheetBinding nativeInstrumentCashierSheetBinding = this.mCashierSheetBinding;
        if (nativeInstrumentCashierSheetBinding != null) {
            return nativeInstrumentCashierSheetBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCashierSheetBinding");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public LinearLayout getParentView() {
        LinearLayout llPgInstruments = getMCashierSheetBinding$nativesdk_release().llPgInstruments;
        Intrinsics.checkNotNullExpressionValue(llPgInstruments, "llPgInstruments");
        return llPgInstruments;
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void hideLoader() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.InstrumentActivity");
        View viewFindViewById = ((InstrumentActivity) activity).findViewById(R.id.disableClickView);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setClickable(false);
        }
        LottieAnimationView dotProgressBar = getMCashierSheetBinding$nativesdk_release().dotProgressBar;
        Intrinsics.checkNotNullExpressionValue(dotProgressBar, "dotProgressBar");
        ExtensionsKt.stopLoaderAnimation(dotProgressBar);
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void hybridFlowInstrumentsUiRefresh() {
        WalletView walletView;
        View view;
        try {
            getMCashierSheetBinding$nativesdk_release().llPgInstruments.setLayoutTransition(null);
            PaytmBaseView walletView2 = getWalletView();
            ViewParent parent = (walletView2 == null || (view = walletView2.getView()) == null) ? null : view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                PaytmBaseView walletView3 = getWalletView();
                viewGroup.removeView(walletView3 != null ? walletView3.getView() : null);
            }
            getMCashierSheetBinding$nativesdk_release().llPgInstruments.setLayoutTransition(new LayoutTransition());
            View viewFindViewWithTag = getMCashierSheetBinding$nativesdk_release().llPgInstruments.findViewWithTag(Constants.KEY_PAYTM_FEATURED);
            if (DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
                if (getIsWalletOnlyInstrumentAvailableInPaytmInstrument() && viewFindViewWithTag != null) {
                    viewFindViewWithTag.setVisibility(8);
                }
                LinearLayout linearLayout = getMCashierSheetBinding$nativesdk_release().llPgInstruments;
                PaytmBaseView walletView4 = getWalletView();
                linearLayout.addView(walletView4 != null ? walletView4.getView() : null, 0);
                PaytmBaseView walletView5 = getWalletView();
                walletView = walletView5 instanceof WalletView ? (WalletView) walletView5 : null;
                if (walletView != null) {
                    walletView.showHideBorder(true);
                    return;
                }
                return;
            }
            if (viewFindViewWithTag != null) {
                viewFindViewWithTag.setVisibility(0);
            }
            LinearLayout linearLayout2 = viewFindViewWithTag != null ? (LinearLayout) viewFindViewWithTag.findViewById(R.id.ll_sub_child) : null;
            if (linearLayout2 != null) {
                PaytmBaseView walletView6 = getWalletView();
                linearLayout2.addView(walletView6 != null ? walletView6.getView() : null, 0);
            }
            PaytmBaseView walletView7 = getWalletView();
            walletView = walletView7 instanceof WalletView ? (WalletView) walletView7 : null;
            if (walletView != null) {
                walletView.showHideBorder(false);
            }
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            if (localizedMessage != null) {
                LogUtility.d("parent crash", localizedMessage);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void inflatePaymentInstruments(InstrumentsUIData instrumentsUIData) {
        Intrinsics.checkNotNullParameter(instrumentsUIData, "instrumentsUIData");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LottieAnimationView dotProgressBar = getMCashierSheetBinding$nativesdk_release().dotProgressBar;
        Intrinsics.checkNotNullExpressionValue(dotProgressBar, "dotProgressBar");
        ExtensionsKt.stopLoaderAnimation(dotProgressBar);
        if (this.removeAllViews) {
            getMCashierSheetBinding$nativesdk_release().llPgInstruments.removeAllViews();
            getMCashierSheetBinding$nativesdk_release().llPgMorePaymentInstruments.removeAllViews();
            getMCashierSheetBinding$nativesdk_release().llPgDisableInstruments.removeAllViews();
            this.removeAllViews = false;
        }
        super.inflatePaymentInstruments(instrumentsUIData);
        Group gBottomLogo = getMCashierSheetBinding$nativesdk_release().gBottomLogo;
        Intrinsics.checkNotNullExpressionValue(gBottomLogo, "gBottomLogo");
        ExtensionsKt.visible(gBottomLogo);
        getMCashierSheetBinding$nativesdk_release().llPgInstruments.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.RkdvoZ
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                InstrumentsSheet.inflatePaymentInstruments$lambda$17(this.njNibPNp);
            }
        });
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        NativeSdkLoadTimeTrace nativeSdkLoadTimeTrace = NativeSdkLoadTimeTrace.INSTANCE;
        nativeSdkLoadTimeTrace.sendTimeTakenEvent(NativeSdkLoadTimeTrace.INSTRUMENTS_INFLATED, jCurrentTimeMillis2 - jCurrentTimeMillis);
        nativeSdkLoadTimeTrace.sendLoadTimeEvent(NativeSdkLoadTimeTrace.TOTAL_LOAD_TIME, jCurrentTimeMillis2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof SetOnCashierSheetListener) {
            this.setOnCashierSheetListener = (SetOnCashierSheetListener) context;
        }
    }

    @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener
    public void onChangeBottomSheet() {
        dismiss();
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            activity.getWindow().setSoftInputMode(3);
        }
        this.bankOffersBottomSheet = new BankOffersBottomSheet();
        DirectPaymentBL.getInstance().setBankOffersAvailable(isOffersAvailable());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OnPayMethodSelectedListener onPayMethodSelectedListener = this.mPayMethodSelectedListener;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        this.mInstrumentSheetViewModel = (InstrumentSheetViewModel) new KpPYc30(this, new InstrumentViewModelFactory(onPayMethodSelectedListener, this, false, "", this, (Application) applicationContext)).eszJ2B0a(InstrumentSheetViewModel.class);
        setMCashierSheetBinding$nativesdk_release((NativeInstrumentCashierSheetBinding) androidx.databinding.W7Cnq5.oZ7qYn(getLayoutInflater(), R.layout.native_instrument_cashier_sheet, container, false));
        this.toolbarViewModel = (PaymentHeaderSummaryViewModel) new KpPYc30(this).eszJ2B0a(PaymentHeaderSummaryViewModel.class);
        SDKUtility.applyLinkQueryMetadata();
        PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel = this.toolbarViewModel;
        if (paymentHeaderSummaryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarViewModel");
            paymentHeaderSummaryViewModel = null;
        }
        paymentHeaderSummaryViewModel.initializeToolbarValue();
        PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel2 = this.toolbarViewModel;
        if (paymentHeaderSummaryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarViewModel");
            paymentHeaderSummaryViewModel2 = null;
        }
        paymentHeaderSummaryViewModel2.setShowDetails(false);
        PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel3 = this.toolbarViewModel;
        if (paymentHeaderSummaryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarViewModel");
            paymentHeaderSummaryViewModel3 = null;
        }
        paymentHeaderSummaryViewModel3.syncLinkDescriptionFromMerchant();
        PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel4 = this.toolbarViewModel;
        if (paymentHeaderSummaryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarViewModel");
            paymentHeaderSummaryViewModel4 = null;
        }
        paymentHeaderSummaryViewModel4.fetchLinkInfoIfNeeded();
        PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel5 = this.toolbarViewModel;
        if (paymentHeaderSummaryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarViewModel");
            paymentHeaderSummaryViewModel5 = null;
        }
        paymentHeaderSummaryViewModel5.setShowDetails(false);
        setupComposeToolbar();
        getMCashierSheetBinding$nativesdk_release().customComposeHeaderToolbar.addOnLayoutChangeListener(this.headerToolbarLayoutChangeListener);
        if (DirectPaymentBL.getInstance().getCommonReviewViewListener() != null) {
            CommonReviewViewListener commonReviewViewListener = DirectPaymentBL.getInstance().getCommonReviewViewListener();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            View itineraryReviewView = commonReviewViewListener.setItineraryReviewView(contextRequireContext);
            if (itineraryReviewView != null) {
                this.nativeItineraryAttached = true;
                getMCashierSheetBinding$nativesdk_release().orderDetails.setVisibility(0);
                getMCashierSheetBinding$nativesdk_release().orderDetails.addView(itineraryReviewView);
                getMCashierSheetBinding$nativesdk_release().webLayout.setVisibility(8);
                removePayOptionsMargin();
            } else if (shouldShowFraudView()) {
                this.isFraudViewToBeShown = true;
            }
        } else if (shouldShowFraudView()) {
            this.isFraudViewToBeShown = true;
        } else {
            getMCashierSheetBinding$nativesdk_release().orderDetails.setVisibility(8);
            getMCashierSheetBinding$nativesdk_release().webLayout.setVisibility(8);
        }
        View root = getMCashierSheetBinding$nativesdk_release().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.mScrollView = getMCashierSheetBinding$nativesdk_release().scrollView;
        if (getContext() == null) {
            return root;
        }
        setMClTpvFlowLayout((ConstraintLayout) root.findViewById(R.id.included_tpv_flow_layout_Visibility));
        this.upiLimitExhaustLayout = (ConstraintLayout) root.findViewById(R.id.included_upi_limit_exhaust_layout_Visibility);
        setMGridPaymentOptionView(getMCashierSheetBinding$nativesdk_release().gridPaymentOptionView);
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        this.mHybridPaymentTextView = new HybridPaymentTextView(context2);
        NativeInstrumentCashierSheetBinding mCashierSheetBinding$nativesdk_release = getMCashierSheetBinding$nativesdk_release();
        InstrumentSheetViewModel instrumentSheetViewModel = this.mInstrumentSheetViewModel;
        if (instrumentSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentSheetViewModel");
            instrumentSheetViewModel = null;
        }
        mCashierSheetBinding$nativesdk_release.setInstrumentSheetViewModel(instrumentSheetViewModel);
        setTvPayUsingCashierAcctNum((TextView) root.findViewById(R.id.tv_please_ensure_text));
        this.tvUpiLimitExhaustMessage = (TextView) root.findViewById(R.id.tvUpiLimitErrorMessage);
        showTVPNoteMsg();
        if (PaymentCalcUtils.isUpiOverAllLimitExhaust()) {
            ConstraintLayout constraintLayout = this.upiLimitExhaustLayout;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiLimitExhaustLayout");
                constraintLayout = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) constraintLayout.getLayoutParams();
            ConstraintLayout constraintLayout2 = this.upiLimitExhaustLayout;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiLimitExhaustLayout");
                constraintLayout2 = null;
            }
            constraintLayout2.setLayoutParams(marginLayoutParams);
            ConstraintLayout constraintLayout3 = this.upiLimitExhaustLayout;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiLimitExhaustLayout");
                constraintLayout3 = null;
            }
            constraintLayout3.invalidate();
            ConstraintLayout constraintLayout4 = this.upiLimitExhaustLayout;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiLimitExhaustLayout");
                constraintLayout4 = null;
            }
            constraintLayout4.setVisibility(0);
            TextView textView = this.tvUpiLimitExhaustMessage;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvUpiLimitExhaustMessage");
                textView = null;
            }
            textView.setText((CharSequence) DirectPaymentBL.getInstance().getBhimUpiLimitInfoRemainingLimit().second);
        }
        if (!DirectPaymentBL.getInstance().isStaticQrFlow()) {
            getMCashierSheetBinding$nativesdk_release().gMainToolbar.setVisibility(8);
        }
        this.mTvShowOfferArrow = (TextView) root.findViewById(R.id.tv_show_all_bank_offers);
        this.mRvBankOffersCorousal = (RecyclerView) root.findViewById(R.id.rv_bank_offers);
        InstrumentSheetViewModel instrumentSheetViewModel2 = this.mInstrumentSheetViewModel;
        if (instrumentSheetViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentSheetViewModel");
            instrumentSheetViewModel2 = null;
        }
        instrumentSheetViewModel2.getInstrumentViewList().observe(getViewLifecycleOwner(), new InstrumentsSheet$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.GMtmhHQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InstrumentsSheet.onCreateView$lambda$4(this.njNibPNp, (InstrumentsUIData) obj);
            }
        }));
        handleBankOffersAndViews();
        if (!TextUtils.isEmpty(this.warningMessage)) {
            final DisclaimerMessageView disclaimerMessageContainerInstrumentSheet = getMCashierSheetBinding$nativesdk_release().disclaimerMessageContainerInstrumentSheet;
            Intrinsics.checkNotNullExpressionValue(disclaimerMessageContainerInstrumentSheet, "disclaimerMessageContainerInstrumentSheet");
            disclaimerMessageContainerInstrumentSheet.setDisclaimerText(this.warningMessage);
            disclaimerMessageContainerInstrumentSheet.showDisclaimer();
            ImageView imageView = getMCashierSheetBinding$nativesdk_release().disclaimerMessageContainerInstrumentSheet.getBinding().ivCloseMessage;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.Jg4Z0Io9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        disclaimerMessageContainerInstrumentSheet.hideDisclaimer();
                    }
                });
            }
        }
        if (DirectPaymentBL.getInstance().isPGOverlayFlow()) {
            getMCashierSheetBinding$nativesdk_release().gMainToolbar.setVisibility(8);
            if (DirectPaymentBL.getInstance().storeCashRedeemPointsAvailable()) {
                Context context3 = getContext();
                Intrinsics.checkNotNull(context3);
                string = context3.getString(R.string.pg_pay_remaining_overlay);
            } else {
                Context context4 = getContext();
                Intrinsics.checkNotNull(context4);
                string = context4.getString(R.string.pg_header_payment_info, AmountFormatUtils.priceWithDecimal(PaymentCalcUtils.getDiffAmount()));
            }
            Intrinsics.checkNotNull(string);
            getMCashierSheetBinding$nativesdk_release().llPgInstruments.setLayoutTransition(null);
            getMCashierSheetBinding$nativesdk_release().llPgDisableInstruments.setLayoutTransition(null);
        }
        if (DirectPaymentBL.getInstance().isStaticQrFlow()) {
            hideBankOfferStrip();
        }
        return root;
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet, androidx.fragment.app.Fragment
    public void onDestroy() {
        SetOnCashierSheetListener setOnCashierSheetListener = this.setOnCashierSheetListener;
        if (setOnCashierSheetListener != null) {
            Intrinsics.checkNotNull(setOnCashierSheetListener);
            setOnCashierSheetListener.onCashierSheetDismiss();
        }
        super.onDestroy();
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet, androidx.fragment.app.Fragment
    public void onDestroyView() {
        getFraudViewHandler().removeCallbacksAndMessages(null);
        getMCashierSheetBinding$nativesdk_release().customComposeHeaderToolbar.removeOnLayoutChangeListener(this.headerToolbarLayoutChangeListener);
        super.onDestroyView();
    }

    @Override // net.one97.paytm.nativesdk.paymethods.listeners.CashierInstrumentListner
    public void onFetchBalance(String secondaryInfo) {
        Intrinsics.checkNotNullParameter(secondaryInfo, "secondaryInfo");
    }

    @Override // net.one97.paytm.nativesdk.common.view.adapter.GridPaymentOptionAdapter.GridPaymentOptionClickListener
    public void onGridItemClick(GridPaymentOptionItem paymentOptionItem) {
        Intrinsics.checkNotNullParameter(paymentOptionItem, "paymentOptionItem");
        disableAccessibility();
        executeGridItemClick(paymentOptionItem);
        toggleProceedButtonOnView(false);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.NetworkUnavailable
    public void onNetworkUnavailable(Request<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        view.post(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                InstrumentsSheet.onViewCreated$lambda$7(this.njNibPNp);
            }
        });
        checkMerchantRemainingLimit();
        scheduleItineraryBannerIfNeeded();
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void openSubscriptionDetailsBsheet(boolean fromUpiPush, VpaBankAccountDetail vpaDetail, String paySecurelyText, SubsCriptionDetailsBsheet.SubscriptionDetailsListener listener) {
        SubsCriptionDetailsBsheet subsCriptionDetailsBsheet = new SubsCriptionDetailsBsheet();
        Bundle bundle = new Bundle();
        bundle.putBoolean(SDKConstants.UPI_PUSH, fromUpiPush);
        bundle.putString("PAY_BUTTON_TEXT", paySecurelyText);
        if (vpaDetail != null) {
            bundle.putSerializable("VPA_DETAIL", vpaDetail);
        }
        subsCriptionDetailsBsheet.setArguments(bundle);
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        subsCriptionDetailsBsheet.show(childFragmentManager, SubsCriptionDetailsBsheet.class.getSimpleName());
        if (listener != null) {
            subsCriptionDetailsBsheet.setCallbackListener(listener);
        }
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public NestedScrollView provideScrollView() {
        NestedScrollView scrollView = getMCashierSheetBinding$nativesdk_release().scrollView;
        Intrinsics.checkNotNullExpressionValue(scrollView, "scrollView");
        return scrollView;
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void removeAllViews() {
        this.removeAllViews = true;
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void requestLayout() {
        super.requestLayout();
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.LksRT6
            @Override // java.lang.Runnable
            public final void run() {
                InstrumentsSheet.requestLayout$lambda$13(this.njNibPNp);
            }
        }, 300L);
    }

    public final void setMCashierSheetBinding$nativesdk_release(NativeInstrumentCashierSheetBinding nativeInstrumentCashierSheetBinding) {
        Intrinsics.checkNotNullParameter(nativeInstrumentCashierSheetBinding, "<set-?>");
        this.mCashierSheetBinding = nativeInstrumentCashierSheetBinding;
    }

    public final void setOverlayPayButtonListener(PGOverlay.InstrumentsSheetCallback listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mInstrumentsSheetCallback = listener;
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void showLoader() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.InstrumentActivity");
        View viewFindViewById = ((InstrumentActivity) activity).findViewById(R.id.disableClickView);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setClickable(true);
        }
        LottieAnimationView dotProgressBar = getMCashierSheetBinding$nativesdk_release().dotProgressBar;
        Intrinsics.checkNotNullExpressionValue(dotProgressBar, "dotProgressBar");
        ExtensionsKt.startLoaderAnimation(dotProgressBar);
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void showUpiEncouragementStrip(boolean showUpiEncouragementStrip, String issuingBankRegional, boolean isOfferAvailable, String offertext, UpiEncouragementStripListener upiEncouragementStripListener) {
        Intrinsics.checkNotNullParameter(offertext, "offertext");
        InstrumentSheetViewModel instrumentSheetViewModel = this.mInstrumentSheetViewModel;
        if (instrumentSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentSheetViewModel");
            instrumentSheetViewModel = null;
        }
        instrumentSheetViewModel.getUpiPayOptionVisibility().set(showUpiEncouragementStrip ? 0 : 8);
        if (upiEncouragementStripListener != null) {
            TextView upiPayText = getMCashierSheetBinding$nativesdk_release().upiPayOption.upiPayText;
            Intrinsics.checkNotNullExpressionValue(upiPayText, "upiPayText");
            upiPayText.setMovementMethod(LinkMovementMethod.getInstance());
            Context contextRequireContext = requireContext();
            if (issuingBankRegional == null) {
                issuingBankRegional = "";
            }
            upiPayText.setText(ViewKeyboardUtils.getUPIEncouragementStripSpannable$default(contextRequireContext, issuingBankRegional, isOfferAvailable, upiEncouragementStripListener, false, 16, null));
        }
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void toggleHybridTextView() {
        if (this.mCashierSheetBinding != null) {
            if (!PaymentCalcUtils.isHybridCase()) {
                getMCashierSheetBinding$nativesdk_release().llPgInstruments.removeView(this.mHybridPaymentTextView);
                return;
            }
            PaytmBaseView walletView = getWalletView();
            if (walletView == null || getMCashierSheetBinding$nativesdk_release().llPgInstruments.indexOfChild(walletView.getView()) != 0) {
                return;
            }
            HybridPaymentTextView hybridPaymentTextView = this.mHybridPaymentTextView;
            if (hybridPaymentTextView != null) {
                hybridPaymentTextView.setAmount(AmountFormatUtils.priceWithDecimal(PaymentCalcUtils.getDiffAmount()));
            }
            getMCashierSheetBinding$nativesdk_release().llPgInstruments.removeView(this.mHybridPaymentTextView);
            getMCashierSheetBinding$nativesdk_release().llPgInstruments.addView(this.mHybridPaymentTextView, 1);
        }
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void toggleProceedButtonOnView(boolean visibility) {
        PGOverlay.InstrumentsSheetCallback instrumentsSheetCallback = this.mInstrumentsSheetCallback;
        if (instrumentsSheetCallback != null) {
            instrumentsSheetCallback.toggleProceedButtonOnView(visibility);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        this.mPayMethodSelectedListener = activity instanceof OnPayMethodSelectedListener ? (OnPayMethodSelectedListener) activity : null;
    }

    private final void dismiss() {
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void hideBankOfferStrip() {
    }

    public final void refreshUpiView() {
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void showHiddenInstruments() {
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet
    public void updateTotalAmount(String amount) {
    }
}
