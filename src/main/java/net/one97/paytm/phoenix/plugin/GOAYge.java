package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GOAYge extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public GOAYge() {
        super("showPaymentModes");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:208:0x0430  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        JSONObject jSONObject;
        boolean z10;
        String strOptString;
        boolean z11;
        String strOptString2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (Intrinsics.areEqual(event.getMsgType(), "unsubscribe")) {
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            phoenixCommonUtils.pv6OM(PhoenixCommonUtils.LNd998w.verify);
            phoenixCommonUtils.sgCXktTD(PhoenixCommonUtils.AAnYcst.showPromoList);
            phoenixCommonUtils.u4hrVG5i("");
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
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixShowPaymentModesProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixShowPaymentModesProvider phoenixShowPaymentModesProvider = (PhoenixShowPaymentModesProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixShowPaymentModesProvider == null) {
            sendError(event, aAnYcst, "No implementation for 'DeferredCheckoutProvider'");
            return false;
        }
        JSONObject params = event.getParams();
        String str = (params == null || (strOptString2 = params.optString("step")) == null) ? "" : strOptString2;
        if (str.equals(AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET)) {
            phoenixShowPaymentModesProvider.resetStep(containerActivity);
            return false;
        }
        PhoenixCommonUtils phoenixCommonUtils2 = PhoenixCommonUtils.eszJ2B0a;
        if (!str.equals(phoenixCommonUtils2.wtGiK9b().name()) && !str.equals(phoenixCommonUtils2.nyeBEo().name())) {
            if (!str.equals(phoenixCommonUtils2.wtGiK9b().name())) {
                phoenixCommonUtils2.u4hrVG5i(phoenixCommonUtils2.wtGiK9b().name());
            }
            if (!str.equals(phoenixCommonUtils2.nyeBEo().name())) {
                phoenixCommonUtils2.u4hrVG5i(phoenixCommonUtils2.nyeBEo().name());
            }
            if (!Intrinsics.areEqual(str, phoenixCommonUtils2.mK94T())) {
                sendResultforActiveSubscribedBridges(event, errorObject("We were not expecting this step; Please restart the flow", ""));
            }
            return false;
        }
        switch (str) {
            case "showPromoList":
                Object objOptString = params != null ? params.optString("amount") : null;
                Object objOptString2 = params != null ? params.optString(p497q7.SFMiYa.INTENT_OFFER_LIST) : null;
                Object objOptString3 = params != null ? params.optString(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID) : null;
                Object obj = objOptString;
                if (yxejkub(objOptString, "Not a valid value for parameter :amount", str, containerActivity, event) || yxejkub(objOptString2, "Not a valid value for parameter :offers", str, containerActivity, event)) {
                    return false;
                }
                Object obj2 = objOptString3;
                if (yxejkub(obj2, "Not a valid value for parameter :verticalId", str, containerActivity, event)) {
                    return false;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("amount", obj);
                jSONObject2.put(p497q7.SFMiYa.INTENT_OFFER_LIST, objOptString2);
                jSONObject2.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, obj2);
                phoenixShowPaymentModesProvider.showPromoList(jSONObject2, containerActivity);
                return true;
            case "verify":
                String strOptString3 = params != null ? params.optString(SDKConstants.KEY_MERCHANT_ID) : null;
                Double dValueOf = params != null ? Double.valueOf(params.optDouble("amount")) : null;
                Boolean boolValueOf = params != null ? Boolean.valueOf(params.optBoolean("isBin8Required")) : null;
                JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("paytmentInstruments") : null;
                String str2 = (params == null || (strOptString = params.optString("paymentFor")) == null) ? "" : strOptString;
                Double d10 = dValueOf;
                JSONObject jSONObject3 = jSONObjectOptJSONObject;
                if (!yxejkub(strOptString3, "Not a valid value for parameter :merchantId", str, containerActivity, event)) {
                    String str3 = str2;
                    String str4 = strOptString3;
                    if (!yxejkub(d10, "Not a valid value for parameter :amount", str, containerActivity, event)) {
                        if (!yxejkub(jSONObject3, "Not a valid value for parameter :paytmentInstruments", str, containerActivity, event)) {
                            JSONObject jSONObject4 = new JSONObject();
                            if (params != null) {
                                jSONObject = jSONObject3;
                                z10 = true;
                                if (params.has("paytmCashBack")) {
                                    jSONObject4.put("paytmCashBack", params.get("paytmCashBack"));
                                }
                            } else {
                                jSONObject = jSONObject3;
                                z10 = true;
                            }
                            if (params != null && params.has("paytmDiscount") == z10) {
                                jSONObject4.put("paytmDiscount", params.get("paytmDiscount"));
                            }
                            jSONObject4.put("mid", str4);
                            jSONObject4.put("offerText", params != null ? params.optString("offerText") : null);
                            jSONObject4.put("is8DigitBin", boolValueOf);
                            jSONObject4.put("promoCode", params != null ? params.optString("promocode") : null);
                            FragmentManager supportFragmentManager = containerActivity.getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            boolean z12 = z10;
                            phoenixShowPaymentModesProvider.openPromoPayOptionsBottomSheet(str3, str4, containerActivity, supportFragmentManager, d10, jSONObject, jSONObject4);
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("step", "verify");
                            jSONObject5.put("isSuccess", z12);
                            sendResultforActiveSubscribedBridges(event, jSONObject5);
                            return z12;
                        }
                    }
                }
                return false;
            case "clearPromo":
                Object objValueOf = params != null ? Boolean.valueOf(params.optBoolean("promocode_cleared", true)) : null;
                String strOptString4 = params != null ? params.optString("promocode") : null;
                Object obj3 = objValueOf;
                if (!yxejkub(objValueOf, "Not a valid value for parameter :promocode_cleared", str, containerActivity, event)) {
                    String str5 = strOptString4;
                    if (!yxejkub(str5, "Not a valid value for parameter :promocode", str, containerActivity, event)) {
                        JSONObject jSONObjectOptJSONObject2 = params != null ? params.optJSONObject(AddMoneyConstants.THIRD_PARTY_ERROR) : null;
                        if (str5 == null) {
                            return true;
                        }
                        phoenixShowPaymentModesProvider.clearPromoCode(str5, Intrinsics.areEqual(obj3, Boolean.TRUE), jSONObjectOptJSONObject2);
                        return true;
                    }
                }
                return false;
            case "secondVerify":
                Object objOptString4 = params != null ? params.optString(SDKConstants.KEY_MERCHANT_ID) : null;
                Object objValueOf2 = params != null ? Double.valueOf(params.optDouble("amount")) : null;
                JSONObject jSONObjectOptJSONObject3 = params != null ? params.optJSONObject("paytmentInstruments") : null;
                Boolean boolValueOf2 = params != null ? Boolean.valueOf(params.optBoolean("isBin8Required")) : null;
                String strOptString5 = params != null ? params.optString(AddMoneyConstants.THIRD_PARTY_ERROR) : null;
                String strOptString6 = params != null ? params.optString("errorIdentifier") : null;
                JSONObject jSONObjectOptJSONObject4 = params != null ? params.optJSONObject("verifyResponse") : null;
                boolean zOptBoolean = params != null ? params.optBoolean("shouldExcludeClearPromoStep", true) : true;
                if (strOptString5 == null || StringsKt.isBlank(strOptString5)) {
                    Object obj4 = objOptString4;
                    if (!yxejkub(objOptString4, "Not a valid value for parameter :merchantId", str, containerActivity, event) && !yxejkub(objValueOf2, "Not a valid value for parameter :amount", str, containerActivity, event)) {
                        JSONObject jSONObject6 = jSONObjectOptJSONObject3;
                        if (!yxejkub(jSONObject6, "Not a valid value for parameter :paytmentInstruments", str, containerActivity, event)) {
                            JSONObject jSONObject7 = new JSONObject();
                            if (params != null) {
                                z11 = true;
                                if (params.has("paytmCashBack")) {
                                    jSONObject7.put("paytmCashBack", params.get("paytmCashBack"));
                                }
                            } else {
                                z11 = true;
                            }
                            if (params != null && params.has("paytmDiscount") == z11) {
                                jSONObject7.put("paytmDiscount", params.get("paytmDiscount"));
                            }
                            jSONObject7.put("mid", obj4);
                            jSONObject7.put("offerText", params != null ? params.optString("offerText") : null);
                            jSONObject7.put("is8DigitBin", boolValueOf2);
                            phoenixShowPaymentModesProvider.secondVerifySuccess(jSONObject6, jSONObject7, jSONObjectOptJSONObject4, zOptBoolean);
                        }
                    }
                    return false;
                }
                phoenixShowPaymentModesProvider.secondVerifyError(strOptString5, strOptString6);
            case "promoListVerifyCompleted":
                String strOptString7 = params != null ? params.optString(SDKConstants.KEY_MERCHANT_ID) : null;
                JSONObject jSONObjectOptJSONObject5 = params != null ? params.optJSONObject("paymentInstruments") : null;
                Object objValueOf3 = params != null ? Double.valueOf(params.optDouble("paytm_cashback")) : null;
                Object objValueOf4 = params != null ? Double.valueOf(params.optDouble("paytm_discount")) : null;
                Object objValueOf5 = params != null ? Boolean.valueOf(params.optBoolean("is8DigitBin")) : null;
                Object objValueOf6 = params != null ? Boolean.valueOf(params.optBoolean("isOfferApplied")) : null;
                JSONObject jSONObjectOptJSONObject6 = params != null ? params.optJSONObject(AddMoneyConstants.THIRD_PARTY_ERROR) : null;
                if (!yxejkub(objValueOf3, "Not a valid value for parameter :paytm_cashback", str, containerActivity, event)) {
                    Object obj5 = objValueOf3;
                    Object obj6 = objValueOf4;
                    if (!yxejkub(obj6, "Not a valid value for parameter :paytm_discount", str, containerActivity, event)) {
                        Object obj7 = objValueOf5;
                        if (!yxejkub(obj7, "Not a valid value for parameter :is8DigitBin", str, containerActivity, event)) {
                            Object obj8 = objValueOf6;
                            if (!yxejkub(obj8, "Not a valid value for parameter :isBankPromo", str, containerActivity, event)) {
                                JSONObject jSONObject8 = new JSONObject();
                                jSONObject8.put(SDKConstants.KEY_MERCHANT_ID, strOptString7);
                                jSONObject8.put("paymentInstruments", jSONObjectOptJSONObject5);
                                jSONObject8.put("paytm_cashback", obj5);
                                jSONObject8.put("paytm_discount", obj6);
                                jSONObject8.put("is8DigitBin", obj7);
                                jSONObject8.put("isOfferApplied", obj8);
                                phoenixShowPaymentModesProvider.promoListVerifyCompleted(jSONObject8, jSONObjectOptJSONObject6);
                            }
                        }
                    }
                }
                return false;
            default:
                if (str.equals("verify")) {
                    String strOptString8 = params != null ? params.optString(SDKConstants.KEY_MERCHANT_ID) : null;
                    Double dValueOf2 = params != null ? Double.valueOf(params.optDouble("amount")) : null;
                    Boolean boolValueOf3 = params != null ? Boolean.valueOf(params.optBoolean("isBin8Required")) : null;
                    JSONObject jSONObjectOptJSONObject7 = params != null ? params.optJSONObject("paytmentInstruments") : null;
                    String str6 = (params == null || (strOptString = params.optString("paymentFor")) == null) ? "" : strOptString;
                    Double d11 = dValueOf2;
                    JSONObject jSONObject9 = jSONObjectOptJSONObject7;
                    if (!yxejkub(strOptString8, "Not a valid value for parameter :merchantId", str, containerActivity, event)) {
                        String str7 = str6;
                        String str8 = strOptString8;
                        if (!yxejkub(d11, "Not a valid value for parameter :amount", str, containerActivity, event)) {
                            if (!yxejkub(jSONObject9, "Not a valid value for parameter :paytmentInstruments", str, containerActivity, event)) {
                                JSONObject jSONObject10 = new JSONObject();
                                if (params != null) {
                                    jSONObject = jSONObject9;
                                    z10 = true;
                                    if (params.has("paytmCashBack")) {
                                        jSONObject10.put("paytmCashBack", params.get("paytmCashBack"));
                                    }
                                } else {
                                    jSONObject = jSONObject9;
                                    z10 = true;
                                }
                                if (params != null && params.has("paytmDiscount") == z10) {
                                    jSONObject10.put("paytmDiscount", params.get("paytmDiscount"));
                                }
                                jSONObject10.put("mid", str8);
                                jSONObject10.put("offerText", params != null ? params.optString("offerText") : null);
                                jSONObject10.put("is8DigitBin", boolValueOf3);
                                jSONObject10.put("promoCode", params != null ? params.optString("promocode") : null);
                                FragmentManager supportFragmentManager2 = containerActivity.getSupportFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                                boolean z13 = z10;
                                phoenixShowPaymentModesProvider.openPromoPayOptionsBottomSheet(str7, str8, containerActivity, supportFragmentManager2, d11, jSONObject, jSONObject10);
                                JSONObject jSONObject11 = new JSONObject();
                                jSONObject11.put("step", "verify");
                                jSONObject11.put("isSuccess", z13);
                                sendResultforActiveSubscribedBridges(event, jSONObject11);
                                return z13;
                            }
                        }
                    }
                    return false;
                }
                return true;
        }
    }

    public final boolean yxejkub(Object obj, String str, String str2, Activity activity, H5Event h5Event) {
        if (obj != null && ((!(obj instanceof String) || !((String) obj).equals("")) && (!(obj instanceof Double) || !Double.isNaN(((Number) obj).doubleValue())))) {
            return false;
        }
        sendResultforActiveSubscribedBridges(h5Event, errorObject(str, str2));
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        PhoenixManager.unRegisterAlwaysActiveReceiver("showPaymentModes", activity);
        PhoenixCommonUtils.eszJ2B0a.pv6OM(PhoenixCommonUtils.LNd998w.verify);
        return true;
    }
}
