package net.one97.paytm.nativesdk.paymethods.viewmodel;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.ZTkvew3;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.PublicKeyRequest;
import net.one97.paytm.nativesdk.Utils.UILoggerUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.SavedMandateBanksItem;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper;
import net.one97.paytm.nativesdk.common.model.AccountBalance;
import net.one97.paytm.nativesdk.common.model.BalanceInfo;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.GroupPayOptionsPriorities;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.IsActive;
import net.one97.paytm.nativesdk.common.model.IsDisabled;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.viewmodel.BaseNativeViewModel;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.paytmIntent.view.PaytmIntentView;
import net.one97.paytm.nativesdk.instruments.upicircle.UpiCircleInstrumentRules;
import net.one97.paytm.nativesdk.instruments.upipush.UpiTpvOnboardingCtaPolicy;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceMeta;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.nativesdk.payment.PaymentOptionOrderingManager;
import net.one97.paytm.nativesdk.paymethods.listeners.CashierInstrumentListner;
import net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnPayMethodSelectedListener;
import net.one97.paytm.nativesdk.paymethods.model.InstrumentsUIData;
import net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView;
import net.one97.paytm.nativesdk.trace.NativeSdkLoadTimeTrace;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 \u0084\u00012\u00020\u0001:\u0002\u0084\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0015J\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0013J\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0013J1\u0010$\u001a\u00020\u00112\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020 0\u001fj\b\u0012\u0004\u0012\u00020 `!2\b\b\u0002\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020\u00112\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0011H\u0002¢\u0006\u0004\b(\u0010\u0015J\u001d\u0010)\u001a\u00020\u00112\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b)\u0010'J'\u0010+\u001a\u00020\u00112\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020*0\u001fj\b\u0012\u0004\u0012\u00020*`!H\u0002¢\u0006\u0004\b+\u0010'J1\u0010,\u001a\u00020\u00112\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020 0\u001fj\b\u0012\u0004\u0012\u00020 `!2\b\b\u0002\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010%J!\u0010.\u001a\u00020\u00112\b\b\u0002\u0010#\u001a\u00020\u00062\u0006\u0010-\u001a\u00020 H\u0002¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020100H\u0016¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0011¢\u0006\u0004\b4\u0010\u0015J\u0017\u00104\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\u0013J\r\u00105\u001a\u00020\u0011¢\u0006\u0004\b5\u0010\u0015JC\u00105\u001a\u00020\u00112\u000e\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001062\u000e\u00109\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001062\b\b\u0002\u0010:\u001a\u00020\u00062\b\b\u0002\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b5\u0010=J\u000f\u0010>\u001a\u00020\u0011H\u0016¢\u0006\u0004\b>\u0010\u0015J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0011¢\u0006\u0004\bA\u0010\u0015R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010CR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010DR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010ER\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010FR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010G\u001a\u0004\bH\u0010IR \u0010K\u001a\b\u0012\u0004\u0012\u0002010J8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0018\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR(\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R(\u0010a\u001a\b\u0012\u0004\u0012\u00020Z0Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010\\\u001a\u0004\bb\u0010^\"\u0004\bc\u0010`R(\u0010d\u001a\b\u0012\u0004\u0012\u00020Z0Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010\\\u001a\u0004\be\u0010^\"\u0004\bf\u0010`R(\u0010g\u001a\b\u0012\u0004\u0012\u00020\b0Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010\\\u001a\u0004\bh\u0010^\"\u0004\bi\u0010`R$\u0010k\u001a\u0004\u0018\u00010j8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0016\u0010q\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010DR\"\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010D\u001a\u0004\br\u0010@\"\u0004\bs\u0010\u0013R\"\u0010t\u001a\u00020Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR)\u0010{\u001a\b\u0012\u0004\u0012\u0002070z8\u0004@\u0004X\u0084\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0085\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/viewmodel/InstrumentSheetViewModel;", "Lnet/one97/paytm/nativesdk/common/viewmodel/BaseNativeViewModel;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnPayMethodSelectedListener;", "payMethodSelectedListener", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;", "mBottomSheetChangeListener", "", "isDisableInstrument", "", "mPaymentMode", "Lnet/one97/paytm/nativesdk/paymethods/listeners/CashierInstrumentListner;", "cashierInstrumentListner", "Landroid/app/Application;", "context", "<init>", "(Lnet/one97/paytm/nativesdk/paymethods/listeners/OnPayMethodSelectedListener;Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;ZLjava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/listeners/CashierInstrumentListner;Landroid/app/Application;)V", "addMoneyInstruments", "", "initialize", "(Z)V", "addMGVInstrument", "()V", "addWalletView", "addUpiWalletView", "addVpas", "getUPIPriority", "()Ljava/lang/String;", "addSavedMandateView", "addMandateView", "initializeEmiParameters", "addPaymentFlowSpecificViews", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "Lkotlin/collections/ArrayList;", "paymentModes", "addMoney", "addPgInstruments", "(Ljava/util/ArrayList;Z)V", "addSortingIndex", "(Ljava/util/ArrayList;)V", "setDefaultInstrumentPriority", "sortPaymentMethods", "Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "addSavedCards", "addPaytmInstruments", "modes", "addGroupPriorityForPaymodes", "(ZLnet/one97/paytm/nativesdk/common/model/PaymentModes;)V", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/nativesdk/paymethods/model/InstrumentsUIData;", "getInstrumentViewList", "()Landroidx/lifecycle/ZKBAd;", "addPaymentViews", "postInstrumentsToUI", "", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "list", "grid", "isFromAppInvokeOtherOption", "", "startTime", "(Ljava/util/List;Ljava/util/List;ZJ)V", "updateIntrumentListHandler", "shouldfollowPriorityOrder", "()Z", "sendGAEvent", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnPayMethodSelectedListener;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;", "Z", "Ljava/lang/String;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/CashierInstrumentListner;", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "Landroidx/lifecycle/AfGFIA;", "mInstrumentViewsList", "Landroidx/lifecycle/AfGFIA;", "getMInstrumentViewsList$nativesdk_release", "()Landroidx/lifecycle/AfGFIA;", "Landroidx/databinding/ObservableInt;", "upiPayOptionVisibility", "Landroidx/databinding/ObservableInt;", "getUpiPayOptionVisibility", "()Landroidx/databinding/ObservableInt;", "setUpiPayOptionVisibility", "(Landroidx/databinding/ObservableInt;)V", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$PostpaidView;", "postpaidView", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$PostpaidView;", "Landroidx/databinding/JQAVH;", "", "mGridVisibility", "Landroidx/databinding/JQAVH;", "getMGridVisibility", "()Landroidx/databinding/JQAVH;", "setMGridVisibility", "(Landroidx/databinding/JQAVH;)V", "includedPostpaidVisibility", "getIncludedPostpaidVisibility", "setIncludedPostpaidVisibility", "includedUpiLimitExhaustVisibility", "getIncludedUpiLimitExhaustVisibility", "setIncludedUpiLimitExhaustVisibility", "upiLimitErrorMessage", "getUpiLimitErrorMessage", "setUpiLimitErrorMessage", "Lnet/one97/paytm/nativesdk/paymethods/viewmodel/InstrumentListHandler;", "instrumentListHandler", "Lnet/one97/paytm/nativesdk/paymethods/viewmodel/InstrumentListHandler;", "getInstrumentListHandler", "()Lnet/one97/paytm/nativesdk/paymethods/viewmodel/InstrumentListHandler;", "setInstrumentListHandler", "(Lnet/one97/paytm/nativesdk/paymethods/viewmodel/InstrumentListHandler;)V", "isGAScreenLoadedSent", "getAddMoneyInstruments", "setAddMoneyInstruments", "vpaCount", "I", "getVpaCount", "()I", "setVpaCount", "(I)V", "", "mInstrumentsList", "Ljava/util/List;", "getMInstrumentsList", "()Ljava/util/List;", "setMInstrumentsList", "(Ljava/util/List;)V", "Lnet/one97/paytm/nativesdk/payment/PaymentOptionOrderingManager;", "paymentOptionOrderingManager", "Lnet/one97/paytm/nativesdk/payment/PaymentOptionOrderingManager;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class InstrumentSheetViewModel extends BaseNativeViewModel {
    private static final String LOG_TAG = "InstrumentSheetViewModel";
    private boolean addMoneyInstruments;
    private final CashierInstrumentListner cashierInstrumentListner;
    private final Application context;
    private androidx.databinding.JQAVH includedPostpaidVisibility;
    private androidx.databinding.JQAVH includedUpiLimitExhaustVisibility;
    private InstrumentListHandler instrumentListHandler;
    private boolean isDisableInstrument;
    private boolean isGAScreenLoadedSent;
    private final OnBottomSheetChangeListener mBottomSheetChangeListener;
    private androidx.databinding.JQAVH mGridVisibility;
    private final AfGFIA mInstrumentViewsList;
    private List<PaymentInstrumentView> mInstrumentsList;
    private String mPaymentMode;
    private OnPayMethodSelectedListener payMethodSelectedListener;
    private PaymentOptionOrderingManager paymentOptionOrderingManager;
    private PaymentInstrumentView.PostpaidView postpaidView;
    private androidx.databinding.JQAVH upiLimitErrorMessage;
    private ObservableInt upiPayOptionVisibility;
    private int vpaCount;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentSheetViewModel$addPaymentViews$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentSheetViewModel$addPaymentViews$1", f = "InstrumentSheetViewModel.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $addMoneyInstruments;
        final /* synthetic */ long $startTime;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ InstrumentSheetViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j10, InstrumentSheetViewModel instrumentSheetViewModel, boolean z10, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$startTime = j10;
            this.this$0 = instrumentSheetViewModel;
            this.$addMoneyInstruments = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$startTime, this.this$0, this.$addMoneyInstruments, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY((QLaNltKD) this.L$0, null, null, new InstrumentSheetViewModel$addPaymentViews$1$deferred$1(this.this$0, this.$addMoneyInstruments, null), 3, null);
                this.label = 1;
                if (zTkvew3AXYSYCVY.rjljd6i(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            NativeSdkLoadTimeTrace.INSTANCE.sendTimeTakenEvent(NativeSdkLoadTimeTrace.VIEWS_ADDED, System.currentTimeMillis() - this.$startTime);
            this.this$0.postInstrumentsToUI();
            new PublicKeyRequest().executePTCRequest(this.this$0.getContext());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public InstrumentSheetViewModel(OnPayMethodSelectedListener onPayMethodSelectedListener, OnBottomSheetChangeListener mBottomSheetChangeListener, boolean z10, String mPaymentMode, CashierInstrumentListner cashierInstrumentListner, Application context) {
        Intrinsics.checkNotNullParameter(mBottomSheetChangeListener, "mBottomSheetChangeListener");
        Intrinsics.checkNotNullParameter(mPaymentMode, "mPaymentMode");
        Intrinsics.checkNotNullParameter(cashierInstrumentListner, "cashierInstrumentListner");
        Intrinsics.checkNotNullParameter(context, "context");
        this.payMethodSelectedListener = onPayMethodSelectedListener;
        this.mBottomSheetChangeListener = mBottomSheetChangeListener;
        this.isDisableInstrument = z10;
        this.mPaymentMode = mPaymentMode;
        this.cashierInstrumentListner = cashierInstrumentListner;
        this.context = context;
        this.mInstrumentViewsList = new AfGFIA();
        this.upiPayOptionVisibility = new ObservableInt(8);
        this.mGridVisibility = new androidx.databinding.JQAVH((Object) 8);
        this.includedPostpaidVisibility = new androidx.databinding.JQAVH((Object) 8);
        this.includedUpiLimitExhaustVisibility = new androidx.databinding.JQAVH((Object) 8);
        this.upiLimitErrorMessage = new androidx.databinding.JQAVH();
        this.mInstrumentsList = new ArrayList();
        this.paymentOptionOrderingManager = new PaymentOptionOrderingManager();
    }

    private final void addGroupPriorityForPaymodes(boolean addMoney, PaymentModes modes) {
        Body body;
        int upiProfile;
        Body body2;
        GroupPayOptionsPriorities groupPayOptionsPriorities;
        int savedMandateBanks;
        Body body3;
        GroupPayOptionsPriorities groupPayOptionsPriorities2;
        ArrayList<PaymentModes> paytmFeatured;
        int paytmFeatured2;
        Body body4;
        GroupPayOptionsPriorities groupPayOptionsPriorities3;
        Body body5;
        GroupedMerchantPayOption merchantPayOption = null;
        if (addMoney) {
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse != null && (body5 = cjPayMethodResponse.getBody()) != null) {
                merchantPayOption = body5.getAddMoneyPayOption();
            }
        } else {
            CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse2 != null && (body = cjPayMethodResponse2.getBody()) != null) {
                merchantPayOption = body.getMerchantPayOption();
            }
        }
        if (merchantPayOption != null && (paytmFeatured = merchantPayOption.getPaytmFeatured()) != null) {
            Iterator<T> it2 = paytmFeatured.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(modes.getDisplayName(), ((PaymentModes) it2.next()).getDisplayName())) {
                    CJPayMethodResponse cjPayMethodResponse3 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                    if (cjPayMethodResponse3 == null || (body4 = cjPayMethodResponse3.getBody()) == null || (groupPayOptionsPriorities3 = body4.getGroupPayOptionsPriorities()) == null || (paytmFeatured2 = groupPayOptionsPriorities3.getPaytmFeatured()) == null) {
                        paytmFeatured2 = 1;
                    }
                    modes.setGroupPriority(paytmFeatured2);
                    return;
                }
            }
        }
        if (Intrinsics.areEqual(modes.getPaymentMode(), "UPI") || Intrinsics.areEqual(modes.getPaymentMode(), "UPI_LITE")) {
            CJPayMethodResponse cjPayMethodResponse4 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse4 == null || (body2 = cjPayMethodResponse4.getBody()) == null || (groupPayOptionsPriorities = body2.getGroupPayOptionsPriorities()) == null || (upiProfile = groupPayOptionsPriorities.getUpiProfile()) == null) {
                upiProfile = 2;
            }
            modes.setGroupPriority(upiProfile);
            return;
        }
        if (Intrinsics.areEqual(modes.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
            CJPayMethodResponse cjPayMethodResponse5 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse5 == null || (body3 = cjPayMethodResponse5.getBody()) == null || (groupPayOptionsPriorities2 = body3.getGroupPayOptionsPriorities()) == null || (savedMandateBanks = groupPayOptionsPriorities2.getSavedMandateBanks()) == null) {
                savedMandateBanks = 4;
            }
            modes.setGroupPriority(savedMandateBanks);
        }
    }

    public static /* synthetic */ void addGroupPriorityForPaymodes$default(InstrumentSheetViewModel instrumentSheetViewModel, boolean z10, PaymentModes paymentModes, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addGroupPriorityForPaymodes");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        instrumentSheetViewModel.addGroupPriorityForPaymodes(z10, paymentModes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addMGVInstrument() {
        ArrayList<PayChannelOptions> payChannelOptions;
        PayChannelOptions payChannelOptions2;
        BalanceInfo balanceInfo;
        AccountBalance accountBalance;
        String value;
        Double doubleOrNull;
        PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PayMethodType.GIFT_VOUCHER);
        if (instrument == null || (payChannelOptions = instrument.getPayChannelOptions()) == null || (payChannelOptions2 = (PayChannelOptions) CollectionsKt.firstOrNull((List) payChannelOptions)) == null || (balanceInfo = payChannelOptions2.getBalanceInfo()) == null || (accountBalance = balanceInfo.getAccountBalance()) == null || (value = accountBalance.getValue()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(value)) == null) {
            return;
        }
        double dDoubleValue = doubleOrNull.doubleValue();
        IsDisabled isDisabled = instrument.getIsDisabled();
        if (isDisabled == null || isDisabled.getStatus() || Double.compare(dDoubleValue, 0) <= 0) {
            return;
        }
        if (Double.compare(dDoubleValue, AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount())) >= 0) {
            this.mInstrumentsList.add(new PaymentInstrumentView.GiftVoucher(instrument, true, false));
        } else {
            this.mInstrumentsList.add(new PaymentInstrumentView.GiftVoucher(instrument, false, false));
        }
    }

    private final void addMandateView() {
        PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PayMethodType.BANK_MANDATE);
        List<PaymentInstrumentView> list = this.mInstrumentsList;
        Intrinsics.checkNotNull(instrument);
        list.add(new PaymentInstrumentView.BankMandateView(instrument, DirectPaymentBL.getInstance().getMandateAccountDetails(), false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPaymentFlowSpecificViews(boolean addMoneyInstruments) {
        CJPayMethodResponse cjPayMethodResponse;
        Body body;
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        if (directPaymentBL == null || (cjPayMethodResponse = directPaymentBL.getCjPayMethodResponse()) == null || (body = cjPayMethodResponse.getBody()) == null) {
            return;
        }
        if (!DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() && addMoneyInstruments) {
            GroupedMerchantPayOption addMoneyPayOption = body.getAddMoneyPayOption();
            if (addMoneyPayOption != null) {
                ArrayList<PaymentModes> paymentModes = addMoneyPayOption.getPaymentModes();
                if (paymentModes != null && !paymentModes.isEmpty()) {
                    addPaytmInstruments(paymentModes, true);
                }
                ArrayList<SavedInstruments> savedInstruments = addMoneyPayOption.getSavedInstruments();
                if (savedInstruments != null && !savedInstruments.isEmpty()) {
                    addSavedCards(savedInstruments);
                }
                PaymentInstrumentView.PostpaidView postpaidView = this.postpaidView;
                if (postpaidView != null) {
                    this.mInstrumentsList.add(postpaidView);
                }
                ArrayList<PaymentModes> paymentModes2 = addMoneyPayOption.getPaymentModes();
                if (paymentModes2 == null || paymentModes2.isEmpty()) {
                    return;
                }
                addPgInstruments(paymentModes2, true);
                return;
            }
            return;
        }
        GroupedMerchantPayOption merchantPayOption = body.getMerchantPayOption();
        if (merchantPayOption != null) {
            ArrayList<PaymentModes> paymentModes3 = merchantPayOption.getPaymentModes();
            if (paymentModes3 != null && !paymentModes3.isEmpty()) {
                addPaytmInstruments$default(this, paymentModes3, false, 2, null);
            }
            ArrayList<SavedInstruments> savedInstruments2 = merchantPayOption.getSavedInstruments();
            if (savedInstruments2 != null && !savedInstruments2.isEmpty()) {
                addSavedCards(savedInstruments2);
            }
            PaymentInstrumentView.PostpaidView postpaidView2 = this.postpaidView;
            if (postpaidView2 != null) {
                this.mInstrumentsList.add(postpaidView2);
            }
            List<SavedMandateBanksItem> savedMandateBanks = merchantPayOption.getSavedMandateBanks();
            if (savedMandateBanks != null && !savedMandateBanks.isEmpty() && DirectPaymentBL.getInstance().isBankMandateEnabled()) {
                addSavedMandateView();
            }
            ArrayList<PaymentModes> paymentModes4 = merchantPayOption.getPaymentModes();
            if (paymentModes4 == null || paymentModes4.isEmpty()) {
                return;
            }
            addPgInstruments$default(this, paymentModes4, false, 2, null);
        }
    }

    public static /* synthetic */ void addPaymentViews$default(InstrumentSheetViewModel instrumentSheetViewModel, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPaymentViews");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        instrumentSheetViewModel.addPaymentViews(z10);
    }

    private final void addPaytmInstruments(ArrayList<PaymentModes> paymentModes, boolean addMoney) {
        this.postpaidView = null;
        Iterator<PaymentModes> it2 = paymentModes.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            PaymentModes next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            PaymentModes paymentModes2 = next;
            addGroupPriorityForPaymodes(addMoney, paymentModes2);
            IsDisabled isDisabled = paymentModes2.getIsDisabled();
            if (isDisabled == null || isDisabled.getMerchantAccept()) {
                IsDisabled isDisabled2 = paymentModes2.getIsDisabled();
                if (isDisabled2 == null || isDisabled2.getUserAccountExist()) {
                    MerchantBL merchantInstance = MerchantBL.getMerchantInstance();
                    if (ExtensionsKt.isNotNullNotBlank(merchantInstance != null ? merchantInstance.getSsoToken() : null)) {
                        MerchantBL merchantInstance2 = MerchantBL.getMerchantInstance();
                        if (ExtensionsKt.isNotNullNotBlank(merchantInstance2 != null ? merchantInstance2.getSsoMobileNumber() : null) || DirectPaymentBL.getInstance().isStaticQrFlow()) {
                            if (StringsKt.equals(paymentModes2.getPaymentMode(), "PPBL", true) && !UpiUtils.isPPBBankUpiAvailable()) {
                                this.mInstrumentsList.add(new PaymentInstrumentView.PaytmBankView(paymentModes2, false));
                                DirectPaymentBL.getInstance().setPaytmOptionExists(true);
                            } else if (StringsKt.equals(paymentModes2.getPaymentMode(), "PAYTM_DIGITAL_CREDIT", true)) {
                                this.postpaidView = new PaymentInstrumentView.PostpaidView(paymentModes2, addMoney, false);
                                DirectPaymentBL.getInstance().setPaytmOptionExists(true);
                            } else if (StringsKt.equals(paymentModes2.getPaymentMode(), "PAYTM_EMI", true) && CardEmiUtils.isToShowPaytmEMIPayOption(paymentModes2) && DirectPaymentBL.getInstance().isStaticQrFlow()) {
                                DirectPaymentBL.getInstance().setPaytmOptionExists(true);
                            }
                        }
                    }
                }
            }
        }
    }

    public static /* synthetic */ void addPaytmInstruments$default(InstrumentSheetViewModel instrumentSheetViewModel, ArrayList arrayList, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPaytmInstruments");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        instrumentSheetViewModel.addPaytmInstruments(arrayList, z10);
    }

    private final void addPgInstruments(ArrayList<PaymentModes> paymentModes, boolean addMoney) {
        addSortingIndex(paymentModes);
        sortPaymentMethods(paymentModes);
        boolean z10 = false;
        for (PaymentModes paymentModes2 : paymentModes) {
            String paymentMode = paymentModes2.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            String lowerCase = paymentMode.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolean z11 = true;
            if (Intrinsics.areEqual(lowerCase, ExtensionsKt.nameToLowercase(PayMethodType.CREDIT_CARD))) {
                IsDisabled isDisabled = paymentModes2.getIsDisabled();
                if (isDisabled == null || !isDisabled.getStatus()) {
                    this.mInstrumentsList.add(new PaymentInstrumentView.CreditCardView(paymentModes2, false));
                }
            } else if (Intrinsics.areEqual(lowerCase, ExtensionsKt.nameToLowercase(PayMethodType.DEBIT_CARD))) {
                IsDisabled isDisabled2 = paymentModes2.getIsDisabled();
                if (isDisabled2 == null || !isDisabled2.getStatus()) {
                    this.mInstrumentsList.add(new PaymentInstrumentView.DebitCardView(paymentModes2, false));
                }
            } else if (Intrinsics.areEqual(lowerCase, ExtensionsKt.nameToLowercase(PayMethodType.UPI))) {
                if (MerchantBL.getMerchantInstance().getSupressUpiAppsFlag() ? PaymentModeUtils.isUpiCollectEnabled(DirectPaymentBL.getInstance().getMerchantPayMethod()) : !MerchantBL.getMerchantInstance().getBossPreference(SDKConstants.KEY_ENABLE_UPI_COLLECT_ANDROID, false) ? PaymentModeUtils.isUpiIntentEnabled() : PaymentModeUtils.isBHIMUpiPresent()) {
                    List<PaymentInstrumentView> list = this.mInstrumentsList;
                    IsDisabled isDisabled3 = paymentModes2.getIsDisabled();
                    list.add(new PaymentInstrumentView.UPIColletView(paymentModes2, isDisabled3 != null && isDisabled3.getStatus(), PaymentCalcUtils.isLimitExhaust(paymentModes2)));
                    String userErrorMessage = paymentModes2.getUserErrorMessage();
                    if (userErrorMessage != null && userErrorMessage.length() != 0) {
                        z11 = false;
                    }
                    if (z11) {
                        paymentModes2.setUserErrorMessage(this.context.getString(R.string.pg_upi_limit_exhaust_error_msg));
                    }
                }
                if (!PaymentCalcUtils.isUpiOverAllLimitExhaust()) {
                    if (GTMLoader.getBoolean(SDKConstants.PG_KEY_ENABLE_INTENT_VIEW_ADDNPAY, false)) {
                        if (PaytmIntentView.INSTANCE.isPaytmIntentSupported(this.context)) {
                            this.mInstrumentsList.add(new PaymentInstrumentView.PaytmIntentView(paymentModes2, false));
                        }
                    } else if (!addMoney && PaytmIntentView.INSTANCE.isPaytmIntentSupported(this.context)) {
                        this.mInstrumentsList.add(new PaymentInstrumentView.PaytmIntentView(paymentModes2, false));
                    }
                }
            } else if (Intrinsics.areEqual(lowerCase, ExtensionsKt.nameToLowercase(PayMethodType.EMI)) || Intrinsics.areEqual(lowerCase, ExtensionsKt.nameToLowercase(PayMethodType.EMI_CARDLESS))) {
                if (!z10 && paymentModes2.getPayChannelOptions() != null && paymentModes2.getPayChannelOptions().size() > 0 && (!DirectPaymentBL.getInstance().isPGOverlayFlow() || !DirectPaymentBL.getInstance().storeCashRedeemPointsAvailable() || !TextUtils.isEmpty(DirectPaymentBL.getInstance().getHybridModeForInstrument(paymentModes2.getPaymentMode())))) {
                    List<PaymentInstrumentView> list2 = this.mInstrumentsList;
                    IsDisabled isDisabled4 = paymentModes2.getIsDisabled();
                    list2.add(new PaymentInstrumentView.EMIView(paymentModes2, isDisabled4 != null && isDisabled4.getStatus()));
                    z10 = true;
                }
            } else if (Intrinsics.areEqual(lowerCase, ExtensionsKt.nameToLowercase(PayMethodType.NET_BANKING))) {
                List<PaymentInstrumentView> list3 = this.mInstrumentsList;
                IsDisabled isDisabled5 = paymentModes2.getIsDisabled();
                list3.add(new PaymentInstrumentView.NetBankingView(paymentModes2, isDisabled5 != null && isDisabled5.getStatus(), PaymentCalcUtils.isLimitExhaust(paymentModes2)));
            } else if (Intrinsics.areEqual(lowerCase, ExtensionsKt.nameToLowercase(PayMethodType.WALLETTP))) {
                List<PaymentInstrumentView> list4 = this.mInstrumentsList;
                IsDisabled isDisabled6 = paymentModes2.getIsDisabled();
                list4.add(new PaymentInstrumentView.ThirdPartyWalletView(paymentModes2, isDisabled6 != null && isDisabled6.getStatus(), PaymentCalcUtils.isLimitExhaust(paymentModes2)));
            } else if (Intrinsics.areEqual(lowerCase, ExtensionsKt.nameToLowercase(PayMethodType.WALLET))) {
                if (!MerchantBL.getMerchantInstance().getAOAMerchant()) {
                    this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(paymentModes2, true, false));
                }
            } else if (Intrinsics.areEqual(lowerCase, ExtensionsKt.nameToLowercase(PayMethodType.BANK_MANDATE))) {
                IsDisabled isDisabled7 = paymentModes2.getIsDisabled();
                if (!(isDisabled7 != null && isDisabled7.getStatus()) && DirectPaymentBL.getInstance().isBankMandateEnabled()) {
                    addMandateView();
                }
            }
        }
    }

    public static /* synthetic */ void addPgInstruments$default(InstrumentSheetViewModel instrumentSheetViewModel, ArrayList arrayList, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPgInstruments");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        instrumentSheetViewModel.addPgInstruments(arrayList, z10);
    }

    private final void addSavedCards(ArrayList<SavedInstruments> paymentModes) {
        Body body;
        GroupPayOptionsPriorities groupPayOptionsPriorities;
        Integer savedInstruments;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        int iIntValue = (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (groupPayOptionsPriorities = body.getGroupPayOptionsPriorities()) == null || (savedInstruments = groupPayOptionsPriorities.getSavedInstruments()) == null) ? 3 : savedInstruments.intValue();
        for (SavedInstruments savedInstruments2 : paymentModes) {
            savedInstruments2.setGroupPriority(Integer.valueOf(iIntValue));
            List<PaymentInstrumentView> list = this.mInstrumentsList;
            IsDisabled isDisabled = savedInstruments2.getIsDisabled();
            boolean z10 = false;
            if (isDisabled != null && isDisabled.getStatus()) {
                z10 = true;
            }
            list.add(new PaymentInstrumentView.SavedCardView(savedInstruments2, z10));
        }
    }

    private final void addSavedMandateView() {
        if (DirectPaymentBL.getInstance().getMandateAccountDetails() == null) {
            PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PayMethodType.BANK_MANDATE);
            if (DirectPaymentBL.getInstance().getSavedMandateBanksItemList() == null || DirectPaymentBL.getInstance().getSavedMandateBanksItemList().size() <= 0) {
                return;
            }
            for (SavedMandateBanksItem savedMandateBanksItem : DirectPaymentBL.getInstance().getSavedMandateBanksItemList()) {
                if (!Intrinsics.areEqual(savedMandateBanksItem.getMandateMode(), SDKConstants.BANK_MANDATE_MODE_PAPER_MANDATE) && savedMandateBanksItem.getMandateAuthMode() != null && savedMandateBanksItem.getMandateAuthMode().size() > 0) {
                    List<PaymentInstrumentView> list = this.mInstrumentsList;
                    Intrinsics.checkNotNull(instrument);
                    list.add(new PaymentInstrumentView.SavedMandateView(instrument, savedMandateBanksItem, false));
                }
            }
        }
    }

    private final void addSortingIndex(ArrayList<PaymentModes> paymentModes) {
        Iterator<PaymentModes> it2 = paymentModes.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            PaymentModes next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            PaymentModes paymentModes2 = next;
            if (paymentModes2.getIsDisabled() == null || !paymentModes2.getIsDisabled().getStatus()) {
                if (StringsKt.equals(paymentModes2.getPaymentMode(), "CREDIT_CARD", true)) {
                    paymentModes2.setSortingWeight(2);
                } else if (StringsKt.equals(paymentModes2.getPaymentMode(), "DEBIT_CARD", true)) {
                    paymentModes2.setSortingWeight(1);
                } else if (StringsKt.equals(paymentModes2.getPaymentMode(), "NET_BANKING", true)) {
                    paymentModes2.setSortingWeight(4);
                } else if (StringsKt.equals(paymentModes2.getPaymentMode(), "UPI", true)) {
                    paymentModes2.setSortingWeight(3);
                } else if (StringsKt.equals(paymentModes2.getPaymentMode(), "EMI", true)) {
                    paymentModes2.setSortingWeight(5);
                } else if (StringsKt.equals(paymentModes2.getPaymentMode(), SDKConstants.EMI_CARDLESS, true)) {
                    paymentModes2.setSortingWeight(5);
                } else if (StringsKt.equals(paymentModes2.getPaymentMode(), "WALLET", true)) {
                    paymentModes2.setSortingWeight(7);
                } else if (StringsKt.equals(paymentModes2.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE, true)) {
                    paymentModes2.setSortingWeight(8);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addUpiWalletView(boolean addMoneyInstruments) {
        Object obj;
        Object next;
        PaymentModes paymentModes;
        ArrayList<PaymentModes> addMoneyModes = addMoneyInstruments ? DirectPaymentBL.getInstance().getAddMoneyModes() : DirectPaymentBL.getInstance().getMerchantModes();
        if (addMoneyModes != null) {
            Iterator<T> it2 = addMoneyModes.iterator();
            do {
                obj = null;
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    paymentModes = (PaymentModes) next;
                }
            } while (!StringsKt.equals("UPI_LITE", paymentModes != null ? paymentModes.getPaymentMode() : null, true));
            PaymentModes paymentModes2 = (PaymentModes) next;
            if (paymentModes2 == null) {
                return;
            }
            for (Object obj2 : addMoneyModes) {
                PaymentModes paymentModes3 = (PaymentModes) obj2;
                if (StringsKt.equals("UPI", paymentModes3 != null ? paymentModes3.getPaymentMode() : null, true)) {
                    obj = obj2;
                    break;
                }
            }
            PaymentModes paymentModes4 = (PaymentModes) obj;
            if (paymentModes4 == null) {
                return;
            }
            DirectPaymentBL.getInstance().setOverAllUpiLimitExhaust(PaymentCalcUtils.isLimitExhaust(paymentModes4.getRemainingLimit()));
            DirectPaymentBL.getInstance().setBhimUpiLimitInfoRemainingLimit(PaymentCalcUtils.isBhimLimitExhaust(paymentModes4, this.context));
            if (DirectPaymentBL.getInstance().isOverAllUpiLimitExhaust()) {
                return;
            }
            IsDisabled isDisabled = paymentModes2.getIsDisabled();
            boolean status = isDisabled != null ? isDisabled.getStatus() : false;
            UpiWalletHelper upiWalletHelper = new UpiWalletHelper(this.context, paymentModes2, PaytmSDK.getUpiWalletCallBackListener());
            PaymentInstrumentView.UPIWalletView uPIWalletView = new PaymentInstrumentView.UPIWalletView(paymentModes2, status);
            if (!DirectPaymentBL.getInstance().isUpiWalletAmountSufficientToPay(upiWalletHelper.getBalance())) {
                if (this.vpaCount > 1) {
                    uPIWalletView.setPriorityOrder(100);
                }
                uPIWalletView.setDisabled(true);
            }
            this.mInstrumentsList.add(uPIWalletView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    public final void addVpas(boolean addMoneyInstruments) {
        Object next;
        GroupedMerchantPayOption addMoneyPayOption;
        UpiProfile upiProfile;
        GroupedMerchantPayOption merchantPayOption;
        PaymentModes paymentModes;
        ArrayList<PaymentModes> merchantModes = !addMoneyInstruments ? DirectPaymentBL.getInstance().getMerchantModes() : DirectPaymentBL.getInstance().getAddMoneyModes();
        if (merchantModes != null) {
            Iterator<T> it2 = merchantModes.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    paymentModes = (PaymentModes) next;
                }
            } while (!StringsKt.equals("UPI", paymentModes != null ? paymentModes.getPaymentMode() : null, true));
            PaymentModes paymentModes2 = (PaymentModes) next;
            if (paymentModes2 == null) {
                return;
            }
            DirectPaymentBL.getInstance().setOverAllUpiLimitExhaust(PaymentCalcUtils.isLimitExhaust(paymentModes2.getRemainingLimit()));
            DirectPaymentBL.getInstance().setBhimUpiLimitInfoRemainingLimit(PaymentCalcUtils.isBhimLimitExhaust(paymentModes2, this.context));
            if (DirectPaymentBL.getInstance().isOverAllUpiLimitExhaust()) {
                this.includedUpiLimitExhaustVisibility.set(0);
                this.upiLimitErrorMessage.set(DirectPaymentBL.getInstance().getBhimUpiLimitInfoRemainingLimit().second);
                return;
            }
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            Body body = cjPayMethodResponse != null ? cjPayMethodResponse.getBody() : null;
            if (addMoneyInstruments) {
                if (body == null || (addMoneyPayOption = body.getAddMoneyPayOption()) == null) {
                    upiProfile = null;
                } else {
                    upiProfile = addMoneyPayOption.getUpiProfile();
                }
            } else if (body == null || (merchantPayOption = body.getMerchantPayOption()) == null) {
                upiProfile = null;
            } else {
                upiProfile = merchantPayOption.getUpiProfile();
            }
            List<VpaBankAccountDetail> circleDetails = upiProfile != null ? upiProfile.getCircleDetails() : null;
            Objects.toString(upiProfile != null ? upiProfile.getCircleDetails() : null);
            List<VpaBankAccountDetail> list = circleDetails;
            if (list != null && !list.isEmpty()) {
                String strPriceWithDecimal = null;
                boolean z10 = false;
                for (VpaBankAccountDetail vpaBankAccountDetail : circleDetails) {
                    UpiCircleInstrumentRules upiCircleInstrumentRules = UpiCircleInstrumentRules.INSTANCE;
                    if (upiCircleInstrumentRules.shouldHideInstrumentCompletely(vpaBankAccountDetail, paymentModes2)) {
                        SourceMeta sourceMeta = vpaBankAccountDetail.getSourceMeta();
                        String circleLimit = sourceMeta != null ? sourceMeta.getCircleLimit() : null;
                        if (circleLimit != null) {
                            strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(circleLimit);
                        }
                        z10 = true;
                    } else {
                        boolean z11 = Intrinsics.areEqual(vpaBankAccountDetail.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED) || upiCircleInstrumentRules.isBalanceInsufficientForOrdering(vpaBankAccountDetail);
                        PaymentInstrumentView.UPICircleView uPICircleView = new PaymentInstrumentView.UPICircleView(paymentModes2, vpaBankAccountDetail, z11);
                        uPICircleView.setDisabled(z11);
                        this.mInstrumentsList.add(uPICircleView);
                    }
                }
                if (z10) {
                    final String string = (strPriceWithDecimal == null || StringsKt.isBlank(strPriceWithDecimal)) ? this.context.getString(R.string.pg_upi_circle_toast_per_txn_limit_generic) : this.context.getString(R.string.pg_upi_circle_toast_per_txn_limit, strPriceWithDecimal);
                    Intrinsics.checkNotNull(string);
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.MY3jR
                        @Override // java.lang.Runnable
                        public final void run() {
                            InstrumentSheetViewModel.addVpas$lambda$16(this.njNibPNp, string);
                        }
                    });
                }
            }
            List<VpaBankAccountDetail> allVpas = UpiUtils.getAllVpas();
            String uPIPriority = getUPIPriority();
            List<VpaBankAccountDetail> list2 = allVpas;
            if (list2 != null && !list2.isEmpty()) {
                List<VpaBankAccountDetail> list3 = list2;
                this.vpaCount = list3.size();
                List<VpaBankAccountDetail> listSortVpas = UpiUtils.sortVpas(list3);
                if (UpiUtils.shouldShowAllLinkedBankAccountsForTpv()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listSortVpas) {
                        if (UpiUtils.isVpaTpvNotApplicable((VpaBankAccountDetail) obj)) {
                            arrayList2.add(obj);
                        } else {
                            arrayList.add(obj);
                        }
                    }
                    Pair pair = new Pair(arrayList, arrayList2);
                    listSortVpas = CollectionsKt.plus((Collection) pair.component1(), (Iterable) pair.component2());
                }
                for (VpaBankAccountDetail vpaBankAccountDetail2 : listSortVpas) {
                    this.mInstrumentsList.add(new PaymentInstrumentView.UPIPushView(paymentModes2, vpaBankAccountDetail2, uPIPriority, UpiUtils.isVpaTpvNotApplicable(vpaBankAccountDetail2)));
                }
            }
            DirectPaymentBL.getInstance().setUpiCCLimitInfo(PaymentCalcUtils.getSubPayModeRemainingLimit(paymentModes2, "CREDIT", this.context));
            DirectPaymentBL.getInstance().setUpiLiteLimitInfo(PaymentCalcUtils.getSubPayModeRemainingLimit(paymentModes2, "LITE", this.context));
            DirectPaymentBL.getInstance().setUpiPPIRemainingLimit(PaymentCalcUtils.getSubPayModeRemainingLimit(paymentModes2, SDKConstants.PPIWALLET, this.context));
            DirectPaymentBL.getInstance().setUpiCreditLineRemainingLimit(PaymentCalcUtils.getSubPayModeRemainingLimit(paymentModes2, SDKConstants.CREDIT_LINE_SUB, this.context));
            boolean zShouldShowOnboardingCtas = UpiTpvOnboardingCtaPolicy.shouldShowOnboardingCtas(ExtensionsKt.isNotNullNotEmpty(list2));
            if (zShouldShowOnboardingCtas && UpiUtils.getCcOnUpiAllowed(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && (UpiUtils.isToShowUpiOnboardingView() || UpiUtils.isToShowUpiNewBankOnBoardingView())) {
                this.mInstrumentsList.add(new PaymentInstrumentView.UpiCCOnboardingView(paymentModes2, uPIPriority, false));
            }
            if (zShouldShowOnboardingCtas) {
                if (UpiUtils.isToShowUpiOnboardingView() || UpiUtils.isToShowUpiNewBankOnBoardingView()) {
                    this.mInstrumentsList.add(new PaymentInstrumentView.UpiOnboardingView(paymentModes2, uPIPriority, false));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addVpas$lambda$16(InstrumentSheetViewModel instrumentSheetViewModel, String str) {
        Toast.makeText(instrumentSheetViewModel.context, str, 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addWalletView() {
        int paytmFeatured;
        Body body;
        GroupPayOptionsPriorities groupPayOptionsPriorities;
        PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PaymentModeUtils.getWalletPaymodeKey());
        if (instrument != null) {
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (groupPayOptionsPriorities = body.getGroupPayOptionsPriorities()) == null || (paytmFeatured = groupPayOptionsPriorities.getPaytmFeatured()) == null) {
                paytmFeatured = 1;
            }
            instrument.setGroupPriority(paytmFeatured);
        }
        if (DirectPaymentBL.getInstance().isWalletEnabledOnMerchant()) {
            Intrinsics.checkNotNull(instrument);
            boolean zDisabledDueToBalance = PaymentModeUtils.disabledDueToBalance(instrument);
            if (PaymentModeUtils.isCreditFreezed(instrument)) {
                if (StringsKt.equals(DirectPaymentBL.getInstance().getPaymentFlowAvailable(), "ADDANDPAY", true)) {
                    if (DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
                        this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, true, false));
                    } else {
                        this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, false, true));
                    }
                } else if (StringsKt.equals(DirectPaymentBL.getInstance().getPaymentFlowAvailable(), "HYBRID", true)) {
                    if (DirectPaymentBL.getInstance().isRemainingAmountInDecimals()) {
                        this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, false, true));
                    } else {
                        this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, true, zDisabledDueToBalance));
                    }
                } else if (DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
                    this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, true, false));
                } else {
                    this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, false, zDisabledDueToBalance));
                }
            } else if (PaymentModeUtils.isWalletInActive(instrument)) {
                if (PaymentModeUtils.isWalletForReactivation(instrument) && PaymentModeUtils.isAllowReactivation()) {
                    this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, true, false));
                } else {
                    this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, false, true));
                }
            } else if (PaymentCalcUtils.isLimitExhaust(instrument)) {
                this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, false, true));
            } else if (StringsKt.equals("HYBRID", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true) || StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true)) {
                if (!DirectPaymentBL.getInstance().isRemainingAmountInDecimals() || StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true)) {
                    this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, true, zDisabledDueToBalance));
                } else {
                    this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, false, true));
                }
            } else if ((PaymentModeUtils.isWalletForReactivation(instrument) && PaymentModeUtils.isAllowReactivation()) || DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
                this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, true, false));
            } else {
                this.mInstrumentsList.add(new PaymentInstrumentView.WalletView(instrument, false, zDisabledDueToBalance));
            }
        }
        if (instrument == null || !PaymentModeUtils.isWalletInActive(instrument) || instrument.getIsActive().getIsNewWalletUser() == null || !instrument.getIsActive().getIsNewWalletUser().booleanValue()) {
            return;
        }
        DirectPaymentBL.getInstance().setWalletInactiveForNewUserFlow(true);
    }

    private final String getUPIPriority() {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        UpiProfile upiProfile;
        Body body2;
        GroupedMerchantPayOption addMoneyPayOption;
        UpiProfile upiProfile2;
        if (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true)) {
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse == null || (body2 = cjPayMethodResponse.getBody()) == null || (addMoneyPayOption = body2.getAddMoneyPayOption()) == null || (upiProfile2 = addMoneyPayOption.getUpiProfile()) == null) {
                return null;
            }
            return upiProfile2.getPriority();
        }
        CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse2 == null || (body = cjPayMethodResponse2.getBody()) == null || (merchantPayOption = body.getMerchantPayOption()) == null || (upiProfile = merchantPayOption.getUpiProfile()) == null) {
            return null;
        }
        return upiProfile.getPriority();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initialize(boolean addMoneyInstruments) {
        if (DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() || !addMoneyInstruments) {
            DirectPaymentBL.getInstance().setSelectedPaymentMode("HYBRID");
        } else {
            DirectPaymentBL.getInstance().setSelectedPaymentMode("ADDANDPAY");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeEmiParameters(boolean addMoneyInstruments) {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        double d10;
        double d11;
        Body body2;
        GroupedMerchantPayOption addMoneyPayOption;
        ArrayList<PaymentModes> paymentModes = null;
        if (addMoneyInstruments) {
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse != null && (body2 = cjPayMethodResponse.getBody()) != null && (addMoneyPayOption = body2.getAddMoneyPayOption()) != null) {
                paymentModes = addMoneyPayOption.getPaymentModes();
            }
        } else {
            CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse2 != null && (body = cjPayMethodResponse2.getBody()) != null && (merchantPayOption = body.getMerchantPayOption()) != null) {
                paymentModes = merchantPayOption.getPaymentModes();
            }
        }
        if (paymentModes == null || paymentModes.isEmpty()) {
            LogUtility.d(LOG_TAG, "Invalid Server Response");
            return;
        }
        Iterator<PaymentModes> it2 = paymentModes.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            PaymentModes next = it2.next();
            if (StringsKt.equals(next.getPaymentMode(), "EMI", true)) {
                if (ExtensionsKt.isNotNullNotEmpty(next.getPayChannelOptions())) {
                    PayChannelOptions payChannelOptions = next.getPayChannelOptions().get(0);
                    d10 = AmountFormatUtils.parseDouble(payChannelOptions.getMinAmount().getValue());
                    d11 = AmountFormatUtils.parseDouble(payChannelOptions.getMaxAmount().getValue());
                    Iterator<PayChannelOptions> it3 = next.getPayChannelOptions().iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        PayChannelOptions next2 = it3.next();
                        double d12 = AmountFormatUtils.parseDouble(next2.getMinAmount().getValue());
                        double d13 = AmountFormatUtils.parseDouble(next2.getMaxAmount().getValue());
                        if (d10 >= d12) {
                            d10 = d12;
                        }
                        if (d11 <= d13) {
                            d11 = d13;
                        }
                    }
                } else {
                    d10 = 0.0d;
                    d11 = 0.0d;
                }
                DirectPaymentBL.getInstance().setEmiMin(d10);
                DirectPaymentBL.getInstance().setEmiMax(d11);
                return;
            }
        }
    }

    public static /* synthetic */ void postInstrumentsToUI$default(InstrumentSheetViewModel instrumentSheetViewModel, List list, List list2, boolean z10, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postInstrumentsToUI");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            j10 = 0;
        }
        instrumentSheetViewModel.postInstrumentsToUI(list, list2, z11, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendGAEvent$lambda$36(InstrumentSheetViewModel instrumentSheetViewModel) {
        ArrayList<PayChannelOptions> payChannelOptions;
        PayChannelOptions payChannelOptions2;
        UILoggerUtils.sendAppInvokeUILoggerEvent(instrumentSheetViewModel.context);
        if (PaymentCalcUtils.getFlowTypeWallet().equals("ADDANDPAY")) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.PG_SCREEN_LOADED_1, "Y", PaymentModeUtils.isPaytmPostpaidActive("ADD_MONEY") ? "Y" : "N", PaymentModeUtils.isPPBLPaymodeActive("ADD_MONEY") ? "Y" : "N", String.valueOf(CardEmiUtils.countSavedCardInstruments("ADD_MONEY", "Credit Card")), String.valueOf(CardEmiUtils.countSavedCardInstruments("ADD_MONEY", "Debit Card")), String.valueOf(CardEmiUtils.countSavedUpiWithMpinSet("ADD_MONEY", true)), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? "Y" : "N", "ADDANDPAY", DirectPaymentBL.getInstance().isSubsCriptionFlow() ? String.valueOf(CardEmiUtils.countSavedMandateBanks("ADD_MONEY")) : " ", String.valueOf(CardEmiUtils.countSavedUpiWithMpinSet("ADD_MONEY", false)), MerchantBL.getMerchantInstance().getMid()));
        } else {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.PG_SCREEN_LOADED_1, PaymentModeUtils.isWalletPresent() ? "Y" : "N", PaymentModeUtils.isPaytmPostpaidActive("MERCHANT") ? "Y" : "N", PaymentModeUtils.isPPBLPaymodeActive("MERCHANT") ? "Y" : "N", String.valueOf(CardEmiUtils.countSavedCardInstruments("MERCHANT", "Credit Card")), String.valueOf(CardEmiUtils.countSavedCardInstruments("MERCHANT", "Debit Card")), String.valueOf(CardEmiUtils.countSavedUpiWithMpinSet("MERCHANT", true)), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? "Y" : "N", PaymentCalcUtils.getFlowTypeWallet().equals("HYBRID") ? "HYBRID" : "NONE", DirectPaymentBL.getInstance().isSubsCriptionFlow() ? String.valueOf(CardEmiUtils.countSavedMandateBanks("MERCHANT")) : " ", String.valueOf(CardEmiUtils.countSavedUpiWithMpinSet("MERCHANT", false)), MerchantBL.getMerchantInstance().getMid()));
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() || ConvenienceFeeController.INSTANCE.getInstance().isConvenienceFeeEnabled() || VerticalFeeUtility.INSTANCE.isPlatformFeeApplicable() || DirectPaymentBL.getInstance().isTwoFaEventSent()) {
            return;
        }
        PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PayMethodType.BALANCE);
        if (PaymentModeUtils.isTwoFaRequired((instrument == null || (payChannelOptions = instrument.getPayChannelOptions()) == null || (payChannelOptions2 = payChannelOptions.get(0)) == null) ? null : payChannelOptions2.getTwoFAConfig(), Double.valueOf(AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount())))) {
            PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_REQUIRED_TXN);
            DirectPaymentBL.getInstance().setTwoFaEventSent(true);
        }
    }

    private final void setDefaultInstrumentPriority() {
        if (this.mInstrumentsList.size() <= 0 || this.mInstrumentsList.get(0) == null) {
            DirectPaymentBL.getInstance().setDefaultInstrumentOnPriority(SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        } else {
            this.mInstrumentsList.get(0).getClass();
            DirectPaymentBL.getInstance().setDefaultInstrumentOnPriority(this.mInstrumentsList.get(0).getClass().getSimpleName());
        }
    }

    private final void sortPaymentMethods(ArrayList<PaymentModes> paymentModes) {
        CollectionsKt.sortWith(paymentModes, new Comparator() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.RFQ3AA8
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return InstrumentSheetViewModel.sortPaymentMethods$lambda$33((PaymentModes) obj, (PaymentModes) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortPaymentMethods$lambda$33(PaymentModes paymentModes, PaymentModes paymentModes2) {
        if (paymentModes.getSortingWeight() > paymentModes2.getSortingWeight()) {
            return 1;
        }
        return paymentModes.getSortingWeight() == paymentModes2.getSortingWeight() ? 0 : -1;
    }

    public final void addPaymentViews() {
        addPaymentViews(PaymentCalcUtils.isAddMoneyPaymentFlow());
    }

    public final boolean getAddMoneyInstruments() {
        return this.addMoneyInstruments;
    }

    public final Application getContext() {
        return this.context;
    }

    public final androidx.databinding.JQAVH getIncludedPostpaidVisibility() {
        return this.includedPostpaidVisibility;
    }

    public final androidx.databinding.JQAVH getIncludedUpiLimitExhaustVisibility() {
        return this.includedUpiLimitExhaustVisibility;
    }

    public InstrumentListHandler getInstrumentListHandler() {
        return this.instrumentListHandler;
    }

    public ZKBAd getInstrumentViewList() {
        return this.mInstrumentViewsList;
    }

    public final androidx.databinding.JQAVH getMGridVisibility() {
        return this.mGridVisibility;
    }

    /* JADX INFO: renamed from: getMInstrumentViewsList$nativesdk_release, reason: from getter */
    public final AfGFIA getMInstrumentViewsList() {
        return this.mInstrumentViewsList;
    }

    public final List<PaymentInstrumentView> getMInstrumentsList() {
        return this.mInstrumentsList;
    }

    public final androidx.databinding.JQAVH getUpiLimitErrorMessage() {
        return this.upiLimitErrorMessage;
    }

    public final ObservableInt getUpiPayOptionVisibility() {
        return this.upiPayOptionVisibility;
    }

    public final int getVpaCount() {
        return this.vpaCount;
    }

    public final void postInstrumentsToUI() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (shouldfollowPriorityOrder()) {
            List<PaymentInstrumentView> list = this.mInstrumentsList;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((PaymentInstrumentView) obj).getPriorityOrder() != -1) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentSheetViewModel$postInstrumentsToUI$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((PaymentInstrumentView) t10).getPriorityOrder()), Integer.valueOf(((PaymentInstrumentView) t11).getPriorityOrder()));
                }
            });
            this.mInstrumentsList.clear();
            this.mInstrumentsList.addAll(listSortedWith);
        }
        if (!this.isGAScreenLoadedSent) {
            sendGAEvent();
        }
        setDefaultInstrumentPriority();
        List<PaymentInstrumentView> list2 = this.mInstrumentsList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (((PaymentInstrumentView) obj2).getGroupPriorityOrder() != -1) {
                arrayList2.add(obj2);
            }
        }
        List listSortedWith2 = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentSheetViewModel$postInstrumentsToUI$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues(Integer.valueOf(((PaymentInstrumentView) t10).getGroupPriorityOrder()), Integer.valueOf(((PaymentInstrumentView) t11).getGroupPriorityOrder()));
            }
        });
        this.mInstrumentsList.clear();
        this.mInstrumentsList.addAll(listSortedWith2);
        if (getInstrumentListHandler() == null) {
            updateIntrumentListHandler();
        } else {
            InstrumentListHandler instrumentListHandler = getInstrumentListHandler();
            if (instrumentListHandler != null) {
                instrumentListHandler.reset();
            }
            InstrumentListHandler instrumentListHandler2 = getInstrumentListHandler();
            if (instrumentListHandler2 != null) {
                instrumentListHandler2.setListUpdated(this.mInstrumentsList);
            }
        }
        InstrumentListHandler instrumentListHandler3 = getInstrumentListHandler();
        Intrinsics.checkNotNull(instrumentListHandler3);
        postInstrumentsToUI$default(this, instrumentListHandler3.getInitialInstruments(), null, false, jCurrentTimeMillis, 4, null);
    }

    public final void sendGAEvent() {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "screen_loaded", MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.GA_OFFUS : SDKConstants.GA_ONUS, DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME, AnalyticsEventUtils.getGAFlowType(), DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() ? SDKConstants.GA_SUFFICIENT_WALLET_BALANCE : SDKConstants.GA_INSUFFICIENT_WALLET_BALANCE, UpiUtils.getUpiEvent(PaymentCalcUtils.getFlowTypeWallet().equals("ADDANDPAY") ? "ADD_MONEY" : "MERCHANT"), MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getCommonReviewViewListener() != null && DirectPaymentBL.getInstance().getCommonReviewViewListener().setItineraryReviewView(this.context) != null ? "Y" : "N", "", DirectPaymentBL.getInstance().isPaytmIntentSupported() ? SDKConstants.GA_YES : SDKConstants.GA_NO));
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                InstrumentSheetViewModel.sendGAEvent$lambda$36(this.njNibPNp);
            }
        }, SFMiYa.ANIM_VIEWPAGER_DELAY);
        this.isGAScreenLoadedSent = true;
    }

    public final void setAddMoneyInstruments(boolean z10) {
        this.addMoneyInstruments = z10;
    }

    public final void setIncludedPostpaidVisibility(androidx.databinding.JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.includedPostpaidVisibility = jqavh;
    }

    public final void setIncludedUpiLimitExhaustVisibility(androidx.databinding.JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.includedUpiLimitExhaustVisibility = jqavh;
    }

    public void setInstrumentListHandler(InstrumentListHandler instrumentListHandler) {
        this.instrumentListHandler = instrumentListHandler;
    }

    public final void setMGridVisibility(androidx.databinding.JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.mGridVisibility = jqavh;
    }

    public final void setMInstrumentsList(List<PaymentInstrumentView> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mInstrumentsList = list;
    }

    public final void setUpiLimitErrorMessage(androidx.databinding.JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.upiLimitErrorMessage = jqavh;
    }

    public final void setUpiPayOptionVisibility(ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(observableInt, "<set-?>");
        this.upiPayOptionVisibility = observableInt;
    }

    public final void setVpaCount(int i10) {
        this.vpaCount = i10;
    }

    public boolean shouldfollowPriorityOrder() {
        if (MerchantBL.getMerchantInstance().isAppInvoke() && MerchantBL.getMerchantInstance().isPriorityEnableForAppInvokeFull()) {
            return true;
        }
        return !MerchantBL.getMerchantInstance().isAppInvoke() && MerchantBL.getMerchantInstance().isPriorityEnableForOnUS();
    }

    public void updateIntrumentListHandler() {
        setInstrumentListHandler(new InstrumentListHandler(this.mInstrumentsList));
    }

    public final void addPaymentViews(boolean addMoneyInstruments) {
        this.addMoneyInstruments = addMoneyInstruments;
        Lx1jI.zDWsfFRp(getViewModelScope(this), null, null, new AnonymousClass1(System.currentTimeMillis(), this, addMoneyInstruments, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:106:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:108:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:126:0x0215  */
    /* JADX WARN: Code duplicated, block: B:128:0x0221  */
    /* JADX WARN: Code duplicated, block: B:135:0x0244  */
    /* JADX WARN: Code duplicated, block: B:137:0x0250  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:150:0x0279  */
    /* JADX WARN: Code duplicated, block: B:152:0x0285  */
    /* JADX WARN: Code duplicated, block: B:158:0x0297  */
    /* JADX WARN: Code duplicated, block: B:160:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:161:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:164:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:166:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:167:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:169:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:170:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:172:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:173:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:175:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:231:0x02f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x018b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0195  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a3  */
    public void postInstrumentsToUI(List<? extends PaymentInstrumentView> list, List<? extends PaymentInstrumentView> grid, boolean isFromAppInvokeOtherOption, long startTime) {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        InstrumentListHandler instrumentListHandler;
        PaymentInstrumentView paymentInstrumentView;
        List<? extends PaymentInstrumentView> list2;
        GroupedMerchantPayOption groupedMerchantPayOption;
        ArrayList<SavedInstruments> savedInstruments;
        ArrayList<PaymentModes> paytmFeatured;
        IsActive isActive;
        boolean zAreEqual;
        IsDisabled isDisabled;
        boolean z10;
        boolean z11;
        PaymentModes paymentModes;
        ArrayList<PaymentModes> paytmFeatured2;
        Object next;
        Object next2;
        Body body2;
        InstrumentListHandler instrumentListHandler2 = getInstrumentListHandler();
        if (instrumentListHandler2 != null) {
            LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMap = new LinkedHashMap<>();
            ArrayList arrayList = new ArrayList();
            List<PaymentInstrumentView> arrayList2 = new ArrayList<>();
            List<PaymentInstrumentView> arrayList3 = new ArrayList<>();
            List<PaymentInstrumentView> arrayList4 = new ArrayList<>();
            List<PaymentInstrumentView> arrayList5 = new ArrayList<>();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            if (!DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() && this.addMoneyInstruments) {
                CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if (cjPayMethodResponse == null || (body2 = cjPayMethodResponse.getBody()) == null) {
                    merchantPayOption = null;
                } else {
                    merchantPayOption = body2.getAddMoneyPayOption();
                }
            } else {
                CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if (cjPayMethodResponse2 == null || (body = cjPayMethodResponse2.getBody()) == null) {
                    merchantPayOption = null;
                } else {
                    merchantPayOption = body.getMerchantPayOption();
                }
            }
            if (list != null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        instrumentListHandler = instrumentListHandler2;
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    PaymentInstrumentView paymentInstrumentView2 = (PaymentInstrumentView) next2;
                    instrumentListHandler = instrumentListHandler2;
                    if (StringsKt.equals(paymentInstrumentView2.getPaymentMode(), "BALANCE", true) || StringsKt.equals(paymentInstrumentView2.getPaymentMode(), "WALLET", true)) {
                        break;
                    } else {
                        instrumentListHandler2 = instrumentListHandler;
                    }
                }
                paymentInstrumentView = (PaymentInstrumentView) next2;
            } else {
                instrumentListHandler = instrumentListHandler2;
                paymentInstrumentView = null;
            }
            if (paymentInstrumentView != null) {
                if (merchantPayOption == null || (paytmFeatured2 = merchantPayOption.getPaytmFeatured()) == null) {
                    paymentModes = null;
                } else {
                    Iterator<T> it3 = paytmFeatured2.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                    } while (!StringsKt.equals(paymentInstrumentView.getPaymentMode(), ((PaymentModes) next).getPaymentMode(), true));
                    paymentModes = (PaymentModes) next;
                }
                if (paymentModes == null) {
                    arrayList.add(paymentInstrumentView);
                }
            }
            if (list != null) {
                List<? extends PaymentInstrumentView> list3 = list;
                for (PaymentInstrumentView paymentInstrumentView3 : list3) {
                    if (merchantPayOption == null || (paytmFeatured = merchantPayOption.getPaytmFeatured()) == null) {
                        list2 = list3;
                        groupedMerchantPayOption = merchantPayOption;
                        if (groupedMerchantPayOption == null && (savedInstruments = groupedMerchantPayOption.getSavedInstruments()) != null) {
                            Iterator<T> it4 = savedInstruments.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    if (Intrinsics.areEqual(paymentInstrumentView3.getDisplayname(), ((SavedInstruments) it4.next()).getDisplayName()) && !arrayList3.contains(paymentInstrumentView3)) {
                                        arrayList3.add(paymentInstrumentView3);
                                    }
                                } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "UPI_LITE")) {
                                    if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "UPI")) {
                                        if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                            if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                                arrayList7.add(paymentInstrumentView3);
                                            }
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        }
                                    } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                        if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        }
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    }
                                } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "UPI")) {
                                    if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                        if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        }
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    }
                                } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                    if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    }
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                    arrayList7.add(paymentInstrumentView3);
                                }
                            }
                        } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "UPI_LITE") && !arrayList2.contains(paymentInstrumentView3) && (paymentInstrumentView3 instanceof PaymentInstrumentView.UPIWalletView) && UpiWalletHelper.INSTANCE.isUpiWalletSupported(((PaymentInstrumentView.UPIWalletView) paymentInstrumentView3).getPaymentModes().getLrnDetails())) {
                            arrayList2.add(0, paymentInstrumentView3);
                        } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "UPI") && !PaymentCalcUtils.isUpiOverAllLimitExhaust()) {
                            if (!arrayList5.contains(paymentInstrumentView3) && (paymentInstrumentView3 instanceof PaymentInstrumentView.PaytmIntentView)) {
                                arrayList5.add(paymentInstrumentView3);
                            } else if (paymentInstrumentView3 instanceof PaymentInstrumentView.UPIColletView) {
                                arrayList7.add(paymentInstrumentView3);
                            } else if (!arrayList2.contains(paymentInstrumentView3)) {
                                arrayList2.add(paymentInstrumentView3);
                            } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                    arrayList7.add(paymentInstrumentView3);
                                }
                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                arrayList7.add(paymentInstrumentView3);
                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                arrayList7.add(paymentInstrumentView3);
                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                arrayList7.add(paymentInstrumentView3);
                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                arrayList7.add(paymentInstrumentView3);
                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                arrayList7.add(paymentInstrumentView3);
                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                arrayList7.add(paymentInstrumentView3);
                            }
                        } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE) && !arrayList4.contains(paymentInstrumentView3)) {
                            if (paymentInstrumentView3 instanceof PaymentInstrumentView.BankMandateView) {
                                arrayList7.add(paymentInstrumentView3);
                            } else {
                                arrayList4.add(paymentInstrumentView3);
                            }
                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                            arrayList7.add(paymentInstrumentView3);
                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                            arrayList7.add(paymentInstrumentView3);
                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                            arrayList7.add(paymentInstrumentView3);
                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                            arrayList7.add(paymentInstrumentView3);
                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                            arrayList7.add(paymentInstrumentView3);
                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                            arrayList7.add(paymentInstrumentView3);
                        }
                    } else {
                        Iterator<T> it5 = paytmFeatured.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                PaymentModes paymentModes2 = (PaymentModes) it5.next();
                                if (Intrinsics.areEqual(paymentInstrumentView3.getDisplayname(), paymentModes2.getDisplayName())) {
                                    boolean z12 = paymentInstrumentView3 instanceof PaymentInstrumentView.WalletView;
                                    if (z12) {
                                        if (GTMLoader.getBoolean(SDKConstants.PG_SHOULD_REMOVE_WALLET_IF_INACTIVE, false)) {
                                            IsActive isActive2 = paymentModes2.getIsActive();
                                            if (isActive2 != null ? Intrinsics.areEqual(isActive2.getStatus(), Boolean.FALSE) : false) {
                                                list2 = list3;
                                                groupedMerchantPayOption = merchantPayOption;
                                            }
                                        }
                                        if (PaymentCalcUtils.isHybridCaseAndWalletUnchecked()) {
                                            ArrayList arrayList8 = new ArrayList();
                                            for (Object obj : list3) {
                                                List<? extends PaymentInstrumentView> list4 = list3;
                                                GroupedMerchantPayOption groupedMerchantPayOption2 = merchantPayOption;
                                                if (!(((PaymentInstrumentView) obj) instanceof PaymentInstrumentView.WalletView)) {
                                                    arrayList8.add(obj);
                                                }
                                                list3 = list4;
                                                merchantPayOption = groupedMerchantPayOption2;
                                            }
                                            list2 = list3;
                                            groupedMerchantPayOption = merchantPayOption;
                                            if (arrayList8.isEmpty()) {
                                                if (grid != null) {
                                                    z11 = true;
                                                    if (grid.isEmpty()) {
                                                    }
                                                } else {
                                                    z11 = true;
                                                }
                                                paymentInstrumentView3.setDisabled(z11);
                                            }
                                        } else {
                                            list2 = list3;
                                            groupedMerchantPayOption = merchantPayOption;
                                        }
                                        if (paymentModes2.getIsDisabled() == null) {
                                            isDisabled = paymentModes2.getIsDisabled();
                                            if (isDisabled != null) {
                                                z10 = false;
                                            } else {
                                                z10 = false;
                                            }
                                            if (z10) {
                                                arrayList.add(paymentInstrumentView3);
                                            } else if (paymentModes2.getIsActive() == null) {
                                                isActive = paymentModes2.getIsActive();
                                                if (isActive != null) {
                                                    zAreEqual = Intrinsics.areEqual(isActive.getStatus(), Boolean.TRUE);
                                                } else {
                                                    zAreEqual = false;
                                                }
                                                if (zAreEqual) {
                                                    arrayList.add(paymentInstrumentView3);
                                                } else if (!z12) {
                                                    arrayList.add(paymentInstrumentView3);
                                                } else {
                                                    arrayList.add(paymentInstrumentView3);
                                                }
                                            } else if (!z12) {
                                                arrayList.add(paymentInstrumentView3);
                                            } else {
                                                arrayList.add(paymentInstrumentView3);
                                            }
                                        } else if (paymentModes2.getIsActive() == null) {
                                            isActive = paymentModes2.getIsActive();
                                            if (isActive != null) {
                                                zAreEqual = Intrinsics.areEqual(isActive.getStatus(), Boolean.TRUE);
                                            } else {
                                                zAreEqual = false;
                                            }
                                            if (zAreEqual) {
                                                arrayList.add(paymentInstrumentView3);
                                            } else if (!z12) {
                                                arrayList.add(paymentInstrumentView3);
                                            } else {
                                                arrayList.add(paymentInstrumentView3);
                                            }
                                        } else if (!z12) {
                                            arrayList.add(paymentInstrumentView3);
                                        } else {
                                            arrayList.add(paymentInstrumentView3);
                                        }
                                    } else {
                                        list2 = list3;
                                        groupedMerchantPayOption = merchantPayOption;
                                        if (paymentModes2.getIsDisabled() == null) {
                                            isDisabled = paymentModes2.getIsDisabled();
                                            if (isDisabled != null || isDisabled.getStatus()) {
                                                z10 = false;
                                            } else {
                                                z10 = true;
                                            }
                                            if (z10) {
                                                arrayList.add(paymentInstrumentView3);
                                            } else if (paymentModes2.getIsActive() == null) {
                                                isActive = paymentModes2.getIsActive();
                                                if (isActive != null) {
                                                    zAreEqual = Intrinsics.areEqual(isActive.getStatus(), Boolean.TRUE);
                                                } else {
                                                    zAreEqual = false;
                                                }
                                                if (zAreEqual) {
                                                    arrayList.add(paymentInstrumentView3);
                                                } else if (!z12) {
                                                    arrayList.add(paymentInstrumentView3);
                                                } else {
                                                    arrayList.add(paymentInstrumentView3);
                                                }
                                            } else if (!z12) {
                                                arrayList.add(paymentInstrumentView3);
                                            } else {
                                                arrayList.add(paymentInstrumentView3);
                                            }
                                        } else if (paymentModes2.getIsActive() == null) {
                                            isActive = paymentModes2.getIsActive();
                                            if (isActive != null) {
                                                zAreEqual = Intrinsics.areEqual(isActive.getStatus(), Boolean.TRUE);
                                            } else {
                                                zAreEqual = false;
                                            }
                                            if (zAreEqual) {
                                                arrayList.add(paymentInstrumentView3);
                                            } else if (!z12) {
                                                arrayList.add(paymentInstrumentView3);
                                            } else {
                                                arrayList.add(paymentInstrumentView3);
                                            }
                                        } else if (!z12 && PaymentCalcUtils.willWalletBeInDisabledCategory((PaymentInstrumentView.WalletView) paymentInstrumentView3)) {
                                            DirectPaymentBL.getInstance().setWalletInDisabledCategory(true);
                                            arrayList6.add(paymentInstrumentView3);
                                        } else {
                                            arrayList.add(paymentInstrumentView3);
                                        }
                                    }
                                }
                            } else {
                                list2 = list3;
                                groupedMerchantPayOption = merchantPayOption;
                                if (groupedMerchantPayOption == null) {
                                    if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "UPI_LITE")) {
                                        if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "UPI")) {
                                            if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                                if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                                    arrayList7.add(paymentInstrumentView3);
                                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                                    arrayList7.add(paymentInstrumentView3);
                                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                                    arrayList7.add(paymentInstrumentView3);
                                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                                    arrayList7.add(paymentInstrumentView3);
                                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                                    arrayList7.add(paymentInstrumentView3);
                                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                                    arrayList7.add(paymentInstrumentView3);
                                                }
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                                arrayList7.add(paymentInstrumentView3);
                                            }
                                        } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                            if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                                arrayList7.add(paymentInstrumentView3);
                                            }
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        }
                                    } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "UPI")) {
                                        if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                            if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                                arrayList7.add(paymentInstrumentView3);
                                            }
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        }
                                    } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                        if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        }
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    }
                                } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "UPI_LITE")) {
                                    if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "UPI")) {
                                        if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                            if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                                arrayList7.add(paymentInstrumentView3);
                                            } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                                arrayList7.add(paymentInstrumentView3);
                                            }
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        }
                                    } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                        if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        }
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    }
                                } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "UPI")) {
                                    if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                        if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                            arrayList7.add(paymentInstrumentView3);
                                        } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                            arrayList7.add(paymentInstrumentView3);
                                        }
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    }
                                } else if (!Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.TYPE_BANK_MANDATE)) {
                                    if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                        arrayList7.add(paymentInstrumentView3);
                                    } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                        arrayList7.add(paymentInstrumentView3);
                                    }
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "NET_BANKING")) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), BaseViewModel.PaymentType.WALLETTP)) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "CREDIT_CARD")) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "DEBIT_CARD")) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), "EMI")) {
                                    arrayList7.add(paymentInstrumentView3);
                                } else if (Intrinsics.areEqual(paymentInstrumentView3.getPaymentMode(), SDKConstants.EMI_CARDLESS)) {
                                    arrayList7.add(paymentInstrumentView3);
                                }
                            }
                        }
                    }
                    list3 = list2;
                    merchantPayOption = groupedMerchantPayOption;
                }
            }
            if (ExtensionsKt.isNotNullNotEmpty(arrayList)) {
                linkedHashMap.put(Constants.KEY_PAYTM_FEATURED, arrayList);
            }
            if (ExtensionsKt.isNotNullNotEmpty(arrayList2)) {
                linkedHashMap.put(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS, arrayList2);
            }
            if (ExtensionsKt.isNotNullNotEmpty(arrayList3)) {
                linkedHashMap.put("Saved Cards", arrayList3);
            }
            if (ExtensionsKt.isNotNullNotEmpty(arrayList4)) {
                linkedHashMap.put(Constants.KEY_ENACH_LINKED_BANK_ACCOUNTS, arrayList4);
            }
            if (ExtensionsKt.isNotNullNotEmpty(arrayList5) && !MerchantBL.getMerchantInstance().getSupressUpiAppsFlag()) {
                linkedHashMap.put(Constants.KEY_PAYTM_INTENT, arrayList5);
            }
            if (ExtensionsKt.isNotNullNotEmpty(arrayList6)) {
                linkedHashMap.put(Constants.KEY_DISABLED_PAYMENT_OPTION, arrayList6);
            }
            if (ExtensionsKt.isNotNullNotEmpty(arrayList7)) {
                if (arrayList7.size() > 1) {
                    CollectionsKt.sortWith(arrayList7, new Comparator() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentSheetViewModel$postInstrumentsToUI$lambda$12$$inlined$sortBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t10, T t11) {
                            return ComparisonsKt.compareValues(Integer.valueOf(((PaymentInstrumentView) t10).getPriorityOrder()), Integer.valueOf(((PaymentInstrumentView) t11).getPriorityOrder()));
                        }
                    });
                }
                linkedHashMap.put(Constants.MORE_PAYMENT_OPTIONS, arrayList7);
            }
            LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMapApplyBossPreferenceOrdering = this.paymentOptionOrderingManager.applyBossPreferenceOrdering(linkedHashMap);
            if (linkedHashMapApplyBossPreferenceOrdering != linkedHashMap) {
                linkedHashMap.clear();
                linkedHashMap.putAll(linkedHashMapApplyBossPreferenceOrdering);
            }
            NativeSdkLoadTimeTrace.INSTANCE.sendTimeTakenEvent(NativeSdkLoadTimeTrace.ADDED_VIEWS_IN_CATEGORY, System.currentTimeMillis() - startTime);
            this.mInstrumentViewsList.setValue(new InstrumentsUIData(instrumentListHandler.showOtherPaymentOptions(), list, grid, linkedHashMap, false, false, isFromAppInvokeOtherOption));
        }
    }
}
