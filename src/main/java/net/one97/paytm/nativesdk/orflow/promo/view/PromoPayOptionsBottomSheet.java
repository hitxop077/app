package net.one97.paytm.nativesdk.orflow.promo.view;

import Z1.RXa.UMYqOM;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeOrController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.CoBrandedUpiRuPayHelper;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.app.UpiWalletCallbackListener;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.IsActive;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.databinding.FragmentPromoPayoptionsBinding;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.instruments.upicollect.models.ResponseBody;
import net.one97.paytm.nativesdk.instruments.upicollect.models.VerifyVpaResponse;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.Utility;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.interfaces.BankOfferPPBLCheckBalanceListner;
import net.one97.paytm.nativesdk.orflow.promo.interfaces.UpiBankBalanceUpdateListener;
import net.one97.paytm.nativesdk.orflow.promo.interfaces.UpiOnboardingResultListener;
import net.one97.paytm.nativesdk.orflow.promo.model.BinDetails;
import net.one97.paytm.nativesdk.orflow.promo.model.CardDetails;
import net.one97.paytm.nativesdk.orflow.promo.model.GetCardDetailsResponse;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.orflow.promo.model.ResultInfo;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.BalanceInfo;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.Body;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.CJRFetchBalanceResponse;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000³\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u0010*\u0001>\b\u0007\u0018\u0000 \u0080\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0004\u0080\u0001\u0081\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\"\u0010'\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010(\u001a\u00020\"H\u0002J\u0012\u0010)\u001a\u00020\"2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u001a\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020.2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010/\u001a\u00020\u0002H\u0016J\b\u00100\u001a\u00020\u0014H\u0016J&\u00101\u001a\u0004\u0018\u00010.2\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u00106\u001a\u00020\"H\u0016J\b\u00107\u001a\u00020\"H\u0002J\u0010\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020:H\u0003J\b\u0010@\u001a\u00020\"H\u0016J\u0012\u0010A\u001a\u00020\"2\b\u0010B\u001a\u0004\u0018\u00010.H\u0016J\b\u0010C\u001a\u00020\"H\u0002J\u0010\u0010D\u001a\u00020:2\u0006\u0010E\u001a\u00020\fH\u0002J\b\u0010F\u001a\u00020\"H\u0002J\b\u0010G\u001a\u00020\"H\u0002J\u001a\u0010H\u001a\u00020\"2\u0006\u0010I\u001a\u00020\u00142\b\b\u0002\u0010J\u001a\u00020:H\u0002J\u0010\u0010K\u001a\u00020\"2\u0006\u0010I\u001a\u00020\u0014H\u0002J\u0010\u0010L\u001a\u00020\"2\u0006\u0010M\u001a\u00020\u0014H\u0016J\u0012\u0010N\u001a\u00020\"2\b\u0010O\u001a\u0004\u0018\u00010\fH\u0003J\u0010\u0010P\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\fH\u0003J\b\u0010Q\u001a\u00020\"H\u0002J\b\u0010R\u001a\u00020\"H\u0002J\b\u0010S\u001a\u00020\"H\u0002J\b\u0010T\u001a\u00020\"H\u0002J\b\u0010U\u001a\u00020\"H\u0002J\b\u0010V\u001a\u00020\"H\u0002J\u0010\u0010W\u001a\u00020\"2\u0006\u0010X\u001a\u00020\u001dH\u0002J\b\u0010Y\u001a\u00020\"H\u0002J\u0012\u0010Z\u001a\u00020\"2\b\u0010[\u001a\u0004\u0018\u00010\u001dH\u0002J$\u0010\\\u001a\u00020\"2\b\u0010]\u001a\u0004\u0018\u00010^2\u0006\u0010_\u001a\u00020:2\b\u0010%\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010`\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010\u0019H\u0002J\u0012\u0010a\u001a\u00020\"2\b\u0010[\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010b\u001a\u00020\"2\b\u0010c\u001a\u0004\u0018\u00010dH\u0016J\u0012\u0010e\u001a\u00020\"2\b\u0010[\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010f\u001a\u00020\"H\u0002J\b\u0010g\u001a\u00020\"H\u0002J\b\u0010h\u001a\u00020\"H\u0002J\b\u0010i\u001a\u00020\"H\u0002J\u0012\u0010j\u001a\u00020\"2\b\b\u0002\u0010k\u001a\u00020:H\u0002J\u0012\u0010l\u001a\u00020\"2\b\b\u0002\u0010k\u001a\u00020:H\u0002J\b\u0010m\u001a\u00020\"H\u0016J\b\u0010n\u001a\u00020\"H\u0016J\u001f\u0010o\u001a\u00020\"2\u0006\u0010p\u001a\u00020\u001d2\b\u0010q\u001a\u0004\u0018\u00010rH\u0016¢\u0006\u0002\u0010sJ \u0010t\u001a\u00020\"2\u0006\u0010u\u001a\u00020\f2\u0006\u0010p\u001a\u00020\u001d2\u0006\u0010v\u001a\u00020\u001dH\u0016J\u0010\u0010H\u001a\u00020\"2\u0006\u0010w\u001a\u00020\u0014H\u0016J\u0010\u0010x\u001a\u00020\"2\u0006\u0010y\u001a\u00020\u0014H\u0002J\u0010\u0010z\u001a\u00020\"2\u0006\u0010u\u001a\u00020\fH\u0016J\u0010\u0010{\u001a\u00020\"2\u0006\u0010|\u001a\u00020:H\u0016J\b\u0010}\u001a\u00020\"H\u0002J\u0010\u0010~\u001a\u00020\"2\u0006\u0010y\u001a\u00020\u0014H\u0002J\b\u0010\u007f\u001a\u00020\"H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?¨\u0006\u0082\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionsBottomSheet;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/BasePromoPayOptionSheet;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionViewModel;", "Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiBankBalanceUpdateListener;", "Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/BankOfferPPBLCheckBalanceListner;", "Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiOnboardingResultListener;", "<init>", "()V", "mPayOptionListAdapter", "Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionListAdapter;", "mPayOptionsList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "Lkotlin/collections/ArrayList;", "getMPayOptionsList", "()Ljava/util/ArrayList;", "setMPayOptionsList", "(Ljava/util/ArrayList;)V", "selectedPayOption", "selectedPayOptionPosition", "", "prevSelectedPosition", "handler", "Landroid/os/Handler;", "verifyResponseData", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$VerifyResponseData;", "binding", "Lnet/one97/paytm/nativesdk/databinding/FragmentPromoPayoptionsBinding;", "activateString", "", "defaultInterval", "lastTimeClicked", "", "onActivityResult", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "onUpiOnboardingResult", "updateUpiProfileDataForORFlow", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", SFConstants.VIEW, "Landroid/view/View;", "getViewModel", "getLayoutId", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initView", "checkUpiAndPopulateList", "populateList", "addUpiOptions", "", "keyboardListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "broadcastReceiver", "net/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionsBottomSheet$broadcastReceiver$1", "Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionsBottomSheet$broadcastReceiver$1;", "onStop", "onClick", "v", "applyPostpaidEligibilityToPayOptions", "isPayOptionDisabled", TooltipItemAddressModel.TYPE_ITEM, "checkIfDisable", "selectNewCardView", "updatePosition", "pos", "checkVpaDisability", "selectPositionAt", "selectNextEnabledPayOption", "fromPosition", "onApplyOfferClick", "selectedItem", "callPpblBalance", "showErrorDebitInCreditCard", "setValidateVPAObserver", "fetchCardDetailObserver", "checkBalanceObserver", "applyOfferUpiWallet", "checkUpiWalletSufficientBalance", "handleUpiWalletError", "message", "applyOfferPostPaid", "onPromoCodeRemoved", "errorMessage", "onVerifyPromoSuccess", "cjPayMethodResponse", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "isOfferApplied", "setResetConvFeeDetails", "onVerifyPromoError", "onVerifyPromoNetworkError", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", "onNonPromoError", "scrollRecyclerView", "scrollRecyclerViewWithDelay", "enablePayButton", "disablePayButton", "showLoadingState", "isConfigLoader", "hideLoadingState", SDKConstants.INTENT_ACTION_ENABLE_UI_INTERATION, SDKConstants.INTENT_ACTION_DISABLE_UI_INTERATION, "onBalanceFetched", p524r4.HicDZW.KEY_ACC_REF_ID, SFConstants.UPI_LITE_BALANCE, "", "(Ljava/lang/String;Ljava/lang/Double;)V", "fetchUpiWalletBalance", "selectPayOption", PayUtility.LRN, "position", "updateUpiWalletSyncSuccess", "index", "ppblCheckBalance", "disableApplyOffer", "enable", "notifyDataSetChanged", "notifyItemChanged", "onDestroy", "Companion", "MyDividerItemDecoration", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoPayOptionsBottomSheet extends BasePromoPayOptionSheet<PromoPayOptionViewModel> implements UpiBankBalanceUpdateListener, BankOfferPPBLCheckBalanceListner, UpiOnboardingResultListener {
    private FragmentPromoPayoptionsBinding binding;
    private Handler handler;
    private long lastTimeClicked;
    private PromoPayOptionListAdapter mPayOptionListAdapter;
    public ArrayList<PromoPayOptionAdapterParam> mPayOptionsList;
    private int prevSelectedPosition;
    private PromoPayOptionAdapterParam selectedPayOption;
    private int selectedPayOptionPosition;
    private PaytmSDKRequestClient.VerifyResponseData verifyResponseData;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private String activateString = "";
    private int defaultInterval = 1000;
    private final ViewTreeObserver.OnGlobalLayoutListener keyboardListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.SFMiYa
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            PromoPayOptionsBottomSheet.keyboardListener$lambda$10(this.njNibPNp);
        }
    };
    private final PromoPayOptionsBottomSheet$broadcastReceiver$1 broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet$broadcastReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context p10, Intent p11) {
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = null;
            if (StringsKt.equals(p11 != null ? p11.getAction() : null, SDKConstants.KEY_KEYBOARD_LISTENER, true)) {
                String stringExtra = p11 != null ? p11.getStringExtra("action") : null;
                if (!TextUtils.isEmpty(stringExtra) && StringsKt.equals(stringExtra, SDKConstants.KEY_REGISTER_KEYBOARD_LISTENER, true)) {
                    FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding2 = this.this$0.binding;
                    if (fragmentPromoPayoptionsBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentPromoPayoptionsBinding = fragmentPromoPayoptionsBinding2;
                    }
                    fragmentPromoPayoptionsBinding.rootContainer.getViewTreeObserver().addOnGlobalLayoutListener(this.this$0.keyboardListener);
                    return;
                }
                if (TextUtils.isEmpty(stringExtra) || !StringsKt.equals(stringExtra, SDKConstants.KEY_UNREGISTER_KEYBOARD_LISTENER, true)) {
                    return;
                }
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding3 = this.this$0.binding;
                if (fragmentPromoPayoptionsBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentPromoPayoptionsBinding = fragmentPromoPayoptionsBinding3;
                }
                fragmentPromoPayoptionsBinding.rootContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this.this$0.keyboardListener);
            }
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionsBottomSheet$Companion;", "", "<init>", "()V", "getInstance", "Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionsBottomSheet;", "cjPayMethodResponse", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PromoPayOptionsBottomSheet getInstance(CJPayMethodResponse cjPayMethodResponse) {
            Intrinsics.checkNotNullParameter(cjPayMethodResponse, "cjPayMethodResponse");
            PromoHelper.INSTANCE.getInstance().setCjPayMethodResponse(cjPayMethodResponse);
            return new PromoPayOptionsBottomSheet();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet$applyOfferPostPaid$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"net/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionsBottomSheet$applyOfferPostPaid$2", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApplyAnotherOfferListener;", "onSuccess", "", "onError", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements PaytmSDKRequestClient.ApplyAnotherOfferListener {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onError$lambda$3$lambda$2(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
            Context context = promoPayOptionsBottomSheet.getContext();
            promoPayOptionsBottomSheet.onPromoCodeRemoved(context != null ? context.getString(R.string.pg_native_insufficent_balance) : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onSuccess$lambda$1$lambda$0(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
            Context context = promoPayOptionsBottomSheet.getContext();
            promoPayOptionsBottomSheet.onPromoCodeRemoved(context != null ? context.getString(R.string.pg_native_insufficent_balance) : null);
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.ApplyAnotherOfferListener
        public void onError(PaytmSDKRequestClient.ApiResponseError error) {
            if (PromoPayOptionsBottomSheet.this.getContext() != null) {
                final PromoPayOptionsBottomSheet promoPayOptionsBottomSheet = PromoPayOptionsBottomSheet.this;
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.VI3TfJlk
                    @Override // java.lang.Runnable
                    public final void run() {
                        PromoPayOptionsBottomSheet.AnonymousClass2.onError$lambda$3$lambda$2(promoPayOptionsBottomSheet);
                    }
                });
            }
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.ApplyAnotherOfferListener
        public void onSuccess() {
            if (PromoPayOptionsBottomSheet.this.getContext() != null) {
                final PromoPayOptionsBottomSheet promoPayOptionsBottomSheet = PromoPayOptionsBottomSheet.this;
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.U080F
                    @Override // java.lang.Runnable
                    public final void run() {
                        PromoPayOptionsBottomSheet.AnonymousClass2.onSuccess$lambda$1$lambda$0(promoPayOptionsBottomSheet);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet$onApplyOfferClick$6, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionsBottomSheet$onApplyOfferClick$6", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationInternalListener;", "onStatusReceived", "", "status", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass6 implements OnWalletReactivationInternalListener {
        final /* synthetic */ PromoPayOptionAdapterParam $selectedItem;

        public AnonymousClass6(PromoPayOptionAdapterParam promoPayOptionAdapterParam) {
            this.$selectedItem = promoPayOptionAdapterParam;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onStatusReceived$lambda$2(PromoPayOptionAdapterParam promoPayOptionAdapterParam, boolean z10, PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
            promoPayOptionAdapterParam.setShouldContinueReactivation(Boolean.FALSE);
            if (!z10) {
                LogUtility.d("VVIP", "onStatusReceived false");
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = promoPayOptionsBottomSheet.binding;
                if (fragmentPromoPayoptionsBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding = null;
                }
                fragmentPromoPayoptionsBinding.tvApplyOffer.setText(promoPayOptionsBottomSheet.getString(R.string.pg_apply_Offer));
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding2 = promoPayOptionsBottomSheet.binding;
                if (fragmentPromoPayoptionsBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding2 = null;
                }
                fragmentPromoPayoptionsBinding2.tvApplyOffer.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                promoPayOptionsBottomSheet.notifyItemChanged(0);
                promoPayOptionsBottomSheet.notifyDataSetChanged();
                return;
            }
            promoPayOptionAdapterParam.setWalletDisabled(false);
            promoPayOptionsBottomSheet.notifyDataSetChanged();
            ArrayList<PaymentIntent> arrayList = new ArrayList<>();
            PaymentIntent paymentIntent = new PaymentIntent();
            paymentIntent.setMode(promoPayOptionAdapterParam.getMode());
            PromoHelper.Companion companion = PromoHelper.INSTANCE;
            paymentIntent.setTxnAmount(companion.getInstance().getAmount());
            arrayList.add(paymentIntent);
            PromoPayOptionsBottomSheet.showLoadingState$default(promoPayOptionsBottomSheet, false, 1, null);
            companion.getInstance().setSelectedPaymentInstrument(promoPayOptionAdapterParam);
            PromoPayOptionAdapterParam selectedPaymentInstrument = companion.getInstance().getSelectedPaymentInstrument();
            BaseDataModel data = selectedPaymentInstrument != null ? selectedPaymentInstrument.getData() : null;
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PaymentModes");
            IsActive isActive = ((PaymentModes) data).getIsActive();
            if (isActive != null) {
                isActive.setStatus(Boolean.TRUE);
            }
            PromoPayOptionAdapterParam selectedPaymentInstrument2 = companion.getInstance().getSelectedPaymentInstrument();
            if (selectedPaymentInstrument2 != null) {
                companion.getInstance().onPaymentModeSelected(arrayList, selectedPaymentInstrument2);
            }
        }

        @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener
        public void onStatusReceived(final boolean status) {
            FragmentActivity activity = PromoPayOptionsBottomSheet.this.getActivity();
            if (activity != null) {
                final PromoPayOptionAdapterParam promoPayOptionAdapterParam = this.$selectedItem;
                final PromoPayOptionsBottomSheet promoPayOptionsBottomSheet = PromoPayOptionsBottomSheet.this;
                activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.O5Z56VT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        PromoPayOptionsBottomSheet.AnonymousClass6.onStatusReceived$lambda$2(promoPayOptionAdapterParam, status, promoPayOptionsBottomSheet);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet$onVerifyPromoSuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"net/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionsBottomSheet$onVerifyPromoSuccess$1", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApplyAnotherOfferListener;", "onSuccess", "", "onError", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C26391 implements PaytmSDKRequestClient.ApplyAnotherOfferListener {
        public C26391() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onError$lambda$1(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
            if (promoPayOptionsBottomSheet.getContext() != null) {
                Context context = promoPayOptionsBottomSheet.getContext();
                promoPayOptionsBottomSheet.onPromoCodeRemoved(context != null ? context.getString(R.string.pg_native_insufficent_balance) : null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onSuccess$lambda$0(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
            if (promoPayOptionsBottomSheet.getContext() != null) {
                Context context = promoPayOptionsBottomSheet.getContext();
                promoPayOptionsBottomSheet.onPromoCodeRemoved(context != null ? context.getString(R.string.pg_native_insufficent_balance) : null);
            }
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.ApplyAnotherOfferListener
        public void onError(PaytmSDKRequestClient.ApiResponseError error) {
            Handler handler = new Handler(Looper.getMainLooper());
            final PromoPayOptionsBottomSheet promoPayOptionsBottomSheet = PromoPayOptionsBottomSheet.this;
            handler.post(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.JmXmcSi
                @Override // java.lang.Runnable
                public final void run() {
                    PromoPayOptionsBottomSheet.C26391.onError$lambda$1(promoPayOptionsBottomSheet);
                }
            });
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.ApplyAnotherOfferListener
        public void onSuccess() {
            Handler handler = new Handler(Looper.getMainLooper());
            final PromoPayOptionsBottomSheet promoPayOptionsBottomSheet = PromoPayOptionsBottomSheet.this;
            handler.post(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.AXWzg4r
                @Override // java.lang.Runnable
                public final void run() {
                    PromoPayOptionsBottomSheet.C26391.onSuccess$lambda$0(promoPayOptionsBottomSheet);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyOfferPostPaid() {
        PromoPayOptionViewModel mViewModel = getMViewModel();
        PromoPayOptionAdapterParam promoPayOptionAdapterParam = this.selectedPayOption;
        CJRFetchBalanceResponse fetchBalanceResponse = promoPayOptionAdapterParam != null ? promoPayOptionAdapterParam.getFetchBalanceResponse() : null;
        Intrinsics.checkNotNull(fetchBalanceResponse);
        if (!mViewModel.hasSufficientBalance(fetchBalanceResponse)) {
            PromoHelper.INSTANCE.getInstance().clearPromo(new AnonymousClass2());
            return;
        }
        applyOffer();
        PaytmSDKRequestClient.VerifyResponseData verifyResponseData = this.verifyResponseData;
        if (verifyResponseData != null) {
            setResetConvFeeDetails(verifyResponseData);
        }
        hideLoadingState$default(this, false, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    private final void applyOfferUpiWallet() {
        PaytmSDKRequestClient.VerifyResponseData verifyResponseData = this.verifyResponseData;
        if ((verifyResponseData != null ? verifyResponseData.getConvFeeResponse() : null) != null) {
            PromoHelper.Companion companion = PromoHelper.INSTANCE;
            if (companion.getInstance().getPaymentIntentBeforeApply() != null) {
                ConvenienceFeeOrController companion2 = ConvenienceFeeOrController.INSTANCE.getInstance();
                PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = verifyResponseData.getConvFeeResponse();
                Intrinsics.checkNotNullExpressionValue(convFeeResponse, "getConvFeeResponse(...)");
                ArrayList<PaymentIntent> paymentIntentBeforeApply = companion.getInstance().getPaymentIntentBeforeApply();
                Intrinsics.checkNotNull(paymentIntentBeforeApply);
                companion2.setConvFeeResponse(convFeeResponse, paymentIntentBeforeApply, verifyResponseData.getVerifyModel());
            } else {
                ConvenienceFeeOrController.INSTANCE.getInstance().resetConvenienceFee();
            }
        } else {
            ConvenienceFeeOrController.INSTANCE.getInstance().resetConvenienceFee();
        }
        checkUpiWalletSufficientBalance();
    }

    private final void applyPostpaidEligibilityToPayOptions() {
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        double amount = companion.getInstance().getAmount() - companion.getInstance().getInstantDiscount();
        for (PromoPayOptionAdapterParam promoPayOptionAdapterParam : getMPayOptionsList()) {
            if (promoPayOptionAdapterParam.getVIEWTYPE() == 3 && (promoPayOptionAdapterParam.getData() instanceof VpaBankAccountDetail)) {
                BaseDataModel data = promoPayOptionAdapterParam.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail");
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                UpiPostpaidEligibilityHelper.applyPostpaidEligibilityToPromoItem(promoPayOptionAdapterParam, (VpaBankAccountDetail) data, amount, contextRequireContext);
            }
        }
    }

    private final void callPpblBalance(final PromoPayOptionAdapterParam selectedPayOption) {
        if ((selectedPayOption == null || selectedPayOption.getVIEWTYPE() != 5) && (selectedPayOption == null || selectedPayOption.getVIEWTYPE() != 6)) {
            return;
        }
        if ((selectedPayOption != null ? selectedPayOption.getFetchBalanceResponse() : null) == null) {
            getMViewModel().checkBalance(selectedPayOption != null ? selectedPayOption.getMode() : null, new Function1() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PromoPayOptionsBottomSheet.callPpblBalance$lambda$24(this.njNibPNp, selectedPayOption, (CJRFetchBalanceResponse) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit callPpblBalance$lambda$24(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet, PromoPayOptionAdapterParam promoPayOptionAdapterParam, CJRFetchBalanceResponse cJRFetchBalanceResponse) {
        int iIndexOf = promoPayOptionsBottomSheet.getMPayOptionsList().indexOf(promoPayOptionAdapterParam);
        if (iIndexOf != -1) {
            promoPayOptionsBottomSheet.getMPayOptionsList().get(iIndexOf).setFetchBalanceResponse(cJRFetchBalanceResponse);
            promoPayOptionsBottomSheet.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    private final void checkBalanceObserver() {
        getMViewModel().getCheckBalanceObserver().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet.checkBalanceObserver.1
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(CJRFetchBalanceResponse response) {
                Body body;
                BalanceInfo balanceInfo;
                if (TextUtils.isEmpty((response == null || (body = response.getBody()) == null || (balanceInfo = body.getBalanceInfo()) == null) ? null : balanceInfo.getValue())) {
                    PromoHelper.INSTANCE.getInstance().clearPromo(new PromoPayOptionsBottomSheet$checkBalanceObserver$1$onChanged$1(PromoPayOptionsBottomSheet.this));
                    return;
                }
                PromoPayOptionAdapterParam promoPayOptionAdapterParam = PromoPayOptionsBottomSheet.this.selectedPayOption;
                if (promoPayOptionAdapterParam != null) {
                    promoPayOptionAdapterParam.setFetchBalanceResponse(response);
                }
                PromoPayOptionsBottomSheet.this.applyOfferPostPaid();
            }
        });
    }

    private final void checkIfDisable() {
        int i10 = this.selectedPayOptionPosition;
        if (i10 < 0 || i10 >= getMPayOptionsList().size()) {
            return;
        }
        PromoPayOptionAdapterParam promoPayOptionAdapterParam = getMPayOptionsList().get(this.selectedPayOptionPosition);
        Intrinsics.checkNotNullExpressionValue(promoPayOptionAdapterParam, "get(...)");
        PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = promoPayOptionAdapterParam;
        if (promoPayOptionAdapterParam2.getVIEWTYPE() == 0 && (promoPayOptionAdapterParam2.getData() instanceof SavedInstruments)) {
            BaseDataModel data = promoPayOptionAdapterParam2.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.SavedInstruments");
            SavedInstruments savedInstruments = (SavedInstruments) data;
            if (savedInstruments.isCardCoFT() && !savedInstruments.isCoFTPaymentSupported()) {
                selectNewCardView();
                return;
            }
        }
        if (isPayOptionDisabled(promoPayOptionAdapterParam2)) {
            selectNextEnabledPayOption(this.selectedPayOptionPosition + 1);
        }
    }

    private final void checkUpiAndPopulateList() {
        net.one97.paytm.nativesdk.common.model.Body body;
        CJPayMethodResponse cjPayMethodResponse = PromoHelper.INSTANCE.getInstance().getCjPayMethodResponse();
        if (GTMLoader.getBoolean(SDKConstants.KEY_ENABLE_UPI_OR_FLOW, true)) {
            if (PaymentModeUtils.isUpiIntentEnabled((cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null) ? null : body.getMerchantPayOption())) {
                showLoadingState(true);
                getMViewModel().callFetchMerchantConfig(getContext());
                getMViewModel().getUpiAccountsFetched().observe(this, new PromoPayOptionsBottomSheet$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PromoPayOptionsBottomSheet.checkUpiAndPopulateList$lambda$1(this.njNibPNp, (Boolean) obj);
                    }
                }));
                return;
            }
        }
        populateList(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkUpiAndPopulateList$lambda$1(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        promoPayOptionsBottomSheet.populateList(bool.booleanValue());
        promoPayOptionsBottomSheet.hideLoadingState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkUpiWalletSufficientBalance() {
        PromoPayOptionAdapterParam promoPayOptionAdapterParam = this.selectedPayOption;
        if (promoPayOptionAdapterParam != null && promoPayOptionAdapterParam.getVIEWTYPE() == 12) {
            if (promoPayOptionAdapterParam.isUpiWalletSyncedFailed()) {
                String string = getString(R.string.pg_upi_wallet_error_sync);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                handleUpiWalletError(string);
                return;
            }
            if (promoPayOptionAdapterParam.isWalletDisabled()) {
                if (promoPayOptionAdapterParam.getUpiBankBalance() != null) {
                    String string2 = getString(R.string.pg_upi_wallet_insufficient_balance, promoPayOptionAdapterParam.getUpiBankBalance().toString());
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    handleUpiWalletError(string2);
                    return;
                } else {
                    String string3 = getString(R.string.pg_upi_wallet_error_sync);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    handleUpiWalletError(string3);
                    return;
                }
            }
            BaseDataModel data = promoPayOptionAdapterParam.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PaymentModes");
            PaymentModes paymentModes = (PaymentModes) data;
            if (!promoPayOptionAdapterParam.isUpiWalletSynced()) {
                UpiWalletHelper upiWalletHelper = getMViewModel().getUpiWalletHelper();
                if (upiWalletHelper != null) {
                    upiWalletHelper.fetchUpiWalletSyncStatus(new UpiWalletCallbackListener.UpiWalletSyncListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet.checkUpiWalletSufficientBalance.1
                        @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletSyncListener
                        public void failure(CustomVolleyError volleyError) {
                            PromoPayOptionsBottomSheet promoPayOptionsBottomSheet = PromoPayOptionsBottomSheet.this;
                            String string4 = promoPayOptionsBottomSheet.getString(R.string.pg_upi_wallet_error_sync);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            promoPayOptionsBottomSheet.handleUpiWalletError(string4);
                        }

                        @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletSyncListener
                        public void success(boolean isSynced) {
                            if (!isSynced) {
                                PromoPayOptionsBottomSheet promoPayOptionsBottomSheet = PromoPayOptionsBottomSheet.this;
                                String string4 = promoPayOptionsBottomSheet.getString(R.string.pg_upi_wallet_error_sync);
                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                promoPayOptionsBottomSheet.handleUpiWalletError(string4);
                                return;
                            }
                            PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = PromoPayOptionsBottomSheet.this.selectedPayOption;
                            if (promoPayOptionAdapterParam2 != null) {
                                promoPayOptionAdapterParam2.setUpiWalletSynced(true);
                            }
                            PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = PromoPayOptionsBottomSheet.this.selectedPayOption;
                            if (promoPayOptionAdapterParam3 != null) {
                                UpiWalletHelper upiWalletHelper2 = PromoPayOptionsBottomSheet.this.getMViewModel().getUpiWalletHelper();
                                promoPayOptionAdapterParam3.setUpiWalletBalance(upiWalletHelper2 != null ? Double.valueOf(upiWalletHelper2.getBalance()) : null);
                            }
                            PromoPayOptionsBottomSheet.this.checkUpiWalletSufficientBalance();
                        }
                    });
                    return;
                }
                return;
            }
            double payableAmount = getMViewModel().getPayableAmount();
            Double dValueOf = Double.valueOf(payableAmount);
            LRNDetail lrnDetails = paymentModes.getLrnDetails();
            if (PaymentCalcUtils.isLitePerTxnLimitBreached(dValueOf, lrnDetails != null ? lrnDetails.getPerTxnLimit() : null) && DirectPaymentBL.getInstance().getUpiLiteLimitInfo() != null && DirectPaymentBL.getInstance().getUpiLiteLimitInfo().second != null) {
                Object second = DirectPaymentBL.getInstance().getUpiLiteLimitInfo().second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                handleUpiWalletError((String) second);
            } else {
                if (promoPayOptionAdapterParam.getUpiWalletBalance() != null && payableAmount <= promoPayOptionAdapterParam.getUpiWalletBalance().doubleValue()) {
                    applyOffer();
                    return;
                }
                String string4 = getString(R.string.pg_upi_wallet_insufficient_balance, promoPayOptionAdapterParam.getUpiBankBalance().toString());
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                handleUpiWalletError(string4);
            }
        }
    }

    private final void enablePayButton() {
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = this.binding;
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding2 = null;
        if (fragmentPromoPayoptionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPromoPayoptionsBinding = null;
        }
        fragmentPromoPayoptionsBinding.llApplyOffer.setOnClickListener(this);
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding3 = this.binding;
        if (fragmentPromoPayoptionsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentPromoPayoptionsBinding2 = fragmentPromoPayoptionsBinding3;
        }
        fragmentPromoPayoptionsBinding2.llApplyOffer.setBackgroundResource(R.drawable.nativesdk_button_click);
    }

    private final void fetchCardDetailObserver() {
        getMViewModel().getFetchCardDetailObserver().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet.fetchCardDetailObserver.1
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(GetCardDetailsResponse response) {
                ResultInfo resultInfo;
                String paymentMode;
                CardDetails cardDetails;
                BinDetails binDetail;
                CardDetails cardDetails2;
                CardDetails cardDetails3;
                Boolean prepaidCard;
                CardDetails cardDetails4;
                BinDetails binDetail2;
                CardDetails cardDetails5;
                BinDetails binDetail3;
                CardDetails cardDetails6;
                BinDetails binDetail4;
                String cardNumber;
                String strReplace$default;
                CardDetails cardDetails7;
                BinDetails binDetail5;
                CardDetails cardDetails8;
                BinDetails binDetail6;
                ResultInfo resultInfo2;
                net.one97.paytm.nativesdk.orflow.promo.model.Body body;
                ResultInfo resultInfo3;
                String resultMsg = null;
                supportedCardSubTypes = null;
                String[] supportedCardSubTypes = null;
                resultMsg = null;
                if (((response == null || (body = response.getBody()) == null || (resultInfo3 = body.getResultInfo()) == null) ? null : resultInfo3.getResultStatus()) == null) {
                    PromoPayOptionsBottomSheet.this.onNonPromoError(null);
                    return;
                }
                net.one97.paytm.nativesdk.orflow.promo.model.Body body2 = response.getBody();
                if (!StringsKt.equals("S", (body2 == null || (resultInfo2 = body2.getResultInfo()) == null) ? null : resultInfo2.getResultStatus(), true)) {
                    PromoPayOptionsBottomSheet promoPayOptionsBottomSheet = PromoPayOptionsBottomSheet.this;
                    net.one97.paytm.nativesdk.orflow.promo.model.Body body3 = response.getBody();
                    if (body3 != null && (resultInfo = body3.getResultInfo()) != null) {
                        resultMsg = resultInfo.getResultMsg();
                    }
                    promoPayOptionsBottomSheet.onNonPromoError(resultMsg);
                    return;
                }
                if (PromoPayOptionsBottomSheet.this.selectedPayOption != null) {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam = PromoPayOptionsBottomSheet.this.selectedPayOption;
                    Intrinsics.checkNotNull(promoPayOptionAdapterParam);
                    if (!promoPayOptionAdapterParam.isSupportsBothCreditAndDebitCard()) {
                        net.one97.paytm.nativesdk.orflow.promo.model.Body body4 = response.getBody();
                        if (((body4 == null || (cardDetails8 = body4.getCardDetails()) == null || (binDetail6 = cardDetails8.getBinDetail()) == null) ? null : binDetail6.getPaymentMode()) != null) {
                            PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = PromoPayOptionsBottomSheet.this.selectedPayOption;
                            String mode = promoPayOptionAdapterParam2 != null ? promoPayOptionAdapterParam2.getMode() : null;
                            net.one97.paytm.nativesdk.orflow.promo.model.Body body5 = response.getBody();
                            if (!StringsKt.equals(mode, (body5 == null || (cardDetails7 = body5.getCardDetails()) == null || (binDetail5 = cardDetails7.getBinDetail()) == null) ? null : binDetail5.getPaymentMode(), true)) {
                                PromoPayOptionsBottomSheet.this.showErrorDebitInCreditCard();
                                return;
                            }
                        }
                    }
                }
                net.one97.paytm.nativesdk.orflow.promo.model.Body body6 = response.getBody();
                if (body6 != null) {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = PromoPayOptionsBottomSheet.this.selectedPayOption;
                    body6.setCardNumber(promoPayOptionAdapterParam3 != null ? promoPayOptionAdapterParam3.getCardNumber() : null);
                }
                PromoPayOptionAdapterParam promoPayOptionAdapterParam4 = PromoPayOptionsBottomSheet.this.selectedPayOption;
                if (promoPayOptionAdapterParam4 != null) {
                    promoPayOptionAdapterParam4.setData(response);
                }
                PaymentIntent paymentIntent = new PaymentIntent();
                PromoPayOptionsBottomSheet promoPayOptionsBottomSheet2 = PromoPayOptionsBottomSheet.this;
                PromoHelper.Companion companion = PromoHelper.INSTANCE;
                paymentIntent.setTxnAmount(companion.getInstance().getAmount());
                PromoPayOptionAdapterParam promoPayOptionAdapterParam5 = promoPayOptionsBottomSheet2.selectedPayOption;
                boolean zBooleanValue = false;
                if (promoPayOptionAdapterParam5 != null && (cardNumber = promoPayOptionAdapterParam5.getCardNumber()) != null && (strReplace$default = StringsKt.replace$default(cardNumber, SDKConstants.cardNumberSpace.toString(), "", false, 4, (Object) null)) != null && !StringsKt.isBlank(strReplace$default) && strReplace$default.length() >= 6) {
                    String strSubstring = strReplace$default.substring(0, 6);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    paymentIntent.setBin6(strSubstring);
                }
                if (companion.getInstance().getIs8DigitBin()) {
                    net.one97.paytm.nativesdk.orflow.promo.model.Body body7 = response.getBody();
                    paymentIntent.setBin8((body7 == null || (cardDetails6 = body7.getCardDetails()) == null || (binDetail4 = cardDetails6.getBinDetail()) == null) ? null : binDetail4.getBin());
                }
                PromoPayOptionAdapterParam promoPayOptionAdapterParam6 = promoPayOptionsBottomSheet2.selectedPayOption;
                String mode2 = promoPayOptionAdapterParam6 != null ? promoPayOptionAdapterParam6.getMode() : null;
                if (mode2 == null || mode2.length() == 0) {
                    net.one97.paytm.nativesdk.orflow.promo.model.Body body8 = response.getBody();
                    if (body8 == null || (cardDetails = body8.getCardDetails()) == null || (binDetail = cardDetails.getBinDetail()) == null || (paymentMode = binDetail.getPaymentMode()) == null) {
                        paymentMode = "";
                    }
                } else {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam7 = promoPayOptionsBottomSheet2.selectedPayOption;
                    paymentMode = promoPayOptionAdapterParam7 != null ? promoPayOptionAdapterParam7.getMode() : null;
                }
                paymentIntent.setMode(paymentMode);
                net.one97.paytm.nativesdk.orflow.promo.model.Body body9 = response.getBody();
                paymentIntent.setCardHash(body9 != null ? body9.getCardHash() : null);
                paymentIntent.setBanks(new ArrayList<>());
                ArrayList<String> banks = paymentIntent.getBanks();
                net.one97.paytm.nativesdk.orflow.promo.model.Body body10 = response.getBody();
                banks.add((body10 == null || (cardDetails5 = body10.getCardDetails()) == null || (binDetail3 = cardDetails5.getBinDetail()) == null) ? null : binDetail3.getIssuingBankCode());
                paymentIntent.setChannels(new ArrayList<>());
                ArrayList<String> channels = paymentIntent.getChannels();
                net.one97.paytm.nativesdk.orflow.promo.model.Body body11 = response.getBody();
                channels.add((body11 == null || (cardDetails4 = body11.getCardDetails()) == null || (binDetail2 = cardDetails4.getBinDetail()) == null) ? null : binDetail2.getChannelCode());
                net.one97.paytm.nativesdk.orflow.promo.model.Body body12 = response.getBody();
                if (body12 != null && (cardDetails3 = body12.getCardDetails()) != null && (prepaidCard = cardDetails3.getPrepaidCard()) != null) {
                    zBooleanValue = prepaidCard.booleanValue();
                }
                paymentIntent.setPrepaidCard(zBooleanValue);
                net.one97.paytm.nativesdk.orflow.promo.model.Body body13 = response.getBody();
                if (body13 != null && (cardDetails2 = body13.getCardDetails()) != null) {
                    supportedCardSubTypes = cardDetails2.getSupportedCardSubTypes();
                }
                paymentIntent.setCorporateCard(CardEmiUtils.checkIfCorporateCard(supportedCardSubTypes));
                ArrayList<PaymentIntent> arrayList = new ArrayList<>();
                arrayList.add(paymentIntent);
                PromoHelper companion2 = companion.getInstance();
                PromoPayOptionAdapterParam promoPayOptionAdapterParam8 = PromoPayOptionsBottomSheet.this.selectedPayOption;
                Intrinsics.checkNotNull(promoPayOptionAdapterParam8);
                companion2.onPaymentModeSelected(arrayList, promoPayOptionAdapterParam8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleUpiWalletError(final String message) {
        PromoHelper.INSTANCE.getInstance().clearPromo(new PaytmSDKRequestClient.ApplyAnotherOfferListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet.handleUpiWalletError.1
            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.ApplyAnotherOfferListener
            public void onError(PaytmSDKRequestClient.ApiResponseError error) {
                if (PromoPayOptionsBottomSheet.this.getContext() != null) {
                    PromoPayOptionsBottomSheet promoPayOptionsBottomSheet = PromoPayOptionsBottomSheet.this;
                    promoPayOptionsBottomSheet.onPromoCodeRemoved(promoPayOptionsBottomSheet.getString(R.string.pg_upi_wallet_error_sync));
                }
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.ApplyAnotherOfferListener
            public void onSuccess() {
                PromoPayOptionsBottomSheet.this.onPromoCodeRemoved(message);
            }
        });
    }

    private final void hideLoadingState(boolean isConfigLoader) {
        LottieAnimationView lottieAnimationView;
        if (getIsmViewInitialed()) {
            enableUiInteraction();
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = null;
            if (isConfigLoader) {
                lottieAnimationView = (LottieAnimationView) getMView().findViewById(R.id.ltv_loading_config);
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding2 = this.binding;
                if (fragmentPromoPayoptionsBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding2 = null;
                }
                fragmentPromoPayoptionsBinding2.ltvLoadingConfig.setVisibility(8);
            } else {
                lottieAnimationView = (LottieAnimationView) getMView().findViewById(R.id.ltv_loading);
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding3 = this.binding;
                if (fragmentPromoPayoptionsBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding3 = null;
                }
                fragmentPromoPayoptionsBinding3.ltvLoading.setVisibility(8);
            }
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding4 = this.binding;
            if (fragmentPromoPayoptionsBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPromoPayoptionsBinding4 = null;
            }
            fragmentPromoPayoptionsBinding4.llApplyOffer.setBackgroundResource(R.drawable.promo_pay_button_click);
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
                lottieAnimationView.cancelAnimation();
            }
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding5 = this.binding;
            if (fragmentPromoPayoptionsBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentPromoPayoptionsBinding = fragmentPromoPayoptionsBinding5;
            }
            fragmentPromoPayoptionsBinding.tvApplyOffer.setVisibility(0);
        }
    }

    public static /* synthetic */ void hideLoadingState$default(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        promoPayOptionsBottomSheet.hideLoadingState(z10);
    }

    private final boolean isPayOptionDisabled(PromoPayOptionAdapterParam item) {
        int viewtype = item.getVIEWTYPE();
        if (viewtype != 3) {
            if (viewtype != 12) {
                return false;
            }
            return item.isUpiWalletSyncedFailed() || item.isWalletDisabled();
        }
        if (!item.isVpaDisabled()) {
            if (item.getData() instanceof VpaBankAccountDetail) {
                BaseDataModel data = item.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail");
                if (Intrinsics.areEqual(((VpaBankAccountDetail) data).getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void keyboardListener$lambda$10(final PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
        Rect rect = new Rect();
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = promoPayOptionsBottomSheet.binding;
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding2 = null;
        if (fragmentPromoPayoptionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPromoPayoptionsBinding = null;
        }
        fragmentPromoPayoptionsBinding.rootContainer.getWindowVisibleDisplayFrame(rect);
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding3 = promoPayOptionsBottomSheet.binding;
        if (fragmentPromoPayoptionsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPromoPayoptionsBinding3 = null;
        }
        int height = fragmentPromoPayoptionsBinding3.rootContainer.getRootView().getHeight();
        if (height - rect.bottom > ((double) height) * 0.15d) {
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding4 = promoPayOptionsBottomSheet.binding;
            if (fragmentPromoPayoptionsBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPromoPayoptionsBinding4 = null;
            }
            NestedScrollView nestedScrollView = fragmentPromoPayoptionsBinding4.promoScrollView;
            if (nestedScrollView != null) {
                int bottom = nestedScrollView.getBottom();
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding5 = promoPayOptionsBottomSheet.binding;
                if (fragmentPromoPayoptionsBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding5 = null;
                }
                fragmentPromoPayoptionsBinding5.promoScrollView.m7KrVcu(0, bottom);
            }
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding6 = promoPayOptionsBottomSheet.binding;
            if (fragmentPromoPayoptionsBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentPromoPayoptionsBinding2 = fragmentPromoPayoptionsBinding6;
            }
            NestedScrollView nestedScrollView2 = fragmentPromoPayoptionsBinding2.promoScrollView;
            if (nestedScrollView2 != null) {
                nestedScrollView2.postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.GU39Hcg
                    @Override // java.lang.Runnable
                    public final void run() {
                        PromoPayOptionsBottomSheet.keyboardListener$lambda$10$lambda$9(this.njNibPNp);
                    }
                }, 200L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void keyboardListener$lambda$10$lambda$9(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = promoPayOptionsBottomSheet.binding;
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding2 = null;
        if (fragmentPromoPayoptionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPromoPayoptionsBinding = null;
        }
        NestedScrollView nestedScrollView = fragmentPromoPayoptionsBinding.promoScrollView;
        if (nestedScrollView != null) {
            int bottom = nestedScrollView.getBottom();
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding3 = promoPayOptionsBottomSheet.binding;
            if (fragmentPromoPayoptionsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentPromoPayoptionsBinding2 = fragmentPromoPayoptionsBinding3;
            }
            fragmentPromoPayoptionsBinding2.promoScrollView.m7KrVcu(0, bottom);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyDataSetChanged() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                PromoPayOptionsBottomSheet.notifyDataSetChanged$lambda$35(this.njNibPNp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyDataSetChanged$lambda$35(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
        PromoPayOptionListAdapter promoPayOptionListAdapter = promoPayOptionsBottomSheet.mPayOptionListAdapter;
        if (promoPayOptionListAdapter != null) {
            promoPayOptionListAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyItemChanged(final int index) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                PromoPayOptionsBottomSheet.notifyItemChanged$lambda$36(this.njNibPNp, index);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyItemChanged$lambda$36(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet, int i10) {
        PromoPayOptionListAdapter promoPayOptionListAdapter = promoPayOptionsBottomSheet.mPayOptionListAdapter;
        if (promoPayOptionListAdapter != null) {
            promoPayOptionListAdapter.notifyItemChanged(i10);
        }
    }

    private final void onApplyOfferClick(PromoPayOptionAdapterParam selectedItem) {
        BaseDataModel data;
        String string;
        if (!NetworkUrlUtils.isNetworkAvailable(getContext())) {
            Toast.makeText(getContext(), getString(R.string.pg_no_internet), 0).show();
        }
        if (selectedItem == null || selectedItem.getData() == null) {
            Toast.makeText(getContext(), "Please select a payment method to apply offer", 0).show();
            return;
        }
        if (selectedItem.getVIEWTYPE() != 11) {
            showLoadingState$default(this, false, 1, null);
        }
        int viewtype = selectedItem.getVIEWTYPE();
        if (viewtype == 11) {
            if (selectedItem.getUserWalletReactivation().booleanValue() && selectedItem.getShouldContinueReactivation().booleanValue()) {
                registerWalletEventFlux(new AnonymousClass6(selectedItem));
                openWallReactivationFlow();
                return;
            }
            ArrayList<PaymentIntent> arrayList = new ArrayList<>();
            PaymentIntent paymentIntent = new PaymentIntent();
            paymentIntent.setMode(selectedItem.getMode());
            PromoHelper.Companion companion = PromoHelper.INSTANCE;
            paymentIntent.setTxnAmount(companion.getInstance().getAmount());
            arrayList.add(paymentIntent);
            showLoadingState$default(this, false, 1, null);
            companion.getInstance().onPaymentModeSelected(arrayList, selectedItem);
            return;
        }
        if (viewtype == 12) {
            ArrayList<PaymentIntent> arrayList2 = new ArrayList<>();
            PaymentIntent paymentIntent2 = new PaymentIntent();
            paymentIntent2.setMode(selectedItem.getMode());
            PromoHelper.Companion companion2 = PromoHelper.INSTANCE;
            paymentIntent2.setTxnAmount(companion2.getInstance().getAmount());
            VpaBankAccountDetail vpaBankAccountDetail = selectedItem.getVpaBankAccountDetail();
            paymentIntent2.setAccountType(vpaBankAccountDetail != null ? vpaBankAccountDetail.getAccountType() : null);
            ArrayList<String> arrayList3 = new ArrayList<>();
            VpaBankAccountDetail vpaBankAccountDetail2 = selectedItem.getVpaBankAccountDetail();
            String accountType = vpaBankAccountDetail2 != null ? vpaBankAccountDetail2.getAccountType() : null;
            VpaBankAccountDetail vpaBankAccountDetail3 = selectedItem.getVpaBankAccountDetail();
            arrayList3.add(UpiUtils.getSubModeForORUpi(accountType, vpaBankAccountDetail3 != null ? vpaBankAccountDetail3.isUpiCreditLine() : null));
            paymentIntent2.setSubMode(arrayList3);
            arrayList2.add(paymentIntent2);
            companion2.getInstance().onPaymentModeSelected(arrayList2, selectedItem);
            return;
        }
        switch (viewtype) {
            case 0:
                BaseDataModel data2 = selectedItem.getData();
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.SavedInstruments");
                SavedInstruments savedInstruments = (SavedInstruments) data2;
                ArrayList<PaymentIntent> arrayList4 = new ArrayList<>();
                PaymentIntent paymentIntent3 = new PaymentIntent();
                paymentIntent3.setCardHash(savedInstruments.getCardDetails().getCardHash());
                paymentIntent3.setBin6(savedInstruments.getCardDetails().getFirstSixDigit());
                String firstEightDigit = savedInstruments.getCardDetails().getFirstEightDigit();
                if (firstEightDigit != null) {
                    paymentIntent3.setBin8(firstEightDigit);
                }
                PromoPayOptionAdapterParam promoPayOptionAdapterParam = this.selectedPayOption;
                paymentIntent3.setMode(promoPayOptionAdapterParam != null ? promoPayOptionAdapterParam.getMode() : null);
                paymentIntent3.setBanks(new ArrayList<>());
                if (savedInstruments.getIssuingBank() != null) {
                    paymentIntent3.getBanks().add(savedInstruments.getIssuingBank());
                }
                paymentIntent3.setChannels(new ArrayList<>());
                paymentIntent3.getChannels().add(savedInstruments.getChannelCode());
                PromoHelper.Companion companion3 = PromoHelper.INSTANCE;
                paymentIntent3.setTxnAmount(companion3.getInstance().getAmount());
                paymentIntent3.setPrepaidCard(savedInstruments.isPrepaidCard());
                paymentIntent3.setCorporateCard(savedInstruments.isCorporateCard());
                arrayList4.add(paymentIntent3);
                companion3.getInstance().onPaymentModeSelected(arrayList4, selectedItem);
                break;
            case 1:
                ArrayList<PaymentIntent> arrayList5 = new ArrayList<>();
                PaymentIntent paymentIntent4 = new PaymentIntent();
                PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = this.selectedPayOption;
                paymentIntent4.setMode(promoPayOptionAdapterParam2 != null ? promoPayOptionAdapterParam2.getMode() : null);
                PromoHelper.Companion companion4 = PromoHelper.INSTANCE;
                paymentIntent4.setTxnAmount(companion4.getInstance().getAmount());
                paymentIntent4.setBanks(new ArrayList<>());
                PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = this.selectedPayOption;
                if (promoPayOptionAdapterParam3 != null && (data = promoPayOptionAdapterParam3.getData()) != null) {
                    ArrayList<String> banks = paymentIntent4.getBanks();
                    PayChannelOptions payChannelOptions = data instanceof PayChannelOptions ? (PayChannelOptions) data : null;
                    banks.add(payChannelOptions != null ? payChannelOptions.getChannelCode() : null);
                }
                arrayList5.add(paymentIntent4);
                companion4.getInstance().onPaymentModeSelected(arrayList5, selectedItem);
                break;
            case 2:
                if (!getMViewModel().isCardNumberInvalid(selectedItem.getCardNumber(), Integer.valueOf(selectedItem.getCardSizeShouldBe()), Integer.valueOf(selectedItem.getCardSizeMinimum()))) {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam4 = this.selectedPayOption;
                    if (promoPayOptionAdapterParam4 != null) {
                        if ((promoPayOptionAdapterParam4 != null ? promoPayOptionAdapterParam4.getMode() : null) != null) {
                            PromoPayOptionAdapterParam promoPayOptionAdapterParam5 = this.selectedPayOption;
                            Intrinsics.checkNotNull(promoPayOptionAdapterParam5);
                            if (!promoPayOptionAdapterParam5.isSupportsBothCreditAndDebitCard()) {
                                PromoPayOptionViewModel mViewModel = getMViewModel();
                                PromoPayOptionAdapterParam promoPayOptionAdapterParam6 = this.selectedPayOption;
                                String mode = promoPayOptionAdapterParam6 != null ? promoPayOptionAdapterParam6.getMode() : null;
                                Intrinsics.checkNotNull(mode);
                                String cardNumber = selectedItem.getCardNumber();
                                Intrinsics.checkNotNullExpressionValue(cardNumber, "getCardNumber(...)");
                                if (!mViewModel.isBinPayModeSame(mode, StringsKt.replace$default(cardNumber, SDKConstants.cardNumberSpace.toString(), "", false, 4, (Object) null))) {
                                    showErrorDebitInCreditCard();
                                }
                            }
                        }
                    }
                    PromoPayOptionViewModel mViewModel2 = getMViewModel();
                    String cardNumber2 = selectedItem.getCardNumber();
                    Intrinsics.checkNotNullExpressionValue(cardNumber2, "getCardNumber(...)");
                    mViewModel2.fetchCardDetails(StringsKt.replace$default(cardNumber2, SDKConstants.cardNumberSpace.toString(), "", false, 4, (Object) null));
                } else {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam7 = this.selectedPayOption;
                    if (promoPayOptionAdapterParam7 != null) {
                        promoPayOptionAdapterParam7.setInputError(getString(R.string.pg_enter_valid_card_number));
                    }
                    notifyDataSetChanged();
                    hideLoadingState$default(this, false, 1, null);
                    scrollRecyclerViewWithDelay();
                }
                break;
            case 3:
                BaseDataModel data3 = selectedItem.getData();
                VpaBankAccountDetail vpaBankAccountDetail4 = data3 instanceof VpaBankAccountDetail ? (VpaBankAccountDetail) data3 : null;
                PromoHelper.Companion companion5 = PromoHelper.INSTANCE;
                double amount = companion5.getInstance().getAmount() - companion5.getInstance().getInstantDiscount();
                if (UpiPostpaidEligibilityHelper.isPostpaidVpa(vpaBankAccountDetail4) && UpiPostpaidEligibilityHelper.shouldBlockPostpaidVpa(amount)) {
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    selectedItem.setInputError(UpiPostpaidEligibilityHelper.getPostpaidDisableMessage(contextRequireContext));
                    selectedItem.setVpaDisabled(true);
                    notifyDataSetChanged();
                    scrollRecyclerViewWithDelay();
                    hideLoadingState$default(this, false, 1, null);
                } else if (selectedItem.getUpiBankBalance() != null && selectedItem.getUpiBankBalance().doubleValue() >= 0.0d && selectedItem.getUpiBankBalance().doubleValue() < amount) {
                    int i10 = R.string.pg_insufficient_text;
                    Double upiBankBalance = selectedItem.getUpiBankBalance();
                    if (upiBankBalance == null || (string = upiBankBalance.toString()) == null) {
                        string = "";
                    }
                    selectedItem.setInputError(getString(i10, string));
                    notifyDataSetChanged();
                    scrollRecyclerViewWithDelay();
                    hideLoadingState$default(this, false, 1, null);
                } else {
                    ArrayList<PaymentIntent> arrayList6 = new ArrayList<>();
                    PaymentIntent paymentIntent5 = new PaymentIntent();
                    paymentIntent5.setAccountType(vpaBankAccountDetail4 != null ? vpaBankAccountDetail4.getAccountType() : null);
                    paymentIntent5.setSubMode(CollectionsKt.arrayListOf(UpiUtils.getSubModeForORUpi(paymentIntent5.getAccountType(), vpaBankAccountDetail4 != null ? vpaBankAccountDetail4.isUpiCreditLine() : null)));
                    paymentIntent5.setBanks(CollectionsKt.arrayListOf(vpaBankAccountDetail4 != null ? vpaBankAccountDetail4.getIfsc() : null));
                    paymentIntent5.setMode(selectedItem.getMode());
                    paymentIntent5.setTxnAmount(companion5.getInstance().getAmount());
                    paymentIntent5.setBin6(CoBrandedUpiRuPayHelper.bin6ForPaymentIntent(vpaBankAccountDetail4));
                    arrayList6.add(paymentIntent5);
                    companion5.getInstance().onPaymentModeSelected(arrayList6, selectedItem);
                }
                break;
            case 4:
                if (!TextUtils.isEmpty(selectedItem.getUpiAddress())) {
                    String upiAddress = selectedItem.getUpiAddress();
                    Intrinsics.checkNotNullExpressionValue(upiAddress, "getUpiAddress(...)");
                    if (!new Regex(SDKConstants.VPA_REGEX).matches(upiAddress)) {
                        selectedItem.setInputError(getString(R.string.pg_native_enter_valid_vpa_address));
                        notifyDataSetChanged();
                        scrollRecyclerViewWithDelay();
                        hideLoadingState$default(this, false, 1, null);
                    } else {
                        getMViewModel().validateVPA(selectedItem.getUpiAddress());
                    }
                } else {
                    selectedItem.setInputError(getString(R.string.pg_native_enter_vpa_address));
                    notifyDataSetChanged();
                    scrollRecyclerViewWithDelay();
                    hideLoadingState$default(this, false, 1, null);
                }
                break;
            case 5:
                ArrayList<PaymentIntent> arrayList7 = new ArrayList<>();
                PaymentIntent paymentIntent6 = new PaymentIntent();
                paymentIntent6.setMode(selectedItem.getMode());
                PromoHelper.Companion companion6 = PromoHelper.INSTANCE;
                paymentIntent6.setTxnAmount(companion6.getInstance().getAmount());
                arrayList7.add(paymentIntent6);
                companion6.getInstance().onPaymentModeSelected(arrayList7, selectedItem);
                break;
            case 6:
                ArrayList<PaymentIntent> arrayList8 = new ArrayList<>();
                PaymentIntent paymentIntent7 = new PaymentIntent();
                paymentIntent7.setMode(selectedItem.getMode());
                PromoHelper.Companion companion7 = PromoHelper.INSTANCE;
                paymentIntent7.setTxnAmount(companion7.getInstance().getAmount());
                arrayList8.add(paymentIntent7);
                companion7.getInstance().onPaymentModeSelected(arrayList8, selectedItem);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onBalanceFetched$lambda$34(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet, Ref.ObjectRef objectRef) {
        PromoPayOptionListAdapter promoPayOptionListAdapter = promoPayOptionsBottomSheet.mPayOptionListAdapter;
        if (promoPayOptionListAdapter != null) {
            ViewKeyboardUtils.notifyItemChangeSafely(promoPayOptionListAdapter, (Integer) objectRef.element);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String();
        promoPayOptionsBottomSheet.onActivityResult(SDKConstants.REQUEST_CODE_UPI_SET_PIN, result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), result.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPromoCodeRemoved(final String errorMessage) {
        if (getContext() != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    PromoPayOptionsBottomSheet.onPromoCodeRemoved$lambda$26(this.njNibPNp, errorMessage);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPromoCodeRemoved$lambda$26(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet, String str) {
        promoPayOptionsBottomSheet.disablePayButton();
        PromoPayOptionAdapterParam promoPayOptionAdapterParam = promoPayOptionsBottomSheet.selectedPayOption;
        if (promoPayOptionAdapterParam != null) {
            if (str == null) {
                str = SDKConstants.SOMETHING_WENT_WRONG_HARD_CODED_FAIL_SAFE;
            }
            promoPayOptionAdapterParam.setPromoErrorMessage(str);
        }
        PromoPayOptionListAdapter promoPayOptionListAdapter = promoPayOptionsBottomSheet.mPayOptionListAdapter;
        if (promoPayOptionListAdapter != null) {
            promoPayOptionListAdapter.notifyDataSetChanged();
        }
        promoPayOptionsBottomSheet.scrollRecyclerView();
        hideLoadingState$default(promoPayOptionsBottomSheet, false, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void populateList(boolean addUpiOptions) {
        PromoPayOptionsBottomSheet promoPayOptionsBottomSheet;
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        CJPayMethodResponse cjPayMethodResponse = companion.getInstance().getCjPayMethodResponse();
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = null;
        if ((cjPayMethodResponse != null ? cjPayMethodResponse.getBody() : null) == null) {
            dismissAllowingStateLoss();
            return;
        }
        String offerText = companion.getInstance().getOfferText();
        if (offerText != null) {
            if ((offerText.length() == 0) != false) {
                offerText = null;
            }
            if (offerText != null) {
                String str = "<b>OFFER: </b> " + offerText;
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding2 = this.binding;
                if (fragmentPromoPayoptionsBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding2 = null;
                }
                TextView textView = fragmentPromoPayoptionsBinding2.tvOfferText;
                textView.setVisibility(0);
                textView.setText(Html.fromHtml(str));
            }
        }
        PromoPayOptionViewModel mViewModel = getMViewModel();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        setMPayOptionsList(mViewModel.getPayOptionsList(contextRequireContext, addUpiOptions));
        if (getMPayOptionsList().size() == 1 && getMPayOptionsList().get(0).getVIEWTYPE() == 11) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam = getMPayOptionsList().get(0);
            Intrinsics.checkNotNullExpressionValue(promoPayOptionAdapterParam, "get(...)");
            PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = promoPayOptionAdapterParam;
            if (promoPayOptionAdapterParam2.getUserWalletReactivation().booleanValue() && promoPayOptionAdapterParam2.getShouldContinueReactivation().booleanValue()) {
                this.activateString = getString(R.string.pg_activate_wallet) + " ";
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding3 = this.binding;
                if (fragmentPromoPayoptionsBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding3 = null;
                }
                TextView textView2 = fragmentPromoPayoptionsBinding3.tvApplyOffer;
                String str2 = this.activateString;
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding4 = this.binding;
                if (fragmentPromoPayoptionsBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding4 = null;
                }
                textView2.setText(str2 + ((Object) fragmentPromoPayoptionsBinding4.tvApplyOffer.getText()));
                Context context = getContext();
                if (context != null) {
                    Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.pg_verify_activate);
                    FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding5 = this.binding;
                    if (fragmentPromoPayoptionsBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentPromoPayoptionsBinding5 = null;
                    }
                    fragmentPromoPayoptionsBinding5.tvApplyOffer.setCompoundDrawablesWithIntrinsicBounds(drawableOsx7Pl0E, (Drawable) null, (Drawable) null, (Drawable) null);
                }
            }
        } else {
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding6 = this.binding;
            if (fragmentPromoPayoptionsBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPromoPayoptionsBinding6 = null;
            }
            fragmentPromoPayoptionsBinding6.tvApplyOffer.setText(getString(R.string.pg_apply_Offer));
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding7 = this.binding;
            if (fragmentPromoPayoptionsBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPromoPayoptionsBinding7 = null;
            }
            fragmentPromoPayoptionsBinding7.tvApplyOffer.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if (getMPayOptionsList().size() == 0) {
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding8 = this.binding;
            if (fragmentPromoPayoptionsBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPromoPayoptionsBinding8 = null;
            }
            fragmentPromoPayoptionsBinding8.tvBsTitle.setText(getString(R.string.no_paymode_available));
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding9 = this.binding;
            if (fragmentPromoPayoptionsBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPromoPayoptionsBinding9 = null;
            }
            fragmentPromoPayoptionsBinding9.rvPromoPayOptions.setVisibility(4);
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding10 = this.binding;
            if (fragmentPromoPayoptionsBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPromoPayoptionsBinding10 = null;
            }
            fragmentPromoPayoptionsBinding10.llApplyOffer.setVisibility(4);
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding11 = this.binding;
            if (fragmentPromoPayoptionsBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPromoPayoptionsBinding11 = null;
            }
            fragmentPromoPayoptionsBinding11.noPaymodeAvailable.setText(getString(R.string.no_paymode_available_for_promocode, companion.getInstance().getSelectedPromoCode()));
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding12 = this.binding;
            if (fragmentPromoPayoptionsBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentPromoPayoptionsBinding = fragmentPromoPayoptionsBinding12;
            }
            fragmentPromoPayoptionsBinding.noPaymodeAvailable.setVisibility(0);
            return;
        }
        applyPostpaidEligibilityToPayOptions();
        Context context2 = getContext();
        if (context2 != null) {
            selectNextEnabledPayOption(0);
            PromoPayOptionListAdapter promoPayOptionListAdapter = this.mPayOptionListAdapter;
            if (promoPayOptionListAdapter == null) {
                promoPayOptionsBottomSheet = this;
                promoPayOptionsBottomSheet.mPayOptionListAdapter = new PromoPayOptionListAdapter(context2, getMPayOptionsList(), promoPayOptionsBottomSheet, this, this);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context2);
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding13 = promoPayOptionsBottomSheet.binding;
                if (fragmentPromoPayoptionsBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding13 = null;
                }
                RecyclerView recyclerView = fragmentPromoPayoptionsBinding13.rvPromoPayOptions;
                if (recyclerView != null) {
                    recyclerView.setLayoutManager(linearLayoutManager);
                }
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding14 = promoPayOptionsBottomSheet.binding;
                if (fragmentPromoPayoptionsBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding14 = null;
                }
                RecyclerView recyclerView2 = fragmentPromoPayoptionsBinding14.rvPromoPayOptions;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(promoPayOptionsBottomSheet.mPayOptionListAdapter);
                }
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding15 = promoPayOptionsBottomSheet.binding;
                if (fragmentPromoPayoptionsBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding15 = null;
                }
                RecyclerView recyclerView3 = fragmentPromoPayoptionsBinding15.rvPromoPayOptions;
                if (recyclerView3 != null) {
                    recyclerView3.setFocusable(false);
                }
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding16 = promoPayOptionsBottomSheet.binding;
                if (fragmentPromoPayoptionsBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding16 = null;
                }
                RecyclerView recyclerView4 = fragmentPromoPayoptionsBinding16.rvPromoPayOptions;
                Context context3 = recyclerView4 != null ? recyclerView4.getContext() : null;
                Intrinsics.checkNotNull(context3);
                MyDividerItemDecoration myDividerItemDecoration = new MyDividerItemDecoration(context3, R.drawable.bg_or_flow_seperator);
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding17 = promoPayOptionsBottomSheet.binding;
                if (fragmentPromoPayoptionsBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding17 = null;
                }
                RecyclerView recyclerView5 = fragmentPromoPayoptionsBinding17.rvPromoPayOptions;
                if (recyclerView5 != null) {
                    recyclerView5.addItemDecoration(myDividerItemDecoration);
                }
                FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding18 = promoPayOptionsBottomSheet.binding;
                if (fragmentPromoPayoptionsBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPromoPayoptionsBinding18 = null;
                }
                RecyclerView recyclerView6 = fragmentPromoPayoptionsBinding18.rvPromoPayOptions;
                RecyclerView.VVpVRy itemAnimator = recyclerView6 != null ? recyclerView6.getItemAnimator() : null;
                Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.DefaultItemAnimator");
                ((androidx.recyclerview.widget.HicDZW) itemAnimator).yiLiUsMh(false);
            } else {
                promoPayOptionsBottomSheet = this;
                if (promoPayOptionListAdapter != null) {
                    promoPayOptionListAdapter.updateData(getMPayOptionsList());
                }
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(SDKConstants.KEY_KEYBOARD_LISTENER);
            aedbszp.MY3jR.aXYSYCVY(requireContext()).eLbhX59K(promoPayOptionsBottomSheet.broadcastReceiver, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scrollRecyclerView() {
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = this.binding;
        if (fragmentPromoPayoptionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPromoPayoptionsBinding = null;
        }
        RecyclerView recyclerView = fragmentPromoPayoptionsBinding.rvPromoPayOptions;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(this.selectedPayOptionPosition);
        }
    }

    private final void scrollRecyclerViewWithDelay() {
        scrollRecyclerView();
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.VVpVRy
            @Override // java.lang.Runnable
            public final void run() {
                PromoPayOptionsBottomSheet.scrollRecyclerViewWithDelay$lambda$30(this.njNibPNp);
            }
        }, 50L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollRecyclerViewWithDelay$lambda$30(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
        FragmentActivity activity = promoPayOptionsBottomSheet.getActivity();
        if (activity != null) {
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = promoPayOptionsBottomSheet.binding;
            if (fragmentPromoPayoptionsBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPromoPayoptionsBinding = null;
            }
            RecyclerView recyclerView = fragmentPromoPayoptionsBinding.rvPromoPayOptions;
            if (recyclerView != null) {
                recyclerView.smoothScrollBy(0, ((int) Utility.INSTANCE.getDensity(activity)) * 60);
            }
        }
    }

    private final void selectNewCardView() {
        if (this.handler == null) {
            this.handler = new Handler();
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    PromoPayOptionsBottomSheet.selectNewCardView$lambda$12(this.njNibPNp);
                }
            }, 600L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void selectNewCardView$lambda$12(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
        int size = promoPayOptionsBottomSheet.getMPayOptionsList().size();
        for (int i10 = 0; i10 < size; i10++) {
            if (promoPayOptionsBottomSheet.getMPayOptionsList().get(i10).getVIEWTYPE() == 2) {
                promoPayOptionsBottomSheet.updatePosition(i10);
            }
        }
    }

    private final void selectPositionAt(int pos) {
        int size = getMPayOptionsList().size();
        int i10 = 0;
        while (i10 < size) {
            getMPayOptionsList().get(i10).setSelected(i10 == pos);
            i10++;
        }
        this.prevSelectedPosition = this.selectedPayOptionPosition;
        this.selectedPayOptionPosition = pos;
        if (TextUtils.isEmpty(getMPayOptionsList().get(pos).getPromoErrorMessage())) {
            enablePayButton();
        } else {
            disablePayButton();
        }
        notifyItemChanged(this.prevSelectedPosition);
        notifyItemChanged(this.selectedPayOptionPosition);
        scrollRecyclerView();
        checkIfDisable();
    }

    private final void setResetConvFeeDetails(PaytmSDKRequestClient.VerifyResponseData data) {
        if ((data != null ? data.getConvFeeResponse() : null) != null) {
            PromoHelper.Companion companion = PromoHelper.INSTANCE;
            if (companion.getInstance().getPaymentIntent() != null) {
                ConvenienceFeeOrController companion2 = ConvenienceFeeOrController.INSTANCE.getInstance();
                PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = data.getConvFeeResponse();
                Intrinsics.checkNotNullExpressionValue(convFeeResponse, "getConvFeeResponse(...)");
                ArrayList<PaymentIntent> paymentIntent = companion.getInstance().getPaymentIntent();
                Intrinsics.checkNotNull(paymentIntent);
                companion2.setConvFeeResponse(convFeeResponse, paymentIntent, data.getVerifyModel());
                return;
            }
        }
        ConvenienceFeeOrController.INSTANCE.getInstance().resetConvenienceFee();
    }

    private final void setValidateVPAObserver() {
        getMViewModel().getValidateVPAObserver().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet.setValidateVPAObserver.1
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(VerifyVpaResponse response) {
                ResponseBody body;
                if ((response == null || (body = response.getBody()) == null) ? false : Intrinsics.areEqual(body.getValid(), Boolean.FALSE)) {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam = PromoPayOptionsBottomSheet.this.selectedPayOption;
                    if (promoPayOptionAdapterParam != null) {
                        promoPayOptionAdapterParam.setInputError(PromoPayOptionsBottomSheet.this.getString(R.string.pg_native_enter_valid_vpa_address));
                    }
                    PromoPayOptionsBottomSheet.this.notifyDataSetChanged();
                    PromoPayOptionsBottomSheet.this.scrollRecyclerView();
                    PromoPayOptionsBottomSheet.hideLoadingState$default(PromoPayOptionsBottomSheet.this, false, 1, null);
                    return;
                }
                ArrayList<PaymentIntent> arrayList = new ArrayList<>();
                PaymentIntent paymentIntent = new PaymentIntent();
                PromoPayOptionsBottomSheet promoPayOptionsBottomSheet = PromoPayOptionsBottomSheet.this;
                PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = promoPayOptionsBottomSheet.selectedPayOption;
                paymentIntent.setMode(promoPayOptionAdapterParam2 != null ? promoPayOptionAdapterParam2.getMode() : null);
                PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = promoPayOptionsBottomSheet.selectedPayOption;
                paymentIntent.setVpa(promoPayOptionAdapterParam3 != null ? promoPayOptionAdapterParam3.getUpiAddress() : null);
                PromoHelper.Companion companion = PromoHelper.INSTANCE;
                paymentIntent.setTxnAmount(companion.getInstance().getAmount());
                arrayList.add(paymentIntent);
                PromoHelper companion2 = companion.getInstance();
                PromoPayOptionAdapterParam promoPayOptionAdapterParam4 = PromoPayOptionsBottomSheet.this.selectedPayOption;
                Intrinsics.checkNotNull(promoPayOptionAdapterParam4);
                companion2.onPaymentModeSelected(arrayList, promoPayOptionAdapterParam4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorDebitInCreditCard() {
        PromoPayOptionAdapterParam promoPayOptionAdapterParam = this.selectedPayOption;
        if (StringsKt.equals("CREDIT_CARD", promoPayOptionAdapterParam != null ? promoPayOptionAdapterParam.getMode() : null, true)) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = this.selectedPayOption;
            if (promoPayOptionAdapterParam2 != null) {
                promoPayOptionAdapterParam2.setInputError(getString(R.string.pg_input_error_debit_in_credit));
            }
        } else {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = this.selectedPayOption;
            if (promoPayOptionAdapterParam3 != null) {
                promoPayOptionAdapterParam3.setInputError(getString(R.string.pg_input_error_credit_in_debit));
            }
        }
        notifyDataSetChanged();
        hideLoadingState$default(this, false, 1, null);
        scrollRecyclerViewWithDelay();
    }

    private final void showLoadingState(boolean isConfigLoader) {
        LottieAnimationView lottieAnimationView;
        disableUiInteraction();
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = null;
        if (isConfigLoader) {
            lottieAnimationView = (LottieAnimationView) getMView().findViewById(R.id.ltv_loading_config);
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding2 = this.binding;
            if (fragmentPromoPayoptionsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPromoPayoptionsBinding2 = null;
            }
            fragmentPromoPayoptionsBinding2.ltvLoadingConfig.setVisibility(0);
        } else {
            lottieAnimationView = (LottieAnimationView) getMView().findViewById(R.id.ltv_loading);
            FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding3 = this.binding;
            if (fragmentPromoPayoptionsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPromoPayoptionsBinding3 = null;
            }
            fragmentPromoPayoptionsBinding3.ltvLoading.setVisibility(0);
        }
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding4 = this.binding;
        if (fragmentPromoPayoptionsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPromoPayoptionsBinding4 = null;
        }
        fragmentPromoPayoptionsBinding4.llApplyOffer.setBackgroundResource(R.drawable.promo_pay_button_loading);
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding5 = this.binding;
        if (fragmentPromoPayoptionsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentPromoPayoptionsBinding = fragmentPromoPayoptionsBinding5;
        }
        fragmentPromoPayoptionsBinding.tvApplyOffer.setVisibility(8);
    }

    public static /* synthetic */ void showLoadingState$default(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        promoPayOptionsBottomSheet.showLoadingState(z10);
    }

    private final void updatePosition(int pos, boolean checkVpaDisability) {
        if (pos < 0 || pos >= getMPayOptionsList().size()) {
            int i10 = this.selectedPayOptionPosition;
            this.prevSelectedPosition = i10;
            this.selectedPayOptionPosition = -1;
            notifyItemChanged(i10);
            return;
        }
        if (checkVpaDisability) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam = getMPayOptionsList().get(pos);
            Intrinsics.checkNotNullExpressionValue(promoPayOptionAdapterParam, "get(...)");
            if (isPayOptionDisabled(promoPayOptionAdapterParam)) {
                disablePayButton();
                return;
            }
        }
        selectPositionAt(pos);
    }

    public static /* synthetic */ void updatePosition$default(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        promoPayOptionsBottomSheet.updatePosition(i10, z10);
    }

    private final void updateUpiProfileDataForORFlow() {
        getMViewModel().callCombinationForUpiORFlow(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateUpiWalletSyncSuccess(int index) {
        getMPayOptionsList().get(index).setUpiWalletSynced(true);
        PromoPayOptionAdapterParam promoPayOptionAdapterParam = getMPayOptionsList().get(index);
        UpiWalletHelper upiWalletHelper = getMViewModel().getUpiWalletHelper();
        promoPayOptionAdapterParam.setUpiWalletBalance(upiWalletHelper != null ? Double.valueOf(upiWalletHelper.getBalance()) : null);
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.interfaces.BankOfferPPBLCheckBalanceListner
    public void disableApplyOffer(boolean enable) {
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = this.binding;
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding2 = null;
        if (fragmentPromoPayoptionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPromoPayoptionsBinding = null;
        }
        fragmentPromoPayoptionsBinding.llApplyOffer.setEnabled(enable);
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding3 = this.binding;
        if (fragmentPromoPayoptionsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentPromoPayoptionsBinding2 = fragmentPromoPayoptionsBinding3;
        }
        fragmentPromoPayoptionsBinding2.llApplyOffer.setAlpha(enable ? 1.0f : 0.5f);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void disableUiInteraction() {
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = this.binding;
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding2 = null;
        if (fragmentPromoPayoptionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPromoPayoptionsBinding = null;
        }
        fragmentPromoPayoptionsBinding.disableClickView.setVisibility(0);
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding3 = this.binding;
        if (fragmentPromoPayoptionsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentPromoPayoptionsBinding2 = fragmentPromoPayoptionsBinding3;
        }
        fragmentPromoPayoptionsBinding2.disableClickView.setClickable(true);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void enableUiInteraction() {
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = this.binding;
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding2 = null;
        if (fragmentPromoPayoptionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPromoPayoptionsBinding = null;
        }
        fragmentPromoPayoptionsBinding.disableClickView.setVisibility(8);
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding3 = this.binding;
        if (fragmentPromoPayoptionsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentPromoPayoptionsBinding2 = fragmentPromoPayoptionsBinding3;
        }
        fragmentPromoPayoptionsBinding2.disableClickView.setClickable(false);
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.interfaces.UpiBankBalanceUpdateListener
    public void fetchUpiWalletBalance(PromoPayOptionAdapterParam selectPayOption, String accRefId, String lrn) {
        Intrinsics.checkNotNullParameter(selectPayOption, "selectPayOption");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(lrn, "lrn");
        final int iIndexOf = getMPayOptionsList().indexOf(selectPayOption);
        if (iIndexOf == -1) {
            return;
        }
        UpiWalletCallbackListener orFlowUpiWalletCallbackListener = PromoHelper.INSTANCE.getInstance().getOrFlowUpiWalletCallbackListener();
        if (orFlowUpiWalletCallbackListener == null || !orFlowUpiWalletCallbackListener.isLiteSyncRequired(accRefId)) {
            updateUpiWalletSyncSuccess(iIndexOf);
            return;
        }
        UpiWalletHelper upiWalletHelper = getMViewModel().getUpiWalletHelper();
        if (upiWalletHelper != null) {
            upiWalletHelper.fetchUpiWalletSyncStatus(new UpiWalletCallbackListener.UpiWalletSyncListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet.fetchUpiWalletBalance.1
                @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletSyncListener
                public void failure(CustomVolleyError volleyError) {
                    PromoPayOptionsBottomSheet.this.getMPayOptionsList().get(iIndexOf).setUpiWalletSyncedFailed(true);
                    PromoPayOptionsBottomSheet.this.notifyItemChanged(iIndexOf);
                }

                @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletSyncListener
                public void success(boolean isSynced) {
                    if (isSynced) {
                        PromoPayOptionsBottomSheet.this.updateUpiWalletSyncSuccess(iIndexOf);
                    } else {
                        PromoPayOptionsBottomSheet.this.getMPayOptionsList().get(iIndexOf).setUpiWalletSyncedFailed(true);
                    }
                    PromoPayOptionsBottomSheet.this.notifyItemChanged(iIndexOf);
                }
            });
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.fragment_promo_payoptions;
    }

    public final ArrayList<PromoPayOptionAdapterParam> getMPayOptionsList() {
        ArrayList<PromoPayOptionAdapterParam> arrayList = this.mPayOptionsList;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPayOptionsList");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        net.one97.paytm.nativesdk.common.model.Body body;
        GroupedMerchantPayOption merchantPayOption;
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding = this.binding;
        if (fragmentPromoPayoptionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPromoPayoptionsBinding = null;
        }
        fragmentPromoPayoptionsBinding.imgCancel.setOnClickListener(this);
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBinding2 = this.binding;
        if (fragmentPromoPayoptionsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPromoPayoptionsBinding2 = null;
        }
        fragmentPromoPayoptionsBinding2.llApplyOffer.setOnClickListener(this);
        CJPayMethodResponse cjPayMethodResponse = PromoHelper.INSTANCE.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse != null && (body = cjPayMethodResponse.getBody()) != null && (merchantPayOption = body.getMerchantPayOption()) != null) {
            merchantPayOption.setUpiProfile(null);
        }
        setValidateVPAObserver();
        fetchCardDetailObserver();
        checkBalanceObserver();
        checkUpiAndPopulateList();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        PromoPayOptionListAdapter promoPayOptionListAdapter;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 234) {
            if (resultCode == -1) {
                if (!ExtensionsKt.isNotNullNotBlank(DirectPaymentBL.getInstance().getAccRefId()) || (promoPayOptionListAdapter = this.mPayOptionListAdapter) == null) {
                    return;
                }
                promoPayOptionListAdapter.updateUpiPinState(true, DirectPaymentBL.getInstance().getAccRefId());
                return;
            }
            PromoPayOptionListAdapter promoPayOptionListAdapter2 = this.mPayOptionListAdapter;
            if (promoPayOptionListAdapter2 != null) {
                promoPayOptionListAdapter2.updateUpiPinState(false, DirectPaymentBL.getInstance().getAccRefId());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Integer] */
    @Override // net.one97.paytm.nativesdk.orflow.promo.interfaces.UpiBankBalanceUpdateListener
    public void onBalanceFetched(String accRefId, Double balance) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ArrayList<PromoPayOptionAdapterParam> mPayOptionsList = getMPayOptionsList();
        ArrayList<PromoPayOptionAdapterParam> arrayList = new ArrayList();
        for (Object obj : mPayOptionsList) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam = (PromoPayOptionAdapterParam) obj;
            if (promoPayOptionAdapterParam.getVIEWTYPE() == 3 && (promoPayOptionAdapterParam.getData() instanceof VpaBankAccountDetail)) {
                BaseDataModel data = promoPayOptionAdapterParam.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail");
                if (Intrinsics.areEqual(((VpaBankAccountDetail) data).getAccRefId(), accRefId)) {
                    arrayList.add(obj);
                }
            }
        }
        boolean z10 = false;
        for (PromoPayOptionAdapterParam promoPayOptionAdapterParam2 : arrayList) {
            if (promoPayOptionAdapterParam2.getData() instanceof VpaBankAccountDetail) {
                BaseDataModel data2 = promoPayOptionAdapterParam2.getData();
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail");
                if (Intrinsics.areEqual(((VpaBankAccountDetail) data2).getAccRefId(), accRefId)) {
                    promoPayOptionAdapterParam2.setUpiBankBalance(balance);
                }
            }
            if (!PromoHelper.INSTANCE.getInstance().isBalanceSufficient(balance)) {
                promoPayOptionAdapterParam2.setVpaDisabled(true);
                promoPayOptionAdapterParam2.setSelected(false);
                z10 = true;
            }
            objectRef.element = Integer.valueOf(getMPayOptionsList().indexOf(promoPayOptionAdapterParam2));
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                PromoPayOptionsBottomSheet.onBalanceFetched$lambda$34(this.njNibPNp, objectRef);
            }
        });
        Integer num = (Integer) objectRef.element;
        int i10 = this.selectedPayOptionPosition;
        if (num != null && num.intValue() == i10 && z10) {
            Integer num2 = (Integer) objectRef.element;
            selectNextEnabledPayOption((num2 != null ? num2.intValue() : this.selectedPayOptionPosition) + 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0136, code lost:
    
        if ((r5 != null ? kotlin.jvm.internal.Intrinsics.areEqual(r5.getShouldContinueReactivation(), java.lang.Boolean.FALSE) : false) != false) goto L99;
     */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r5) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet.onClick(android.view.View):void");
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BasePromoPayOptionSheet, net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        NativeSDKRepository.INSTANCE.init(getContext(), true);
        MerchantBL merchantInstance = MerchantBL.getMerchantInstance();
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        merchantInstance.setSsoToken(companion.getInstance().getSsoToken());
        MerchantBL.getMerchantInstance().setMid(companion.getInstance().getMid());
        companion.getInstance().setOrFlowUpiOnboardingResultListener(this);
        DirectPaymentBL.getInstance().setSetPinMtactivityResultLauncher(registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.XbU7b
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                PromoPayOptionsBottomSheet.onCreate$lambda$0(this.eszJ2B0a, (ActivityResult) obj);
            }
        }));
        Utility utility = Utility.INSTANCE;
        utility.sendBankOffersEvent(getContext(), utility.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_SAVEDINSTRUMENT_LOADED, "", companion.getInstance().getVerticalName()));
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentPromoPayoptionsBinding fragmentPromoPayoptionsBindingBind = FragmentPromoPayoptionsBinding.bind(SdkThemeUtils.inflateSafely(contextRequireContext, R.layout.fragment_promo_payoptions, container, false));
        this.binding = fragmentPromoPayoptionsBindingBind;
        if (fragmentPromoPayoptionsBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPromoPayoptionsBindingBind = null;
        }
        setMView(fragmentPromoPayoptionsBindingBind.getRoot());
        return getMView();
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BasePromoPayOptionSheet, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PromoHelper.INSTANCE.getInstance().setOrFlowUpiOnboardingResultListener(null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onNonPromoError(String errorMessage) {
        String str;
        String str2;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam;
        String str3;
        String str4;
        String mode;
        String string;
        hideLoadingState$default(this, false, 1, null);
        PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = this.selectedPayOption;
        if (promoPayOptionAdapterParam2 != null) {
            if (errorMessage == null) {
                string = getString(R.string.pg_default_promo_payoption_error_msg);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = errorMessage.length() == 0 ? null : errorMessage;
                if (string == null) {
                    string = getString(R.string.pg_default_promo_payoption_error_msg);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            }
            promoPayOptionAdapterParam2.setNonPromoErrorMessage(string);
        }
        notifyDataSetChanged();
        scrollRecyclerViewWithDelay();
        PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = this.selectedPayOption;
        if (promoPayOptionAdapterParam3 == null || promoPayOptionAdapterParam3.getVIEWTYPE() != 2) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam4 = this.selectedPayOption;
            if (promoPayOptionAdapterParam4 == null || promoPayOptionAdapterParam4.getVIEWTYPE() != 0) {
                str = "";
            } else {
                str2 = "Saved Card";
            }
            Utility utility = Utility.INSTANCE;
            Context context = getContext();
            promoPayOptionAdapterParam = this.selectedPayOption;
            if (promoPayOptionAdapterParam != null || (mode = promoPayOptionAdapterParam.getMode()) == null) {
                str3 = "";
            } else {
                str3 = mode;
            }
            if (errorMessage == null) {
                str4 = "";
            } else {
                str4 = errorMessage;
            }
            utility.sendBankOffersEvent(context, utility.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_APPLY_OFFER_CLICK, str3, str, "failed", str4));
        }
        str2 = "New Card";
        str = str2;
        Utility utility2 = Utility.INSTANCE;
        Context context2 = getContext();
        promoPayOptionAdapterParam = this.selectedPayOption;
        if (promoPayOptionAdapterParam != null) {
            str3 = "";
        } else {
            str3 = "";
        }
        if (errorMessage == null) {
            str4 = "";
        } else {
            str4 = errorMessage;
        }
        utility2.sendBankOffersEvent(context2, utility2.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_APPLY_OFFER_CLICK, str3, str, "failed", str4));
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        aedbszp.MY3jR.aXYSYCVY(requireContext()).osx7Pl0E(this.broadcastReceiver);
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.interfaces.UpiOnboardingResultListener
    public void onUpiOnboardingResult(int requestCode, int resultCode, Intent data) {
        if ((requestCode == 352 || requestCode == 1139) && resultCode == -1) {
            updateUpiProfileDataForORFlow();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onVerifyPromoError(String errorMessage) {
        String str;
        String str2;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam;
        String str3;
        String str4;
        String mode;
        hideLoadingState$default(this, false, 1, null);
        if (TextUtils.isEmpty(errorMessage)) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = this.selectedPayOption;
            if (promoPayOptionAdapterParam2 != null) {
                promoPayOptionAdapterParam2.setNonPromoErrorMessage(getString(R.string.pg_default_promo_payoption_error_msg));
            }
        } else {
            disablePayButton();
            PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = this.selectedPayOption;
            if (promoPayOptionAdapterParam3 != null) {
                promoPayOptionAdapterParam3.setPromoErrorMessage(errorMessage);
            }
        }
        notifyDataSetChanged();
        scrollRecyclerViewWithDelay();
        PromoPayOptionAdapterParam promoPayOptionAdapterParam4 = this.selectedPayOption;
        if (promoPayOptionAdapterParam4 == null || promoPayOptionAdapterParam4.getVIEWTYPE() != 2) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam5 = this.selectedPayOption;
            if (promoPayOptionAdapterParam5 == null || promoPayOptionAdapterParam5.getVIEWTYPE() != 0) {
                str = "";
            } else {
                str2 = "Saved Card";
            }
            Utility utility = Utility.INSTANCE;
            Context context = getContext();
            promoPayOptionAdapterParam = this.selectedPayOption;
            if (promoPayOptionAdapterParam != null || (mode = promoPayOptionAdapterParam.getMode()) == null) {
                str3 = "";
            } else {
                str3 = mode;
            }
            if (errorMessage == null) {
                str4 = "";
            } else {
                str4 = errorMessage;
            }
            utility.sendBankOffersEvent(context, utility.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_APPLY_OFFER_CLICK, str3, str, "failed", str4));
        }
        str2 = "New Card";
        str = str2;
        Utility utility2 = Utility.INSTANCE;
        Context context2 = getContext();
        promoPayOptionAdapterParam = this.selectedPayOption;
        if (promoPayOptionAdapterParam != null) {
            str3 = "";
        } else {
            str3 = "";
        }
        if (errorMessage == null) {
            str4 = "";
        } else {
            str4 = errorMessage;
        }
        utility2.sendBankOffersEvent(context2, utility2.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_APPLY_OFFER_CLICK, str3, str, "failed", str4));
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00be  */
    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onVerifyPromoSuccess(CJPayMethodResponse cjPayMethodResponse, boolean isOfferApplied, PaytmSDKRequestClient.VerifyResponseData data) {
        PromoPayOptionAdapterParam promoPayOptionAdapterParam;
        String str;
        String str2;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam2;
        String str3;
        String mode;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = this.selectedPayOption;
        if ((promoPayOptionAdapterParam3 == null || promoPayOptionAdapterParam3.getVIEWTYPE() != 5) && ((promoPayOptionAdapterParam = this.selectedPayOption) == null || promoPayOptionAdapterParam.getVIEWTYPE() != 6)) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam4 = this.selectedPayOption;
            if (promoPayOptionAdapterParam4 == null || promoPayOptionAdapterParam4.getVIEWTYPE() != 11) {
                PromoPayOptionAdapterParam promoPayOptionAdapterParam5 = this.selectedPayOption;
                if (promoPayOptionAdapterParam5 == null || promoPayOptionAdapterParam5.getVIEWTYPE() != 12) {
                    applyOffer();
                } else {
                    this.verifyResponseData = data;
                    applyOfferUpiWallet();
                }
            } else {
                PromoPayOptionViewModel mViewModel = getMViewModel();
                PromoPayOptionAdapterParam promoPayOptionAdapterParam6 = this.selectedPayOption;
                if (mViewModel.hasSufficientBalance(promoPayOptionAdapterParam6 != null ? promoPayOptionAdapterParam6.getWalletBalance() : 0.0d)) {
                    applyOffer();
                } else {
                    PromoHelper.INSTANCE.getInstance().clearPromo(new C26391());
                }
            }
        } else {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam7 = this.selectedPayOption;
            if ((promoPayOptionAdapterParam7 != null ? promoPayOptionAdapterParam7.getFetchBalanceResponse() : null) != null) {
                this.verifyResponseData = data;
                applyOfferPostPaid();
            } else {
                this.verifyResponseData = data;
                PromoPayOptionViewModel mViewModel2 = getMViewModel();
                PromoPayOptionAdapterParam promoPayOptionAdapterParam8 = this.selectedPayOption;
                mViewModel2.checkBalance(promoPayOptionAdapterParam8 != null ? promoPayOptionAdapterParam8.getMode() : null);
            }
        }
        setResetConvFeeDetails(data);
        PromoPayOptionAdapterParam promoPayOptionAdapterParam9 = this.selectedPayOption;
        if (promoPayOptionAdapterParam9 == null || promoPayOptionAdapterParam9.getVIEWTYPE() != 2) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam10 = this.selectedPayOption;
            if (promoPayOptionAdapterParam10 == null || promoPayOptionAdapterParam10.getVIEWTYPE() != 0) {
                str = "";
            } else {
                str2 = "Saved Card";
            }
            Utility utility = Utility.INSTANCE;
            Context context = getContext();
            promoPayOptionAdapterParam2 = this.selectedPayOption;
            if (promoPayOptionAdapterParam2 != null || (mode = promoPayOptionAdapterParam2.getMode()) == null) {
                str3 = "";
            } else {
                str3 = mode;
            }
            utility.sendBankOffersEvent(context, utility.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_APPLY_OFFER_CLICK, str3, str, "successful", ""));
        }
        str2 = "New Card";
        str = str2;
        Utility utility2 = Utility.INSTANCE;
        Context context2 = getContext();
        promoPayOptionAdapterParam2 = this.selectedPayOption;
        if (promoPayOptionAdapterParam2 != null) {
            str3 = "";
        } else {
            str3 = "";
        }
        utility2.sendBankOffersEvent(context2, utility2.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_APPLY_OFFER_CLICK, str3, str, "successful", ""));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        PromoHelper.INSTANCE.getInstance().addVerifyPromoObserver(this);
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.interfaces.BankOfferPPBLCheckBalanceListner
    public void ppblCheckBalance(PromoPayOptionAdapterParam selectPayOption) {
        Intrinsics.checkNotNullParameter(selectPayOption, "selectPayOption");
        callPpblBalance(selectPayOption);
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.interfaces.UpiBankBalanceUpdateListener
    public void selectNextEnabledPayOption(int fromPosition) {
        int size = getMPayOptionsList().size();
        while (fromPosition < size) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam = getMPayOptionsList().get(fromPosition);
            Intrinsics.checkNotNullExpressionValue(promoPayOptionAdapterParam, "get(...)");
            if (!isPayOptionDisabled(promoPayOptionAdapterParam)) {
                selectPositionAt(fromPosition);
                return;
            }
            fromPosition++;
        }
        this.prevSelectedPosition = this.selectedPayOptionPosition;
        Iterator<T> it2 = getMPayOptionsList().iterator();
        while (it2.hasNext()) {
            ((PromoPayOptionAdapterParam) it2.next()).setSelected(false);
        }
        this.selectedPayOptionPosition = -1;
        notifyItemChanged(this.prevSelectedPosition);
        disablePayButton();
    }

    public final void setMPayOptionsList(ArrayList<PromoPayOptionAdapterParam> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mPayOptionsList = arrayList;
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BasePromoPayOptionSheet
    public PromoPayOptionViewModel getViewModel() {
        FragmentActivity activity = getActivity();
        Application application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application);
        return new PromoPayOptionViewModel(application);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    /* JADX WARN: Code duplicated, block: B:26:0x003e  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onVerifyPromoNetworkError(PaytmSDKRequestClient.ApiResponseError error) {
        String str;
        String str2;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam;
        String str3;
        String str4;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam2;
        String string;
        String errorMsg;
        String errorMsg2;
        String mode;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = this.selectedPayOption;
        if (promoPayOptionAdapterParam3 == null || promoPayOptionAdapterParam3.getVIEWTYPE() != 2) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam4 = this.selectedPayOption;
            if (promoPayOptionAdapterParam4 == null || promoPayOptionAdapterParam4.getVIEWTYPE() != 0) {
                str = "";
            } else {
                str2 = "Saved Card";
            }
            Utility utility = Utility.INSTANCE;
            Context context = getContext();
            promoPayOptionAdapterParam = this.selectedPayOption;
            if (promoPayOptionAdapterParam != null || (mode = promoPayOptionAdapterParam.getMode()) == null) {
                str3 = "";
            } else {
                str3 = mode;
            }
            if (error != null || (errorMsg2 = error.getErrorMsg()) == null) {
                str4 = "";
            } else {
                str4 = errorMsg2;
            }
            utility.sendBankOffersEvent(context, utility.getBankOfferEventParams(UMYqOM.abIbXXOgRcQfINF, Utility.ACTION_APPLY_OFFER_CLICK, str3, str, "failed", str4));
            hideLoadingState$default(this, false, 1, null);
            if (error == null && error.isClosePgWithoutError()) {
                dismissAllowingStateLoss();
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            promoPayOptionAdapterParam2 = this.selectedPayOption;
            if (promoPayOptionAdapterParam2 != null) {
                if (error != null || (errorMsg = error.getErrorMsg()) == null) {
                    string = getString(R.string.pg_default_promo_payoption_error_msg);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else {
                    string = errorMsg.length() == 0 ? null : errorMsg;
                    if (string == null) {
                        string = getString(R.string.pg_default_promo_payoption_error_msg);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                }
                promoPayOptionAdapterParam2.setNonPromoErrorMessage(string);
            }
            notifyDataSetChanged();
            scrollRecyclerViewWithDelay();
        }
        str2 = "New Card";
        str = str2;
        Utility utility2 = Utility.INSTANCE;
        Context context2 = getContext();
        promoPayOptionAdapterParam = this.selectedPayOption;
        if (promoPayOptionAdapterParam != null) {
            str3 = "";
        } else {
            str3 = "";
        }
        if (error != null) {
            str4 = "";
        } else {
            str4 = "";
        }
        utility2.sendBankOffersEvent(context2, utility2.getBankOfferEventParams(UMYqOM.abIbXXOgRcQfINF, Utility.ACTION_APPLY_OFFER_CLICK, str3, str, "failed", str4));
        hideLoadingState$default(this, false, 1, null);
        if (error == null) {
        }
        promoPayOptionAdapterParam2 = this.selectedPayOption;
        if (promoPayOptionAdapterParam2 != null) {
            if (error != null) {
                string = getString(R.string.pg_default_promo_payoption_error_msg);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = getString(R.string.pg_default_promo_payoption_error_msg);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            promoPayOptionAdapterParam2.setNonPromoErrorMessage(string);
        }
        notifyDataSetChanged();
        scrollRecyclerViewWithDelay();
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionsBottomSheet$MyDividerItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$U080F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "resId", "(Landroid/content/Context;I)V", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;", "state", "", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "attrs", "[I", "Landroid/graphics/drawable/Drawable;", "divider", "Landroid/graphics/drawable/Drawable;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class MyDividerItemDecoration extends RecyclerView.U080F {
        public static final int $stable = 8;
        private final int[] attrs;
        private final Context context;
        private Drawable divider;

        public MyDividerItemDecoration(Context context) {
            Drawable drawable;
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            int[] iArr = {android.R.attr.listDivider};
            this.attrs = iArr;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            } catch (Exception unused) {
                drawable = null;
            }
            this.divider = drawable;
            typedArrayObtainStyledAttributes.recycle();
        }

        public final Context getContext() {
            return this.context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void onDraw(Canvas c10, RecyclerView parent, RecyclerView.IMpOqqn state) {
            Intrinsics.checkNotNullParameter(c10, "c");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int paddingLeft = parent.getPaddingLeft() + ViewKeyboardUtils.convertDpToPixel(this.context, 36);
            int width = parent.getWidth() - parent.getPaddingRight();
            int childCount = parent.getChildCount() - 1;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = parent.getChildAt(i10);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).bottomMargin;
                Drawable drawable = this.divider;
                Integer numValueOf = drawable != null ? Integer.valueOf(drawable.getIntrinsicHeight()) : null;
                Intrinsics.checkNotNull(numValueOf);
                int iIntValue = numValueOf.intValue() + bottom;
                Drawable drawable2 = this.divider;
                if (drawable2 != null) {
                    drawable2.setBounds(paddingLeft, bottom, width, iIntValue);
                }
                Drawable drawable3 = this.divider;
                if (drawable3 != null) {
                    drawable3.draw(c10);
                }
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MyDividerItemDecoration(Context context, int i10) {
            this(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.divider = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.interfaces.UpiBankBalanceUpdateListener
    public void updatePosition(int position) {
        updatePosition(position, true);
    }

    private final void disablePayButton() {
    }
}
