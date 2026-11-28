package net.one97.paytm.nativesdk.orflow.transaction.fragment;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener;
import net.one97.paytm.nativesdk.common.model.MerchantDetails;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.dataSource.utils.PaymentUtility;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.DeeplinkInfo;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.paytm.nativesdk.transcation.view.TransactionProcessingBottomSheet;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J@\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J@\u0010\u001e\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J2\u0010#\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010%J \u0010&\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/BankOfferTransactionBaseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "applicationContext", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "getApplicationContext", "()Landroid/app/Application;", "deeplinkInfo", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DeeplinkInfo;", SDKConstants.KEY_TRANS_ID, "", SDKConstants.KEY_CASHIER_REQUEST_ID, "upiPtcResponse", "", "getVpaAccountDetails", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "transactionProcessingBottomSheet", "Lnet/one97/paytm/nativesdk/transcation/view/TransactionProcessingBottomSheet;", "startUpiPush", "", "context", "Landroid/content/Context;", SDKConstants.UPI_LITE_VPA_DETAIL, "type", "txnAmount", "isAddNPayConvertConsentChecked", "", "transactionProcessor", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "callMtCommonPayApi", "bioAuthCred", "mPin", SDKConstants.SEQUENCE_NUMBER, "deviceId", "makeUpiPushPayment", "proceedView", "Landroid/view/View;", "makeTxnStatusRequest", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BankOfferTransactionBaseViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final Application applicationContext;
    private String cashierRequestId;
    private DeeplinkInfo deeplinkInfo;
    private String transId;
    private TransactionProcessingBottomSheet transactionProcessingBottomSheet;
    private Object upiPtcResponse;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankOfferTransactionBaseViewModel(Application applicationContext) {
        super(applicationContext);
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.applicationContext = applicationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makeTxnStatusRequest(VpaBankAccountDetail vpaDetail, String seqNo, Context context) {
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, null);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NativeSdkGtmLoader.getUpiTransactionStatus(), PayUtility.getUpiCollectWithAppParam(this.transId, this.cashierRequestId));
        paymentInstrument.setGaPaymentMethod(UpiUtils.getUpiGaPaymethodType(vpaDetail));
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.UPI_PUSH);
        transactionProcessor.makeTransactionStatusRequest(this.transId, seqNo);
    }

    public void callMtCommonPayApi(String bioAuthCred, String mPin, String seqNo, String deviceId, boolean isAddNPayConvertConsentChecked, Context context) {
        final String str;
        final Context context2;
        JSONObject jSONObjectFetchCommonPayJson;
        Intrinsics.checkNotNullParameter(context, "context");
        final VpaBankAccountDetail vpaAccountDetails = getVpaAccountDetails();
        if (vpaAccountDetails == null) {
            return;
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            DeeplinkInfo deeplinkInfo = this.deeplinkInfo;
            Intrinsics.checkNotNull(deeplinkInfo);
            String deepLink = deeplinkInfo.getDeepLink();
            Intrinsics.checkNotNull(mPin);
            Intrinsics.checkNotNull(seqNo);
            jSONObjectFetchCommonPayJson = UpiUtils.fetchMandatePayJson(context, vpaAccountDetails, deepLink, mPin, seqNo);
            str = seqNo;
            context2 = context;
        } else {
            DeeplinkInfo deeplinkInfo2 = this.deeplinkInfo;
            Intrinsics.checkNotNull(deeplinkInfo2);
            String deepLink2 = deeplinkInfo2.getDeepLink();
            Intrinsics.checkNotNull(seqNo);
            str = seqNo;
            context2 = context;
            jSONObjectFetchCommonPayJson = UpiUtils.fetchCommonPayJson(context2, vpaAccountDetails, deepLink2, mPin, bioAuthCred, str, isAddNPayConvertConsentChecked);
        }
        if (jSONObjectFetchCommonPayJson == null) {
            return;
        }
        PaytmSDK.getUpiCallBackListener().callMtForCommonPay(context2, false, jSONObjectFetchCommonPayJson, new UpiPushCallbackListener.CommonPayResponseListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.fragment.BankOfferTransactionBaseViewModel.callMtCommonPayApi.1
            @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CommonPayResponseListener
            public void onError(String errorCode, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                Context context3 = context2;
                if (context3 == null) {
                    BankOfferTransactionBaseViewModel.this.makeTxnStatusRequest(vpaAccountDetails, str, context3);
                    return;
                }
                String string = context3.getString(R.string.pg_default_upi_error_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Object obj = context2;
                if (obj instanceof ActivityInteractor) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.listeners.ActivityInteractor");
                    ((ActivityInteractor) obj).onPaymentFailed(string, null, null);
                }
            }

            @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CommonPayResponseListener
            public void onResponse() {
                BankOfferTransactionBaseViewModel.this.makeTxnStatusRequest(vpaAccountDetails, str, context2);
            }
        });
    }

    public final Application getApplicationContext() {
        return this.applicationContext;
    }

    public abstract VpaBankAccountDetail getVpaAccountDetails();

    public final void makeUpiPushPayment(final Context context, String mPin, String seqNo, String deviceId, View proceedView) {
        PaymentInstrument paymentInstrument;
        Intrinsics.checkNotNullParameter(mPin, "mPin");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        VpaBankAccountDetail vpaAccountDetails = getVpaAccountDetails();
        if (vpaAccountDetails == null) {
            return;
        }
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), null, PayUtility.getUpiPushRequestParam(mPin, seqNo, deviceId, vpaAccountDetails));
        } else {
            paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getUpiPushRequestParamWebRedirection(mPin, seqNo, deviceId, vpaAccountDetails));
        }
        paymentInstrument.setRequestBody(new Gson().toJson(PayUtility.getUpiPushRequestParam(mPin, seqNo, deviceId, vpaAccountDetails)));
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, BaseViewModel.PaymentType.UPI_PUSH, paymentInstrument);
        transactionProcessor.setPaymentIntent(PromoHelper.INSTANCE.getInstance().getPaymentIntent());
        transactionProcessor.setTransactionListener(new TransactionListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.fragment.BankOfferTransactionBaseViewModel.makeUpiPushPayment.1
            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
            public void onProgressStart() {
                if (context instanceof AppCompatActivity) {
                    this.transactionProcessingBottomSheet = new TransactionProcessingBottomSheet();
                    TransactionProcessingBottomSheet transactionProcessingBottomSheet = this.transactionProcessingBottomSheet;
                    if (transactionProcessingBottomSheet == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("transactionProcessingBottomSheet");
                        transactionProcessingBottomSheet = null;
                    }
                    FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    transactionProcessingBottomSheet.show(supportFragmentManager, TransactionProcessingBottomSheet.class.getSimpleName());
                }
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
            public void onProgressStop() {
                if (this.transactionProcessingBottomSheet != null) {
                    TransactionProcessingBottomSheet transactionProcessingBottomSheet = this.transactionProcessingBottomSheet;
                    if (transactionProcessingBottomSheet == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("transactionProcessingBottomSheet");
                        transactionProcessingBottomSheet = null;
                    }
                    transactionProcessingBottomSheet.dismissAllowingStateLoss();
                }
            }
        });
        transactionProcessor.startTransaction(proceedView);
    }

    public void startUpiPush(final Context context, final VpaBankAccountDetail vpaDetail, final String type, String txnAmount, final boolean isAddNPayConvertConsentChecked, TransactionProcessor transactionProcessor) {
        Intrinsics.checkNotNullParameter(transactionProcessor, "transactionProcessor");
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), null, null);
        paymentInstrument.setRequestBody(PaymentUtility.INSTANCE.getUpiIntentRequestBody(null));
        paymentInstrument.setGaPaymentMethod(UpiUtils.getUpiGaPaymethodType(vpaDetail));
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.UPI_INTENT);
        transactionProcessor.setTransactionProcessorListener(new TransactionProcessorListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.fragment.BankOfferTransactionBaseViewModel.startUpiPush.1
            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
            public void onProcessTransactionResponse(Object response) {
                Intrinsics.checkNotNullParameter(response, "response");
                BankOfferTransactionBaseViewModel.this.deeplinkInfo = UpiUtils.getDeeplinkInfo(response);
                if (BankOfferTransactionBaseViewModel.this.deeplinkInfo != null) {
                    DeeplinkInfo deeplinkInfo = BankOfferTransactionBaseViewModel.this.deeplinkInfo;
                    if ((deeplinkInfo != null ? deeplinkInfo.getDeepLink() : null) == null) {
                        return;
                    }
                }
                DeeplinkInfo deeplinkInfo2 = BankOfferTransactionBaseViewModel.this.deeplinkInfo;
                Uri uri = Uri.parse(deeplinkInfo2 != null ? deeplinkInfo2.getDeepLink() : null);
                String queryParameter = uri.getQueryParameter(SFMiYa.EDC_TID);
                String queryParameter2 = uri.getQueryParameter("am");
                MerchantDetails merchantDetail = UpiUtils.getMerchantDetail(uri, isAddNPayConvertConsentChecked);
                String strCheckForBioAuth = UpiUtils.checkForBioAuth(vpaDetail, queryParameter2);
                Context context2 = context;
                Intrinsics.checkNotNull(uri);
                String mandatePayNote = UpiUtils.getMandatePayNote(context2, uri);
                MerchantBL.getMerchantInstance().setTpapUpiFlow(true);
                UpiUtils.startUpiPush(context, vpaDetail, type, queryParameter2, merchantDetail, queryParameter, mandatePayNote, strCheckForBioAuth);
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
            public void onIntentFlowComplete() {
            }
        });
        transactionProcessor.setPaymentIntent(PromoHelper.INSTANCE.getInstance().getPaymentIntent());
        transactionProcessor.startTransaction(null);
    }
}
