package net.one97.paytm.nativesdk.common.helpers;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import com.android.volley.VolleyError;
import com.paytm.network.utils.CJRNetworkConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.GAEventUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.app.UpiWalletCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.MerchantDetails;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.dataSource.utils.PaymentUtility;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.BottomSheet;
import net.one97.paytm.nativesdk.paymethods.model.Message;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.DeeplinkInfo;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 H2\u00020\u0001:\u0001HB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ>\u0010\u001b\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u000b2\u001a\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020!\u0018\u00010 j\n\u0012\u0004\u0012\u00020!\u0018\u0001`\"2\b\u0010#\u001a\u0004\u0018\u00010$J<\u0010\u001b\u001a\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(2\u0006\u0010\u001e\u001a\u00020\u000b2\u001a\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020!\u0018\u00010 j\n\u0012\u0004\u0012\u00020!\u0018\u0001`\"J4\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u001a\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020!\u0018\u00010 j\n\u0012\u0004\u0012\u00020!\u0018\u0001`\"H\u0002J.\u0010+\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u000b2\u0006\u0010/\u001a\u000200H\u0002JR\u00101\u001a\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u00102\u001a\u0004\u0018\u00010\u001d2\b\u0010#\u001a\u0004\u0018\u00010$2\u001a\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020!\u0018\u00010 j\n\u0012\u0004\u0012\u00020!\u0018\u0001`\"2\u0006\u00103\u001a\u00020\u000bJT\u00104\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u00102\u001a\u0004\u0018\u00010\u001d2\b\u0010#\u001a\u0004\u0018\u00010$2\u001a\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020!\u0018\u00010 j\n\u0012\u0004\u0012\u00020!\u0018\u0001`\"H\u0002J>\u00105\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u000b2\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u000b2\b\u00109\u001a\u0004\u0018\u00010\u000b2\b\u0010:\u001a\u0004\u0018\u00010\u000b2\u0006\u0010,\u001a\u00020-H\u0002J&\u0010;\u001a\u00020\u00162\b\u0010<\u001a\u0004\u0018\u00010\u000b2\b\u0010=\u001a\u0004\u0018\u00010\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u000bH\u0002J\u001c\u0010>\u001a\u00020\u00162\b\u0010<\u001a\u0004\u0018\u00010\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010@\u001a\u00020\u0016H\u0002J0\u0010A\u001a\u00020B2\b\u00108\u001a\u0004\u0018\u00010\u000b2\b\u00109\u001a\u0004\u0018\u00010\u000b2\b\u0010:\u001a\u0004\u0018\u00010\u000b2\b\u0010C\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010D\u001a\u00020\u00162\u0006\u0010E\u001a\u00020\u0014H\u0002J\u0006\u0010F\u001a\u00020\u0016J\b\u0010G\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;", "", "context", "Landroid/content/Context;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "listener", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener;)V", SDKConstants.KEY_CASHIER_REQUEST_ID, "", SDKConstants.KEY_TRANS_ID, SDKConstants.UPI_LITE_LRN_DETAIL, "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;", "kotlin.jvm.PlatformType", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;", HicDZW.KEY_ACC_REF_ID, PayUtility.LRN, "isTimeout", "", "fetchUpiWalletSyncStatus", "", "syncListener", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener$UpiWalletSyncListener;", "getBalance", "", "makeUpiWalletPayment", "transactionProcessor", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", SDKConstants.KEY_PAYABLE_AMOUNT, EMIConstants.PAYMENT_INTENT, "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", "paymentOffer", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", SFConstants.VIEW, "Landroid/view/View;", "transactionListener", "Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;", "sendARQCEvent", "status", SDKConstants.KEY_FETCH_ARQC, "merchantDetails", "Lnet/one97/paytm/nativesdk/common/model/MerchantDetails;", SDKConstants.SEQUENCE_NUMBER, "arqcListener", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener$UpiWalletARQCListener;", "proceedClicked", "currentTransactionProcessor", "remainingBalance", "callPtcForRefId", "callMtLitePayApi", "deeplinkInfo", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DeeplinkInfo;", "arqc", PayUtility.SEQ_NUMBER_NEW, "deviceId", "callUpiCheckStatus", "errorCode", "errorMessage", "updateUpiErrorMessage", "uiErrorMessage", "makeTxnStatusRequest", "getPaymentInstrument", "Lnet/one97/paytm/nativesdk/transcation/PaymentInstrument;", PayUtility.AVAILABLE_BALANCE, "handleUpiRequestError", "suppressError", "handleUpiWalletSyncErrorOrFlow", "callCloseOrder", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiWalletHelper {
    private static final String TAG = "UpiWalletHelper";
    private String accRefId;
    private String cashierRequestId;
    private final Context context;
    private boolean isTimeout;
    private final UpiWalletCallbackListener listener;
    private String lrn;
    private LRNDetail lrnDetail;
    private String transId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "isUpiWalletSupported", "", SDKConstants.UPI_LITE_LRN_DETAIL, "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;", "getUpiWalletTitle", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getBankInfoForUpiWallet", "context", "Landroid/content/Context;", "getVPAAccount", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "sendHawkEyeEvent", "", "message", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void sendHawkEyeEvent(String message) {
            HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, UpiWalletHelper.class.getSimpleName() + " " + message, SDKConstants.EventType.LocalLog);
        }

        public final String getBankInfoForUpiWallet(Context context, PaymentModes paymentModes) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            VpaBankAccountDetail vPAAccount = getVPAAccount(paymentModes.getLrnDetails());
            if ((vPAAccount != null ? vPAAccount.getMaskedAccountNumber() : null) == null) {
                return null;
            }
            int i10 = R.string.pg_upi_wallet_bank_info;
            String safeString = ExtensionsKt.getSafeString(vPAAccount.getBankRegional(), vPAAccount.getBank());
            if (safeString == null) {
                safeString = "";
            }
            String maskedAccountNumber = vPAAccount.getMaskedAccountNumber();
            Intrinsics.checkNotNull(maskedAccountNumber);
            String maskedAccountNumber2 = vPAAccount.getMaskedAccountNumber();
            Intrinsics.checkNotNull(maskedAccountNumber2);
            String strSubstring = maskedAccountNumber.substring(maskedAccountNumber2.length() - 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return context.getString(i10, safeString, strSubstring);
        }

        public final String getUpiWalletTitle(PaymentModes paymentModes) {
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            String displayNameRegional = paymentModes.getDisplayNameRegional();
            Intrinsics.checkNotNullExpressionValue(displayNameRegional, "getDisplayNameRegional(...)");
            return displayNameRegional;
        }

        public final VpaBankAccountDetail getVPAAccount(LRNDetail lrnDetail) {
            if (lrnDetail != null) {
                return lrnDetail.getVpaBankAccountDetail();
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x002d  */
        public final boolean isUpiWalletSupported(LRNDetail lrnDetail) {
            boolean z10;
            VpaBankAccountDetail vpaBankAccountDetail;
            UpiWalletCallbackListener upiWalletCallBackListener = PaytmSDK.getUpiWalletCallBackListener();
            boolean zIsUpiWalletSupported = upiWalletCallBackListener != null ? upiWalletCallBackListener.isUpiWalletSupported() : false;
            String paymentInstrumentStatus = null;
            if ((lrnDetail != null ? lrnDetail.getAccRefId() : null) == null) {
                z10 = false;
            } else {
                UpiWalletCallbackListener upiWalletCallBackListener2 = PaytmSDK.getUpiWalletCallBackListener();
                if (upiWalletCallBackListener2 != null ? upiWalletCallBackListener2.isUpiWalletBinded(lrnDetail.getAccRefId()) : false) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            boolean z11 = getVPAAccount(lrnDetail) != null;
            boolean zIsLitePerTxnLimitBreached = PaymentCalcUtils.isLitePerTxnLimitBreached(lrnDetail != null ? lrnDetail.getPerTxnLimit() : null);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("supported-");
            sb2.append(zIsUpiWalletSupported);
            sb2.append(" binded-");
            sb2.append(z10);
            sb2.append(" vpaFound-");
            sb2.append(z11);
            sb2.append(" perTxnLimit-");
            sb2.append(!zIsLitePerTxnLimitBreached);
            sendHawkEyeEvent(sb2.toString());
            if (!DirectPaymentBL.getInstance().isSubsCriptionFlow() && DirectPaymentBL.getInstance().isNativeJsonRequestSupported() && zIsUpiWalletSupported && z11 && z10 && !zIsLitePerTxnLimitBreached) {
                if (lrnDetail != null && (vpaBankAccountDetail = lrnDetail.getVpaBankAccountDetail()) != null) {
                    paymentInstrumentStatus = vpaBankAccountDetail.getPaymentInstrumentStatus();
                }
                if (!Intrinsics.areEqual(paymentInstrumentStatus, SDKConstants.UPI_DISABLED)) {
                    return true;
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    public UpiWalletHelper(Context context, PaymentModes paymentModes, UpiWalletCallbackListener upiWalletCallbackListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        this.context = context;
        this.listener = upiWalletCallbackListener;
        this.lrnDetail = paymentModes.getLrnDetails();
        String accRefId = paymentModes.getLrnDetails().getAccRefId();
        this.accRefId = accRefId == null ? "" : accRefId;
        String lrn = paymentModes.getLrnDetails().getLrn();
        this.lrn = lrn != null ? lrn : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callCloseOrder() {
        if (DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk()) {
            NativeSDKRepository.INSTANCE.getInstance().closeOrderTheia(new NativeSDKRepository.Callback<Object>() { // from class: net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper.callCloseOrder.1
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(Object response) {
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError error, Object errorInfo) {
                }
            });
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CLOSE_ORDER, SDKConstants.GA_COMMONPAY_API_FAILURE, SDKConstants.GA_KEY_UPI_WALLET, "", "", "", MerchantBL.getMerchantInstance().getMid(), GAEventUtils.INSTANCE.getGaFlowType()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callMtLitePayApi(String remainingBalance, DeeplinkInfo deeplinkInfo, String arqc, final String seqNumber, String deviceId, MerchantDetails merchantDetails) {
        this.transId = deeplinkInfo.getTransId();
        this.cashierRequestId = deeplinkInfo.getCashierRequestId();
        Context context = this.context;
        LRNDetail lRNDetail = this.lrnDetail;
        String lrn = lRNDetail != null ? lRNDetail.getLrn() : null;
        LRNDetail lRNDetail2 = this.lrnDetail;
        final JSONObject jSONObjectFetchLitePayJson = UpiUtils.fetchLitePayJson(context, lrn, lRNDetail2 != null ? lRNDetail2.getVpa() : null, deeplinkInfo.getDeepLink(), remainingBalance, arqc, seqNumber, merchantDetails);
        if (jSONObjectFetchLitePayJson == null) {
            return;
        }
        PayUtility.sendUpiTransactionEvent(jSONObjectFetchLitePayJson, true);
        if (MerchantBL.getMerchantInstance().getMultiPTCEventStatus() != null && Intrinsics.areEqual(MerchantBL.getMerchantInstance().getMultiPTCEventStatus(), SDKConstants.MULTI_PTC_STATUS)) {
            MerchantBL.getMerchantInstance().setMultiPTCEventStatus(SDKConstants.MULTI_PTC_STATUS_PAY);
        }
        PaytmSDK.getUpiWalletCallBackListener().callMtForLitePay(this.context, jSONObjectFetchLitePayJson, new UpiWalletCallbackListener.LitePayResponseListener() { // from class: net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper.callMtLitePayApi.1
            @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.LitePayResponseListener
            public void onError(String errorCode, String errorMessage) {
                PayUtility.sendUpiTransactionErrorEvent(jSONObjectFetchLitePayJson, true, errorCode, errorMessage);
                if (UpiWalletHelper.this.context != null) {
                    UpiWalletHelper.this.callUpiCheckStatus(errorCode, errorMessage, seqNumber);
                } else {
                    UpiWalletHelper.this.makeTxnStatusRequest();
                }
            }

            @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.LitePayResponseListener
            public void onResponse() {
                UpiWalletHelper.this.makeTxnStatusRequest();
            }
        });
    }

    private final void callPtcForRefId(final String remainingBalance, View view, TransactionListener transactionListener, TransactionProcessor currentTransactionProcessor, ApplyPromoResponse.PaymentOffer paymentOffer, final ArrayList<PaymentIntent> paymentIntent) {
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), null, null);
        paymentInstrument.setRequestBody(PaymentUtility.INSTANCE.getUpiIntentRequestBody(null));
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_WALLET);
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        if (currentTransactionProcessor == null) {
            currentTransactionProcessor = new TransactionProcessor(this.context, null);
        }
        currentTransactionProcessor.setPaymentInstruments(paymentInstrument);
        if (transactionListener != null) {
            currentTransactionProcessor.setTransactionListener(transactionListener);
        }
        currentTransactionProcessor.setPaymentType(BaseViewModel.PaymentType.UPI_INTENT);
        currentTransactionProcessor.setTransactionProcessorListener(new TransactionProcessorListener() { // from class: net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper.callPtcForRefId.1
            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
            public void onProcessTransactionResponse(Object response) {
                Intrinsics.checkNotNullParameter(response, "response");
                final DeeplinkInfo deeplinkInfo = UpiUtils.getDeeplinkInfo(response);
                if ((deeplinkInfo != null ? deeplinkInfo.getDeepLink() : null) == null) {
                    UpiWalletHelper.this.handleUpiRequestError(false);
                    return;
                }
                Uri uri = Uri.parse(deeplinkInfo.getDeepLink());
                String queryParameter = uri.getQueryParameter(SFMiYa.EDC_TID);
                String queryParameter2 = uri.getQueryParameter("am");
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                final String str = queryParameter2;
                final MerchantDetails merchantDetail = UpiUtils.getMerchantDetail(uri, false);
                if (TextUtils.isEmpty(str)) {
                    UpiWalletHelper.this.handleUpiRequestError(false);
                    return;
                }
                final UpiWalletHelper upiWalletHelper = UpiWalletHelper.this;
                final ArrayList<PaymentIntent> arrayList = paymentIntent;
                final String str2 = remainingBalance;
                upiWalletHelper.fetchARQC(str, merchantDetail, queryParameter, new UpiWalletCallbackListener.UpiWalletARQCListener() { // from class: net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper$callPtcForRefId$1$onProcessTransactionResponse$1
                    @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletARQCListener
                    public void failure(CustomVolleyError volleyError, boolean suppressError) {
                        String errorMsg;
                        PayUtility.sendPayClickedErrorGAEvent(SDKConstants.GA_KEY_UPI_WALLET, volleyError != null ? volleyError.getErrorMsg() : null);
                        UpiWalletHelper upiWalletHelper2 = upiWalletHelper;
                        if (volleyError == null || (errorMsg = volleyError.getErrorMsg()) == null) {
                            errorMsg = "";
                        }
                        upiWalletHelper2.sendARQCEvent("FAILURE-" + errorMsg, str, arrayList);
                    }

                    @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletARQCListener
                    public void success(String arqc, String seqNumber, String deviceId, boolean suppressError) {
                        upiWalletHelper.sendARQCEvent("SUCCESS", str, arrayList);
                        upiWalletHelper.callMtLitePayApi(str2, deeplinkInfo, arqc, seqNumber, deviceId, merchantDetail);
                    }
                });
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
            public void onIntentFlowComplete() {
            }
        });
        currentTransactionProcessor.setOfferBody(paymentOffer);
        currentTransactionProcessor.setPaymentIntent(paymentIntent);
        currentTransactionProcessor.startTransaction(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callUpiCheckStatus(final String errorCode, final String errorMessage, String seqNo) {
        final String[] strArr = {this.context.getString(R.string.pg_default_upi_error_message)};
        if (!TextUtils.isEmpty(errorMessage) && ValidationUtils.getIfNonGenericErrorCode(errorCode)) {
            strArr[0] = errorMessage;
        }
        if (!DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk()) {
            updateUpiErrorMessage(errorCode, strArr[0]);
            return;
        }
        if (!PaytmSDK.getGtmHelper().getBoolean(SDKConstants.GTM_KEY_CALL_UPI_CHECK_STATUS, true) || seqNo == null) {
            updateUpiErrorMessage(errorCode, strArr[0]);
        } else {
            Context context = this.context;
            final ProgressDialog progressDialogShowProgressDialog = DialogUtility.showProgressDialog(context, context.getResources().getString(R.string.pg_please_wait_progress_msg));
            NativeSDKRepository.fetchUpiCheckStatus$default(NativeSDKRepository.INSTANCE.getInstance(), seqNo, DirectPaymentBL.getInstance().isSubsCriptionFlow(), false, new NativeSDKRepository.Callback<UpiCheckStatusResponse>() { // from class: net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper.callUpiCheckStatus.1
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError error, UpiCheckStatusResponse errorInfoUpi) {
                    this.updateUpiErrorMessage(errorCode, strArr[0]);
                    NativeSDKRepository.INSTANCE.getInstance().dismissDialog(this.context, progressDialogShowProgressDialog);
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(UpiCheckStatusResponse response) {
                    String rc2;
                    BottomSheet bottomSheet;
                    Message message;
                    String title;
                    Pair<String, String> upiCheckStatusBottomSheetErrors = UpiUtils.INSTANCE.getUpiCheckStatusBottomSheetErrors(response);
                    AnalyticsEventUtils analyticsEventUtils = AnalyticsEventUtils.INSTANCE;
                    if (response == null || (rc2 = response.getRc()) == null) {
                        rc2 = "";
                    }
                    AnalyticsEventUtils.sendGaEvents(analyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_CHECK_STATUS_API_RESPONSE, SDKConstants.GA_COMMONPAY_API_FAILURE, SDKConstants.GA_KEY_UPI_WALLET, rc2, (String) upiCheckStatusBottomSheetErrors.first, (String) upiCheckStatusBottomSheetErrors.second, MerchantBL.getMerchantInstance().getMid(), GAEventUtils.INSTANCE.getGaFlowType(), errorCode, errorMessage, SDKConstants.GA_LABEL_LITE_PAY_FLOW));
                    if (response != null && (bottomSheet = response.getBottomSheet()) != null && (message = bottomSheet.getMessage()) != null && (title = message.getTitle()) != null) {
                        strArr[0] = title;
                    }
                    this.updateUpiErrorMessage(errorCode, strArr[0]);
                    NativeSDKRepository.INSTANCE.getInstance().dismissDialog(this.context, progressDialogShowProgressDialog);
                }
            }, 4, null);
        }
        NativeSDKRepository.INSTANCE.getInstance().closeOrderTheia(new NativeSDKRepository.Callback<Object>() { // from class: net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper.callUpiCheckStatus.2
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(Object response) {
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, Object errorInfo) {
            }
        });
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CLOSE_ORDER, SDKConstants.GA_COMMONPAY_API_FAILURE, SDKConstants.GA_KEY_UPI_WALLET, "", "", "", MerchantBL.getMerchantInstance().getMid(), GAEventUtils.INSTANCE.getGaFlowType()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchARQC(String payableAmount, MerchantDetails merchantDetails, String seqNo, final UpiWalletCallbackListener.UpiWalletARQCListener arqcListener) {
        String vpa;
        if (this.listener == null) {
            return;
        }
        if (this.lrnDetail == null || merchantDetails == null || merchantDetails.getMerchantName() == null || merchantDetails.getMerchantVpa() == null || TextUtils.isEmpty(payableAmount)) {
            handleUpiRequestError(false);
            arqcListener.failure(null, false);
            return;
        }
        Context context = this.context;
        if (!(context instanceof Activity)) {
            DirectPaymentBL.getInstance().setArqcFetchErrorCount(2);
            handleUpiRequestError(false);
            arqcListener.failure(null, false);
            return;
        }
        UpiWalletCallbackListener upiWalletCallbackListener = this.listener;
        Activity activity = (Activity) context;
        String strPriceWithoutComma = AmountFormatUtils.priceWithoutComma(AmountFormatUtils.parseDouble(payableAmount));
        LRNDetail lRNDetail = this.lrnDetail;
        Intrinsics.checkNotNull(lRNDetail);
        String merchantVpa = merchantDetails.getMerchantVpa();
        Intrinsics.checkNotNullExpressionValue(merchantVpa, "getMerchantVpa(...)");
        String merchantName = merchantDetails.getMerchantName();
        Intrinsics.checkNotNullExpressionValue(merchantName, "getMerchantName(...)");
        LRNDetail lRNDetail2 = this.lrnDetail;
        if (lRNDetail2 == null || (vpa = lRNDetail2.getVpa()) == null) {
            vpa = "";
        }
        upiWalletCallbackListener.getARQC(activity, strPriceWithoutComma, lRNDetail, merchantVpa, merchantName, vpa, "pay", seqNo, new UpiWalletCallbackListener.UpiWalletARQCListener() { // from class: net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper.fetchARQC.1
            @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletARQCListener
            public void failure(CustomVolleyError volleyError, boolean suppressError) {
                UpiWalletHelper.this.callCloseOrder();
                SDKUtility.bringPgPageToFront(UpiWalletHelper.this.context);
                arqcListener.failure(volleyError, suppressError);
                UpiWalletHelper.this.handleUpiRequestError(suppressError);
            }

            @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletARQCListener
            public void success(String arqc, String seqNumber, String deviceId, boolean suppressError) {
                SDKUtility.bringPgPageToFront(UpiWalletHelper.this.context);
                if (!TextUtils.isEmpty(arqc) && !TextUtils.isEmpty(seqNumber) && !TextUtils.isEmpty(deviceId)) {
                    arqcListener.success(arqc, seqNumber, deviceId, suppressError);
                    return;
                }
                UpiWalletHelper.this.callCloseOrder();
                UpiWalletHelper.this.handleUpiRequestError(suppressError);
                UpiWalletHelper.INSTANCE.sendHawkEyeEvent("fetchARQC Null");
            }
        });
    }

    public static /* synthetic */ void fetchARQC$default(UpiWalletHelper upiWalletHelper, String str, MerchantDetails merchantDetails, String str2, UpiWalletCallbackListener.UpiWalletARQCListener upiWalletARQCListener, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        upiWalletHelper.fetchARQC(str, merchantDetails, str2, upiWalletARQCListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchUpiWalletSyncStatus$lambda$0(UpiWalletHelper upiWalletHelper, UpiWalletCallbackListener.UpiWalletSyncListener upiWalletSyncListener) {
        upiWalletHelper.isTimeout = true;
        upiWalletSyncListener.failure(null);
        INSTANCE.sendHawkEyeEvent("syncLiteRemotely-timeout");
    }

    private final PaymentInstrument getPaymentInstrument(String arqc, String seqNumber, String deviceId, String availableBalance) {
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_WALLET, PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getUpiLiteParam(this.lrnDetail, seqNumber, deviceId));
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_WALLET);
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        try {
            JSONObject jSONObject = new JSONObject(paymentInstrument.getRequestBody());
            JSONObject jSONObject2 = new JSONObject();
            LRNDetail lRNDetail = this.lrnDetail;
            jSONObject2.put(PayUtility.LRN, lRNDetail != null ? lRNDetail.getLrn() : null);
            jSONObject2.put("arqc", arqc);
            jSONObject2.put(PayUtility.AVAILABLE_BALANCE, availableBalance);
            jSONObject.put(PayUtility.UPI_LITE_REQUEST_DATA, jSONObject2);
            paymentInstrument.setRequestBody(jSONObject.toString());
            return paymentInstrument;
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            return paymentInstrument;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleUpiRequestError(boolean suppressError) {
        if (suppressError) {
            PGBaseView pGBaseView = (PGBaseView) DirectPaymentBL.getInstance().getPaytmBaseView();
            if (pGBaseView != null) {
                pGBaseView.onProgressStop();
                return;
            }
            return;
        }
        int arqcFetchErrorCount = DirectPaymentBL.getInstance().getArqcFetchErrorCount();
        String string = this.context.getString(R.string.pg_generic_checkout_error_msg);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (arqcFetchErrorCount >= 2) {
            string = this.context.getString(R.string.pg_upi_wallet_request_error_msg);
            Object obj = this.context;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.listeners.ActivityInteractor");
            ((ActivityInteractor) obj).disableUpiWalletPayOption();
        }
        Object obj2 = this.context;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.listeners.ActivityInteractor");
        ((ActivityInteractor) obj2).onPaymentFailed(string, null, null);
        DirectPaymentBL.getInstance().setArqcFetchErrorCount(arqcFetchErrorCount + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makeTxnStatusRequest() {
        TransactionProcessor transactionProcessor = new TransactionProcessor(this.context, null);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NativeSdkGtmLoader.getUpiTransactionStatus(), PayUtility.getUpiCollectWithAppParam(this.transId, this.cashierRequestId));
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_WALLET);
        paymentInstrument.setPutInLastUsed(true);
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setPaymentType("UPI_LITE");
        transactionProcessor.makeTransactionStatusRequest(this.transId, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendARQCEvent(String status, String payableAmount, ArrayList<PaymentIntent> paymentIntent) {
        INSTANCE.sendHawkEyeEvent("fetchARQC-" + status + "payableAmount-" + payableAmount + "paymentIntentSize-" + (paymentIntent != null ? Integer.valueOf(paymentIntent.size()) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateUpiErrorMessage(String errorCode, String uiErrorMessage) {
        if (this.context instanceof ActivityInteractor) {
            if (ValidationUtils.getIfUpiDisableErrorCode(errorCode)) {
                Object obj = this.context;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.listeners.ActivityInteractor");
                ((ActivityInteractor) obj).disableSelectedUpiPayOption(errorCode);
            }
            Object obj2 = this.context;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.listeners.ActivityInteractor");
            ((ActivityInteractor) obj2).onPaymentFailed(uiErrorMessage, null, null);
        }
    }

    public final void fetchUpiWalletSyncStatus(final UpiWalletCallbackListener.UpiWalletSyncListener syncListener) {
        UpiWalletCallbackListener upiWalletCallbackListener = this.listener;
        if (upiWalletCallbackListener == null || syncListener == null) {
            if (syncListener != null) {
                syncListener.failure(null);
                return;
            }
            return;
        }
        boolean zIsLiteSyncRequired = upiWalletCallbackListener.isLiteSyncRequired(this.accRefId);
        INSTANCE.sendHawkEyeEvent("liteSyncRequired-" + zIsLiteSyncRequired);
        if (!this.listener.isLiteSyncRequired(this.accRefId)) {
            syncListener.success(true);
            return;
        }
        this.isTimeout = false;
        final Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.common.helpers.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                UpiWalletHelper.fetchUpiWalletSyncStatus$lambda$0(this.njNibPNp, syncListener);
            }
        }, SFMiYa.ANIM_VIEWPAGER_DELAY);
        this.listener.syncLiteRemotely(this.context, this.accRefId, this.lrn, new UpiWalletCallbackListener.UpiWalletSyncListener() { // from class: net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper.fetchUpiWalletSyncStatus.2
            @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletSyncListener
            public void failure(CustomVolleyError volleyError) {
                if (UpiWalletHelper.this.isTimeout) {
                    return;
                }
                handler.removeCallbacksAndMessages(null);
                syncListener.failure(volleyError);
                UpiWalletHelper.INSTANCE.sendHawkEyeEvent("syncLiteRemotely-FAILURE");
            }

            @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletSyncListener
            public void success(boolean isSynced) {
                Context context = UpiWalletHelper.this.context;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing() || UpiWalletHelper.this.isTimeout) {
                    return;
                }
                handler.removeCallbacksAndMessages(null);
                syncListener.success(isSynced);
                UpiWalletHelper.INSTANCE.sendHawkEyeEvent("syncLiteRemotely-SUCCESS");
            }
        });
    }

    public final double getBalance() {
        UpiWalletCallbackListener upiWalletCallbackListener = this.listener;
        if (upiWalletCallbackListener == null) {
            return 0.0d;
        }
        return AmountFormatUtils.parseDouble(upiWalletCallbackListener.getUpiLiteBalance(this.accRefId));
    }

    public final void handleUpiWalletSyncErrorOrFlow() {
        int syncErrorCount = DirectPaymentBL.getInstance().getSyncErrorCount();
        String string = this.context.getString(R.string.pg_upi_wallet_error_sync);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (syncErrorCount >= 1) {
            string = this.context.getString(R.string.pg_upi_wallet_request_error_msg);
            Object obj = this.context;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.listeners.ActivityInteractor");
            ((ActivityInteractor) obj).disableUpiWalletPayOption();
        }
        Object obj2 = this.context;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.listeners.ActivityInteractor");
        ((ActivityInteractor) obj2).onPaymentFailed(string, null, null);
        DirectPaymentBL.getInstance().setSyncErrorCount(syncErrorCount + 1);
    }

    public final void makeUpiWalletPayment(TransactionProcessor transactionProcessor, String payableAmount, ArrayList<PaymentIntent> paymentIntent, ApplyPromoResponse.PaymentOffer paymentOffer) {
        String strPriceWithDecimal;
        Intrinsics.checkNotNullParameter(payableAmount, "payableAmount");
        try {
            strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(getBalance() - AmountFormatUtils.parseDouble(payableAmount));
        } catch (Exception unused) {
            strPriceWithDecimal = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        proceedClicked(null, null, transactionProcessor, paymentOffer, paymentIntent, strPriceWithDecimal);
    }

    public final void proceedClicked(View view, TransactionListener transactionListener, TransactionProcessor currentTransactionProcessor, ApplyPromoResponse.PaymentOffer paymentOffer, ArrayList<PaymentIntent> paymentIntent, String remainingBalance) {
        Intrinsics.checkNotNullParameter(remainingBalance, "remainingBalance");
        callPtcForRefId(remainingBalance, view, transactionListener, currentTransactionProcessor, paymentOffer, paymentIntent);
    }

    public final void makeUpiWalletPayment(View view, TransactionListener transactionListener, String payableAmount, ArrayList<PaymentIntent> paymentIntent) {
        String strPriceWithDecimal;
        Intrinsics.checkNotNullParameter(transactionListener, "transactionListener");
        Intrinsics.checkNotNullParameter(payableAmount, "payableAmount");
        try {
            strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(getBalance() - AmountFormatUtils.parseDouble(payableAmount));
        } catch (Exception unused) {
            strPriceWithDecimal = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        proceedClicked(view, transactionListener, null, null, paymentIntent, strPriceWithDecimal);
    }
}
