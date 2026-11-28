package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.common.uilogger.UiLoggerEvent;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J+\u0010\u000e\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u0012J:\u0010\u0013\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\u0019\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0007J\u001c\u0010\u001a\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0007J\b\u0010\u001b\u001a\u00020\nH\u0007J\b\u0010\u001c\u001a\u00020\nH\u0007J\b\u0010\u001d\u001a\u00020\nH\u0007J\b\u0010\u001e\u001a\u00020\nH\u0007J\u0010\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020!H\u0007¨\u0006\""}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/UILoggerUtils;", "", "<init>", "()V", "sendUILoggerEvent", "", "context", "Landroid/content/Context;", "additionalParam", "", "", "eventType", "sendAppInvokeUILoggerEvent", "sendCancelPaymentUILoggerEvent", "sendDeviceBindingUILoggerEvent", "bindingStatus", "", "paymentMethod", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/String;)V", "sendPayCompleteUILoggerEvent", "transactionStatus", "paymentInstrument", "Lnet/one97/paytm/nativesdk/transcation/PaymentInstrument;", ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE, "respCode", "sendPayClickedUILoggerEvent", "getCardAndBankDetails", "getPPIOwnerShipOrder", "getCardCount", "getScreenType", "getAppInvokeLocation", "convertEventValueToString", "value", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UILoggerUtils {
    public static final int $stable = 0;
    public static final UILoggerUtils INSTANCE = new UILoggerUtils();

    private UILoggerUtils() {
    }

    @JvmStatic
    public static final String convertEventValueToString(boolean value) {
        return value ? "Y" : "N";
    }

    @JvmStatic
    public static final String getAppInvokeLocation() {
        String checkoutProduct = MerchantBL.getMerchantInstance().getCheckoutProduct();
        String str = "";
        if (checkoutProduct != null) {
            int iHashCode = checkoutProduct.hashCode();
            if (iHashCode != 96583) {
                if (iHashCode != 98871) {
                    if (iHashCode == 3364807 && checkoutProduct.equals("mweb")) {
                        return "mweb";
                    }
                } else if (checkoutProduct.equals("cui")) {
                    if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getCustomUISDKVersion())) {
                        str = " | " + MerchantBL.getMerchantInstance().getCustomUISDKVersion();
                    }
                    return "cui" + str;
                }
            } else if (checkoutProduct.equals("aio")) {
                if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getAioSDKVersion())) {
                    str = " | " + MerchantBL.getMerchantInstance().getAioSDKVersion();
                }
                return "aio" + str;
            }
        }
        return MerchantBL.getMerchantInstance().ismWebAppInvoke() ? "mweb" : "";
    }

    @JvmStatic
    public static final String getCardAndBankDetails(PaymentInstrument paymentInstrument, String paymentType) {
        if (paymentInstrument == null) {
            return "";
        }
        if (paymentType == null || paymentType.length() == 0 || !StringsKt.equals(paymentType, BaseViewModel.PaymentType.CARD, true)) {
            String gaPaymentMethod = paymentInstrument.getGaPaymentMethod();
            if ((Intrinsics.areEqual(gaPaymentMethod, "Credit Card") || Intrinsics.areEqual(gaPaymentMethod, "Debit Card")) && paymentInstrument.getBankCode() != null && paymentInstrument.getCardType() != null) {
                return paymentInstrument.getBankCode() + " | " + paymentInstrument.getCardType();
            }
        } else if (paymentInstrument.getBankCode() != null && paymentInstrument.getCardType() != null) {
            return paymentInstrument.getBankCode() + " | " + paymentInstrument.getCardType();
        }
        String bankCode = paymentInstrument.getBankCode();
        if (bankCode == null || bankCode.length() == 0) {
            return "";
        }
        String bankCode2 = paymentInstrument.getBankCode();
        Intrinsics.checkNotNullExpressionValue(bankCode2, "getBankCode(...)");
        return bankCode2;
    }

    @JvmStatic
    public static final String getCardCount() {
        if (Intrinsics.areEqual(PaymentCalcUtils.getFlowTypeWallet(), "ADDANDPAY")) {
            int iCountSavedCardInstruments = CardEmiUtils.countSavedCardInstruments("ADD_MONEY", "Credit Card");
            int iCountSavedCardInstruments2 = CardEmiUtils.countSavedCardInstruments("ADD_MONEY", "Debit Card");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iCountSavedCardInstruments);
            sb2.append(iCountSavedCardInstruments2);
            return sb2.toString();
        }
        int iCountSavedCardInstruments3 = CardEmiUtils.countSavedCardInstruments("MERCHANT", "Credit Card");
        int iCountSavedCardInstruments4 = CardEmiUtils.countSavedCardInstruments("MERCHANT", "Debit Card");
        StringBuilder sb3 = new StringBuilder();
        sb3.append(iCountSavedCardInstruments3);
        sb3.append(iCountSavedCardInstruments4);
        return sb3.toString();
    }

    @JvmStatic
    public static final String getPPIOwnerShipOrder() {
        if (Intrinsics.areEqual(PaymentCalcUtils.getFlowTypeWallet(), "ADDANDPAY")) {
            return (PaymentModeUtils.isPaytmPostpaidActive("ADD_MONEY") ? "1" : "0") + (PaymentModeUtils.isWalletPresent() ? "1" : "0") + (PaymentModeUtils.isPPBLActiveAsPayMode() ? "1" : "0");
        }
        return (PaymentModeUtils.isPaytmPostpaidActive("MERCHANT") ? "1" : "0") + (PaymentModeUtils.isWalletPresent() ? "1" : "0") + (PaymentModeUtils.isPPBLActiveAsPayMode() ? "1" : "0");
    }

    @JvmStatic
    public static final String getScreenType() {
        return MerchantBL.getMerchantInstance().isTransparentAppInvoke() ? "BottomSheet" : SDKConstants.FULLSCREEN;
    }

    @JvmStatic
    public static final void sendAppInvokeUILoggerEvent(Context context) {
        HashMap map = new HashMap();
        map.put(SDKConstants.EVENTTYPE_VALUE, getAppInvokeLocation());
        map.put(SDKConstants.EVENTTYPE_VALUE1, PaytmSDK.getAppVersion());
        map.put(SDKConstants.EVENTTYPE_VALUE2, getScreenType());
        map.put(SDKConstants.EVENTTYPE_VALUE3, getPPIOwnerShipOrder());
        map.put(SDKConstants.EVENTTYPE_VALUE4, UpiUtils.getUpiInstrumentCount());
        map.put(SDKConstants.EVENTTYPE_VALUE5, getCardCount());
        if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getAppInvokeUrl())) {
            map.put("url", MerchantBL.getMerchantInstance().getAppInvokeUrl());
        }
        sendUILoggerEvent(context, map, SDKConstants.APP_INVOKE_UI_LOGGER_EVENT);
    }

    @JvmStatic
    public static final void sendCancelPaymentUILoggerEvent(Context context) {
        HashMap map = new HashMap();
        map.put(SDKConstants.EVENTTYPE_VALUE, convertEventValueToString(ConvenienceFeeController.INSTANCE.getInstance().isConvenienceFeeEnabled()));
        map.put(SDKConstants.EVENTTYPE_VALUE1, PaytmSDK.getAppVersion());
        map.put(SDKConstants.EVENTTYPE_VALUE2, getScreenType());
        map.put(SDKConstants.EVENTTYPE_VALUE3, Long.valueOf((System.currentTimeMillis() - DirectPaymentBL.getInstance().getTimeOfEnteringPGPage()) / ((long) 1000)));
        sendUILoggerEvent(context, map, "cancel_payment");
    }

    @JvmStatic
    public static final void sendDeviceBindingUILoggerEvent(Context context, Integer bindingStatus, String paymentMethod) {
        HashMap map = new HashMap();
        if (bindingStatus != null) {
            map.put(SDKConstants.EVENTTYPE_VALUE, bindingStatus);
        }
        map.put(SDKConstants.EVENTTYPE_VALUE1, PaytmSDK.getAppVersion());
        if (paymentMethod != null) {
            map.put(SDKConstants.EVENTTYPE_VALUE2, paymentMethod);
        }
        sendUILoggerEvent(context, map, SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT);
    }

    @JvmStatic
    public static final void sendPayClickedUILoggerEvent(Context context, PaymentInstrument paymentInstrument, String paymentType) {
        HashMap map = new HashMap();
        map.put(SDKConstants.EVENTTYPE_VALUE, getCardAndBankDetails(paymentInstrument, paymentType));
        map.put(SDKConstants.EVENTTYPE_VALUE1, PaytmSDK.getAppVersion());
        map.put(SDKConstants.EVENTTYPE_VALUE2, getScreenType());
        if (paymentType != null && paymentInstrument != null && StringsKt.equals(paymentType, BaseViewModel.PaymentType.CARD, true)) {
            map.put(SDKConstants.EVENTTYPE_VALUE3, paymentInstrument.getGaPaymentMethod());
        } else if (paymentInstrument == null || paymentInstrument.getGaPaymentMethod() == null) {
            if (paymentType == null) {
                paymentType = "";
            }
            map.put(SDKConstants.EVENTTYPE_VALUE3, paymentType);
        } else {
            if (paymentType == null) {
                paymentType = paymentInstrument.getGaPaymentMethod();
            }
            map.put(SDKConstants.EVENTTYPE_VALUE3, paymentType);
        }
        if (paymentInstrument != null) {
            map.put(SDKConstants.EVENTTYPE_VALUE4, paymentInstrument.getGaPaymentMode());
        }
        map.put(SDKConstants.EVENTTYPE_VALUE5, PaymentCalcUtils.getFlowTypeWallet());
        sendUILoggerEvent(context, map, "pay_clicked");
    }

    @JvmStatic
    public static final void sendPayCompleteUILoggerEvent(Context context, String transactionStatus, PaymentInstrument paymentInstrument, String paymentType, String respCode) {
        HashMap map = new HashMap();
        map.put(SDKConstants.EVENTTYPE_VALUE, getCardAndBankDetails(paymentInstrument, paymentType));
        map.put(SDKConstants.EVENTTYPE_VALUE1, PaytmSDK.getAppVersion());
        if (TextUtils.isEmpty(respCode)) {
            respCode = "";
        } else {
            Intrinsics.checkNotNull(respCode);
        }
        map.put(SDKConstants.EVENTTYPE_VALUE2, respCode);
        if (paymentType != null && paymentInstrument != null && StringsKt.equals(paymentType, BaseViewModel.PaymentType.CARD, true)) {
            map.put(SDKConstants.EVENTTYPE_VALUE3, paymentInstrument.getGaPaymentMethod());
        } else if (paymentInstrument == null || paymentInstrument.getGaPaymentMethod() == null) {
            if (paymentType == null) {
                paymentType = "";
            }
            map.put(SDKConstants.EVENTTYPE_VALUE3, paymentType);
        } else {
            if (paymentType == null) {
                paymentType = paymentInstrument.getGaPaymentMethod();
            }
            map.put(SDKConstants.EVENTTYPE_VALUE3, paymentType);
        }
        if (transactionStatus != null) {
            map.put(SDKConstants.EVENTTYPE_VALUE4, transactionStatus);
        }
        map.put(SDKConstants.EVENTTYPE_VALUE5, PaymentCalcUtils.getFlowTypeWallet());
        sendUILoggerEvent(context, map, "pay_complete");
    }

    @JvmStatic
    public static final void sendUILoggerEvent(Context context, Map<String, ? extends Object> additionalParam, String eventType) {
        Intrinsics.checkNotNullParameter(additionalParam, "additionalParam");
        if (!MerchantBL.getMerchantInstance().isOffus() || context == null) {
            return;
        }
        UiLoggerEvent uiLoggerEvent = UiLoggerEvent.INSTANCE;
        uiLoggerEvent.initializeLogger(context, MerchantBL.getMerchantInstance().getOrderId(), MerchantBL.getMerchantInstance().getMid());
        uiLoggerEvent.sendUILoggerEvent(additionalParam, eventType);
    }
}
