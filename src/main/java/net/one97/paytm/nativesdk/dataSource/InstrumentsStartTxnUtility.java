package net.one97.paytm.nativesdk.dataSource;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.dataSource.utils.PaymentUtility;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiOptionsModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.BaseVpaDetail;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.transcation.PayActivityNew;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000eJ&\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tJ&\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tJ&\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tJt\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"Jd\u0010#\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"J\u001e\u0010%\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010&\u001a\u00020\tJ\u001e\u0010'\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tJ\u001e\u0010)\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,2\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010-\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u00062"}, d2 = {"Lnet/one97/paytm/nativesdk/dataSource/InstrumentsStartTxnUtility;", "", "<init>", "()V", "doUPITransaction", "", "context", "Landroid/content/Context;", "mPin", "", "sequenceNo", "deviceId", "flowType", SDKConstants.UPI_LITE_VPA_DETAIL, "Lnet/one97/paytm/nativesdk/instruments/upipush/model/BaseVpaDetail;", "doPaymentsBankTransaction", "paymentMode", SFMiYa.KEY_PIN, "paymentFlow", "doMGVTransaction", "templateId", "doPostPaidTransaction", "doNewCardTransaction", SDKConstants.CARD_NUMBER, "cardCvv", "cardExpiry", SDKConstants.KEY_BANK_CODE, "channelCode", "authMode", "emiChannelId", "shouldSaveCard", "", "isSingleClickEnable", "payMethodType", "Lnet/one97/paytm/nativesdk/Utils/PayMethodType;", "doSavedCardTransaction", SFMiYa.AUTOMATIC_SAVED_CARD_ID, "doNBTransaction", "selectedChannelCode", "doUpiCollectTransaction", "upiId", "getUpiAppsInstalled", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/instruments/upicollect/models/UpiOptionsModel;", "Lkotlin/collections/ArrayList;", "doUpiIntentTransaction", "selectedAppName", "activityInfo", "Landroid/content/pm/ActivityInfo;", "doPaytmWalletTransaction", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InstrumentsStartTxnUtility {
    public static final int $stable = 0;
    public static final InstrumentsStartTxnUtility INSTANCE = new InstrumentsStartTxnUtility();

    private InstrumentsStartTxnUtility() {
    }

    public final void doMGVTransaction(Context context, String paymentMode, String templateId, String paymentFlow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        PayUtility.sendPayClickedGAEvent("Gift Voucher", SDKConstants.GA_KEY_SAVED_CARDS);
        HashMap<String, String> giftVoucherParam = PayUtility.getGiftVoucherParam(paymentMode, templateId, paymentFlow);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), giftVoucherParam);
        paymentInstrument.setGaPaymentMethod("Gift Voucher");
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, "Gift Voucher", paymentInstrument);
        transactionProcessor.setOfflineMerchant(true);
        transactionProcessor.startTransaction(null);
    }

    public final void doNBTransaction(Context context, String paymentFlow, String selectedChannelCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        Intrinsics.checkNotNullParameter(selectedChannelCode, "selectedChannelCode");
        HashMap<String, String> nBTranscationParam = PayUtility.getNBTranscationParam("NET_BANKING", selectedChannelCode, paymentFlow);
        PaytmAssistParams paytmAssistParams = new PaytmAssistParams();
        if (!TextUtils.isEmpty(selectedChannelCode)) {
            paytmAssistParams.setBankCode(selectedChannelCode);
        }
        paytmAssistParams.setPayType("NB");
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_NETBANKING, SDKConstants.GA_KEY_NEW);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), nBTranscationParam);
        if (!TextUtils.isEmpty(selectedChannelCode)) {
            paymentInstrument.setBankCode(selectedChannelCode);
        }
        paymentInstrument.setPayType("NB");
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_NETBANKING);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (PaymentUtility.INSTANCE.isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS_REDIRECTION);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, "Net banking", paymentInstrument);
        transactionProcessor.setAssistParams(paytmAssistParams);
        transactionProcessor.setOfflineMerchant(true);
        transactionProcessor.startTransaction(null);
    }

    public final void doNewCardTransaction(Context context, String paymentFlow, String cardNumber, String cardCvv, String cardExpiry, String bankCode, String channelCode, String authMode, String paymentMode, String emiChannelId, boolean shouldSaveCard, boolean isSingleClickEnable, PayMethodType payMethodType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(cardCvv, "cardCvv");
        Intrinsics.checkNotNullParameter(cardExpiry, "cardExpiry");
        Intrinsics.checkNotNullParameter(authMode, "authMode");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(payMethodType, "payMethodType");
        PayUtility.sendPayClickedGAEvent(Intrinsics.areEqual("CREDIT_CARD", paymentMode) ? "Credit Card" : "Debit Card", SDKConstants.GA_KEY_NEW, channelCode == null ? "" : channelCode);
        PaymentUtility paymentUtility = PaymentUtility.INSTANCE;
        PaymentInstrument cardInstrument = paymentUtility.getCardInstrument(context, paymentFlow, cardNumber, cardCvv, cardExpiry, bankCode, channelCode, authMode, paymentMode, emiChannelId, false, shouldSaveCard, payMethodType);
        cardInstrument.setGaPaymentMethod(Intrinsics.areEqual("CREDIT_CARD", paymentMode) ? "Credit Card" : "Debit Card");
        cardInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        PaytmAssistParams assistParams = paymentUtility.getAssistParams(bankCode, authMode, payMethodType, channelCode);
        OneClickLoadingHelper oneClickHelper = isSingleClickEnable ? ViewKeyboardUtils.getOneClickHelper(context, channelCode) : null;
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, BaseViewModel.PaymentType.CARD, cardInstrument);
        transactionProcessor.setAssistParams(assistParams);
        transactionProcessor.setOfflineMerchant(true);
        transactionProcessor.startTransaction(null);
        transactionProcessor.setTranscationListener(oneClickHelper);
    }

    public final void doPaymentsBankTransaction(Context context, String paymentMode, String pin, String paymentFlow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        PayUtility.sendPayClickedGAEvent("Payments Bank", PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getPaymentsBankParam(paymentMode, pin, paymentFlow));
        paymentInstrument.setGaPaymentMethod("Payments Bank");
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        if (PaymentUtility.INSTANCE.isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, BaseViewModel.PaymentType.PPB, paymentInstrument);
        transactionProcessor.setOfflineMerchant(true);
        transactionProcessor.startTransaction(null);
    }

    public final void doPaytmWalletTransaction(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_BALANCE, PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getBalanceParam(PaymentModeUtils.getWalletPaymodeKey().name()));
        paymentInstrument.setTwoFaRequired(false);
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_BALANCE);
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
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, "wallet", paymentInstrument);
        transactionProcessor.setOfflineMerchant(true);
        transactionProcessor.startTransaction(null);
    }

    public final void doSavedCardTransaction(Context context, String paymentFlow, String savedCardId, String cardCvv, String bankCode, String channelCode, String authMode, String paymentMode, String emiChannelId, boolean isSingleClickEnable, PayMethodType payMethodType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        Intrinsics.checkNotNullParameter(savedCardId, "savedCardId");
        Intrinsics.checkNotNullParameter(cardCvv, "cardCvv");
        Intrinsics.checkNotNullParameter(authMode, "authMode");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(payMethodType, "payMethodType");
        PayUtility.sendPayClickedGAEvent(Intrinsics.areEqual("CREDIT_CARD", paymentMode) ? "Credit Card" : "Debit Card", PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        PaymentUtility paymentUtility = PaymentUtility.INSTANCE;
        PaymentInstrument cardInstrument = paymentUtility.getCardInstrument(context, paymentFlow, savedCardId, cardCvv, "", bankCode, channelCode, authMode, paymentMode, emiChannelId, true, false, payMethodType);
        cardInstrument.setGaPaymentMethod(Intrinsics.areEqual("CREDIT_CARD", paymentMode) ? "Credit Card" : "Debit Card");
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            cardInstrument.setGaPaymentMode("Default");
        } else {
            cardInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        PaytmAssistParams assistParams = paymentUtility.getAssistParams(bankCode, authMode, payMethodType, channelCode);
        OneClickLoadingHelper oneClickHelper = isSingleClickEnable ? ViewKeyboardUtils.getOneClickHelper(context, channelCode) : null;
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, BaseViewModel.PaymentType.CARD, cardInstrument);
        transactionProcessor.setAssistParams(assistParams);
        transactionProcessor.setOfflineMerchant(true);
        transactionProcessor.startTransaction(null);
        transactionProcessor.setTranscationListener(oneClickHelper);
    }

    public final void doUpiCollectTransaction(Context context, String upiId, String paymentFlow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(upiId, "upiId");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        PaymentUtility paymentUtility = PaymentUtility.INSTANCE;
        VpaBankAccountDetail registeredVpa = paymentUtility.getRegisteredVpa(upiId);
        if (registeredVpa != null && DeviceInfoUtils.isPaytmApp(context)) {
            UpiUtils.startUpiPush(context, registeredVpa, SDKConstants.PUSH_FROM_COLLECT, "", paymentFlow, false);
            return;
        }
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_COllECT, SDKConstants.GA_KEY_NEW);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getUpiCollectParam(upiId, paymentFlow));
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_COllECT);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (paymentUtility.isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, "upi_collect", paymentInstrument);
        transactionProcessor.setOfflineMerchant(true);
        transactionProcessor.startTransaction(null);
    }

    public final void doUpiIntentTransaction(final Context context, String selectedAppName, final ActivityInfo activityInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectedAppName, "selectedAppName");
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        String str = activityInfo.packageName;
        PaytmSDK.setTransId(null);
        PaytmSDK.setCashierRequestId(null);
        if (!NetworkUrlUtils.isNetworkAvailable(context)) {
            Toast.makeText(context, context.getString(R.string.pg_no_connection), 1).show();
            return;
        }
        try {
            PaymentUtility paymentUtility = PaymentUtility.INSTANCE;
            Intrinsics.checkNotNull(str);
            if (!paymentUtility.appInstalledOrNot(context, str)) {
                Toast.makeText(context, context.getString(R.string.pg_app_not_installed), 1).show();
                return;
            }
            PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_INTENT, SDKConstants.GA_KEY_NEW);
            PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), null, null);
            paymentInstrument.setRequestBody(paymentUtility.getUpiIntentRequestBody(selectedAppName));
            paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_INTENT);
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
            if (paymentUtility.isNativeJsonFlowEnabled()) {
                paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
            } else {
                paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
            }
            TransactionProcessor transactionProcessor = new TransactionProcessor(context, BaseViewModel.PaymentType.UPI_INTENT, paymentInstrument);
            transactionProcessor.setTransactionProcessorListener(new TransactionProcessorListener() { // from class: net.one97.paytm.nativesdk.dataSource.InstrumentsStartTxnUtility.doUpiIntentTransaction.1
                @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
                public void onProcessTransactionResponse(Object response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    PaymentUtility.INSTANCE.onResponse(context, response, activityInfo);
                }

                @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
                public void onIntentFlowComplete() {
                }
            });
            transactionProcessor.setOfflineMerchant(true);
            transactionProcessor.startTransaction(null);
        } catch (Exception unused) {
            Toast.makeText(context, context.getString(R.string.pg_app_not_installed), 1).show();
        }
    }

    public final ArrayList<UpiOptionsModel> getUpiAppsInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<UpiOptionsModel> upiAppsInstalled = UpiUtils.getUpiAppsInstalled(context);
        Intrinsics.checkNotNull(upiAppsInstalled, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.nativesdk.instruments.upicollect.models.UpiOptionsModel>");
        return (ArrayList) upiAppsInstalled;
    }

    public final void doPostPaidTransaction(Context context, String paymentMode, String pin, String paymentFlow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(paymentFlow, tqdchUKWAvwgVj.syBWypqU);
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_POSTPAID, PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()));
        HashMap<String, String> digitalCreditParam = PayUtility.getDigitalCreditParam(paymentMode, pin, paymentFlow);
        Intent intent = new Intent(context, (Class<?>) PayActivityNew.class);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), strAddAuthDefaultParams, digitalCreditParam);
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_POSTPAID);
        intent.putExtra("Recharge_Payment_info", paymentInstrument);
        intent.putExtra(SDKConstants.KEY_PAYMODE, "postpaid");
        context.startActivity(intent);
        PayUtility.startPayActivity(context);
    }

    public final void doUPITransaction(Context context, String mPin, String sequenceNo, String deviceId, String flowType, BaseVpaDetail vpaDetail) {
        PaymentInstrument paymentInstrument;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mPin, "mPin");
        Intrinsics.checkNotNullParameter(sequenceNo, "sequenceNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(vpaDetail, "vpaDetail");
        boolean zIsCCUpi = vpaDetail instanceof VpaBankAccountDetail ? UpiUtils.isCCUpi((VpaBankAccountDetail) vpaDetail) : false;
        String str = SDKConstants.GA_KEY_UPI;
        String str2 = zIsCCUpi ? SDKConstants.GA_KEY_UPI_CC : SDKConstants.GA_KEY_UPI;
        boolean zIsInstrumentDefault = PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView());
        String str3 = YXAkFhvmrjl.JWzZWVUcWxm;
        PayUtility.sendPayClickedGAEvent(str2, zIsInstrumentDefault ? str3 : SDKConstants.GA_KEY_SAVED_CARDS);
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()));
        HashMap<String, String> uPITransactionRequest = PayUtility.getUPITransactionRequest(mPin, sequenceNo, deviceId, flowType, vpaDetail);
        if (StringsKt.equals(SDKConstants.PUSH_FROM_INTENT, flowType, true) || StringsKt.equals(SDKConstants.PUSH_FROM_COLLECT, flowType, true)) {
            PaymentInstrument paymentInstrument2 = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), strAddAuthDefaultParams, uPITransactionRequest);
            if (zIsCCUpi) {
                str = SDKConstants.GA_KEY_UPI_CC;
            }
            paymentInstrument2.setGaPaymentMethod(str);
            if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
                paymentInstrument2.setGaPaymentMode(str3);
            } else {
                paymentInstrument2.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
            }
            new TransactionProcessor(context, BaseViewModel.PaymentType.UPI_PUSH, paymentInstrument2).startTransaction(null);
            return;
        }
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), null, PayUtility.getUpiPushRequestParam(mPin, sequenceNo, deviceId, vpaDetail));
        } else {
            paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getUpiPushRequestParamWebRedirection(mPin, sequenceNo, deviceId, vpaDetail));
        }
        if (zIsCCUpi) {
            str = SDKConstants.GA_KEY_UPI_CC;
        }
        paymentInstrument.setGaPaymentMethod(str);
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode(str3);
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, BaseViewModel.PaymentType.UPI_PUSH, paymentInstrument);
        transactionProcessor.setOfflineMerchant(true);
        transactionProcessor.startTransaction(null);
    }
}
