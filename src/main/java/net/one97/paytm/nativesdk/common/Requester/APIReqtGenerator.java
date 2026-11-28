package net.one97.paytm.nativesdk.common.Requester;

import Z1.RXa.UMYqOM;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.Item;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.ItemBreakUp;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.OfferDetails;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.OfferDetailsOuter;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.SubventionDetails;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.FetchCardDetailsRequest;
import net.one97.paytm.nativesdk.common.model.SuperCashOfferRequest;
import net.one97.paytm.nativesdk.common.model.applyOffer.Offer;
import net.one97.paytm.nativesdk.common.model.simplifiedUnified.SimplifiedUnifiedOffers;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.emiSubvention.models.PlanDetail;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.upipush.upiUtility.LastUpiTxnHelper;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.LNd998w;
import p497q7.SFMiYa;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class APIReqtGenerator {
    private static final String TAG = "APIReqtGenerator";

    public static JSONObject addAdvancePaytmEMIPlanID(String str) {
        JSONObject jSONObject = null;
        try {
            jSONObject = str == null ? new JSONObject() : new JSONObject(str);
            jSONObject.put("planId", DirectPaymentBL.getInstance().getPaytmEmiPlanId());
            jSONObject.put(SDKConstants.ADDITIONAL_INFO, SDKConstants.ORDER_ALREADY_CREATED_FOR_NOTICATION);
            return jSONObject;
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return jSONObject;
        }
    }

    private static JSONArray buildJsonArrayOfItems(List<Item> list, PlanDetail planDetail, double d10) throws JSONException {
        boolean z10 = (planDetail == null || planDetail.getItemBreakUp() == null || planDetail.getItemBreakUp().size() <= 0) ? false : true;
        String amount = MerchantBL.getMerchantInstance().getAmount();
        JSONArray jSONArray = new JSONArray();
        for (Item item : list) {
            ItemBreakUp itemBreakUp = new ItemBreakUp(item.getId());
            String offerId = (z10 && planDetail.getItemBreakUp().contains(itemBreakUp)) ? planDetail.getItemBreakUp().get(planDetail.getItemBreakUp().indexOf(itemBreakUp)).getOfferId() : null;
            OfferDetails offerDetails = new OfferDetails();
            if (!TextUtils.isEmpty(offerId)) {
                offerDetails.setOfferId(offerId);
            }
            OfferDetailsOuter offerDetailsOuter = new OfferDetailsOuter();
            offerDetailsOuter.setEmiOfferDetails(offerDetails);
            item.setOfferDetails(offerDetailsOuter);
            String price = item.getPrice();
            item.setPrice(EmiUtil.getItemAmountWithOffer(amount, item.getPrice(), d10));
            jSONArray.put(new JSONObject(new Gson().toJson(item)));
            item.setPrice(price);
            item.setOriginalPrice(Double.valueOf(AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount())));
        }
        return jSONArray;
    }

    public static Map<String, String> createHeaderForUpiViaCombination(Context context, String str, boolean z10) {
        HashMap map = new HashMap();
        map.put(AddMoneyConstants.USER_TOKEN, MerchantBL.getMerchantInstance().getSsoToken());
        map.put("request-token", str);
        map.put("flow", DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk() ? "NATIVE_DEFERRED" : "NATIVE_NON_DEFERRED");
        map.put("Content-Type", "application/json");
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("txnAmount", MerchantBL.getMerchantInstance().getAmount());
        map.put("entryPoint", context instanceof InstrumentActivity ? "CHECKOUT_PAGE" : "OR_OFFERS_PAGE");
        if (z10) {
            map.put("mandateType", PostPaymentConstants.MANDATE_TYPE_RM);
        } else if (MerchantBL.getMerchantInstance().isUpiLiteEligible()) {
            map.put("upilitesupported", "true");
            map.put("upiliteregistered", "true");
        }
        if (GTMLoader.getBoolean(SDKConstants.KEY_USE_LAST_USED_UPI_FILTER, true)) {
            map.put("lastpaymentdetails", new Gson().toJson(LastUpiTxnHelper.INSTANCE.getLastUpiForCombinationRequest()));
        }
        return map;
    }

    public static String createJSONForCancelOrderOffus(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject2.put(SDKConstants.VERSION, "v2");
            jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.TXN_TOKEN);
            jSONObject2.put("token", MerchantBL.getMerchantInstance().getToken());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(SDKConstants.MID, str);
            jSONObject3.put("orderId", str2);
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        return jSONObject.toString();
    }

    public static JSONObject createJSONForCoFTConsent(Context context, boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PayUtility.USER_CONSENT, z10 ? 1 : 0);
            jSONObject.put(PayUtility.CREATED_AT, System.currentTimeMillis() + "");
            jSONObject.put("locale", DeviceInfoUtils.getLocale());
            jSONObject.put(PayUtility.PLATFORM, SDKConstants.APP);
            jSONObject.put("os", SDKConstants.OS_TYPE);
            jSONObject.put("appVersion", PaytmSDK.getAppVersion());
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("deviceId", LNd998w.rrOpSI(context));
            jSONObject.put(PayUtility.DEVICE_NAME, Build.MANUFACTURER);
            return jSONObject;
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return jSONObject;
        }
    }

    public static String createJSONForFetchCoftTokenStatusDetail(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.put(SDKConstants.VERSION, "v1");
            jSONObject.put(SDKConstants.REQUEST_TIMESTAMP, System.currentTimeMillis() + "");
            jSONObject.put("channelId", "WAP");
            jSONObject.put(SDKConstants.TOKEN_TYPE, SDKConstants.SSO);
            jSONObject.put("token", MerchantBL.getMerchantInstance().getSsoToken());
            jSONObject2.put("orderId", str);
            Integer num = GTMLoader.getInt(SDKConstants.GTM_KEY_PG_SCS_IS_VAULT_SEPARATION_REQUIRED);
            if (num == null || 1 == num.intValue()) {
                jSONObject2.put(SDKConstants.KEY_VAULT_IDENTIFIER, "ALL");
            } else {
                jSONObject2.put(SDKConstants.KEY_VAULT_IDENTIFIER, str2);
            }
            jSONObject2.put(SDKConstants.MID, MerchantBL.getMerchantInstance().getMid());
            jSONObject3.put(SDKConstants.HEAD, jSONObject);
            jSONObject3.put(SDKConstants.BODY, jSONObject2);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        return jSONObject3.toString();
    }

    public static String createJSONForFetchPromo(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject necessaryHeadersParams = NetworkUrlUtils.getNecessaryHeadersParams();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(SDKConstants.CARD_NUMBER, str);
            jSONObject2.put("txnType", str2);
            jSONObject.put(SDKConstants.HEAD, necessaryHeadersParams);
            jSONObject.put(SDKConstants.BODY, jSONObject2);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        return jSONObject.toString();
    }

    public static String createJSONForFetchQRPaymentDetails(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.put(SDKConstants.VERSION, "v1");
            jSONObject.put(SDKConstants.REQUEST_TIMESTAMP, System.currentTimeMillis() + "");
            jSONObject.put("CHANNEL_ID", SDKConstants.APP);
            jSONObject.put(SDKConstants.TOKEN_TYPE, SDKConstants.SSO);
            jSONObject.put("token", MerchantBL.getMerchantInstance().getSsoToken());
            jSONObject2.put("qrCodeId", str);
            jSONObject2.put(SDKConstants.MLV_SUPPORTED, true);
            jSONObject3.put(SDKConstants.HEAD, jSONObject);
            jSONObject3.put(SDKConstants.BODY, jSONObject2);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        return jSONObject3.toString();
    }

    public static String createJSONForGenerateTxnToken(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("timestamp", System.currentTimeMillis());
            jSONObject2.put(SDKConstants.CLIENT_ID, "");
            jSONObject2.put(SDKConstants.VERSION, "v2");
            jSONObject2.put("channelId", SDKConstants.APP);
            jSONObject2.put(SDKConstants.TOKEN_TYPE, "");
            jSONObject2.put(SDKConstants.SIGNATURE, "");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(SDKConstants.MID, MerchantBL.getMerchantInstance().getMid());
            jSONObject3.put(SDKConstants.KEY_LINKID, str);
            jSONObject3.put("amount", MerchantBL.getMerchantInstance().getAmount());
            jSONObject3.put("custId", DirectPaymentBL.getInstance().getCustomerId());
            jSONObject3.put(SDKConstants.KEY_SSO_TOKEN, MerchantBL.getMerchantInstance().getSsoToken());
            if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getLinkQuery())) {
                for (String str2 : MerchantBL.getMerchantInstance().getLinkQuery().split("&")) {
                    if (str2.substring(0, str2.indexOf(SFMiYa.EQUAL_TO)).equalsIgnoreCase(SDKConstants.KEY_QR_PAYMENT)) {
                        jSONObject3.put(SDKConstants.KEY_LINK_QR_PAYMENT, true);
                    }
                }
            }
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        return jSONObject.toString();
    }

    public static String createJsonFetchPaytmEmiDetails(String str, String str2) {
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("mid", MerchantBL.getMerchantInstance().getMid());
            jSONObject3.put("emiType", str);
            jSONObject3.put("orderId", str2);
            jSONObject2.put(SDKConstants.VERSION, "1.0");
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject2.put("channelId", "WAP");
            jSONObject2.put("workFlow", "enhancedCashierFlow");
            jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.TXN_TOKEN);
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a A[Catch: JSONException -> 0x0016, TryCatch #0 {JSONException -> 0x0016, blocks: (B:4:0x0007, B:6:0x0011, B:15:0x002e, B:17:0x0043, B:20:0x005a, B:19:0x004d, B:10:0x001a, B:13:0x0025, B:14:0x002a), top: B:25:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x004d A[Catch: JSONException -> 0x0016, TryCatch #0 {JSONException -> 0x0016, blocks: (B:4:0x0007, B:6:0x0011, B:15:0x002e, B:17:0x0043, B:20:0x005a, B:19:0x004d, B:10:0x001a, B:13:0x0025, B:14:0x002a), top: B:25:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public static String createJsonForBinAPI(String str, boolean z10) {
        JSONObject necessaryHeaderParamsWIthAccess;
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        if (z10) {
            try {
                if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                    necessaryHeaderParamsWIthAccess = NetworkUrlUtils.getNecessaryHeaderParamsWIthAccess();
                } else if (!z10 || DirectPaymentBL.getInstance().isPennyDropFlow()) {
                    necessaryHeaderParamsWIthAccess = NetworkUrlUtils.getNecessaryHeadersParamsWithSSO();
                } else {
                    necessaryHeaderParamsWIthAccess = NetworkUrlUtils.getNecessaryHeadersParams();
                }
                jSONObject = new JSONObject();
                jSONObject.put(SDKConstants.BIN, str);
                jSONObject.put("txnType", PaymentCalcUtils.getActualTransactionType());
                if (z10 || DirectPaymentBL.getInstance().isPennyDropFlow()) {
                    jSONObject.put(SDKConstants.MID, MerchantBL.getMerchantInstance().getMid());
                }
                jSONObject2.put(SDKConstants.HEAD, necessaryHeaderParamsWIthAccess);
                jSONObject2.put(SDKConstants.BODY, jSONObject);
            } catch (JSONException e10) {
                LogUtility.printStackTrace(TAG, e10);
            }
        } else {
            if (z10) {
                necessaryHeaderParamsWIthAccess = NetworkUrlUtils.getNecessaryHeadersParamsWithSSO();
            } else {
                necessaryHeaderParamsWIthAccess = NetworkUrlUtils.getNecessaryHeadersParamsWithSSO();
            }
            jSONObject = new JSONObject();
            jSONObject.put(SDKConstants.BIN, str);
            jSONObject.put("txnType", PaymentCalcUtils.getActualTransactionType());
            if (z10) {
                jSONObject.put(SDKConstants.MID, MerchantBL.getMerchantInstance().getMid());
            } else {
                jSONObject.put(SDKConstants.MID, MerchantBL.getMerchantInstance().getMid());
            }
            jSONObject2.put(SDKConstants.HEAD, necessaryHeaderParamsWIthAccess);
            jSONObject2.put(SDKConstants.BODY, jSONObject);
        }
        return jSONObject2.toString();
    }

    public static String createJsonForDcEmiMobileEligibilityCheck(String str, String str2, String str3) {
        String str4;
        String accessToken;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put(SDKConstants.VERSION, "v1");
            jSONObject.put(SDKConstants.REQUEST_TIMESTAMP, System.currentTimeMillis() + "");
            jSONObject.put("channelId", "WAP");
            jSONObject.put(SDKConstants.CLIENT_ID, "paytm");
            if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getSsoToken())) {
                str4 = SDKConstants.SSO;
                accessToken = MerchantBL.getMerchantInstance().getSsoToken();
            } else if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getToken())) {
                str4 = SDKConstants.TXN_TOKEN;
                accessToken = MerchantBL.getMerchantInstance().getToken();
            } else if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getAccessToken())) {
                str4 = "";
                accessToken = str4;
            } else {
                str4 = SDKConstants.ACCESS;
                accessToken = MerchantBL.getMerchantInstance().getAccessToken();
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put(SDKConstants.TOKEN_TYPE, str4);
                jSONObject.put("token", accessToken);
            }
            JSONObject jSONObject3 = new JSONObject();
            if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getSsoToken())) {
                jSONObject3.put(SDKConstants.KEY_SSO_TOKEN, MerchantBL.getMerchantInstance().getSsoToken());
            }
            jSONObject3.put(SDKConstants.MOBILE_NUMBER, str2);
            jSONObject2.put("userInfo", jSONObject3);
            jSONObject2.put(SDKConstants.MID, MerchantBL.getMerchantInstance().getMid());
            jSONObject2.put("txnAmount", str3);
            jSONObject2.put("channelCode", str);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("DEBIT_CARD");
            jSONObject2.put("emiTypes", jSONArray);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(SDKConstants.HEAD, jSONObject);
            jSONObject4.put(SDKConstants.BODY, jSONObject2);
            return jSONObject4.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    public static String createJsonForEMISubventionBankAPI(SubventionDetails subventionDetails) {
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.TXN_TOKEN);
            jSONObject2.put("token", MerchantBL.getMerchantInstance().getToken());
            jSONObject2.put(SDKConstants.VERSION, "1.0");
            jSONObject2.put("channelId", "WAP");
            jSONObject2.put(SDKConstants.REQUEST_ID, DirectPaymentBL.getInstance().getRequestId());
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject3.put("mid", MerchantBL.getMerchantInstance().getMid());
            if (subventionDetails != null) {
                if (subventionDetails.getStrategy().equalsIgnoreCase("AMOUNT_BASED")) {
                    jSONObject3.put("subventionAmount", subventionDetails.getSubventionAmount());
                    jSONObject3.put("price", MerchantBL.getMerchantInstance().getAmount());
                } else {
                    jSONObject3.put("items", buildJsonArrayOfItems(subventionDetails.getItems(), null, 0.0d));
                }
            }
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public static String createJsonForEMISubventionTenures(BankData bankData, JSONObject jSONObject, SubventionDetails subventionDetails) {
        ArrayList<String> applicableTenures;
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject3.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject3.put(SDKConstants.TOKEN_TYPE, SDKConstants.TXN_TOKEN);
            jSONObject3.put("token", MerchantBL.getMerchantInstance().getToken());
            jSONObject3.put(SDKConstants.VERSION, "1.0");
            jSONObject3.put("channelId", "WAP");
            jSONObject3.put(SDKConstants.REQUEST_ID, DirectPaymentBL.getInstance().getRequestId());
            jSONObject2.put(SDKConstants.HEAD, jSONObject3);
            jSONObject4.put("mid", MerchantBL.getMerchantInstance().getMid());
            if (subventionDetails != null) {
                double totalInstantDiscount = EmiUtil.getTotalInstantDiscount(jSONObject);
                if (jSONObject != null) {
                    ApplyPromoResponse.PaymentOffer paymentOffer = (ApplyPromoResponse.PaymentOffer) new Gson().fromJson(jSONObject.toString(), ApplyPromoResponse.PaymentOffer.class);
                    if (OfferPromoUtils.isOfferValid(paymentOffer) && paymentOffer.getOfferBreakup() != null && paymentOffer.getOfferBreakup().size() > 0 && (applicableTenures = paymentOffer.getOfferBreakup().get(0).getApplicableTenures()) != null && applicableTenures.size() > 0) {
                        jSONObject4.put(SDKConstants.KEY_APPLICABLE_TENURES, new JSONArray((Collection) applicableTenures));
                    }
                }
                if (subventionDetails.getStrategy().equalsIgnoreCase("AMOUNT_BASED")) {
                    jSONObject4.put(SDKConstants.KEY_ORIGINAL_PRICE, AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount()));
                    jSONObject4.put("subventionAmount", EmiUtil.getSubventionAmountWithOffer(MerchantBL.getMerchantInstance().getAmount(), subventionDetails.getSubventionAmount(), totalInstantDiscount));
                    jSONObject4.put("price", EmiUtil.getPriceAmountWithOffer(MerchantBL.getMerchantInstance().getAmount(), totalInstantDiscount));
                } else {
                    jSONObject4.put("items", buildJsonArrayOfItems(subventionDetails.getItems(), null, totalInstantDiscount));
                }
            }
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(SDKConstants.KEY_BANK_CODE, bankData.getBankCode());
            jSONObject5.put("cardType", bankData.getCardType());
            jSONObject4.put("filters", jSONObject5);
            jSONObject2.put(SDKConstants.BODY, jSONObject4);
        } catch (Exception e10) {
            LogUtility.e(TAG, "APIReqtGenerator Exception: " + e10.getMessage());
        }
        return jSONObject2.toString();
    }

    public static String createJsonForEmiDetailsAPI(String str, String str2, boolean z10, ApplyPromoResponse.PaymentOffer paymentOffer, Double d10, Double d11) {
        ArrayList<String> applicableTenures;
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (z10) {
            try {
                jSONObject3.put("mid", MerchantBL.getMerchantInstance().getMid());
            } catch (JSONException e10) {
                LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
            }
        }
        jSONObject3.put("channelCode", str);
        jSONObject3.put("emiType", str2);
        if (z10) {
            jSONObject2.put("tokenType", SDKConstants.SSO);
        } else {
            jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        }
        double dDoubleValue = AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount());
        if (OfferPromoUtils.isOfferValid(paymentOffer) && paymentOffer.getEffectivePromoDeduction() != null) {
            dDoubleValue -= paymentOffer.getEffectivePromoDeduction().doubleValue();
        }
        if (d10 != null && d10.doubleValue() > 0.0d) {
            dDoubleValue += d10.doubleValue();
        }
        jSONObject3.put(SDKConstants.KEY_ORIGINAL_AMOUNT, MerchantBL.getMerchantInstance().getAmount());
        String strPriceToString = AmountFormatUtils.priceToString(Double.valueOf(dDoubleValue));
        if (!TextUtils.isEmpty(strPriceToString)) {
            jSONObject3.put("amount", strPriceToString.replace(",", ""));
        }
        if (OfferPromoUtils.isOfferValid(paymentOffer) && (applicableTenures = OfferPromoUtils.getApplicableTenures(paymentOffer)) != null && applicableTenures.size() > 0) {
            jSONObject3.put(SDKConstants.KEY_APPLICABLE_TENURES, new JSONArray((Collection) applicableTenures));
        }
        jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
        jSONObject2.put(SDKConstants.VERSION, "1.0");
        jSONObject2.put("channelId", "WAP");
        jSONObject.put(SDKConstants.HEAD, jSONObject2);
        jSONObject.put(SDKConstants.BODY, jSONObject3);
        return jSONObject.toString();
    }

    public static String createJsonForFetchAPI(String str, String str2, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13) {
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject commonBodyJsonFetchPay = getCommonBodyJsonFetchPay();
        try {
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            if (MerchantBL.getMerchantInstance().getToken() != null) {
                jSONObject2.put("txnToken", str4);
                commonBodyJsonFetchPay.put("upiRecurringSupport", true);
            } else if (z13 && DirectPaymentBL.getInstance().isSubsCriptionFlow() && MerchantBL.getMerchantInstance().getAccessToken() != null) {
                jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.ACCESS);
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getAccessToken());
            } else {
                jSONObject2.put("tokenType", SDKConstants.SSO);
                jSONObject2.put("token", str4);
            }
            jSONObject2.put(SDKConstants.VERSION, "v3");
            jSONObject2.put("channelId", "WAP");
            commonBodyJsonFetchPay.put("mid", str2);
            commonBodyJsonFetchPay.put("orderAmount", str3);
            commonBodyJsonFetchPay.put("applyPaymentOffer", String.valueOf(z11));
            commonBodyJsonFetchPay.put("fetchAllPaymentOffers", String.valueOf(z10));
            if (z12) {
                commonBodyJsonFetchPay.put(SDKConstants.KEY_ISPAYTMEMIADVANCEFLOW, String.valueOf(z12));
                commonBodyJsonFetchPay.put("planId", DirectPaymentBL.getInstance().getPaytmEmiPlanId());
            }
            commonBodyJsonFetchPay.put("sdkVersion", "Android_" + PaytmSDK.getNativeSdkVersion());
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, commonBodyJsonFetchPay);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public static String createJsonForFetchAPILogin(String str) {
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            jSONObject2.put(SDKConstants.VERSION, "1.0");
            jSONObject2.put("channelId", "WAP");
            jSONObject3.put("sdkVersion", "Android_" + PaytmSDK.getNativeSdkVersion());
            if (!TextUtils.isEmpty(PaytmSDK.getAppVersion())) {
                jSONObject3.put("appVersion", "Android_" + PaytmSDK.getAppVersion());
            }
            jSONObject3.put(SDKConstants.KEY_POSTPAID_ONBOARDING, true);
            new JSONArray().put(str);
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public static String createJsonForFetchCardDetails(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject2.put("channelId", "WAP");
            jSONObject2.put(SDKConstants.VERSION, "1.0");
            jSONObject2.put("tokenType", SDKConstants.SSO);
            jSONObject2.put("token", str3);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("mid", str2);
            jSONObject3.put(SDKConstants.CARD_NUMBER, str);
            jSONObject3.put("eightDigitBinRequired", true);
            jSONObject3.put("paymentFlow", PaymentCalcUtils.getActualTransactionType());
            jSONObject.put(ScanNPayPaymentsConstants.HEAD, jSONObject2);
            jSONObject.put(ScanNPayPaymentsConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        return jSONObject.toString();
    }

    public static String createJsonForFetchPcfDetails(JSONArray jSONArray, Double d10) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject2.put(SDKConstants.VERSION, "v1");
            jSONObject2.put("channelId", "WAP");
            if (SDKUtility.isOnusAndPcfDisabledAndAddMoneyEnabled()) {
                jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.SSO);
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getSsoToken());
                jSONObject3.put(SDKConstants.MID, MerchantBL.getMerchantInstance().getMid());
            } else {
                jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            }
            jSONObject3.put(SDKConstants.PAY_METHODS, jSONArray);
            if (d10 != null && d10.doubleValue() > 0.0d) {
                jSONObject3.put(SDKConstants.KEY_USE_AMOUNT, true);
                jSONObject3.put("txnAmount", d10);
            }
            if (SDKUtility.isAddMoneyPcfFlow()) {
                jSONObject3.put(SDKConstants.PRODUCT_CODE, DirectPaymentBL.getInstance().getProductCode());
                jSONObject3.put("txnType", PaymentCalcUtils.getActualTransactionType());
                jSONObject3.put("txnAmount", MerchantBL.getMerchantInstance().getAmount());
            }
            jSONObject.put(SDKConstants.BODY, jSONObject3);
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        return jSONObject.toString();
    }

    public static String createJsonForMakeUpiConsentApiCall(String str, boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("custId", DirectPaymentBL.getInstance().getCustomerId());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(SDKConstants.KEY_BANK_CODE, str);
            jSONObject2.put("linkAccount", z10);
            if (GTMLoader.getBoolean(SDKConstants.PG_KEY_AUTOLINKING_NEW_RUPAY_CC, false) && DirectPaymentBL.getInstance().getIsNewDebitCreditCard() && DirectPaymentBL.getInstance().isRupayCreditCard()) {
                jSONObject2.put("pgCardType", "RUPAY_CREDIT");
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("consentList", jSONArray);
            jSONObject.put("pgSource", "CONSENT_PG");
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        return jSONObject.toString();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032 A[Catch: JSONException -> 0x0026, TryCatch #0 {JSONException -> 0x0026, blocks: (B:3:0x000f, B:6:0x001b, B:13:0x0032, B:15:0x0057, B:11:0x0028, B:14:0x0045), top: B:20:0x000f }] */
    public static String createJsonForMerchantConfigMapping(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (MerchantBL.getMerchantInstance().getAOAMerchant() && MerchantBL.getMerchantInstance().getToken() != null) {
                jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.TXN_TOKEN);
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getToken());
            } else if (MerchantBL.getMerchantInstance().getSsoToken() == null) {
                jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.TXN_TOKEN);
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getToken());
            } else {
                jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.SSO);
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getSsoToken());
            }
            jSONObject3.put("mid", str);
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public static String createJsonForMerchantMapping(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            jSONObject2.put(SDKConstants.VERSION, "v1");
            jSONObject2.put("channelId", "WAP");
            jSONObject2.put(SDKConstants.KEY_SSO_TOKEN, MerchantBL.getMerchantInstance().getSsoToken());
            jSONObject3.put("orderId", str);
            jSONObject3.put("mid", str2);
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public static String createJsonForNBAPI(String str, boolean z10) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            if (!z10) {
                jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            } else if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.ACCESS);
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getAccessToken());
            } else {
                jSONObject2.put("tokenType", SDKConstants.SSO);
            }
            jSONObject2.put(SDKConstants.VERSION, "1.0");
            jSONObject2.put("channelId", "WAP");
            if (z10) {
                jSONObject3.put("mid", MerchantBL.getMerchantInstance().getMid());
            }
            jSONObject3.put("type", str);
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public static String createJsonForOfferDiscoveryApiCall(List<ApplyPromoRequest.PaymentOption> list, boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("channelId", "WAP");
            jSONObject.put(SDKConstants.REQUEST_ID, DirectPaymentBL.getInstance().getRequestId());
            jSONObject.put(SDKConstants.VERSION, "1.0");
            if (!z10 || TextUtils.isEmpty(MerchantBL.getMerchantInstance().getSsoToken()) || MerchantBL.getMerchantInstance().isAppInvoke()) {
                jSONObject.put(SDKConstants.TOKEN_TYPE, SDKConstants.TXN_TOKEN);
                jSONObject.put("token", MerchantBL.getMerchantInstance().getToken());
            } else {
                jSONObject.put(SDKConstants.TOKEN_TYPE, SDKConstants.SSO);
                jSONObject.put("token", MerchantBL.getMerchantInstance().getSsoToken());
            }
            JSONObject jSONObject2 = new JSONObject();
            ArrayList<SimplifiedUnifiedOffers.Item> itemsListFromFpo = OfferPromoUtils.getItemsListFromFpo();
            if (itemsListFromFpo != null) {
                jSONObject2.put("items", new JSONArray(new Gson().toJson(itemsListFromFpo)));
            }
            jSONObject2.put(SDKConstants.MID, MerchantBL.getMerchantInstance().getMid());
            jSONObject2.put("paymentDetails", new JSONObject(new Gson().toJson(new ApplyPromoRequest.PaymentDetails(AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount()), list))));
            Boolean boolIsAmountBasedSubvention = OfferPromoUtils.isAmountBasedSubvention();
            if (boolIsAmountBasedSubvention != null) {
                jSONObject2.put(SDKConstants.KEY_AMOUNT_BASED_SUBVENTION_OFFER, boolIsAmountBasedSubvention);
            }
            Boolean boolIsAmountBasedBankOffer = OfferPromoUtils.isAmountBasedBankOffer();
            if (boolIsAmountBasedBankOffer != null) {
                jSONObject2.put(SDKConstants.KEY_AMOUNT_BASED_BANK_OFFER, boolIsAmountBasedBankOffer);
            }
            if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getOrderId())) {
                jSONObject2.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(SDKConstants.HEAD, jSONObject);
            jSONObject3.put(SDKConstants.BODY, jSONObject2);
            return jSONObject3.toString();
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            return "";
        }
    }

    public static String createJsonForValidateEMISubventionTenure(String str, PlanDetail planDetail, double d10, String str2, String str3, JSONObject jSONObject, SubventionDetails subventionDetails) {
        String offerId;
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject3.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject3.put(SDKConstants.TOKEN_TYPE, SDKConstants.TXN_TOKEN);
            jSONObject3.put("token", MerchantBL.getMerchantInstance().getToken());
            jSONObject3.put(SDKConstants.VERSION, "1.0");
            jSONObject3.put("channelId", "WAP");
            jSONObject3.put(SDKConstants.REQUEST_ID, DirectPaymentBL.getInstance().getRequestId());
            jSONObject2.put(SDKConstants.HEAD, jSONObject3);
            jSONObject4.put("mid", MerchantBL.getMerchantInstance().getMid());
            if (!TextUtils.isEmpty(DirectPaymentBL.getInstance().getCustomerId())) {
                jSONObject4.put(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, DirectPaymentBL.getInstance().getCustomerId());
            }
            jSONObject4.put("planId", str);
            jSONObject4.put("generateTokenForIntent", false);
            JSONObject jSONObject5 = new JSONObject();
            double totalInstantDiscount = EmiUtil.getTotalInstantDiscount(jSONObject);
            jSONObject5.put("totalTransactionAmount", EmiUtil.getPriceAmountWithOffer(String.valueOf(d10), totalInstantDiscount));
            if (TextUtils.isEmpty(str3)) {
                jSONObject5.put("cardBin", str2);
            } else {
                jSONObject5.put(SDKConstants.KEY_SAVED_INSTRUMENT_ID, str3);
            }
            jSONObject4.put("paymentDetails", jSONObject5);
            if (subventionDetails != null) {
                if (subventionDetails.getStrategy().equalsIgnoreCase("AMOUNT_BASED")) {
                    jSONObject4.put("subventionAmount", EmiUtil.getSubventionAmountWithOffer(MerchantBL.getMerchantInstance().getAmount(), subventionDetails.getSubventionAmount(), totalInstantDiscount));
                    jSONObject4.put("price", EmiUtil.getPriceAmountWithOffer(MerchantBL.getMerchantInstance().getAmount(), totalInstantDiscount));
                    Iterator<ItemBreakUp> it2 = planDetail.getItemBreakUp().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            offerId = null;
                            break;
                        }
                        ItemBreakUp next = it2.next();
                        if (SDKConstants.SUBVENTION.equalsIgnoreCase(next.getId())) {
                            offerId = next.getOfferId();
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(offerId)) {
                        OfferDetails offerDetails = new OfferDetails();
                        offerDetails.setOfferId(offerId);
                        jSONObject4.put(SDKConstants.KEY_OFFER_DETAILS, new JSONObject(new Gson().toJson(offerDetails)));
                    }
                } else {
                    jSONObject4.put("items", buildJsonArrayOfItems(subventionDetails.getItems(), planDetail, totalInstantDiscount));
                }
            }
            jSONObject2.put(SDKConstants.BODY, jSONObject4);
        } catch (Exception e10) {
            LogUtility.e(TAG, "APIReqtGenerator Exception: " + e10.getMessage());
        }
        return jSONObject2.toString();
    }

    public static String createJsonForVpaAPI() {
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            jSONObject2.put(SDKConstants.VERSION, "1.0");
            jSONObject2.put("channelId", "WAP");
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public static ApplyPromoRequest getApplyPromoRequestObj(boolean z10, ArrayList<ApplyPromoRequest.PaymentOption> arrayList) {
        ApplyPromoRequest applyPromoRequest = new ApplyPromoRequest();
        ApplyPromoRequest.Head head = new ApplyPromoRequest.Head();
        ApplyPromoRequest.Body body = new ApplyPromoRequest.Body();
        head.setChannelId("WAP");
        head.setRequestId(DirectPaymentBL.getInstance().getRequestId());
        head.setVersion("1.0");
        if (!z10 || TextUtils.isEmpty(MerchantBL.getMerchantInstance().getSsoToken()) || SDKUtility.isAppInvokeFlow()) {
            head.setTokenType(SDKConstants.TXN_TOKEN);
            head.setToken(MerchantBL.getMerchantInstance().getToken());
        } else {
            head.setTokenType(SDKConstants.SSO);
            head.setToken(MerchantBL.getMerchantInstance().getSsoToken());
        }
        head.setRequestTimestamp(System.currentTimeMillis() + "");
        body.setMid(MerchantBL.getMerchantInstance().getMid());
        if (!TextUtils.isEmpty(DirectPaymentBL.getInstance().getCustomerId())) {
            body.setCustId(DirectPaymentBL.getInstance().getCustomerId());
            body.setPaytmUserId(DirectPaymentBL.getInstance().getCustomerId());
        }
        if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getOrderId())) {
            body.setOrderId(MerchantBL.getMerchantInstance().getOrderId());
        }
        Boolean boolIsAmountBasedBankOffer = OfferPromoUtils.isAmountBasedBankOffer();
        if (boolIsAmountBasedBankOffer != null) {
            body.setAmountBasedBankOffer(boolIsAmountBasedBankOffer.booleanValue());
        }
        Boolean boolIsAmountBasedSubvention = OfferPromoUtils.isAmountBasedSubvention();
        if (boolIsAmountBasedSubvention != null) {
            for (ApplyPromoRequest.PaymentOption paymentOption : arrayList) {
                if ("EMI".equalsIgnoreCase(paymentOption.getPayMethod()) || SDKConstants.EMI_DC.equalsIgnoreCase(paymentOption.getPayMethod()) || SDKConstants.EMI_CARDLESS.equalsIgnoreCase(paymentOption.getPayMethod())) {
                    body.setAmountBasedSubvention(boolIsAmountBasedSubvention.booleanValue());
                    break;
                }
            }
        }
        ArrayList<SimplifiedUnifiedOffers.Item> itemsListFromFpo = OfferPromoUtils.getItemsListFromFpo();
        ArrayList arrayList2 = new ArrayList();
        SimplifiedUnifiedOffers simplifiedUnifiedObject = OfferPromoUtils.getSimplifiedUnifiedObject();
        if (itemsListFromFpo != null && !itemsListFromFpo.isEmpty() && simplifiedUnifiedObject != null) {
            String offerId = simplifiedUnifiedObject.getSubventionDetails() != null ? simplifiedUnifiedObject.getSubventionDetails().getOfferId() : "";
            ArrayList arrayList3 = new ArrayList();
            if (simplifiedUnifiedObject.getPromoDetails() != null && !TextUtils.isEmpty(simplifiedUnifiedObject.getPromoDetails().getOfferId())) {
                arrayList3.addAll(Arrays.asList(simplifiedUnifiedObject.getPromoDetails().getOfferId().split(",")));
            }
            for (SimplifiedUnifiedOffers.Item item : itemsListFromFpo) {
                SimplifiedUnifiedOffers.Item itemCopyItem = item.copyItem();
                for (ApplyPromoRequest.PaymentOption paymentOption2 : arrayList) {
                    if ("EMI".equalsIgnoreCase(paymentOption2.getPayMethod()) || SDKConstants.EMI_DC.equalsIgnoreCase(paymentOption2.getPayMethod()) || SDKConstants.EMI_CARDLESS.equalsIgnoreCase(paymentOption2.getPayMethod())) {
                        Boolean boolIsAmountBasedSubvention2 = OfferPromoUtils.isAmountBasedSubvention();
                        if (boolIsAmountBasedSubvention2 == null) {
                            break;
                        }
                        itemCopyItem.setAmountBasedSubvention(boolIsAmountBasedSubvention2);
                        break;
                    }
                }
                Boolean boolIsAmountBasedBankOffer2 = OfferPromoUtils.isAmountBasedBankOffer();
                if (boolIsAmountBasedBankOffer2 != null) {
                    itemCopyItem.setAmountBasedBankOffer(boolIsAmountBasedBankOffer2);
                }
                net.one97.paytm.nativesdk.common.model.applyOffer.OfferDetails offerDetails = new net.one97.paytm.nativesdk.common.model.applyOffer.OfferDetails();
                if (!TextUtils.isEmpty(offerId)) {
                    offerDetails.setEmiOfferDetails(new Offer(offerId));
                } else if (item.getOfferDetails() != null && item.getOfferDetails().getEmiOfferDetails() != null && !TextUtils.isEmpty(item.getOfferDetails().getEmiOfferDetails().getOfferId())) {
                    offerDetails.setEmiOfferDetails(new Offer(item.getOfferDetails().getEmiOfferDetails().getOfferId()));
                }
                ArrayList arrayList4 = new ArrayList();
                if (!arrayList3.isEmpty()) {
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(new Offer((String) it2.next()));
                    }
                } else if (item.getOfferDetails() != null && item.getOfferDetails().getBankOfferDetails() != null && !item.getOfferDetails().getBankOfferDetails().isEmpty()) {
                    Iterator<Offer> it3 = item.getOfferDetails().getBankOfferDetails().iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(new Offer(it3.next().getOfferId()));
                    }
                }
                offerDetails.setBankOfferDetails(arrayList4);
                itemCopyItem.setOfferDetails(offerDetails);
                arrayList2.add(itemCopyItem);
            }
            body.setItems(arrayList2);
        } else if (simplifiedUnifiedObject != null) {
            net.one97.paytm.nativesdk.common.model.applyOffer.OfferDetails offerDetails2 = new net.one97.paytm.nativesdk.common.model.applyOffer.OfferDetails();
            if (simplifiedUnifiedObject.getSubventionDetails() != null && !TextUtils.isEmpty(simplifiedUnifiedObject.getSubventionDetails().getOfferId())) {
                offerDetails2.setEmiOfferDetails(new Offer(simplifiedUnifiedObject.getSubventionDetails().getOfferId()));
            }
            if (simplifiedUnifiedObject.getPromoDetails() != null && !TextUtils.isEmpty(simplifiedUnifiedObject.getPromoDetails().getOfferId())) {
                ArrayList arrayList5 = new ArrayList(Arrays.asList(simplifiedUnifiedObject.getPromoDetails().getOfferId().split(",")));
                ArrayList arrayList6 = new ArrayList();
                Iterator it4 = arrayList5.iterator();
                while (it4.hasNext()) {
                    arrayList6.add(new Offer((String) it4.next()));
                }
                offerDetails2.setBankOfferDetails(arrayList6);
            }
            body.setOfferDetails(offerDetails2);
        }
        JsonObject promoContext = OfferPromoUtils.getPromoContext();
        if (promoContext != null) {
            body.setPromoContext(promoContext);
        }
        body.setPaymentDetails(new ApplyPromoRequest.PaymentDetails(AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount()), arrayList));
        applyPromoRequest.setHead(head);
        applyPromoRequest.setBody(body);
        return applyPromoRequest;
    }

    public static JSONObject getCommonBodyJsonFetchPay() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(SDKConstants.KEY_POSTPAID_ONBOARDING, true);
            jSONObject.put(SDKConstants.ADDNPAY_UPI_PUSH, true);
            jSONObject.put(SDKConstants.FETCH_ADD_N_PAY_OPTION, true);
            jSONObject.put(SDKConstants.ADD_N_PAY_ON_POSTPAID_SUPPORTED, true);
            if (!TextUtils.isEmpty(PaytmSDK.getAppVersion())) {
                jSONObject.put("appVersion", "Android_" + PaytmSDK.getAppVersion());
            }
            if (!DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(SDKConstants.TWOFA_REQUIRED, true);
                jSONObject2.put("txnType", SDKConstants.P2M);
                jSONObject.put(SDKConstants.TWOFA_DETAILS, jSONObject2);
                return jSONObject;
            }
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject;
    }

    private static String getEncodedString(String str, String str2) throws UnsupportedEncodingException {
        return URLEncoder.encode(str, "UTF-8") + SFMiYa.EQUAL_TO + URLEncoder.encode(str2, "UTF-8");
    }

    public static FetchCardDetailsRequest getFetchCardDetailsRequestObject(boolean z10, String str) {
        FetchCardDetailsRequest fetchCardDetailsRequest = new FetchCardDetailsRequest();
        FetchCardDetailsRequest.Head head = new FetchCardDetailsRequest.Head();
        FetchCardDetailsRequest.Body body = new FetchCardDetailsRequest.Body();
        head.setChannelId("WAP");
        head.setRequestId(DirectPaymentBL.getInstance().getRequestId());
        head.setVersion("1.0");
        if (DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk() && DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            head.setTokenType(SDKConstants.ACCESS);
            head.setToken(MerchantBL.getMerchantInstance().getAccessToken());
        } else if (MerchantBL.getMerchantInstance().getAOAMerchant()) {
            head.setTokenType(SDKConstants.TXN_TOKEN);
            head.setToken(MerchantBL.getMerchantInstance().getToken());
            body.setOrderId(MerchantBL.getMerchantInstance().getOrderId());
        } else if (z10) {
            head.setTokenType(SDKConstants.SSO);
            head.setToken(MerchantBL.getMerchantInstance().getSsoToken());
        } else {
            head.setToken(MerchantBL.getMerchantInstance().getToken());
        }
        body.setMid(MerchantBL.getMerchantInstance().getMid());
        body.setCardNumber(str.replace(SDKConstants.cardNumberSpace.toString(), ""));
        body.setEightDigitBinRequired("true");
        body.setPaymentFlow(PaymentCalcUtils.getActualTransactionType());
        fetchCardDetailsRequest.setHead(head);
        fetchCardDetailsRequest.setBody(body);
        return fetchCardDetailsRequest;
    }

    public static String getPaytmEmiTnc(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            jSONObject3.put(SDKConstants.TOKEN_TYPE, SDKConstants.TXN_TOKEN);
            jSONObject2.put("planId", str);
            jSONObject2.put(SDKConstants.MID, MerchantBL.getMerchantInstance().getMid());
            jSONObject.put(ScanNPayPaymentsConstants.HEAD, jSONObject3);
            jSONObject.put(ScanNPayPaymentsConstants.BODY, jSONObject2);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public static SuperCashOfferRequest getSuperCashRequestObj(String str) {
        SuperCashOfferRequest.Head head = new SuperCashOfferRequest.Head("WAP");
        if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getSsoToken()) || SDKUtility.isAppInvokeFlow()) {
            head.setTokenType(SDKConstants.TXN_TOKEN);
            head.setToken(MerchantBL.getMerchantInstance().getToken());
        } else {
            head.setTokenType(SDKConstants.SSO);
            head.setToken(MerchantBL.getMerchantInstance().getSsoToken());
        }
        SuperCashOfferRequest.PayMode payMode = new SuperCashOfferRequest.PayMode(str, MerchantBL.getMerchantInstance().getAmount());
        ArrayList arrayList = new ArrayList();
        arrayList.add(payMode);
        return new SuperCashOfferRequest(head, new SuperCashOfferRequest.Body(arrayList, DirectPaymentBL.getInstance().getPaymentFlowAvailable().equalsIgnoreCase("HYBRID") ? true : PaymentCalcUtils.isHybridCase(), MerchantBL.getMerchantInstance().isBankOfferNew() ? OfferPromoUtils.getPromoContext() : null, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().isBankOfferNew() ? "ORDER" : "PG", MerchantBL.getMerchantInstance().getAmount()));
    }

    public static String createJsonForFetchAPISubs(String str) {
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            jSONObject2.put(SDKConstants.VERSION, "v3");
            jSONObject2.put("channelId", "WAP");
            jSONObject3.put(SDKConstants.ADDNPAY_UPI_PUSH, true);
            jSONObject3.put(SDKConstants.FETCH_ADD_N_PAY_OPTION, true);
            jSONObject3.put(aOrlEQzSQza.IvKlVjnCwp, true);
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public static String createJsonForFetchBalance(String str, boolean z10) {
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            String str2 = UMYqOM.TYFL;
            if (z10) {
                if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                    jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.ACCESS);
                    jSONObject2.put(str2, MerchantBL.getMerchantInstance().getAccessToken());
                } else {
                    jSONObject2.put("tokenType", SDKConstants.SSO);
                }
            } else if (MerchantBL.getMerchantInstance().getAOAMerchant()) {
                jSONObject2.put(str2, MerchantBL.getMerchantInstance().getToken());
                jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.TXN_TOKEN);
                jSONObject3.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
            } else {
                jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            }
            jSONObject2.put(SDKConstants.VERSION, "1.0");
            jSONObject2.put("channelId", "WAP");
            jSONObject3.put("mid", MerchantBL.getMerchantInstance().getMid());
            jSONObject3.put("paymentMode", str);
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public static String createKfsRequestBody(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10) throws UnsupportedEncodingException {
        return getEncodedString(SDKConstants.MID, str) + "&" + getEncodedString("channelCode", str2) + "&" + getEncodedString(qYkcJkCHDCbfS.DvxnpRT, str3) + "&" + getEncodedString("txnAmount", str4) + "&" + getEncodedString(SDKConstants.TOKEN_TYPE, str5) + "&" + getEncodedString("token", str6) + "&" + getEncodedString(SDKConstants.KEY_TOTAL_INTEREST, str7) + "&" + getEncodedString(SDKConstants.KEY_SHOW_LENDING_CONSENT, Boolean.toString(z10));
    }

    public static String createJsonForVpaAPI(String str) {
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject2.put("txnToken", str);
            jSONObject2.put(SDKConstants.VERSION, "1.0");
            jSONObject2.put("channelId", "WAP");
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public static String createJsonForFetchAPI(String str, String str2, JSONObject jSONObject, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        JSONObject jSONObject2;
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject commonBodyJsonFetchPay = getCommonBodyJsonFetchPay();
        try {
            jSONObject4.put("requestTimestamp", System.currentTimeMillis() + "");
            if (z14 && DirectPaymentBL.getInstance().isSubsCriptionFlow() && MerchantBL.getMerchantInstance().getAccessToken() != null) {
                jSONObject4.put(SDKConstants.TOKEN_TYPE, SDKConstants.ACCESS);
                jSONObject4.put("token", MerchantBL.getMerchantInstance().getAccessToken());
            } else {
                jSONObject4.put("tokenType", SDKConstants.SSO);
            }
            jSONObject4.put(SDKConstants.VERSION, "v3");
            jSONObject4.put("channelId", "WAP");
            if (jSONObject == null) {
                jSONObject = commonBodyJsonFetchPay;
            } else if (jSONObject.has("txnAmount") && (jSONObject2 = jSONObject.getJSONObject("txnAmount")) != null && jSONObject2.has("value")) {
                jSONObject.put("orderAmount", String.valueOf(jSONObject2.getInt("value")));
            }
            jSONObject.put("applyPaymentOffer", String.valueOf(z12));
            if (z13) {
                jSONObject.put(SDKConstants.KEY_ISPAYTMEMIADVANCEFLOW, String.valueOf(z13));
                jSONObject.put("planId", DirectPaymentBL.getInstance().getPaytmEmiPlanId());
            }
            jSONObject.put("fetchAllPaymentOffers", String.valueOf(z11));
            if (z10) {
                jSONObject.put("sdkVersion", "Android_" + PaytmSDK.getNativeSdkVersion());
            }
            jSONObject3.put(SDKConstants.HEAD, jSONObject4);
            jSONObject3.put(SDKConstants.BODY, jSONObject);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject3.toString();
    }

    public static String createJsonForFetchAPI(String str, String str2, boolean z10, boolean z11, boolean z12) {
        new HashMap().put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject commonBodyJsonFetchPay = getCommonBodyJsonFetchPay();
        try {
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject2.put("txnToken", str2);
            jSONObject2.put(SDKConstants.VERSION, "v3");
            jSONObject2.put("channelId", "WAP");
            commonBodyJsonFetchPay.put("sdkVersion", "Android_" + PaytmSDK.getNativeSdkVersion());
            commonBodyJsonFetchPay.put("upiRecurringSupport", true);
            commonBodyJsonFetchPay.put("mid", MerchantBL.getMerchantInstance().getMid());
            commonBodyJsonFetchPay.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
            commonBodyJsonFetchPay.put("applyPaymentOffer", String.valueOf(z11));
            commonBodyJsonFetchPay.put("fetchAllPaymentOffers", String.valueOf(z10));
            if (z12) {
                commonBodyJsonFetchPay.put(SDKConstants.KEY_ISPAYTMEMIADVANCEFLOW, String.valueOf(z12));
                commonBodyJsonFetchPay.put("planId", DirectPaymentBL.getInstance().getPaytmEmiPlanId());
                commonBodyJsonFetchPay.put("orderId", DirectPaymentBL.getInstance().getChildOrderId());
            }
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, commonBodyJsonFetchPay);
        } catch (JSONException e10) {
            LogUtility.e(TAG, "APIReqtGenerator JSONException: " + e10.getMessage());
        }
        return jSONObject.toString();
    }
}
