package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.content.Context;
import android.content.Intent;
import java.util.HashMap;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.shopping.CJRParcelTrackingInfo;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5SDKLaucher;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class CheckoutHelper {
    private static String TAG_LOG = "CheckoutHelper";

    private CheckoutHelper() {
    }

    private static void appendOrderPayload(CJRRechargePayment cJRRechargePayment, HashMap<String, Object> map) {
        if (map.containsKey("delayedOrderPayload")) {
            cJRRechargePayment.setDelayedOrderPayload(String.valueOf(map.get("delayedOrderPayload")));
        }
    }

    private static Intent getIntentForCheckout(Context context, CJRRechargePayment cJRRechargePayment, CJRParcelTrackingInfo cJRParcelTrackingInfo, String str) {
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        CJRAppUtility.initPostVerifyNativePGFlow(cJRRechargePayment, intent);
        intent.putExtra("Recharge_Payment_info", cJRRechargePayment);
        intent.putExtra("From", "Shopping_cart");
        if (cJRParcelTrackingInfo != null) {
            intent.putExtra("tracking_info", cJRParcelTrackingInfo);
        }
        if (str != null) {
            intent.putExtra("key_source", str);
        }
        return intent;
    }

    private static String getOfferApplyUrl(HashMap<String, Object> map) {
        return getStringFromMap(map, "offerApplyUrl");
    }

    private static String getPaymentInstruments(HashMap<String, Object> map) {
        return getStringFromMap(map, "paymentInstruments");
    }

    private static String getStringFromMap(HashMap<String, Object> map, String str) {
        return map != null ? String.valueOf(map.get(str)) : "";
    }

    private static String getTotalCashBack(HashMap<String, Object> map) {
        return getStringFromMap(map, "paytm_cashback");
    }

    private static String isBankOffer(HashMap<String, Object> map) {
        return getStringFromMap(map, "is_payment_intent_required");
    }

    private static boolean isMGV(HashMap<String, Object> map) {
        if (map.containsKey("isMGV")) {
            return Boolean.parseBoolean(String.valueOf(map.get("isMGV")));
        }
        return false;
    }

    private static void launchRechargePaymentActivity(Context context, CJRRechargePayment cJRRechargePayment, CJRParcelTrackingInfo cJRParcelTrackingInfo, boolean z10, boolean z11, String str, String str2, String str3, String str4, NativeCallback nativeCallback) {
        boolean paymentInstruments;
        Intent intentForCheckout = getIntentForCheckout(context, cJRRechargePayment, cJRParcelTrackingInfo, null);
        boolean booleanExtra = intentForCheckout.getBooleanExtra("nativeSdkEnabled", false);
        intentForCheckout.putExtra("Cashback", getTotalCashBack(str4));
        intentForCheckout.putExtra("isMGV", z10);
        intentForCheckout.putExtra(CJRConstants.IS_PAYTMSTORE, z11);
        if (booleanExtra) {
            paymentInstruments = JarvisHelper.setPaymentInstruments(str, nativeCallback);
            intentForCheckout.putExtra(CJRConstants.KEY_REQUEST_CODE, CJRConstants.REQUEST_CODE_OPEN_NATIVE_PG);
        } else {
            paymentInstruments = true;
        }
        if (paymentInstruments) {
            MallController.startCartCheckoutProcess(context, intentForCheckout, cJRRechargePayment, cJRParcelTrackingInfo, str2, str3, nativeCallback);
        }
    }

    public static void sendToPGPage(Context context, HashMap<String, Object> map, NativeCallback nativeCallback) {
        if (map != null && map.containsKey("placeOrderResponse") && map.containsKey("parcelTrackingInfo")) {
            CJRRechargePayment cJRRechargePayment = new CJRRechargePayment();
            cJRRechargePayment.parseJSONObject(String.valueOf(map.get("placeOrderResponse")));
            appendOrderPayload(cJRRechargePayment, map);
            launchRechargePaymentActivity(context, cJRRechargePayment, (CJRParcelTrackingInfo) WeexSerializer.convertToPojo(String.valueOf(map.get("parcelTrackingInfo")), CJRParcelTrackingInfo.class), isMGV(map), isPaytmStore(map), getPaymentInstruments(map), isBankOffer(map), getOfferApplyUrl(map), getTotalCashBack(map), nativeCallback);
        }
    }

    private static double getTotalCashBack(String str) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e10) {
            e10.getMessage();
            return 0.0d;
        }
    }

    private static boolean isPaytmStore(HashMap<String, Object> map) {
        boolean z10 = false;
        try {
            JSONObject jSONObject = new JSONObject(map.get("orderSummary").toString());
            if (map.get("orderSummary") != null) {
                if (Boolean.parseBoolean(jSONObject.optString("flag")) && jSONObject.optString(CJRConstants.KEY_DOMAIN).contains(lqJkkIVotwJU.wFHQaVPLXNe)) {
                    z10 = true;
                }
                if (z10) {
                    H5SDKLaucher.PaytmStoreURL(jSONObject.optString(CJRConstants.KEY_DOMAIN));
                }
            }
        } catch (Exception unused) {
        }
        return z10;
    }
}
