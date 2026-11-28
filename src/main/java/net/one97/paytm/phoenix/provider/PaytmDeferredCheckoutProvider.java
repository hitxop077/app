package net.one97.paytm.phoenix.provider;

import android.content.Context;
import android.content.Intent;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.DeferredCheckoutPaymentActivity;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.CreateOrderResponse;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000eH\u0016J\u001a\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00010\tJ2\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J$\u0010\u001f\u001a\u00020\u00052\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J&\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00112\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0#H\u0002¨\u0006$"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PaytmDeferredCheckoutProvider;", "Lnet/one97/paytm/phoenix/provider/PhoenixDeferredCheckoutProvider;", "<init>", "()V", "deferredCheckoutVerifyStep", "", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "activity", "Landroid/content/Context;", "additionParamsMap", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "deferredCheckoutCheckoutStep", "obj", "Lorg/json/JSONObject;", "resetStep", "deferredCheckoutUpdateConvenienceFee", ScanNPayPaymentsConstants.BODY, "initiatePGFlowCheckout", "jsonObj", "deferredCheckoutCheckoutError", "title", "message", "code", "", "context", "isShouldClosePG", "", "addVerticalAdditionalInfoInIntent", "additionalParamsMap", "verticalAdditionalInfoJson", "supportedVerticalAdditionalInfo", "", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmDeferredCheckoutProvider implements PhoenixDeferredCheckoutProvider {
    public static final int $stable = 0;

    private final void addVerticalAdditionalInfoInIntent(HashMap<String, Object> additionalParamsMap, Intent intent) {
        JSONObject jSONObject;
        Object obj = additionalParamsMap.get("verticalAdditionalInfo");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        try {
            jSONObject = new JSONObject((String) obj);
        } catch (Exception unused) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            addVerticalAdditionalInfoInIntent(intent, jSONObject, CollectionsKt.toList(CollectionsKt.mutableListOf(CJRWalletConstants.IS_BANK_OFFER_NEW, "promo_context")));
            intent.putExtra("phoenixVerticalAdditionalInfo", jSONObject.toString());
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDeferredCheckoutProvider
    public void deferredCheckoutCheckoutError(String title, String message, int code, Context context, boolean isShouldClosePG) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
        apiResponseError.setStatusCode(code);
        apiResponseError.setShouldClosePG(isShouldClosePG);
        apiResponseError.setErrorTitle(title);
        apiResponseError.setErrorMsg(message);
        net.one97.paytm.phoenix.util.JQAVH.MY3jR mY3jREszJ2B0a = net.one97.paytm.phoenix.util.JQAVH.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.onCheckoutError(apiResponseError);
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDeferredCheckoutProvider
    public void deferredCheckoutCheckoutStep(JSONObject obj, Context activity) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        initiatePGFlowCheckout(obj, activity);
        YcaGN.eszJ2B0a.eszJ2B0a("DefferedCheckout:", "deferredCheckout_checkoutStep");
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDeferredCheckoutProvider
    public void deferredCheckoutUpdateConvenienceFee(JSONObject body) {
        Intrinsics.checkNotNullParameter(body, "body");
        net.one97.paytm.phoenix.util.JQAVH.MY3jR mY3jREszJ2B0a = net.one97.paytm.phoenix.util.JQAVH.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.zDWsfFRp(body);
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDeferredCheckoutProvider
    public void deferredCheckoutVerifyStep(Intent intent, Context activity, HashMap<String, Object> additionParamsMap) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(additionParamsMap, "additionParamsMap");
        String stringExtra = intent.getStringExtra("payment_instruments");
        boolean booleanExtra = intent.getBooleanExtra("calculateAmountFromPayload", true);
        String stringExtra2 = intent.getStringExtra("promocodeInfo");
        PaytmSDK.parseAndSetInstruments(stringExtra);
        if (activity != null) {
            intent.setClass(activity, DeferredCheckoutPaymentActivity.class);
        }
        JSONObject jSONObject = new JSONObject(intent.getStringExtra("Recharge_Payment_info"));
        CJRRechargePayment cJRRechargePayment = new CJRRechargePayment();
        cJRRechargePayment.parseJSONObject(jSONObject.toString());
        String string = (cJRRechargePayment.getmPGParams() == null || !cJRRechargePayment.getmPGParams().containsKey("price")) ? cJRRechargePayment.getTxnAmount().toString() : String.valueOf(cJRRechargePayment.getmPGParams().get("price"));
        if (!booleanExtra && stringExtra2 != null) {
            string = new JSONObject(stringExtra2).optString("baseAmount", string);
        } else if (additionParamsMap.containsKey("amount") && additionParamsMap.get("amount") != null) {
            string = String.valueOf(additionParamsMap.get("amount"));
        }
        String mid = cJRRechargePayment.getMID() != null ? cJRRechargePayment.getMID() : "";
        intent.putExtra("price", string);
        intent.putExtra("mid", mid);
        intent.putExtra("nativeSdkEnabled", true);
        intent.putExtra("isDeferredCheckoutEnable", true);
        intent.putExtra("Recharge_Payment_info", cJRRechargePayment);
        if (additionParamsMap.containsKey("vertical_name") && (additionParamsMap.get("vertical_name") instanceof String)) {
            Object obj = additionParamsMap.get("vertical_name");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            intent.putExtra("vertical_name", (String) obj);
        }
        if (additionParamsMap.containsKey("verticalAdditionalInfo") && (additionParamsMap.get("verticalAdditionalInfo") instanceof String)) {
            Object obj2 = additionParamsMap.get("verticalAdditionalInfo");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            intent.putExtra("verticalAdditionalInfo", (String) obj2);
        }
        if (additionParamsMap.get("verticalUIDetails") != null) {
            intent.putExtra("verticalUIDetails", String.valueOf(additionParamsMap.get("verticalUIDetails")));
        }
        addVerticalAdditionalInfoInIntent(additionParamsMap, intent);
        if (activity != null) {
            activity.startActivity(intent);
        }
    }

    public final void initiatePGFlowCheckout(JSONObject jsonObj, Context activity) {
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        PaytmSDKRequestClient.CheckoutResponseData checkoutResponseData = new PaytmSDKRequestClient.CheckoutResponseData();
        checkoutResponseData.setCreateOrderResponse(new CreateOrderResponse(jsonObj));
        net.one97.paytm.phoenix.util.JQAVH.MY3jR mY3jREszJ2B0a = net.one97.paytm.phoenix.util.JQAVH.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.eszJ2B0a(checkoutResponseData);
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDeferredCheckoutProvider
    public void resetStep() {
        net.one97.paytm.phoenix.util.JQAVH.MY3jR mY3jREszJ2B0a = net.one97.paytm.phoenix.util.JQAVH.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.resetStep();
        }
    }

    private final void addVerticalAdditionalInfoInIntent(Intent intent, JSONObject verticalAdditionalInfoJson, List<String> supportedVerticalAdditionalInfo) {
        Map mapUTIfLNK0 = PaytmPhoenixCommonUtil.eszJ2B0a.uTIfLNK0(verticalAdditionalInfoJson);
        if (mapUTIfLNK0.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapUTIfLNK0.entrySet()) {
            if (supportedVerticalAdditionalInfo.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (mapUTIfLNK0.isEmpty()) {
            return;
        }
        PaytmPhoenixCommonUtil.eszJ2B0a.eszJ2B0a(intent, linkedHashMap);
    }
}
