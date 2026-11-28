package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixDeferredCheckoutProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XVd5q extends net.one97.paytm.phoenix.core.AAnYcst {
    public final boolean njNibPNp;

    public XVd5q() {
        super("paytmDeferredCheckout");
        this.njNibPNp = true;
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (Intrinsics.areEqual(event.getMsgType(), "unsubscribe")) {
            PhoenixCommonUtils.eszJ2B0a.aB0u11(PhoenixCommonUtils.MY3jR.verify);
            return false;
        }
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (containerActivity = mY3jRQ1ORKN.getContainerActivity()) == null) {
            return false;
        }
        Fi.AAnYcst aAnYcst = Fi.AAnYcst.FORBIDDEN;
        if (checkIfAlreadySubscribed(event, "Bridge already subscribed. Please unSubscribe to use it again.", aAnYcst.ordinal())) {
            return false;
        }
        JSONObject params = event.getParams();
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixDeferredCheckoutProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixDeferredCheckoutProvider phoenixDeferredCheckoutProvider = (PhoenixDeferredCheckoutProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixDeferredCheckoutProvider == null) {
            sendError(event, aAnYcst, "No implementation for 'DeferredCheckoutProvider'");
            mTWLV(containerActivity);
            return false;
        }
        Intent intent = new Intent();
        Object objOpt = params != null ? params.opt("step") : null;
        if (!(objOpt instanceof String)) {
            sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter : step", ""));
            mTWLV(containerActivity);
            return false;
        }
        String str = (String) objOpt;
        if (str.equals(AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET)) {
            phoenixDeferredCheckoutProvider.resetStep();
            return false;
        }
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        if (!str.equals(phoenixCommonUtils.eTQUrp().name())) {
            sendResultforActiveSubscribedBridges(event, errorObject("We were not expecting this step; Please restart the flow", ""));
            mTWLV(containerActivity);
            return false;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1542917320) {
            if (iHashCode != -819951495) {
                if (iHashCode == 1536904518 && str.equals("checkout")) {
                    Object objOpt2 = params.opt(ScanNPayPaymentsConstants.BODY);
                    Object objOpt3 = params.opt("code");
                    if (!(objOpt3 instanceof Integer)) {
                        sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :code", "checkout"));
                        mTWLV(containerActivity);
                        return false;
                    }
                    if (Intrinsics.areEqual(objOpt3, (Object) 200)) {
                        if (objOpt2 instanceof JSONObject) {
                            phoenixDeferredCheckoutProvider.deferredCheckoutCheckoutStep((JSONObject) objOpt2, containerActivity);
                            yxejkub(event, containerActivity, true);
                            return true;
                        }
                        sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :body", "checkout"));
                        mTWLV(containerActivity);
                        return false;
                    }
                    String strOptString = params.optString("title");
                    String strOptString2 = params.optString("message");
                    boolean zOptBoolean = params.optBoolean("shouldClosePG", this.njNibPNp);
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() == 0) {
                        strOptString = params.optString("error_title");
                    }
                    Intrinsics.checkNotNull(strOptString2);
                    if (strOptString2.length() == 0) {
                        strOptString2 = params.optString(AddMoneyConstants.THIRD_PARTY_ERROR);
                    }
                    yxejkub(event, containerActivity, false);
                    Intrinsics.checkNotNull(strOptString);
                    Intrinsics.checkNotNull(strOptString2);
                    phoenixDeferredCheckoutProvider.deferredCheckoutCheckoutError(strOptString, strOptString2, ((Number) objOpt3).intValue(), containerActivity, zOptBoolean);
                    return false;
                }
            } else if (str.equals("verify")) {
                Object objOpt4 = params.opt("type");
                Object objOpt5 = params.opt("paymentInfo");
                Object objOpt6 = params.opt("fetchPayOption");
                boolean zOptBoolean2 = params.optBoolean("supportConvenienceFee");
                boolean zOptBoolean3 = params.optBoolean("calculateAmountFromPayload", true);
                Object objOpt7 = params.opt("promocodeInfo");
                String strOptString3 = params.optString("paymentFor");
                if (strOptString3 == null) {
                    strOptString3 = "";
                }
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("verticalAdditionalInfo");
                Double dValueOf = params.has("amount") ? Double.valueOf(params.optDouble("amount")) : null;
                String strOptString4 = params.optString("verticalUIDetails");
                String str2 = strOptString4 == null ? null : strOptString4;
                if (!(objOpt5 instanceof JSONObject)) {
                    sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :paymentInfo", "verify"));
                    mTWLV(containerActivity);
                    return false;
                }
                if (!(objOpt6 instanceof JSONObject)) {
                    sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :paymentInstruments", "verify"));
                    mTWLV(containerActivity);
                    return false;
                }
                if (zOptBoolean2) {
                    phoenixCommonUtils.aB0u11(PhoenixCommonUtils.MY3jR.updateConvenienceFee);
                }
                HashMap<String, Object> map = new HashMap<>();
                map.put("verticalAdditionalInfo", String.valueOf(jSONObjectOptJSONObject));
                map.put("vertical_name", strOptString3);
                map.put("verticalAdditionalInfo", String.valueOf(jSONObjectOptJSONObject));
                if (dValueOf != null) {
                    map.put("amount", Double.valueOf(dValueOf.doubleValue()));
                }
                if (str2 != null) {
                    map.put("verticalUIDetails", str2);
                }
                intent.putExtra("step", str);
                intent.putExtra("type", objOpt4.toString());
                intent.putExtra("Recharge_Payment_info", ((JSONObject) objOpt5).toString());
                intent.putExtra("payment_instruments", ((JSONObject) objOpt6).toString());
                intent.putExtra("supportConvenienceFee", params.optBoolean("supportConvenienceFee"));
                intent.putExtra(SDKConstants.IS_BANK_OFFER, params.optBoolean(SDKConstants.IS_BANK_OFFER));
                intent.putExtra("emiFlowSupported", phoenixCommonUtils.baBvqf());
                intent.putExtra("calculateAmountFromPayload", zOptBoolean3);
                intent.putExtra("promocodeInfo", objOpt7 != null ? objOpt7.toString() : null);
                phoenixDeferredCheckoutProvider.deferredCheckoutVerifyStep(intent, containerActivity, map);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("step", "verify");
                jSONObject.put("isSuccess", true);
                sendResultforActiveSubscribedBridges(event, jSONObject);
                return true;
            }
        } else if (str.equals("updateConvenienceFee")) {
            JSONObject jSONObject2 = params.getJSONObject(ScanNPayPaymentsConstants.BODY);
            Intrinsics.checkNotNull(jSONObject2);
            phoenixDeferredCheckoutProvider.deferredCheckoutUpdateConvenienceFee(jSONObject2);
            return true;
        }
        sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :step", ""));
        mTWLV(containerActivity);
        return 0;
    }

    public final void mTWLV(Context context) {
        PhoenixManager.unRegisterAlwaysActiveReceiver("paytmDeferredCheckout", context);
        PhoenixCommonUtils.eszJ2B0a.aB0u11(PhoenixCommonUtils.MY3jR.verify);
    }

    public final void yxejkub(H5Event h5Event, Activity activity, boolean z10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("step", "checkout");
        jSONObject.put("isSuccess", z10);
        sendResultforActiveSubscribedBridges(h5Event, jSONObject);
    }
}
