package net.one97.paytm.nativesdk.dataSource.utils;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.dataSource.InstrumentsStartTxnUtility;
import net.one97.paytm.nativesdk.dataSource.models.CardRequestModel;
import net.one97.paytm.nativesdk.dataSource.models.MGVRequestModel;
import net.one97.paytm.nativesdk.dataSource.models.NetBankingRequestModel;
import net.one97.paytm.nativesdk.dataSource.models.PaymentRequestModel;
import net.one97.paytm.nativesdk.dataSource.models.PaytmDigitalRequestModel;
import net.one97.paytm.nativesdk.dataSource.models.PaytmPaymentsBankModel;
import net.one97.paytm.nativesdk.dataSource.models.UPIRequestModel;
import net.one97.paytm.nativesdk.dataSource.models.UpiCollectRequestModel;
import net.one97.paytm.nativesdk.dataSource.models.WalletRequestModel;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;
import net.one97.paytm.nativesdk.instruments.upicollect.models.ExtendInfo;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiDeeplinkResponse;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.DeeplinkInfo;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001>B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJt\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cJ*\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fJ&\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u000fJ\u001e\u0010%\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fJ\"\u0010'\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H\u0002J\u0006\u0010,\u001a\u00020\u0019J&\u0010-\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u000201J\u001e\u00102\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u00103\u001a\u00020\u00012\u0006\u00100\u001a\u000201J \u00104\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u00100\u001a\u0002012\u0006\u00105\u001a\u00020\u000fH\u0002J\u0010\u00106\u001a\u00020\u000f2\b\u00107\u001a\u0004\u0018\u00010\u000fJ\u0016\u00108\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\t2\u0006\u00109\u001a\u00020\u000fJ\u001e\u0010:\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010;\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lnet/one97/paytm/nativesdk/dataSource/utils/PaymentUtility;", "", "<init>", "()V", "REQUEST_CODE_UPI_APP", "", "startTransaction", "", "context", "Landroid/content/Context;", "paymentRequestModel", "Lnet/one97/paytm/nativesdk/dataSource/models/PaymentRequestModel;", "getCardInstrument", "Lnet/one97/paytm/nativesdk/transcation/PaymentInstrument;", "paymentFlow", "", SDKConstants.CARD_NUMBER, "cardCvv", "cardExpirylocal", SDKConstants.KEY_BANK_CODE, "channelCode", "authMode", "paymentMode", "emiChannelId", "isSavedCard", "", "shouldSaveCard", "payMethodType", "Lnet/one97/paytm/nativesdk/Utils/PayMethodType;", "getAssistParams", "Lnet/one97/paytm/nativesdk/paymethods/model/PaytmAssistParams;", "selectedPaymentMode", "goForNBTransaction", "mContext", "Landroid/app/Activity;", "selectedChannelCode", "goForWalletTranscation", "goForPostpaidTransaction", "mPin", "getBinPaymentMode", "binResponse", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/BinResponse;", "isCreditCardLayout", "isEmi", "isNativeJsonFlowEnabled", "fetchDeepLinkForIntentFlow", "selectedAppName", "selectedPackageName", "activityInfo", "Landroid/content/pm/ActivityInfo;", "onResponse", "response", "openUpiApplication", "deeplink", "getUpiIntentRequestBody", "appName", "appInstalledOrNot", "uri", "goForUPITrannscation", "enteredVpa", "getRegisteredVpa", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "FlowType", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentUtility {
    public static final int $stable = 0;
    public static final PaymentUtility INSTANCE = new PaymentUtility();
    private static final int REQUEST_CODE_UPI_APP = 187;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/nativesdk/dataSource/utils/PaymentUtility$FlowType;", "", "<init>", "(Ljava/lang/String;I)V", SFConstants.COLLECT, "INTENT", "PUSH", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum FlowType {
        COLLECT,
        INTENT,
        PUSH;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<FlowType> getEntries() {
            return $ENTRIES;
        }
    }

    private PaymentUtility() {
    }

    private final String getBinPaymentMode(BinResponse binResponse, boolean isCreditCardLayout, boolean isEmi) {
        Body body;
        if (isEmi) {
            return isCreditCardLayout ? "EMI" : SDKConstants.EMI_DC;
        }
        if (((binResponse == null || (body = binResponse.getBody()) == null) ? null : body.getBinDetail()) != null) {
            String paymentMode = binResponse.getBody().getBinDetail().getPaymentMode();
            if (!TextUtils.isEmpty(paymentMode)) {
                Intrinsics.checkNotNull(paymentMode);
                return paymentMode;
            }
        }
        return isCreditCardLayout ? "CREDIT_CARD" : "DEBIT_CARD";
    }

    private final void openUpiApplication(Context context, ActivityInfo activityInfo, String deeplink) {
        try {
            ComponentName componentName = new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(deeplink));
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setComponent(componentName);
            if (context instanceof Activity) {
                ((AppCompatActivity) context).startActivityForResult(intent, 187);
            } else {
                context.startActivity(intent);
            }
        } catch (Exception e10) {
            LogUtility.e("UpiCollectViewModel", "Something went wrong when opening application" + e10);
        }
    }

    public final boolean appInstalledOrNot(Context context, String uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            context.getPackageManager().getPackageInfo(uri, 1);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public final void fetchDeepLinkForIntentFlow(final Context context, String selectedAppName, String selectedPackageName, final ActivityInfo activityInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectedAppName, "selectedAppName");
        Intrinsics.checkNotNullParameter(selectedPackageName, "selectedPackageName");
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        if (!NetworkUrlUtils.isNetworkAvailable(context)) {
            Toast.makeText(context, context.getString(R.string.pg_no_connection), 1).show();
            return;
        }
        try {
            if (!appInstalledOrNot(context, selectedPackageName)) {
                Toast.makeText(context, context.getString(R.string.pg_app_not_installed), 1).show();
                return;
            }
            PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_INTENT, SDKConstants.GA_KEY_NEW);
            PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), null, null);
            paymentInstrument.setRequestBody(getUpiIntentRequestBody(selectedAppName));
            paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_INTENT);
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
            if (isNativeJsonFlowEnabled()) {
                paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
            } else {
                paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
            }
            TransactionProcessor transactionProcessor = new TransactionProcessor(context, BaseViewModel.PaymentType.UPI_INTENT, paymentInstrument);
            transactionProcessor.setTransactionProcessorListener(new TransactionProcessorListener() { // from class: net.one97.paytm.nativesdk.dataSource.utils.PaymentUtility.fetchDeepLinkForIntentFlow.1
                @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
                public void onProcessTransactionResponse(Object response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    PaymentUtility.INSTANCE.onResponse(context, response, activityInfo);
                }

                @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
                public void onIntentFlowComplete() {
                }
            });
            transactionProcessor.startTransaction();
        } catch (Exception unused) {
            Toast.makeText(context, context.getString(R.string.pg_app_not_installed), 1).show();
        }
    }

    public final PaytmAssistParams getAssistParams(String bankCode, String authMode, PayMethodType selectedPaymentMode, String channelCode) {
        Intrinsics.checkNotNullParameter(authMode, "authMode");
        Intrinsics.checkNotNullParameter(selectedPaymentMode, "selectedPaymentMode");
        PaytmAssistParams paytmAssistParams = new PaytmAssistParams();
        if (!TextUtils.isEmpty(bankCode)) {
            paytmAssistParams.setBankCode(bankCode);
        }
        if (!TextUtils.isEmpty(authMode) && StringsKt.equals(authMode, "otp", true)) {
            paytmAssistParams.setPayType(selectedPaymentMode == PayMethodType.CREDIT_CARD ? "CC" : "DC");
        }
        if (!TextUtils.isEmpty(channelCode)) {
            paytmAssistParams.setCardType(channelCode);
        }
        return paytmAssistParams;
    }

    public final PaymentInstrument getCardInstrument(Context context, String paymentFlow, String cardNumber, String cardCvv, String cardExpirylocal, String bankCode, String channelCode, String authMode, String paymentMode, String emiChannelId, boolean isSavedCard, boolean shouldSaveCard, PayMethodType payMethodType) {
        boolean z10;
        String str;
        List listEmptyList;
        String cardExpirylocal2 = cardExpirylocal;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(cardCvv, "cardCvv");
        Intrinsics.checkNotNullParameter(cardExpirylocal2, "cardExpirylocal");
        Intrinsics.checkNotNullParameter(authMode, "authMode");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(payMethodType, "payMethodType");
        if (!TextUtils.isEmpty(cardExpirylocal2) && !StringsKt.equals$default(channelCode, "MAESTRO", false, 2, null) && !StringsKt.equals(SDKConstants.BAJAJ, channelCode, true)) {
            List<String> listSplit = new Regex("/").split(cardExpirylocal2, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    }
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            String str2 = strArr[0];
            if (str2 == null) {
                str2 = "";
            }
            String str3 = strArr[1];
            cardExpirylocal2 = str2 + SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL + (str3 != null ? str3 : "");
        }
        if (isSavedCard) {
            str = StringsKt.replace$default(cardNumber, SDKConstants.cardNumberSpace.toString(), "", false, 4, (Object) null) + "||" + StringsKt.trim((CharSequence) cardCvv).toString() + "|";
            z10 = true;
        } else {
            z10 = true;
            str = "|" + StringsKt.replace$default(cardNumber, SDKConstants.cardNumberSpace.toString(), "", false, 4, (Object) null) + "|" + cardCvv + "|" + cardExpirylocal2;
        }
        boolean zEquals = "CREDIT_CARD".equals(paymentMode);
        HashMap<String, String> cardsTranscationParam = PayUtility.getCardsTranscationParam(paymentFlow, authMode, paymentMode, str, shouldSaveCard ? "1" : "0", emiChannelId, false);
        if (!TextUtils.isEmpty(emiChannelId)) {
            if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
                Intrinsics.checkNotNull(cardsTranscationParam);
                cardsTranscationParam.put("emiType", payMethodType.name());
            } else {
                Intrinsics.checkNotNull(cardsTranscationParam);
                cardsTranscationParam.put(PayUtility.EMI_TYPE, payMethodType.name());
            }
            cardsTranscationParam.put("channelCode", bankCode);
        }
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), cardsTranscationParam);
        if (!TextUtils.isEmpty(bankCode)) {
            paymentInstrument.setBankCode(bankCode);
        }
        if (!TextUtils.isEmpty(authMode) && StringsKt.equals(authMode, "otp", z10)) {
            paymentInstrument.setPayType(zEquals ? "CC" : "DC");
        }
        if (!TextUtils.isEmpty(channelCode)) {
            paymentInstrument.setCardType(channelCode);
        }
        paymentInstrument.setGaPaymentMethod(zEquals ? "Credit Card" : "Debit Card");
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
            return paymentInstrument;
        }
        paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        return paymentInstrument;
    }

    public final VpaBankAccountDetail getRegisteredVpa(String enteredVpa) {
        Intrinsics.checkNotNullParameter(enteredVpa, "enteredVpa");
        List<VpaBankAccountDetail> allUnFilteredVpas = UpiUtils.getAllUnFilteredVpas();
        if (allUnFilteredVpas == null || allUnFilteredVpas.isEmpty() || TextUtils.isEmpty(enteredVpa)) {
            return null;
        }
        int size = allUnFilteredVpas.size();
        for (int i10 = 0; i10 < size; i10++) {
            String vpaId = allUnFilteredVpas.get(i10).getVpaId();
            int length = enteredVpa.length() - 1;
            int i11 = 0;
            boolean z10 = false;
            while (i11 <= length) {
                boolean z11 = Intrinsics.compare((int) enteredVpa.charAt(!z10 ? i11 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i11++;
                } else {
                    z10 = true;
                }
            }
            if (StringsKt.equals(vpaId, enteredVpa.subSequence(i11, length + 1).toString(), true)) {
                return allUnFilteredVpas.get(i10);
            }
        }
        return null;
    }

    public final String getUpiIntentRequestBody(String appName) {
        net.one97.paytm.nativesdk.instruments.upicollect.models.Body body = new net.one97.paytm.nativesdk.instruments.upicollect.models.Body();
        body.setMid(MerchantBL.getMerchantInstance().getMid());
        body.setOrderId(MerchantBL.getMerchantInstance().getOrderId());
        body.setPaymentMode(SDKConstants.UPI_INTENT);
        body.setPaymentFlow((!DirectPaymentBL.getInstance().isPaytmWalletChecked() || DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) ? "NONE" : DirectPaymentBL.getInstance().getPaymentFlowAvailable());
        body.setRequestType("NATIVE");
        body.setRefUrl("");
        body.setTxnNote("");
        ExtendInfo extendInfo = new ExtendInfo();
        extendInfo.setSdkType(MerchantBL.getMerchantInstance().isFromAllInOneSDK() ? SDKConstants.AIO_SDK_PG : "");
        extendInfo.setUdf1("");
        extendInfo.setUdf2("");
        extendInfo.setUdf3("");
        extendInfo.setPayerPSPApp(appName);
        extendInfo.setComments("NA");
        extendInfo.setMercUnqRef("");
        body.setExtendInfo(extendInfo);
        String json = new Gson().toJson(body);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void goForNBTransaction(Activity mContext, String paymentMode, String selectedChannelCode, String paymentFlow) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(selectedChannelCode, "selectedChannelCode");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_NETBANKING, SDKConstants.GA_KEY_NEW);
        HashMap<String, String> nBTranscationParam = PayUtility.getNBTranscationParam(paymentMode, selectedChannelCode, paymentFlow);
        PaytmAssistParams paytmAssistParams = new PaytmAssistParams();
        if (!TextUtils.isEmpty(selectedChannelCode)) {
            paytmAssistParams.setBankCode(selectedChannelCode);
        }
        paytmAssistParams.setPayType("NB");
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(mContext, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), nBTranscationParam);
        if (!TextUtils.isEmpty(selectedChannelCode)) {
            paymentInstrument.setBankCode(selectedChannelCode);
        }
        paymentInstrument.setPayType("NB");
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_NETBANKING);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS_REDIRECTION);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(mContext, "Net banking", paymentInstrument);
        transactionProcessor.setAssistParams(paytmAssistParams);
        transactionProcessor.startTransaction();
    }

    public final void goForPostpaidTransaction(Activity mContext, String mPin, String paymentMode) {
        String str;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPin, "mPin");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(mContext, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()));
        HashMap<String, String> paymentsBankParam = PayUtility.getPaymentsBankParam(paymentMode, mPin);
        boolean z10 = false;
        if (!isNativeJsonFlowEnabled()) {
            str = "";
        } else if (StringsKt.equals("PPBL", paymentMode, true)) {
            str = BaseViewModel.PaymentType.PPB;
        } else {
            str = "postpaid";
            z10 = true;
        }
        PayUtility.sendPayClickedGAEvent(z10 ? SDKConstants.GA_KEY_POSTPAID : "Payments Bank", PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), strAddAuthDefaultParams, paymentsBankParam);
        paymentInstrument.setGaPaymentMethod(z10 ? SDKConstants.GA_KEY_POSTPAID : "Payments Bank");
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        new TransactionProcessor(mContext, str, paymentInstrument).startTransaction();
    }

    public final void goForUPITrannscation(Context context, String enteredVpa, String paymentFlow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enteredVpa, "enteredVpa");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        VpaBankAccountDetail registeredVpa = getRegisteredVpa(enteredVpa);
        if (registeredVpa != null && DeviceInfoUtils.isPaytmApp(context)) {
            UpiUtils.startUpiPush(context, registeredVpa, SDKConstants.PUSH_FROM_COLLECT, "", paymentFlow, false);
            return;
        }
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_COllECT, SDKConstants.GA_KEY_NEW);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getUpiCollectParam(enteredVpa, paymentFlow));
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_COllECT);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        new TransactionProcessor(context, "upi_collect", paymentInstrument).startTransaction();
    }

    public final void goForWalletTranscation(Context mContext, String paymentMode) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_BALANCE, PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(mContext, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getBalanceParam(paymentMode));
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
        new TransactionProcessor(mContext, "wallet", paymentInstrument).startTransaction();
    }

    public final boolean isNativeJsonFlowEnabled() {
        return DirectPaymentBL.getInstance().isNativeJsonRequestSupported();
    }

    public final void onResponse(Context context, Object response, ActivityInfo activityInfo) {
        String deeplink;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        if (response instanceof DeeplinkInfo) {
            deeplink = ((DeeplinkInfo) response).getDeepLink();
        } else {
            deeplink = response instanceof UpiDeeplinkResponse ? ((UpiDeeplinkResponse) response).getBody().getDeeplink() : "";
        }
        if (TextUtils.isEmpty(deeplink)) {
            return;
        }
        String string = Uri.parse(deeplink).buildUpon().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        openUpiApplication(context, activityInfo, string);
    }

    public final void startTransaction(Context context, PaymentRequestModel paymentRequestModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentRequestModel, "paymentRequestModel");
        if (!(paymentRequestModel instanceof CardRequestModel)) {
            if (paymentRequestModel instanceof NetBankingRequestModel) {
                InstrumentsStartTxnUtility.INSTANCE.doNBTransaction(context, paymentRequestModel.getPaymentFlow(), ((NetBankingRequestModel) paymentRequestModel).getBankCode());
                return;
            }
            if (paymentRequestModel instanceof WalletRequestModel) {
                InstrumentsStartTxnUtility.INSTANCE.doPaytmWalletTransaction(context);
                return;
            }
            if (paymentRequestModel instanceof MGVRequestModel) {
                InstrumentsStartTxnUtility.INSTANCE.doMGVTransaction(context, AddMoneyConstants.ADD_MONEY_DESTINATION_GV, ((MGVRequestModel) paymentRequestModel).getTemplateId(), paymentRequestModel.getPaymentFlow());
                return;
            }
            if (paymentRequestModel instanceof PaytmDigitalRequestModel) {
                InstrumentsStartTxnUtility.INSTANCE.doPostPaidTransaction(context, "PAYTM_DIGITAL_CREDIT", ((PaytmDigitalRequestModel) paymentRequestModel).getPin(), paymentRequestModel.getPaymentFlow());
                return;
            }
            if (paymentRequestModel instanceof PaytmPaymentsBankModel) {
                InstrumentsStartTxnUtility.INSTANCE.doPaymentsBankTransaction(context, "PPBL", ((PaytmPaymentsBankModel) paymentRequestModel).getPin(), paymentRequestModel.getPaymentFlow());
                return;
            }
            if (paymentRequestModel instanceof UPIRequestModel) {
                UPIRequestModel uPIRequestModel = (UPIRequestModel) paymentRequestModel;
                InstrumentsStartTxnUtility.INSTANCE.doUPITransaction(context, uPIRequestModel.getPin(), uPIRequestModel.getSequenceNo(), uPIRequestModel.getDeviceId(), uPIRequestModel.getFlowType().name(), uPIRequestModel.getVpaDetail());
                return;
            } else {
                if (!(paymentRequestModel instanceof UpiCollectRequestModel)) {
                    throw new IllegalArgumentException("Invalid PaymentRequestMode");
                }
                InstrumentsStartTxnUtility.INSTANCE.doUpiCollectTransaction(context, ((UpiCollectRequestModel) paymentRequestModel).getUpiId(), paymentRequestModel.getPaymentFlow());
                return;
            }
        }
        CardRequestModel cardRequestModel = (CardRequestModel) paymentRequestModel;
        String paymentMode = cardRequestModel.getPaymentMode();
        if (!TextUtils.isEmpty(cardRequestModel.getEmiPlanId())) {
            paymentMode = "EMI";
        }
        String str = paymentMode;
        PayMethodType payMethodType = PayMethodType.CREDIT_CARD;
        if (StringsKt.equals("DEBIT_CARD", cardRequestModel.getPaymentMode(), true)) {
            payMethodType = PayMethodType.DEBIT_CARD;
        }
        PayMethodType payMethodType2 = payMethodType;
        if (!TextUtils.isEmpty(cardRequestModel.getSavedCardId())) {
            InstrumentsStartTxnUtility instrumentsStartTxnUtility = InstrumentsStartTxnUtility.INSTANCE;
            String paymentFlow = paymentRequestModel.getPaymentFlow();
            String savedCardId = cardRequestModel.getSavedCardId();
            Intrinsics.checkNotNull(savedCardId);
            instrumentsStartTxnUtility.doSavedCardTransaction(context, paymentFlow, savedCardId, cardRequestModel.getCardCvv(), cardRequestModel.getBankCode(), cardRequestModel.getChannelCode(), cardRequestModel.getAuthMode(), str, cardRequestModel.getEmiPlanId(), cardRequestModel.getIsSingleClickEnable(), payMethodType2);
            return;
        }
        InstrumentsStartTxnUtility instrumentsStartTxnUtility2 = InstrumentsStartTxnUtility.INSTANCE;
        String paymentFlow2 = paymentRequestModel.getPaymentFlow();
        String newCardNumber = cardRequestModel.getNewCardNumber();
        Intrinsics.checkNotNull(newCardNumber);
        String cardCvv = cardRequestModel.getCardCvv();
        String cardExpiry = cardRequestModel.getCardExpiry();
        Intrinsics.checkNotNull(cardExpiry);
        instrumentsStartTxnUtility2.doNewCardTransaction(context, paymentFlow2, newCardNumber, cardCvv, cardExpiry, cardRequestModel.getBankCode(), cardRequestModel.getChannelCode(), cardRequestModel.getAuthMode(), str, cardRequestModel.getEmiPlanId(), cardRequestModel.getShouldSaveCard(), cardRequestModel.getIsSingleClickEnable(), payMethodType2);
    }
}
